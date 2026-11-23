/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.AnneeAcademique;
import com.mycompany.myexam.test.Etablissement;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Named("gestionAnneesAcademiquesController")
@ViewScoped
public class GestionAnneesAcademiquesController implements Serializable {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private static final DateTimeFormatter FORMAT_DATE =
            DateTimeFormatter.ISO_LOCAL_DATE;

    private static final List<String> STATUTS =
            List.of("PLANIFIEE", "EN_COURS", "CLOTUREE");

    private String action;
    private String id;
    private String libelle;
    private String dateDebut;
    private String dateFin;
    private String statut;

    private String anneesJson = "[]";
    private String operationResult = "";

    // ---------------------------------------------------------
    // INITIALISATION
    // ---------------------------------------------------------

    @PostConstruct
    public void initialiser() {
        chargerDonnees();
    }

    // ---------------------------------------------------------
    // CHARGEMENT DES DONNEES
    // ---------------------------------------------------------

    public void chargerDonnees() {

        try {
            Long idEtablissement = obtenirIdEtablissementConnecte();

            List<AnneeAcademique> annees = em.createQuery(
                    "SELECT a FROM AnneeAcademique a "
                    + "WHERE a.idEtablissement.idEtablissement = :etablissement "
                    + "ORDER BY a.dateDebut DESC, a.libelle DESC",
                    AnneeAcademique.class)
                    .setParameter("etablissement", idEtablissement)
                    .getResultList();

            anneesJson = convertirEnJson(annees);

        } catch (Exception e) {

            e.printStackTrace();

            anneesJson = "[]";

            operationResult =
                    "ERROR|Impossible de charger les années académiques.";
        }
    }

    // ---------------------------------------------------------
    // EXECUTION DES OPERATIONS AJAX
    // ---------------------------------------------------------

    @Transactional
    public void executerOperation() {

        try {

            Long idEtablissement = obtenirIdEtablissementConnecte();

            if (action == null || action.isBlank()) {
                throw new IllegalArgumentException(
                        "Opération non précisée.");
            }

            switch (action) {

                case "creer":
                    creerAnnee(idEtablissement);
                    break;

                case "modifier":
                    modifierAnnee(idEtablissement);
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Opération non reconnue.");
            }

            // Synchronisation avec la base de données.
            em.flush();

            // Actualisation de la liste après l'opération.
            chargerDonnees();

        } catch (IllegalArgumentException e) {

            e.printStackTrace();

            operationResult =
                    "ERROR|" + nettoyerMessage(e.getMessage());

        } catch (PersistenceException e) {

            e.printStackTrace(System.err);

            operationResult =
                    "ERROR|L'enregistrement a échoué. "
                    + "Vérifie les données saisies et les contraintes "
                    + "de la base de données.";

        } catch (Exception e) {

            e.printStackTrace(System.err);

            operationResult =
                    "ERROR|Une erreur est survenue pendant "
                    + "l'opération.";
        }
    }

    // ---------------------------------------------------------
    // CREATION
    // ---------------------------------------------------------

    private void creerAnnee(Long idEtablissement) {

        String libelleValide = validerLibelle(libelle);

        LocalDate debut =
                convertirDate(dateDebut, "date de début");

        LocalDate fin =
                convertirDate(dateFin, "date de fin");

        String statutValide = validerStatut(statut);

        validerPeriode(debut, fin);

        verifierUniciteLibelle(
                idEtablissement,
                libelleValide,
                null
        );

        Etablissement etablissement =
                em.find(Etablissement.class, idEtablissement);

        if (etablissement == null) {
            throw new IllegalArgumentException(
                    "L'établissement connecté est introuvable.");
        }

        AnneeAcademique annee = new AnneeAcademique();

        annee.setLibelle(libelleValide);
        annee.setDateDebut(convertirEnDate(debut));
        annee.setDateFin(convertirEnDate(fin));
        annee.setStatut(statutValide);
        annee.setIdEtablissement(etablissement);

        em.persist(annee);

        operationResult =
                "SUCCESS|L'année académique a été créée avec succès.";
    }

    // ---------------------------------------------------------
    // MODIFICATION
    // ---------------------------------------------------------

    private void modifierAnnee(Long idEtablissement) {

        Long idAnnee = convertirId(id);

        AnneeAcademique annee = em.createQuery(
                "SELECT a FROM AnneeAcademique a "
                + "WHERE a.idAnnee = :id "
                + "AND a.idEtablissement.idEtablissement = :etablissement",
                AnneeAcademique.class)
                .setParameter("id", idAnnee)
                .setParameter("etablissement", idEtablissement)
                .getResultStream()
                .findFirst()
                .orElse(null);

        if (annee == null) {
            throw new IllegalArgumentException(
                    "Année académique introuvable pour cet établissement.");
        }

        String libelleValide = validerLibelle(libelle);

        LocalDate debut =
                convertirDate(dateDebut, "date de début");

        LocalDate fin =
                convertirDate(dateFin, "date de fin");

        String statutValide = validerStatut(statut);

        validerPeriode(debut, fin);

        verifierUniciteLibelle(
                idEtablissement,
                libelleValide,
                idAnnee
        );

        annee.setLibelle(libelleValide);
        annee.setDateDebut(convertirEnDate(debut));
        annee.setDateFin(convertirEnDate(fin));
        annee.setStatut(statutValide);

        em.merge(annee);

        operationResult =
                "SUCCESS|L'année académique a été modifiée avec succès.";
    }

    // ---------------------------------------------------------
    // VALIDATION DU LIBELLE
    // ---------------------------------------------------------

    private String validerLibelle(String valeur) {

        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(
                    "Le libellé de l'année est obligatoire.");
        }

        String resultat = valeur.trim();

