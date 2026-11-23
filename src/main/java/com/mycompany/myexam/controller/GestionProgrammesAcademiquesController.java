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
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

@Named("gestionProgrammesAcademiquesController")
@ViewScoped
public class GestionProgrammesAcademiquesController implements Serializable {
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String programmesJson = "[]";
    private String classesOptionsJson = "[]";
    private String anneesOptionsJson = "[]";
    private String semestresOptionsJson = "[]";
    private String uesOptionsJson = "[]";
    private String matieresOptionsJson = "[]";
    private String action;
    private String id;
    private String classeId;
    private String anneeId;
    private String programmeId;
    private String semestreId;
    private String ueId;
    private String matiereId;
    private String credits;
    private String operationResult = "";

    @PostConstruct
    public void initialiser() {
        chargerDonnees();
    }

    public void chargerDonnees() {
        Long etab = etablissementConnecte();
        if (etab == null) {
            programmesJson = "[]";
            classesOptionsJson = "[]";
            anneesOptionsJson = "[]";
            semestresOptionsJson = "[]";
            uesOptionsJson = "[]";
            matieresOptionsJson = "[]";
            return;
        }

        List<Map<String, Object>> programmes = new ArrayList<>();
        List<ProgrammeAcademique> liste = em.createQuery(
                "SELECT p FROM ProgrammeAcademique p "
                        + "JOIN p.idClasse c JOIN c.idFiliere f "
                        + "JOIN c.idNiveau n JOIN p.idAnnee a "
                        + "WHERE f.idEtablissement.idEtablissement=:e "
                        + "ORDER BY a.dateDebut DESC, f.libelle, n.ordre, "
                        + "c.libelle, p.version DESC",
                ProgrammeAcademique.class
        )
                .setParameter("e", etab)
                .getResultList();

        for (ProgrammeAcademique p : liste) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", p.getIdProgramme());
            m.put("version", p.getVersion());
            m.put("dateCreation", p.getDateCreation());
            m.put("status", p.getStatut());
            m.put("classId", p.getIdClasse().getIdClasse());
            m.put("className", p.getIdClasse().getLibelle());
            m.put("track", p.getIdClasse().getIdFiliere().getLibelle());
            m.put("level", p.getIdClasse().getIdNiveau().getLibelle());
            m.put("yearId", p.getIdAnnee().getIdAnnee());
            m.put("academicYear", p.getIdAnnee().getLibelle());

            List<Map<String, Object>> ues = new ArrayList<>();
            List<ProgrammeUe> puList = em.createQuery(
                    "SELECT pu FROM ProgrammeUe pu "
                            + "JOIN pu.idUe JOIN FETCH pu.idSemestre "
                            + "WHERE pu.idProgramme.idProgramme=:p "
                            + "ORDER BY pu.idSemestre.numero, pu.idUe.code",
                    ProgrammeUe.class
            )
                    .setParameter("p", p.getIdProgramme())
                    .getResultList();

            for (ProgrammeUe pu : puList) {
                Map<String, Object> um = new LinkedHashMap<>();
                um.put("id", pu.getIdProgrammeUe());
                um.put("ueId", pu.getIdUe().getIdUe());
                um.put("ueCode", pu.getIdUe().getCode());
                um.put("ueLabel", pu.getIdUe().getLibelle());
                um.put("semesterId", pu.getIdSemestre().getIdSemestre());
                um.put("semester", pu.getIdSemestre().getLibelle());

                List<Map<String, Object>> mats = new ArrayList<>();
                for (UeMatiere x : em.createQuery(
                        "SELECT um FROM UeMatiere um JOIN FETCH um.idMatiere "
                                + "WHERE um.idProgrammeUe.idProgrammeUe=:pu "
                                + "ORDER BY um.idMatiere.code",
                        UeMatiere.class
                )
                        .setParameter("pu", pu.getIdProgrammeUe())
                        .getResultList()) {
                    Map<String, Object> mm = new LinkedHashMap<>();
                    mm.put("id", x.getIdUeMatiere());
                    mm.put("matiereId", x.getIdMatiere().getIdMatiere());
                    mm.put("code", x.getIdMatiere().getCode());
                    mm.put("label", x.getIdMatiere().getLibelle());
                    mm.put("credits", x.getCredits());
                    mats.add(mm);
                }
                um.put("subjects", mats);
                ues.add(um);
            }

            m.put("ues", ues);
            programmes.add(m);
        }
        programmesJson=json(programmes);

