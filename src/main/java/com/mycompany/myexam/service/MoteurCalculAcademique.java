/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.service;

/**
 *
 * @author ADMIN
 */
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Moteur de calcul versionne des resultats MYEXAM.
 * Les calculs sont ecrits dans une nouvelle version : les anciennes versions
 * et leurs details ne sont jamais modifies ni supprimes.
 */
@Stateless
public class MoteurCalculAcademique {
    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final BigDecimal VINGT = new BigDecimal("20");
    private static final BigDecimal CENT = new BigDecimal("100");
    private static final int SCALE = 2;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    /** Calcule les resultats d'une inscription pour un semestre et cree une version COURANTE. */
    @Transactional(rollbackOn = Exception.class)
    public Long calculer(Long idInscription, Long idSemestre, Long idUtilisateur, String motif) {
        if (idInscription == null || idSemestre == null || idUtilisateur == null)
            throw new IllegalArgumentException("Inscription, semestre et utilisateur sont obligatoires.");

        Object[] inscription = uneLigne(
            "SELECT i.id_inscription, i.id_classe, i.id_annee, f.id_etablissement " +
            "FROM inscription i JOIN classe c ON c.id_classe=i.id_classe " +
            "JOIN filiere f ON f.id_filiere=c.id_filiere WHERE i.id_inscription=:i",
            Map.of("i", idInscription), "Inscription introuvable.");
        Long idClasse = lng(inscription[1]);
        Long idAnnee = lng(inscription[2]);
        Long idEtablissement = lng(inscription[3]);

        Object[] programme = uneLigne(
            "SELECT id_programme FROM programme_academique " +
            "WHERE id_classe=:c AND id_annee=:a " +
            "ORDER BY CASE statut WHEN 'ACTIF' THEN 1 WHEN 'ARCHIVE' THEN 2 ELSE 3 END, version DESC LIMIT 1",
            Map.of("c", idClasse, "a", idAnnee),
            "Aucun programme academique actif ne correspond a cette inscription.");
        Long idProgramme = lng(programme[0]);

        if (em.createNativeQuery("SELECT 1 FROM semestre WHERE id_semestre=:s")
                .setParameter("s", idSemestre).getResultList().isEmpty())
            throw new IllegalArgumentException("Semestre introuvable.");

        List<Object[]> programmeUes = em.createNativeQuery(
            "SELECT pu.id_programme_ue, pu.id_ue, ue.libelle " +
            "FROM programme_ue pu JOIN unite_enseignement ue ON ue.id_ue=pu.id_ue " +
            "WHERE pu.id_programme=:p AND pu.id_semestre=:s ORDER BY ue.libelle")
            .setParameter("p", idProgramme).setParameter("s", idSemestre).getResultList();
        if (programmeUes.isEmpty())
            throw new IllegalArgumentException("Aucune unite d'enseignement n'est rattachee a ce semestre dans le programme.");

        // Une nouvelle version est creee avant les resultats. L'ancienne reste consultable.
        em.createNativeQuery("UPDATE version_calcul SET statut='REMPLACEE' " +
                "WHERE id_inscription=:i AND id_semestre=:s AND statut='COURANTE'")
                .setParameter("i", idInscription).setParameter("s", idSemestre).executeUpdate();
        Number numero = (Number) em.createNativeQuery(
                "SELECT COALESCE(MAX(numero_version),0)+1 FROM version_calcul WHERE id_inscription=:i AND id_semestre=:s")
                .setParameter("i", idInscription).setParameter("s", idSemestre).getSingleResult();
        Number idVersionN = (Number) em.createNativeQuery(
            "INSERT INTO version_calcul(numero_version,date_calcul,motif,statut,id_inscription,id_programme,id_semestre,id_utilisateur) " +
            "VALUES (:n,CURRENT_TIMESTAMP,:m,'COURANTE',:i,:p,:s,:u) RETURNING id_version_calcul")
            .setParameter("n", numero.intValue()).setParameter("m", motif == null || motif.isBlank() ? "Calcul academique" : motif.trim())
            .setParameter("i", idInscription).setParameter("p", idProgramme).setParameter("s", idSemestre)
            .setParameter("u", idUtilisateur).getSingleResult();
        Long idVersion = idVersionN.longValue();

        Map<Long, List<MatiereCalculee>> matieresParUe = new LinkedHashMap<>();
        for (Object[] pu : programmeUes) {
            Long idProgrammeUe = lng(pu[0]);
            List<Object[]> matieres = em.createNativeQuery(
                "SELECT um.id_ue_matiere, um.credits, m.libelle " +
                "FROM ue_matiere um JOIN matiere m ON m.id_matiere=um.id_matiere " +
                "WHERE um.id_programme_ue=:pu ORDER BY m.libelle")
                .setParameter("pu", idProgrammeUe).getResultList();
            List<MatiereCalculee> liste = new ArrayList<>();
            for (Object[] mat : matieres) {
                Long idUeMatiere = lng(mat[0]);
                BigDecimal credits = dec(mat[1]);
                CalculMatiere calcul = calculerMatiere(idInscription, idEtablissement, idProgramme,
                        idUeMatiere, idVersion);
                liste.add(new MatiereCalculee(idUeMatiere, credits, calcul.moyenne, calcul.statut, calcul.eliminatoire));
            }
            matieresParUe.put(idProgrammeUe, liste);
        }

        RegleValidation regleUe = regleValidation(idEtablissement, idProgramme, "UE");
        BigDecimal creditsSemestre = ZERO;
        BigDecimal creditsAcquisSemestre = ZERO;
        BigDecimal sommePondereeSemestre = ZERO;
        BigDecimal poidsSemestre = ZERO;
        boolean toutesUesEvaluees = true;
        boolean toutesUesValidees = true;
        boolean eliminationSemestre = false;

        for (Object[] pu : programmeUes) {
            Long idProgrammeUe = lng(pu[0]);
            List<MatiereCalculee> matieres = matieresParUe.get(idProgrammeUe);
            BigDecimal creditsUe = ZERO;
            BigDecimal creditsAcquisUe = ZERO;
            BigDecimal sommeUe = ZERO;
            BigDecimal poidsUe = ZERO;
            boolean complet = !matieres.isEmpty();
            boolean toutesMatieresValidees = !matieres.isEmpty();
            boolean eliminatoire = false;

            for (MatiereCalculee m : matieres) {
                creditsUe = creditsUe.add(m.credits);
                if ("NON_EVALUE".equals(m.statut)) {
                    complet = false;
                    toutesMatieresValidees = false;
                } else {
                    sommeUe = sommeUe.add(m.moyenne.multiply(m.credits));
                    poidsUe = poidsUe.add(m.credits);
                    if ("VALIDE".equals(m.statut)) creditsAcquisUe = creditsAcquisUe.add(m.credits);
                    else toutesMatieresValidees = false;
                }
                eliminatoire |= m.eliminatoire;
            }
            BigDecimal moyenneUe = poidsUe.signum() == 0 ? ZERO : arrondir(sommeUe.divide(poidsUe, 6, RoundingMode.HALF_UP));
            boolean seuilUe = moyenneUe.compareTo(regleUe.seuil) >= 0;
            boolean valideUe = complet && !eliminatoire &&
                    (toutesMatieresValidees || (regleUe.compensation && seuilUe));
            String statutUe = !complet ? "NON_EVALUE" : (eliminatoire ? "NON_VALIDE" :
                    (valideUe ? "VALIDE" : (creditsAcquisUe.signum() > 0 ? "PARTIELLEMENT_VALIDE" : "NON_VALIDE")));
            if (valideUe) creditsAcquisUe = creditsUe;
            if (!complet) toutesUesEvaluees = false;
            if (!valideUe) toutesUesValidees = false;
            eliminationSemestre |= eliminatoire;
            creditsSemestre = creditsSemestre.add(creditsUe);
            creditsAcquisSemestre = creditsAcquisSemestre.add(creditsAcquisUe);
            if (poidsUe.signum() > 0) {
                sommePondereeSemestre = sommePondereeSemestre.add(moyenneUe.multiply(creditsUe));
                poidsSemestre = poidsSemestre.add(creditsUe);
            }
            em.createNativeQuery(
                "INSERT INTO resultat_ue(moyenne,credits_totaux,credits_acquis,statut_validation,id_version_calcul,id_programme_ue) " +
                "VALUES (:m,:ct,:ca,:st,:v,:pu)")
                .setParameter("m", moyenneUe).setParameter("ct", creditsUe).setParameter("ca", creditsAcquisUe)
                .setParameter("st", statutUe).setParameter("v", idVersion).setParameter("pu", idProgrammeUe).executeUpdate();
        }

        RegleValidation regleSemestre = regleValidation(idEtablissement, idProgramme, "SEMESTRE");
        BigDecimal moyenneSemestre = poidsSemestre.signum() == 0 ? ZERO :
                arrondir(sommePondereeSemestre.divide(poidsSemestre, 6, RoundingMode.HALF_UP));
        boolean valideSemestre = toutesUesEvaluees && !eliminationSemestre &&
                (toutesUesValidees || (regleSemestre.compensation && moyenneSemestre.compareTo(regleSemestre.seuil) >= 0));
        String statutSemestre = !toutesUesEvaluees ? "NON_EVALUE" :
                (valideSemestre ? "VALIDE" : (creditsAcquisSemestre.signum() > 0 ? "PARTIELLEMENT_VALIDE" : "NON_VALIDE"));
        if (valideSemestre) creditsAcquisSemestre = creditsSemestre;
        em.createNativeQuery(
            "INSERT INTO resultat_semestre(moyenne,credits_totaux,credits_acquis,statut_validation,id_version_calcul,id_semestre) " +
            "VALUES (:m,:ct,:ca,:st,:v,:s)")
            .setParameter("m", moyenneSemestre).setParameter("ct", creditsSemestre).setParameter("ca", creditsAcquisSemestre)
            .setParameter("st", statutSemestre).setParameter("v", idVersion).setParameter("s", idSemestre).executeUpdate();

        em.flush();
        return idVersion;
    }