        if (resultat.length() > 30) {
            throw new IllegalArgumentException(
                    "Le libellé ne doit pas dépasser 30 caractères.");
        }

        return resultat;
    }

    // ---------------------------------------------------------
    // VALIDATION DU STATUT
    // ---------------------------------------------------------

    private String validerStatut(String valeur) {

        if (valeur == null || !STATUTS.contains(valeur.trim())) {
            throw new IllegalArgumentException(
                    "Le statut sélectionné est invalide.");
        }

        return valeur.trim();
    }

    // ---------------------------------------------------------
    // CONVERSION DES DATES
    // ---------------------------------------------------------

    private LocalDate convertirDate(
            String valeur,
            String nomChamp) {

        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(
                    "La " + nomChamp + " est obligatoire.");
        }

        try {

            return LocalDate.parse(
                    valeur.trim(),
                    FORMAT_DATE
            );

        } catch (DateTimeParseException e) {

            throw new IllegalArgumentException(
                    "La " + nomChamp + " est invalide. "
                    + "Utilise le format AAAA-MM-JJ.");
        }
    }

    private void validerPeriode(
            LocalDate debut,
            LocalDate fin) {

        if (!fin.isAfter(debut)) {
            throw new IllegalArgumentException(
                    "La date de fin doit être postérieure "
                    + "à la date de début.");
        }
    }

    private Date convertirEnDate(LocalDate date) {

        return Date.from(
                date.atStartOfDay(ZoneId.systemDefault()).toInstant()
        );
    }

    private String formaterDate(Date date) {

        if (date == null) {
            return "";
        }

        return new java.sql.Date(date.getTime())
                .toLocalDate()
                .format(FORMAT_DATE);
    }

    // ---------------------------------------------------------
    // CONVERSION DE L'IDENTIFIANT
    // ---------------------------------------------------------

    private Long convertirId(String valeur) {

        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException(
                    "Aucune année académique n'a été sélectionnée.");
        }

        try {

            return Long.valueOf(valeur.trim());

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Identifiant de l'année académique invalide.");
        }
    }

    // ---------------------------------------------------------
    // VERIFICATION DE L'UNICITE DU LIBELLE
    // ---------------------------------------------------------

    private void verifierUniciteLibelle(
            Long idEtablissement,
            String libelle,
            Long idExclu) {

        String requete =
                "SELECT COUNT(a) FROM AnneeAcademique a "
                + "WHERE a.idEtablissement.idEtablissement = :etablissement "
                + "AND LOWER(a.libelle) = LOWER(:libelle)";

        if (idExclu != null) {
            requete += " AND a.idAnnee <> :idExclu";
        }

        var query = em.createQuery(requete, Long.class)
                .setParameter("etablissement", idEtablissement)
                .setParameter("libelle", libelle);

        if (idExclu != null) {
            query.setParameter("idExclu", idExclu);
        }

        if (query.getSingleResult() > 0) {
            throw new IllegalArgumentException(
                    "Une année académique portant ce libellé "
                    + "existe déjà dans cet établissement.");
        }
    }

    // ---------------------------------------------------------
    // ETABLISSEMENT CONNECTE
    // ---------------------------------------------------------

    private Long obtenirIdEtablissementConnecte() {

        Map<String, Object> session =
                jakarta.faces.context.FacesContext
                        .getCurrentInstance()
                        .getExternalContext()
                        .getSessionMap();

        Object valeur =
                session.get("idEtablissementConnecte");

        if (valeur instanceof Etablissement) {

            return ((Etablissement) valeur)
                    .getIdEtablissement();
        }

        if (valeur instanceof Number) {

            return ((Number) valeur).longValue();
        }

        if (valeur instanceof String) {

            try {

                return Long.valueOf(
                        ((String) valeur).trim()
                );

            } catch (NumberFormatException e) {

                throw new IllegalStateException(
                        "L'identifiant de l'établissement "
                        + "dans la session est invalide.");
            }
        }

        throw new IllegalStateException(
                "Aucun établissement n'est associé à la session.");
    }

    // ---------------------------------------------------------
    // GENERATION JSON
    // ---------------------------------------------------------

    private String convertirEnJson(
            List<AnneeAcademique> annees) {

        StringBuilder json = new StringBuilder("[");
        boolean premier = true;

        for (AnneeAcademique annee : annees) {

            if (!premier) {
                json.append(",");
            }

            json.append("{")
                    .append("\"idAnnee\":")
                    .append(annee.getIdAnnee())
                    .append(",")

                    .append("\"libelle\":\"")
                    .append(echapperJson(annee.getLibelle()))
                    .append("\",")

                    .append("\"dateDebut\":\"")
                    .append(formaterDate(annee.getDateDebut()))
                    .append("\",")

                    .append("\"dateFin\":\"")
                    .append(formaterDate(annee.getDateFin()))
                    .append("\",")

                    .append("\"statut\":\"")
                    .append(echapperJson(annee.getStatut()))
                    .append("\"")

                    .append("}");

            premier = false;
        }

        json.append("]");

        return json.toString();
    }

    private String echapperJson(String valeur) {

        if (valeur == null) {
            return "";
        }

        return valeur
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    // ---------------------------------------------------------
    // NETTOYAGE DES MESSAGES
    // ---------------------------------------------------------

    private String nettoyerMessage(String message) {

        if (message == null) {
            return "Une erreur de validation est survenue.";
        }

        return message
                .replace("|", " ")
                .replace("\n", " ");
    }

    // ---------------------------------------------------------
    // GETTERS / SETTERS
    // ---------------------------------------------------------

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getAnneesJson() {
        return anneesJson;
    }

    public void setAnneesJson(String anneesJson) {
        this.anneesJson = anneesJson;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String operationResult) {
        this.operationResult = operationResult;
    }
}