        List<Map<String,Object>> classes=new ArrayList<>();
        for (Classe c : em.createQuery(
                "SELECT c FROM Classe c JOIN c.idFiliere f "
                        + "JOIN c.idNiveau n "
                        + "WHERE f.idEtablissement.idEtablissement=:e "
                        + "ORDER BY f.libelle,n.ordre,c.libelle",
                Classe.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            classes.add(map(
                    "id",
                    c.getIdClasse(),
                    "label",
                    c.getLibelle() + " â€” " + c.getIdFiliere().getLibelle()
                            + " / " + c.getIdNiveau().getLibelle()
            ));
        }
        classesOptionsJson=json(classes);

        List<Map<String,Object>> annees=new ArrayList<>();
        for (AnneeAcademique a : em.createQuery(
                "SELECT a FROM AnneeAcademique a "
                        + "WHERE a.idEtablissement.idEtablissement=:e "
                        + "ORDER BY a.dateDebut DESC",
                AnneeAcademique.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            annees.add(map(
                    "id",
                    a.getIdAnnee(),
                    "label",
                    a.getLibelle(),
                    "status",
                    a.getStatut()
            ));
        }
        anneesOptionsJson=json(annees);

        List<Map<String,Object>> semestres = new ArrayList<>();
        for (Semestre s : em.createQuery(
                "SELECT s FROM Semestre s ORDER BY s.numero",
                Semestre.class
        ).getResultList()) {
            semestres.add(map(
                    "id",
                    s.getIdSemestre(),
                    "label",
                    s.getLibelle(),
                    "numero",
                    s.getNumero()
            ));
        }
        semestresOptionsJson = json(semestres);

        List<Map<String,Object>> ues = new ArrayList<>();
        for (UniteEnseignement u : em.createQuery(
                "SELECT u FROM UniteEnseignement u "
                        + "WHERE u.idEtablissement.idEtablissement=:e "
                        + "ORDER BY u.code",
                UniteEnseignement.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            ues.add(map(
                    "id",
                    u.getIdUe(),
                    "label",
                    u.getCode() + " â€” " + u.getLibelle()
            ));
        }
        uesOptionsJson = json(ues);

        List<Map<String,Object>> mats = new ArrayList<>();
        for (Matiere x : em.createQuery(
                "SELECT x FROM Matiere x "
                        + "WHERE x.idEtablissement.idEtablissement=:e "
                        + "ORDER BY x.code",
                Matiere.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            mats.add(map(
                    "id",
                    x.getIdMatiere(),
                    "label",
                    x.getCode() + " â€” " + x.getLibelle()
            ));
        }
        matieresOptionsJson = json(mats);
    }

    @Transactional(rollbackOn=Exception.class)
    public void executerOperation() {
        try {
            Long e = etablissementConnecte();
            if (e == null) {
                throw new IllegalArgumentException(
                        "Ã‰tablissement de connexion introuvable.");
            }

            String op = txt(action).toUpperCase(Locale.ROOT);
            switch (op) {
                case "CREER_PROGRAMME" -> creerProgramme(e);
                case "ACTIVER_PROGRAMME" -> changerStatut(e, "ACTIF");
                case "ARCHIVER_PROGRAMME" -> changerStatut(e, "ARCHIVE");
                case "AJOUTER_UE" -> ajouterUe(e);
                case "RETIRER_UE" -> retirerUe(e);
                case "AJOUTER_MATIERE" -> ajouterMatiere(e);
                case "RETIRER_MATIERE" -> retirerMatiere(e);
                default -> throw new IllegalArgumentException("OpÃ©ration de programme inconnue.");
            }

            em.flush();
            chargerDonnees();
            operationResult = "SUCCES:" + message(op);
        } catch (Exception ex) {
            operationResult = "ERREUR:" + messageErreur(ex);
        }
    }

    private void creerProgramme(Long e) {
        Classe c = em.find(Classe.class, parse(classeId));
        AnneeAcademique a = em.find(AnneeAcademique.class, parse(anneeId));

        if (c == null
                || !e.equals(c.getIdFiliere().getIdEtablissement()
                        .getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "Classe invalide ou hors de votre Ã©tablissement.");
        }
        if (a == null
                || !e.equals(a.getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "AnnÃ©e acadÃ©mique invalide ou hors de votre Ã©tablissement.");
        }

        Long count = em.createQuery(
                "SELECT COUNT(p) FROM ProgrammeAcademique p "
                        + "WHERE p.idClasse.idClasse=:c "
                        + "AND p.idAnnee.idAnnee=:a",
                Long.class
        )
                .setParameter("c", c.getIdClasse())
                .setParameter("a", a.getIdAnnee())
                .getSingleResult();

        ProgrammeAcademique p = new ProgrammeAcademique();
        p.setIdClasse(c);
        p.setIdAnnee(a);
        p.setVersion(count.intValue() + 1);
        p.setDateCreation(new java.util.Date());
        p.setStatut("BROUILLON");
        em.persist(p);
    }

    private ProgrammeAcademique programme(Long e) {
        ProgrammeAcademique p = em.find(
                ProgrammeAcademique.class,
                parse(programmeId)
        );
        if (p == null
                || !e.equals(p.getIdClasse().getIdFiliere()
                        .getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "Programme introuvable dans votre Ã©tablissement.");
        }
        return p;
    }

    private void exigerBrouillon(ProgrammeAcademique p) {
        if (!"BROUILLON".equals(p.getStatut())) {
            throw new IllegalArgumentException(
                    "Seul un programme en brouillon peut Ãªtre modifiÃ©. "
                            + "CrÃ©ez une nouvelle version pour prÃ©server l'historique.");
        }
    }

    private void changerStatut(Long e, String statut) {
        ProgrammeAcademique p = programme(e);

        if ("ACTIF".equals(statut)) {
            Long nb = em.createQuery(
                    "SELECT COUNT(pu) FROM ProgrammeUe pu "
                            + "WHERE pu.idProgramme.idProgramme=:p",
                    Long.class
            )
                    .setParameter("p", p.getIdProgramme())
                    .getSingleResult();
            if (nb == 0) {
                throw new IllegalArgumentException(
                        "Ajoutez au moins une UE avant d'activer le programme.");
            }

            List<ProgrammeAcademique> actifs = em.createQuery(
                    "SELECT x FROM ProgrammeAcademique x "
                            + "WHERE x.idClasse.idClasse=:c "
                            + "AND x.idAnnee.idAnnee=:a "
                            + "AND x.statut='ACTIF' "
                            + "AND x.idProgramme<>:p",
                    ProgrammeAcademique.class
            )
                    .setParameter("c", p.getIdClasse().getIdClasse())
                    .setParameter("a", p.getIdAnnee().getIdAnnee())
                    .setParameter("p", p.getIdProgramme())
                    .getResultList();
            for (ProgrammeAcademique old : actifs) {
                old.setStatut("ARCHIVE");
            }

            em.flush();
            if (!"BROUILLON".equals(p.getStatut())) {
                throw new IllegalArgumentException(
                        "Seul un brouillon peut Ãªtre activÃ©.");
            }
        } else {
            if ("ACTIF".equals(p.getStatut())) {
                throw new IllegalArgumentException(
                        "Un programme actif ne peut pas Ãªtre archivÃ© directement "
                                + "tant qu'il est le programme courant. "
                                + "Activez une nouvelle version.");
            }
            if ("ARCHIVE".equals(p.getStatut())) {
                return;
            }
        }
        p.setStatut(statut);
    }
    private void ajouterUe(Long e) {
        ProgrammeAcademique p = programme(e);
        exigerBrouillon(p);

        UniteEnseignement u = em.find(
                UniteEnseignement.class,
                parse(ueId)
        );
        if (u == null
                || !e.equals(u.getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "UE invalide ou hors Ã©tablissement.");
        }

        Semestre s = em.find(Semestre.class, parse(semestreId));
        if (s == null) {
            throw new IllegalArgumentException("Semestre introuvable.");
        }

        Long n = em.createQuery(
                "SELECT COUNT(x) FROM ProgrammeUe x "
                        + "WHERE x.idProgramme.idProgramme=:p "
                        + "AND x.idUe.idUe=:u "
                        + "AND x.idSemestre.idSemestre=:s",
                Long.class
        )
                .setParameter("p", p.getIdProgramme())
                .setParameter("u", u.getIdUe())
                .setParameter("s", s.getIdSemestre())
                .getSingleResult();
        if (n > 0) {
            throw new IllegalArgumentException(
                    "Cette UE est dÃ©jÃ  rattachÃ©e Ã  ce semestre.");
        }

        ProgrammeUe pu = new ProgrammeUe();
        pu.setIdProgramme(p);
        pu.setIdUe(u);
        pu.setIdSemestre(s);
        em.persist(pu);
    }
    private void retirerUe(Long e) {
        ProgrammeAcademique p = programme(e);
        exigerBrouillon(p);

        ProgrammeUe pu = em.find(ProgrammeUe.class, parse(id));
        if (pu == null
                || !p.getIdProgramme().equals(
                        pu.getIdProgramme().getIdProgramme())) {
            throw new IllegalArgumentException(
                    "Rattachement UE introuvable.");
        }

        Long eval = em.createQuery(
                "SELECT COUNT(ev) FROM Evaluation ev "
                        + "WHERE ev.idUeMatiere.idProgrammeUe.idProgrammeUe=:pu",
                Long.class
        ).setParameter("pu", pu.getIdProgrammeUe()).getSingleResult();
        Long res = em.createQuery(
                "SELECT COUNT(r) FROM ResultatUe r "
                        + "WHERE r.idProgrammeUe.idProgrammeUe=:pu",
                Long.class
        ).setParameter("pu", pu.getIdProgrammeUe()).getSingleResult();
        Long aff = em.createQuery(
                "SELECT COUNT(a) FROM AffectationEnseignant a "
                        + "WHERE a.idUeMatiere.idProgrammeUe.idProgrammeUe=:pu",
                Long.class
        ).setParameter("pu", pu.getIdProgrammeUe()).getSingleResult();

        if (eval > 0 || res > 0 || aff > 0) {
            throw new IllegalArgumentException(
                    "Cette UE possÃ¨de dÃ©jÃ  des Ã©valuations ou rÃ©sultats "
                            + "et ne peut pas Ãªtre retirÃ©e.");
        }
        em.remove(pu);
    }

    private void ajouterMatiere(Long e) {
        ProgrammeAcademique p = programme(e);
        exigerBrouillon(p);

        ProgrammeUe pu = em.find(ProgrammeUe.class, parse(id));
        if (pu == null
                || !p.getIdProgramme().equals(
                        pu.getIdProgramme().getIdProgramme())) {
            throw new IllegalArgumentException(
                    "UE du programme introuvable.");
        }

        Matiere m = em.find(Matiere.class, parse(matiereId));
        if (m == null
                || !e.equals(m.getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "MatiÃ¨re invalide ou hors Ã©tablissement.");
        }

        BigDecimal cr;
        try {
            cr = new BigDecimal(credits.trim());
        } catch (Exception ex) {
            throw new IllegalArgumentException(
                    "Le nombre de crÃ©dits est invalide.");
        }
        if (cr.signum() <= 0 || cr.scale() > 2) {
            throw new IllegalArgumentException(
                    "Les crÃ©dits doivent Ãªtre positifs avec au maximum "
                            + "deux dÃ©cimales.");
        }

        Long n = em.createQuery(
                "SELECT COUNT(x) FROM UeMatiere x "
                        + "WHERE x.idProgrammeUe.idProgrammeUe=:pu "
                        + "AND x.idMatiere.idMatiere=:m",
                Long.class
        )
                .setParameter("pu", pu.getIdProgrammeUe())
                .setParameter("m", m.getIdMatiere())
                .getSingleResult();
        if (n > 0) {
            throw new IllegalArgumentException(
                    "Cette matiÃ¨re est dÃ©jÃ  rattachÃ©e Ã  cette UE.");
        }

        UeMatiere um = new UeMatiere();
        um.setIdProgrammeUe(pu);
        um.setIdMatiere(m);
        um.setCredits(cr);
        em.persist(um);
    }

    private void retirerMatiere(Long e) {
        ProgrammeAcademique p = programme(e);
        exigerBrouillon(p);

        UeMatiere um = em.find(UeMatiere.class, parse(id));
        if (um == null
                || !p.getIdProgramme().equals(
                        um.getIdProgrammeUe().getIdProgramme()
                                .getIdProgramme())) {
            throw new IllegalArgumentException(
                    "MatiÃ¨re du programme introuvable.");
        }

        Long eval = em.createQuery(
                "SELECT COUNT(x) FROM Evaluation x "
                        + "WHERE x.idUeMatiere.idUeMatiere=:id",
                Long.class
        ).setParameter("id", um.getIdUeMatiere()).getSingleResult();
        Long res = em.createQuery(
                "SELECT COUNT(x) FROM ResultatMatiere x "
                        + "WHERE x.idUeMatiere.idUeMatiere=:id",
                Long.class
        ).setParameter("id", um.getIdUeMatiere()).getSingleResult();
        Long aff = em.createQuery(
                "SELECT COUNT(x) FROM AffectationEnseignant x "
                        + "WHERE x.idUeMatiere.idUeMatiere=:id",
                Long.class
        ).setParameter("id", um.getIdUeMatiere()).getSingleResult();

        if (eval + res + aff > 0) {
            throw new IllegalArgumentException(
                    "Cette matiÃ¨re est dÃ©jÃ  liÃ©e Ã  des Ã©valuations, "
                            + "rÃ©sultats ou affectations.");
        }
        em.remove(um);
    }

    private Long etablissementConnecte() {
        Object v = jakarta.faces.context.FacesContext
                .getCurrentInstance()
                .getExternalContext()
                .getSessionMap()
                .get("idEtablissementConnecte");
        if (v instanceof Number n) {
            return n.longValue();
        }
        try {
            return v == null ? null : Long.valueOf(v.toString());
        } catch (Exception ex) {
            return null;
        }
    }

    private Long parse(String s) {
        try {
            long n = Long.parseLong(s);
            if (n <= 0) {
                throw new Exception();
            }
            return n;
        } catch (Exception e) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
    }

    private String txt(String s) {
        return s == null ? "" : s.trim();
    }

    private String json(Object o) {
        try (Jsonb j = JsonbBuilder.create()) {
            return j.toJson(o);
        } catch (Exception e) {
            return "[]";
        }
    }

    private Map<String,Object> map(Object... kv) {
        Map<String,Object> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) {
            m.put(String.valueOf(kv[i]), kv[i + 1]);
        }
        return m;
    }

    private String message(String op) {
        return switch (op) {
            case "CREER_PROGRAMME" -> "Nouvelle version crÃ©Ã©e en brouillon.";
            case "ACTIVER_PROGRAMME" ->
                    "Programme activÃ©. L'ancienne version active est archivÃ©e.";
            case "ARCHIVER_PROGRAMME" -> "Programme archivÃ©.";
            case "AJOUTER_UE" -> "UE ajoutÃ©e au programme.";
            case "RETIRER_UE" -> "UE retirÃ©e du brouillon.";
            case "AJOUTER_MATIERE" -> "MatiÃ¨re et crÃ©dits ajoutÃ©s.";
            default -> "MatiÃ¨re retirÃ©e du brouillon.";
        };
    }

    private String messageErreur(Throwable ex) {
        Throwable t = ex;
        while (t.getCause() != null) {
            t = t.getCause();
        }

        String m = t.getMessage();
        if (m == null || m.isBlank()) {
            return "OpÃ©ration impossible. "
                    + "VÃ©rifiez les dÃ©pendances et les donnÃ©es.";
        }
        if (m.toLowerCase().contains("duplicate key")
                || m.toLowerCase().contains("unique constraint")) {
            return "Une version ou un rattachement identique existe dÃ©jÃ .";
        }
        return m;
    }

    public String getProgrammesJson() {
        return programmesJson;
    }

    public String getClassesOptionsJson() {
        return classesOptionsJson;
    }

    public String getAnneesOptionsJson() {
        return anneesOptionsJson;
    }

    public String getSemestresOptionsJson() {
        return semestresOptionsJson;
    }

    public String getUesOptionsJson() {
        return uesOptionsJson;
    }

    public String getMatieresOptionsJson() {
        return matieresOptionsJson;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String v) {
        action = v;
    }

    public String getId() {
        return id;
    }

    public void setId(String v) {
        id = v;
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

    public String getProgrammeId() {
        return programmeId;
    }

    public void setProgrammeId(String v) {
        programmeId = v;
    }

    public String getSemestreId() {
        return semestreId;
    }

    public void setSemestreId(String v) {
        semestreId = v;
    }

    public String getUeId() {
        return ueId;
    }

    public void setUeId(String v) {
        ueId = v;
    }

    public String getMatiereId() {
        return matiereId;
    }

    public void setMatiereId(String v) {
        matiereId = v;
    }

    public String getCredits() {
        return credits;
    }

    public void setCredits(String v) {
        credits = v;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String v) {
        operationResult = v;
    }
}