    private CalculMatiere calculerMatiere(Long inscription, Long etablissement, Long programme,
                                          Long ueMatiere, Long version) {
        List<Object[]> notes = em.createNativeQuery(
            "SELECT e.id_evaluation,e.type_evaluation,e.id_evaluation_origine,e.date_evaluation,n.id_note,n.valeur " +
            "FROM evaluation e LEFT JOIN note n ON n.id_evaluation=e.id_evaluation AND n.id_inscription=:i " +
            "WHERE e.id_ue_matiere=:um AND e.type_evaluation IN ('INTERROGATION','DEVOIR','COMPOSITION','RATTRAPAGE') " +
            "ORDER BY e.date_evaluation,e.id_evaluation")
            .setParameter("i", inscription).setParameter("um", ueMatiere).getResultList();
        List<Object[]> regles = em.createNativeQuery(
            "SELECT id_regle_notation,composante,type_evaluation,ponderation,obligatoire,ordre " +
            "FROM regle_notation WHERE id_etablissement=:e AND (id_programme=:p OR id_programme IS NULL) " +
            "AND date_debut<=CURRENT_DATE AND (date_fin IS NULL OR date_fin>=CURRENT_DATE) " +
            "ORDER BY (id_programme IS NOT NULL) DESC,ordre,id_regle_notation")
            .setParameter("e", etablissement).setParameter("p", programme).getResultList();
        Map<String, Object[]> regleParType = new LinkedHashMap<>();
        for (Object[] r : regles) regleParType.putIfAbsent((String) r[2], r);
        if (regleParType.isEmpty()) throw new IllegalStateException("Aucune regle de notation active n'est configuree pour ce programme.");

        Map<Long, Object[]> rattrapages = new HashMap<>();
        for (Object[] n : notes) if ("RATTRAPAGE".equals(n[1]) && n[2] != null && n[4] != null)
            rattrapages.put(lng(n[2]), n);

        BigDecimal somme = ZERO;
        BigDecimal poidsDisponible = ZERO;
        boolean obligatoireManquant = false;
        boolean eliminatoire = false;
        List<Contribution> contributions = new ArrayList<>();
        List<BigDecimal> notesEffectivesPourElimination = new ArrayList<>();
        for (Map.Entry<String, Object[]> entry : regleParType.entrySet()) {
            String type = entry.getKey();
            if ("RATTRAPAGE".equals(type)) continue; // Un rattrapage remplace une composante, il n ajoute pas de poids.
            Object[] regle = entry.getValue();
            BigDecimal poids = dec(regle[3]);
            boolean obligatoire = Boolean.TRUE.equals(regle[4]);
            List<Object[]> notesType = new ArrayList<>();
            for (Object[] n : notes) {
                if (!type.equals(n[1])) continue;
                if ("DEVOIR".equals(type) || "COMPOSITION".equals(type)) {
                    Object[] rattrapage = rattrapages.get(lng(n[0]));
                    if (rattrapage != null) notesType.add(rattrapage);
                    else if (n[4] != null) notesType.add(n);
                } else if (n[4] != null) notesType.add(n);
            }
            // Le rattrapage ne constitue pas une composante supplementaire : il remplace la note d'origine.
            if (notesType.isEmpty()) {
                if (obligatoire) obligatoireManquant = true;
                continue;
            }
            BigDecimal totalNotes = ZERO;
            for (Object[] n : notesType) {
                BigDecimal valeur = dec(n[5]);
                totalNotes = totalNotes.add(valeur);
                contributions.add(new Contribution(lng(n[4]), (String) regle[1], poids, valeur, notesType.size()));
                notesEffectivesPourElimination.add(valeur);
            }
            BigDecimal moyenneType = totalNotes.divide(BigDecimal.valueOf(notesType.size()), 6, RoundingMode.HALF_UP);
            somme = somme.add(moyenneType.multiply(poids));
            poidsDisponible = poidsDisponible.add(poids);
        }
        if (obligatoireManquant || poidsDisponible.signum() == 0) {
            insererResultatMatiereNonEvalue(ueMatiere, version);
            return new CalculMatiere(ZERO, "NON_EVALUE", false);
        }
        BigDecimal moyenne = arrondir(somme.divide(poidsDisponible, 6, RoundingMode.HALF_UP));
        RegleValidation validation = regleValidation(etablissement, programme, "MATIERE");
        for (BigDecimal valeur : notesEffectivesPourElimination) {
            if (validation.eliminatoireActive && valeur.compareTo(validation.noteEliminatoire) < 0) eliminatoire = true;
        }
        String statut = eliminatoire ? "ELIMINATOIRE" : (moyenne.compareTo(validation.seuil) >= 0 ? "VALIDE" : "NON_VALIDE");
        Number idResultat = (Number) em.createNativeQuery(
            "INSERT INTO resultat_matiere(moyenne_finale,statut_validation,id_version_calcul,id_ue_matiere) " +
            "VALUES (:m,:st,:v,:um) RETURNING id_resultat_matiere")
            .setParameter("m", moyenne).setParameter("st", statut).setParameter("v", version).setParameter("um", ueMatiere).getSingleResult();
        for (Contribution c : contributions) {
            BigDecimal contribution = c.valeur.multiply(c.poids).divide(poidsDisponible.multiply(BigDecimal.valueOf(c.effectif)), 6, RoundingMode.HALF_UP);
            em.createNativeQuery(
                "INSERT INTO detail_resultat_matiere(composante,ponderation_appliquee,contribution,id_resultat_matiere,id_note) " +
                "VALUES (:c,:p,:co,:r,:n)")
                .setParameter("c", c.composante).setParameter("p", c.poids.multiply(CENT).divide(poidsDisponible.multiply(BigDecimal.valueOf(c.effectif)), 4, RoundingMode.HALF_UP))
                .setParameter("co", contribution).setParameter("r", idResultat.longValue()).setParameter("n", c.idNote).executeUpdate();
        }
        return new CalculMatiere(moyenne, statut, eliminatoire);
    }

