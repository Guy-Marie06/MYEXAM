/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.Matiere;
import com.mycompany.myexam.test.Salle;
import com.mycompany.myexam.test.UniteEnseignement;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Named("gestionCatalogueSallesController")
@ViewScoped
public class GestionCatalogueSallesController implements Serializable {
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String uesJson = "[]";
    private String matieresJson = "[]";
    private String sallesJson = "[]";
    private String action;
    private String id;
    private String code;
    private String libelle;
    private String description;
    private String capacite;
    private String localisation;
    private String operationResult = "";

    @PostConstruct
    public void initialiser() {
        chargerDonnees();
    }

    public void chargerDonnees() {
        Long etab = etablissementConnecte();
        if (etab == null) {
            uesJson = matieresJson = sallesJson = "[]";
            return;
        }

        List<Map<String, Object>> ues = new ArrayList<>();
        for (UniteEnseignement x : em.createQuery(
                "SELECT x FROM UniteEnseignement x "
                        + "WHERE x.idEtablissement.idEtablissement=:e "
                        + "ORDER BY x.code",
                UniteEnseignement.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", x.getIdUe());
            m.put("code", x.getCode());
            m.put("label", x.getLibelle());
            m.put("description", x.getDescription());
            m.put("subjectCount", em.createQuery(
                    "SELECT COUNT(um) FROM ProgrammeUe pu "
                            + "JOIN pu.ueMatiereCollection um "
                            + "WHERE pu.idUe.idUe=:id",
                    Long.class
            )
                    .setParameter("id", x.getIdUe())
                    .getSingleResult());
            ues.add(m);
        }

        List<Map<String, Object>> matieres = new ArrayList<>();
        for (Matiere x : em.createQuery(
                "SELECT x FROM Matiere x "
                        + "WHERE x.idEtablissement.idEtablissement=:e "
                        + "ORDER BY x.code",
                Matiere.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", x.getIdMatiere());
            m.put("code", x.getCode());
            m.put("label", x.getLibelle());
            m.put("description", x.getDescription());
            matieres.add(m);
        }

        List<Map<String, Object>> salles = new ArrayList<>();
        for (Salle x : em.createQuery(
                "SELECT x FROM Salle x "
                        + "WHERE x.idEtablissement.idEtablissement=:e "
                        + "ORDER BY x.code",
                Salle.class
        )
                .setParameter("e", etab)
                .getResultList()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", x.getIdSalle());
            m.put("code", x.getCode());
            m.put("label", x.getCode());
            m.put("capacity", x.getCapacite());
            m.put("building", x.getLocalisation());
            m.put("localisation", x.getLocalisation());

            Long usages = em.createQuery(
                    "SELECT COUNT(ev) FROM Evaluation ev "
                            + "WHERE ev.idSalle.idSalle=:id",
                    Long.class
            )
                    .setParameter("id", x.getIdSalle())
                    .getSingleResult();
            m.put("usageCount", usages);
            m.put("status", "Disponible");
            salles.add(m);
        }

        uesJson = json(ues);
        matieresJson = json(matieres);
        sallesJson = json(salles);
    }

    @Transactional(rollbackOn = Exception.class)
    public void executerOperation() {
        try {
            Long etabId = etablissementConnecte();
            if (etabId == null) {
                throw new IllegalArgumentException(
                        "Établissement de connexion introuvable.");
            }

            Etablissement etab = em.find(Etablissement.class, etabId);
            if (etab == null) {
                throw new IllegalArgumentException("Établissement introuvable.");
            }

            String op = txt(action).toUpperCase();
            switch (op) {
                case "UE_ENREGISTRER" -> enregistrerUe(etab);
                case "UE_SUPPRIMER" -> supprimerUe(etabId);
                case "MATIERE_ENREGISTRER" -> enregistrerMatiere(etab);
                case "MATIERE_SUPPRIMER" -> supprimerMatiere(etabId);
                case "SALLE_ENREGISTRER" -> enregistrerSalle(etab);
                case "SALLE_SUPPRIMER" -> supprimerSalle(etabId);
                default -> throw new IllegalArgumentException("Opération inconnue.");
            }

            em.flush();
            chargerDonnees();
            operationResult = "SUCCES:" + message(op);
        } catch (Exception ex) {
            operationResult = "ERREUR:" + messageErreur(ex);
        }
    }

    private void enregistrerUe(Etablissement e) {
        String c = obligatoire(code, "Le code de l'UE est obligatoire.");
        String l = obligatoire(libelle, "Le libellé de l'UE est obligatoire.");

        UniteEnseignement x;
        if (vide(id)) {
            x = new UniteEnseignement();
        } else {
            x = em.find(UniteEnseignement.class, parseId(id));
            if (x == null
                    || !x.getIdEtablissement().getIdEtablissement()
                            .equals(e.getIdEtablissement())) {
                throw new IllegalArgumentException(
                        "UE introuvable dans votre établissement.");
            }
        }

        x.setCode(c);
        x.setLibelle(l);
        x.setDescription(vide(description) ? null : description.trim());
        x.setIdEtablissement(e);
        if (x.getIdUe() == null) {
            em.persist(x);
        }
    }

    private void supprimerUe(Long e) {
        UniteEnseignement x = em.find(
                UniteEnseignement.class,
                parseId(id)
        );
        verifierEtablissement(
                x == null ? null : x.getIdEtablissement(),
                e,
                "UE"
        );

        Long n = em.createQuery(
                "SELECT COUNT(pu) FROM ProgrammeUe pu "
                        + "WHERE pu.idUe.idUe=:id",
                Long.class
        )
                .setParameter("id", x.getIdUe())
                .getSingleResult();
        if (n > 0) {
            throw new IllegalArgumentException(
                    "Cette UE est déjà utilisée dans un programme. "
                            + "Elle ne peut pas être supprimée.");
        }
        em.remove(x);
    }

    private void enregistrerMatiere(Etablissement e) {
        String c = obligatoire(code, "Le code de la matière est obligatoire.");
        String l = obligatoire(libelle, "Le libellé de la matière est obligatoire.");

        Matiere x;
        if (vide(id)) {
            x = new Matiere();
        } else {
            x = em.find(Matiere.class, parseId(id));
            if (x == null
                    || !x.getIdEtablissement().getIdEtablissement()
                            .equals(e.getIdEtablissement())) {
                throw new IllegalArgumentException(
                        "Matière introuvable dans votre établissement.");
            }
        }

        x.setCode(c);
        x.setLibelle(l);
        x.setDescription(vide(description) ? null : description.trim());
        x.setIdEtablissement(e);
        if (x.getIdMatiere() == null) {
            em.persist(x);
        }
    }

    private void supprimerMatiere(Long e) {
        Matiere x = em.find(Matiere.class, parseId(id));
        verifierEtablissement(
                x == null ? null : x.getIdEtablissement(),
                e,
                "Matière"
        );

        Long n = em.createQuery(
                "SELECT COUNT(um) FROM UeMatiere um "
                        + "WHERE um.idMatiere.idMatiere=:id",
                Long.class
        )
                .setParameter("id", x.getIdMatiere())
                .getSingleResult();
        if (n > 0) {
            throw new IllegalArgumentException(
                    "Cette matière est déjà utilisée dans un programme. "
                            + "Elle ne peut pas être supprimée.");
        }
        em.remove(x);
    }

    private void enregistrerSalle(Etablissement e) {
        String c = obligatoire(code, "Le code de la salle est obligatoire.");
        int cap;
        try {
            cap = Integer.parseInt(capacite);
        } catch (Exception ex) {
            throw new IllegalArgumentException(
                    "La capacité doit être un nombre entier.");
        }
        if (cap <= 0) {
            throw new IllegalArgumentException(
                    "La capacité doit être supérieure à zéro.");
        }

        Salle x;
        if (vide(id)) {
            x = new Salle();
        } else {
            x = em.find(Salle.class, parseId(id));
            if (x == null
                    || !x.getIdEtablissement().getIdEtablissement()
                            .equals(e.getIdEtablissement())) {
                throw new IllegalArgumentException(
                        "Salle introuvable dans votre établissement.");
            }
        }

        x.setCode(c);
        x.setCapacite(cap);
        x.setLocalisation(vide(localisation) ? null : localisation.trim());
        x.setIdEtablissement(e);
        if (x.getIdSalle() == null) {
            em.persist(x);
        }
    }

    private void supprimerSalle(Long e) {
        Salle x = em.find(Salle.class, parseId(id));
        verifierEtablissement(
                x == null ? null : x.getIdEtablissement(),
                e,
                "Salle"
        );

        Long n = em.createQuery(
                "SELECT COUNT(ev) FROM Evaluation ev "
                        + "WHERE ev.idSalle.idSalle=:id",
                Long.class
        )
                .setParameter("id", x.getIdSalle())
                .getSingleResult();
        if (n > 0) {
            throw new IllegalArgumentException(
                    "Cette salle est référencée par des évaluations. "
                            + "Supprimez ou réaffectez ces évaluations "
                            + "avant de la retirer.");
        }
        em.remove(x);
    }

    private void verifierEtablissement(
            Etablissement e,
            Long idE,
            String type
    ) {
        if (e == null || !idE.equals(e.getIdEtablissement())) {
            throw new IllegalArgumentException(
                    type + " introuvable dans votre établissement.");
        }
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

    private Long parseId(String v) {
        try {
            long n = Long.parseLong(v);
            if (n <= 0) {
                throw new Exception();
            }
            return n;
        } catch (Exception ex) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
    }

    private String obligatoire(String v, String msg) {
        if (vide(v)) {
            throw new IllegalArgumentException(msg);
        }
        return v.trim();
    }

    private boolean vide(String v) {
        return v == null || v.isBlank();
    }

    private String txt(String v) {
        return v == null ? "" : v.trim();
    }

    private String json(Object o) {
        try (Jsonb j = JsonbBuilder.create()) {
            return j.toJson(o);
        } catch (Exception e) {
            return "[]";
        }
    }

    private String message(String op) {
        return switch (op) {
            case "UE_ENREGISTRER" -> "Unité d'enseignement enregistrée.";
            case "UE_SUPPRIMER" -> "Unité d'enseignement supprimée.";
            case "MATIERE_ENREGISTRER" -> "Matière enregistrée.";
            case "MATIERE_SUPPRIMER" -> "Matière supprimée.";
            case "SALLE_ENREGISTRER" -> "Salle enregistrée.";
            default -> "Salle supprimée.";
        };
    }

    private String messageErreur(Throwable e) {
        Throwable t = e;
        while (t.getCause() != null) {
            t = t.getCause();
        }

        String m = t.getMessage();
        if (m == null || m.isBlank()) {
            return "L'opération a échoué. "
                    + "Vérifiez les données et les dépendances.";
        }
        if (m.toLowerCase().contains("duplicate key")
                || m.toLowerCase().contains("unique constraint")) {
            return "Ce code existe déjà dans votre établissement.";
        }
        return m;
    }

    public String getUesJson() {
        return uesJson;
    }

    public void setUesJson(String v) {
        uesJson = v;
    }

    public String getMatieresJson() {
        return matieresJson;
    }

    public void setMatieresJson(String v) {
        matieresJson = v;
    }

    public String getSallesJson() {
        return sallesJson;
    }

    public void setSallesJson(String v) {
        sallesJson = v;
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

    public String getCode() {
        return code;
    }

    public void setCode(String v) {
        code = v;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String v) {
        libelle = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public String getCapacite() {
        return capacite;
    }

    public void setCapacite(String v) {
        capacite = v;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String v) {
        localisation = v;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String v) {
        operationResult = v;
    }
}
