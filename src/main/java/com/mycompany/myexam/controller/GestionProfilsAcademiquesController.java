/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.*;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import jakarta.transaction.TransactionSynchronizationRegistry;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.*;

/** Gestion des profils acadÃ©miques et des inscriptions de l'Ã©tablissement connectÃ©. */
@Named("gestionProfilsAcademiquesController")
@ViewScoped
public class GestionProfilsAcademiquesController implements Serializable {
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    @Resource
    private TransactionSynchronizationRegistry transactionRegistry;

    private String etudiantsJson = "[]";
    private String enseignantsJson = "[]";
    private String responsablesJson = "[]";
    private String inscriptionsJson = "[]";
    private String etudiantsOptionsJson = "[]";
    private String classesOptionsJson = "[]";
    private String anneesOptionsJson = "[]";
    private String action;
    private String profilId;
    private String matricule;
    private String specialite;
    private String inscriptionId;
    private String etudiantId;
    private String classeId;
    private String anneeId;
    private String operationResult = "";

    @PostConstruct
    public void initialiser() {
        chargerDonnees();
    }

    public void chargerDonnees() {
        try {
            Long etab = obtenirIdEtablissement();

            List<Map<String, Object>> etudiants = new ArrayList<>();
            List<Etudiant> es = em.createQuery(
                    "SELECT DISTINCT e FROM Etudiant e JOIN e.idUtilisateur u "
                            + "WHERE u.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY u.nom,u.prenom",
                    Etudiant.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            for (Etudiant e : es) {
                Utilisateur u = e.getIdUtilisateur();
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", e.getIdEtudiant());
                m.put("matricule", e.getMatricule());
                m.put("name", nomComplet(u));
                m.put("email", u.getEmail());
                m.put("status", u.getStatut());
                m.put("userId", u.getIdUtilisateur());
                etudiants.add(m);
            }

            List<Map<String, Object>> enseignants = new ArrayList<>();
            List<Enseignant> ens = em.createQuery(
                    "SELECT DISTINCT e FROM Enseignant e JOIN e.idUtilisateur u "
                            + "WHERE u.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY u.nom,u.prenom",
                    Enseignant.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            for (Enseignant e : ens) {
                Utilisateur u = e.getIdUtilisateur();
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", e.getIdEnseignant());
                m.put("matricule", e.getMatricule());
                m.put("name", nomComplet(u));
                m.put("specialty", val(e.getSpecialite()));
                m.put("email", u.getEmail());
                m.put("status", u.getStatut());
                m.put("userId", u.getIdUtilisateur());
                enseignants.add(m);
            }

            List<Map<String, Object>> responsables = new ArrayList<>();
            List<Responsable> rs = em.createQuery(
                    "SELECT DISTINCT r FROM Responsable r JOIN r.idUtilisateur u "
                            + "WHERE u.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY u.nom,u.prenom",
                    Responsable.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            for (Responsable r : rs) {
                Utilisateur u = r.getIdUtilisateur();
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", r.getIdResponsable());
                m.put("name", nomComplet(u));
                m.put("email", u.getEmail());
                m.put("status", u.getStatut());
                m.put("userId", u.getIdUtilisateur());
                responsables.add(m);
            }

            List<Map<String, Object>> inscriptions = new ArrayList<>();
            List<Inscription> is = em.createQuery(
                    "SELECT DISTINCT i FROM Inscription i JOIN i.idEtudiant e "
                            + "JOIN e.idUtilisateur u JOIN i.idClasse c "
                            + "JOIN c.idFiliere f JOIN c.idNiveau n "
                            + "JOIN i.idAnnee a "
                            + "WHERE u.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY a.dateDebut DESC,u.nom,u.prenom",
                    Inscription.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            for (Inscription i : is) {
                Map<String, Object> m = new LinkedHashMap<>();
                Utilisateur u = i.getIdEtudiant().getIdUtilisateur();
                m.put("id", i.getIdInscription());
                m.put("student", nomComplet(u));
                m.put("matricule", i.getIdEtudiant().getMatricule());
                m.put("academicYear", i.getIdAnnee().getLibelle());
                m.put("track", i.getIdClasse().getIdFiliere().getLibelle());
                m.put("level", i.getIdClasse().getIdNiveau().getLibelle());
                m.put("className", i.getIdClasse().getLibelle());
                m.put("date", i.getDateInscription() == null
                        ? ""
                        : sdf.format(i.getDateInscription()));
                m.put("status", i.getStatut());
                m.put("studentId", i.getIdEtudiant().getIdEtudiant());
                m.put("classId", i.getIdClasse().getIdClasse());
                m.put("yearId", i.getIdAnnee().getIdAnnee());
                inscriptions.add(m);
            }

            List<Map<String, Object>> etudOpts = new ArrayList<>();
            for (Etudiant e : es) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", e.getIdEtudiant());
                m.put("label", e.getMatricule() + " â€” " + nomComplet(e.getIdUtilisateur()));
                etudOpts.add(m);
            }

            List<Map<String, Object>> classOpts = new ArrayList<>();
            List<Classe> cs = em.createQuery(
                    "SELECT c FROM Classe c JOIN c.idFiliere f JOIN c.idNiveau n "
                            + "WHERE f.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY f.libelle,n.ordre,c.libelle",
                    Classe.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            for (Classe c : cs) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", c.getIdClasse());
                m.put("label", c.getIdFiliere().getLibelle()
                        + " / " + c.getIdNiveau().getLibelle()
                        + " / " + c.getLibelle());
                classOpts.add(m);
            }

            List<Map<String, Object>> yearOpts = new ArrayList<>();
            List<AnneeAcademique> as = em.createQuery(
                    "SELECT a FROM AnneeAcademique a "
                            + "WHERE a.idEtablissement.idEtablissement=:etab "
                            + "ORDER BY a.dateDebut DESC",
                    AnneeAcademique.class
            )
                    .setParameter("etab", etab)
                    .getResultList();

            for (AnneeAcademique a : as) {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("id", a.getIdAnnee());
                m.put("label", a.getLibelle());
                m.put("status", a.getStatut());
                yearOpts.add(m);
            }

            try (Jsonb j = JsonbBuilder.create()) {
                etudiantsJson = j.toJson(etudiants);
                enseignantsJson = j.toJson(enseignants);
                responsablesJson = j.toJson(responsables);
                inscriptionsJson = j.toJson(inscriptions);
                etudiantsOptionsJson = j.toJson(etudOpts);
                classesOptionsJson = j.toJson(classOpts);
                anneesOptionsJson = j.toJson(yearOpts);
            }
        } catch (Exception e) {
            e.printStackTrace();
            operationResult = "ERROR|Impossible de charger les profils et inscriptions depuis la base.";
        }
    }

    @Transactional(rollbackOn=Exception.class)
    public void executerOperation() {
        operationResult = "";
        try {
            Long etab = obtenirIdEtablissement();

            switch (necessaire(action, "Action")) {
                case "modifier-etudiant" -> modifierEtudiant(etab);
                case "modifier-enseignant" -> modifierEnseignant(etab);
                case "creer-inscription" -> creerInscription(etab, false);
                case "changer-classe" -> creerInscription(etab, true);
                case "annuler-inscription" -> annulerInscription(etab);
                default -> throw new IllegalArgumentException("OpÃ©ration non reconnue.");
            }

            em.flush();
            chargerDonnees();
            operationResult = "SUCCESS|OpÃ©ration enregistrÃ©e avec succÃ¨s.";
            reinitialiser();
        } catch (IllegalArgumentException e) {
            operationResult = "ERROR|" + e.getMessage();
        } catch (PersistenceException e) {
            e.printStackTrace();
            marquerRollback();
            operationResult = "ERROR|OpÃ©ration impossible : vÃ©rifie les doublons et les donnÃ©es liÃ©es.";
        } catch (Exception e) {
            e.printStackTrace();
            marquerRollback();
            operationResult = "ERROR|Une erreur est survenue pendant l'opÃ©ration.";
        }
    }

    private void modifierEtudiant(Long etab) {
        Etudiant e = em.find(Etudiant.class, id(profilId));
        if (e == null
                || !etab.equals(e.getIdUtilisateur().getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException("Ã‰tudiant introuvable.");
        }

        String mat = texte(matricule, "Matricule");
        longueur(mat, 50, "Matricule");

        Long n = em.createQuery(
                "SELECT COUNT(x) FROM Etudiant x "
                        + "WHERE LOWER(x.matricule)=LOWER(:m) "
                        + "AND x.idEtudiant<>:id",
                Long.class
        )
                .setParameter("m", mat)
                .setParameter("id", e.getIdEtudiant())
                .getSingleResult();

        if (n > 0) {
            throw new IllegalArgumentException("Ce matricule est dÃ©jÃ  utilisÃ©.");
        }
        e.setMatricule(mat);
    }

    private void modifierEnseignant(Long etab) {
        Enseignant e = em.find(Enseignant.class, id(profilId));
        if (e == null
                || !etab.equals(e.getIdUtilisateur().getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException("Enseignant introuvable.");
        }

        String mat = texte(matricule, "Matricule");
        longueur(mat, 50, "Matricule");

        Long n = em.createQuery(
                "SELECT COUNT(x) FROM Enseignant x "
                        + "WHERE LOWER(x.matricule)=LOWER(:m) "
                        + "AND x.idEnseignant<>:id",
                Long.class
        )
                .setParameter("m", mat)
                .setParameter("id", e.getIdEnseignant())
                .getSingleResult();

        if (n > 0) {
            throw new IllegalArgumentException("Ce matricule est dÃ©jÃ  utilisÃ©.");
        }

        e.setMatricule(mat);
        e.setSpecialite(videVersNull(specialite));
        if (e.getSpecialite() != null) {
            longueur(e.getSpecialite(), 150, "SpÃ©cialitÃ©");
        }
    }

    private void creerInscription(Long etab, boolean changement) {
        Long idEt = id(etudiantId);
        Long idCl = id(classeId);
        Long idAn = id(anneeId);

        Etudiant et = em.createQuery(
                "SELECT e FROM Etudiant e JOIN e.idUtilisateur u "
                        + "WHERE e.idEtudiant=:id "
                        + "AND u.idEtablissement.idEtablissement=:etab",
                Etudiant.class
        )
                .setParameter("id", idEt)
                .setParameter("etab", etab)
                .getResultStream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Ã‰tudiant introuvable dans votre Ã©tablissement."));

        Classe cl = em.createQuery(
                "SELECT c FROM Classe c JOIN c.idFiliere f JOIN c.idNiveau n "
                        + "WHERE c.idClasse=:id "
                        + "AND f.idEtablissement.idEtablissement=:etab "
                        + "AND n.idEtablissement.idEtablissement=:etab",
                Classe.class
        )
                .setParameter("id", idCl)
                .setParameter("etab", etab)
                .getResultStream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Classe invalide pour votre Ã©tablissement."));

        AnneeAcademique an = em.createQuery(
                "SELECT a FROM AnneeAcademique a "
                        + "WHERE a.idAnnee=:id "
                        + "AND a.idEtablissement.idEtablissement=:etab",
                AnneeAcademique.class
        )
                .setParameter("id", idAn)
                .setParameter("etab", etab)
                .getResultStream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "AnnÃ©e acadÃ©mique invalide."));

        List<Inscription> actives = em.createQuery(
                "SELECT i FROM Inscription i "
                        + "WHERE i.idEtudiant.idEtudiant=:et "
                        + "AND i.idAnnee.idAnnee=:an "
                        + "AND i.statut='ACTIVE'",
                Inscription.class
        )
                .setParameter("et", idEt)
                .setParameter("an", idAn)
                .getResultList();

        if (changement) {
            if (actives.isEmpty()) {
                throw new IllegalArgumentException(
                        "Aucune inscription active Ã  changer pour cet Ã©tudiant et cette annÃ©e.");
            }

            Inscription ancienne = actives.get(0);
            if (ancienne.getIdClasse().getIdClasse().equals(idCl)) {
                throw new IllegalArgumentException(
                        "L'Ã©tudiant est dÃ©jÃ  inscrit dans cette classe.");
            }
            ancienne.setStatut("ANNULEE");
        } else if (!actives.isEmpty()) {
            throw new IllegalArgumentException(
                    "Cet Ã©tudiant possÃ¨de dÃ©jÃ  une inscription active pour cette annÃ©e. "
                            + "Utilise le changement de classe.");
        }

        Inscription i = new Inscription();
        i.setIdEtudiant(et);
        i.setIdClasse(cl);
        i.setIdAnnee(an);
        i.setDateInscription(new Date());
        i.setStatut("ACTIVE");
        em.persist(i);
    }

    private void annulerInscription(Long etab) {
        Inscription i = em.find(Inscription.class, id(inscriptionId));
        if (i == null
                || !etab.equals(i.getIdEtudiant().getIdUtilisateur()
                        .getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException("Inscription introuvable.");
        }
        if (!"ACTIVE".equals(i.getStatut())) {
            throw new IllegalArgumentException(
                    "Seule une inscription active peut Ãªtre annulÃ©e.");
        }
        i.setStatut("ANNULEE");
    }

    private Long obtenirIdEtablissement() {
        Object v = FacesContext.getCurrentInstance()
                .getExternalContext()
                .getSessionMap()
                .get("idEtablissementConnecte");

        if (v instanceof Etablissement e) {
            return e.getIdEtablissement();
        }
        if (v instanceof Number n) {
            return n.longValue();
        }

        try {
            return Long.valueOf(String.valueOf(v));
        } catch (Exception e) {
            throw new IllegalStateException("Ã‰tablissement connectÃ© introuvable.");
        }
    }

    private void marquerRollback() {
        try {
            if (transactionRegistry != null) {
                transactionRegistry.setRollbackOnly();
            }
        } catch (Exception ignored) {
        }
    }

    private Long id(String s) {
        try {
            long n = Long.parseLong(necessaire(s, "Identifiant"));
            if (n < 1) {
                throw new Exception();
            }
            return n;
        } catch (Exception e) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
    }

    private String necessaire(String s, String label) {
        if (s == null || s.isBlank()) {
            throw new IllegalArgumentException(label + " manquant.");
        }
        return s.trim();
    }

    private String texte(String s, String label) {
        return necessaire(s, label);
    }

    private void longueur(String s, int max, String label) {
        if (s.length() > max) {
            throw new IllegalArgumentException(
                    label + " trop long (maximum " + max + " caractÃ¨res).");
        }
    }

    private String nomComplet(Utilisateur u) {
        return (val(u.getPrenom()) + " " + val(u.getNom())).trim();
    }

    private String val(String s) {
        return s == null ? "" : s;
    }

    private String videVersNull(String s) {
        return s == null || s.isBlank() ? null : s.trim();
    }

    private void reinitialiser() {
        action = profilId = matricule = specialite = inscriptionId = null;
        etudiantId = classeId = anneeId = null;
    }

    public String getEtudiantsJson() {
        return etudiantsJson;
    }

    public String getEnseignantsJson() {
        return enseignantsJson;
    }

    public String getResponsablesJson() {
        return responsablesJson;
    }

    public String getInscriptionsJson() {
        return inscriptionsJson;
    }

    public String getEtudiantsOptionsJson() {
        return etudiantsOptionsJson;
    }

    public String getClassesOptionsJson() {
        return classesOptionsJson;
    }

    public String getAnneesOptionsJson() {
        return anneesOptionsJson;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String v) {
        action = v;
    }

    public String getProfilId() {
        return profilId;
    }

    public void setProfilId(String v) {
        profilId = v;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String v) {
        matricule = v;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String v) {
        specialite = v;
    }

    public String getInscriptionId() {
        return inscriptionId;
    }

    public void setInscriptionId(String v) {
        inscriptionId = v;
    }

    public String getEtudiantId() {
        return etudiantId;
    }

    public void setEtudiantId(String v) {
        etudiantId = v;
    }

    public String getClasseId() {
        return classeId;
    }

    public void setClasseId(String v) {
        classeId = v;
    }

    public String getAnneeId() {
        return anneeId;
    }

    public void setAnneeId(String v) {
        anneeId = v;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String v) {
        operationResult = v;
    }
}