    private void insererResultatMatiereNonEvalue(Long ueMatiere, Long version) {
        em.createNativeQuery(
            "INSERT INTO resultat_matiere(moyenne_finale,statut_validation,id_version_calcul,id_ue_matiere) " +
            "VALUES (0,'NON_EVALUE',:v,:um)")
            .setParameter("v", version).setParameter("um", ueMatiere).executeUpdate();
    }

    private RegleValidation regleValidation(Long etablissement, Long programme, String niveau) {
        List<Object[]> rows = em.createNativeQuery(
            "SELECT moyenne_minimale,compensation_autorisee,note_eliminatoire,valeur_note_eliminatoire " +
            "FROM regle_validation WHERE id_etablissement=:e AND niveau_application=:n " +
            "AND (id_programme=:p OR id_programme IS NULL) AND date_debut<=CURRENT_DATE " +
            "AND (date_fin IS NULL OR date_fin>=CURRENT_DATE) " +
            "ORDER BY (id_programme IS NOT NULL) DESC,id_regle_validation DESC LIMIT 1")
            .setParameter("e", etablissement).setParameter("p", programme).setParameter("n", niveau).getResultList();
        if (rows.isEmpty()) return new RegleValidation(new BigDecimal("10"), false, false, null);
        Object[] r = rows.get(0);
        return new RegleValidation(dec(r[0]), Boolean.TRUE.equals(r[1]), Boolean.TRUE.equals(r[2]), r[3] == null ? null : dec(r[3]));
    }

    private Object[] uneLigne(String sql, Map<String, Object> params, String erreur) {
        Query q = em.createNativeQuery(sql);
        params.forEach(q::setParameter);
        List<?> rows = q.getResultList();
        if (rows.isEmpty()) throw new IllegalArgumentException(erreur);
        return (Object[]) rows.get(0);
    }
    private static Long lng(Object o) { return o == null ? null : ((Number) o).longValue(); }
    private static BigDecimal dec(Object o) { return o == null ? ZERO : (o instanceof BigDecimal ? (BigDecimal)o : new BigDecimal(o.toString())); }
    private static BigDecimal arrondir(BigDecimal n) { return n.setScale(SCALE, RoundingMode.HALF_UP); }

    private static final class Contribution {
        final Long idNote; final String composante; final BigDecimal poids; final BigDecimal valeur; final int effectif;
        Contribution(Long idNote, String composante, BigDecimal poids, BigDecimal valeur, int effectif) {
            this.idNote=idNote; this.composante=composante; this.poids=poids; this.valeur=valeur; this.effectif=effectif;
        }
    }
    private static final class CalculMatiere {
        final BigDecimal moyenne; final String statut; final boolean eliminatoire;
        CalculMatiere(BigDecimal moyenne, String statut, boolean eliminatoire) {
            this.moyenne=moyenne; this.statut=statut; this.eliminatoire=eliminatoire;
        }
    }
    private static final class MatiereCalculee {
        final Long id; final BigDecimal credits; final BigDecimal moyenne; final String statut; final boolean eliminatoire;
        MatiereCalculee(Long id, BigDecimal credits, BigDecimal moyenne, String statut, boolean eliminatoire) {
            this.id=id; this.credits=credits; this.moyenne=moyenne; this.statut=statut; this.eliminatoire=eliminatoire;
        }
    }
    private static final class RegleValidation {
        final BigDecimal seuil; final boolean compensation; final boolean eliminatoireActive; final BigDecimal noteEliminatoire;
        RegleValidation(BigDecimal seuil, boolean compensation, boolean eliminatoireActive, BigDecimal noteEliminatoire) {
            this.seuil=seuil; this.compensation=compensation; this.eliminatoireActive=eliminatoireActive;
            this.noteEliminatoire=noteEliminatoire == null ? ZERO : noteEliminatoire;
        }
    }
}

