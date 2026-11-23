/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.service.MoteurCalculAcademique;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/** Point d'entree JSF pour lancer un calcul depuis un espace autorise. */
@Named("calculAcademiqueController")
@ViewScoped
public class CalculAcademiqueController implements Serializable {
    private static final long serialVersionUID = 1L;

    @EJB
    private MoteurCalculAcademique moteur;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String idInscription;
    private String idSemestre;
    private String motif;
    private String operationResult = "";
    private String idVersionCalculee = "";

    public void calculer() {
        operationResult = "";
        idVersionCalculee = "";
        try {
            Map<String, Object> session = FacesContext.getCurrentInstance()
                    .getExternalContext().getSessionMap();
            Object idUtilisateurSession = session.get("idUtilisateurConnecte");
            Object roleSession = session.get("roleConnecte");
            if (idUtilisateurSession == null)
                throw new IllegalStateException("La session utilisateur a expire. Reconnectez-vous.");
            String role = roleSession == null ? "" : roleSession.toString();
            if (!"ADMINISTRATEUR".equals(role) && !"RESPONSABLE".equals(role))
                throw new SecurityException("Vous n'etes pas autorise a lancer le calcul des resultats.");

            Long inscription = convertirId(idInscription, "Inscription");
            Long semestre = convertirId(idSemestre, "Semestre");
            Long utilisateur = ((Number) idUtilisateurSession).longValue();
            Object etablissementSession = session.get("idEtablissementConnecte");
            if (!(etablissementSession instanceof Number))
                throw new SecurityException("Etablissement de connexion introuvable. Reconnectez-vous.");
            Long etablissement = ((Number) etablissementSession).longValue();
            Number etablissementInscription = (Number) em.createNativeQuery(
                    "SELECT f.id_etablissement FROM inscription i " +
                    "JOIN classe c ON c.id_classe=i.id_classe " +
                    "JOIN filiere f ON f.id_filiere=c.id_filiere " +
                    "WHERE i.id_inscription=:i AND i.statut <> 'ANNULEE'")
                    .setParameter("i", inscription).getResultStream().findFirst().orElse(null);
            if (etablissementInscription == null || etablissementInscription.longValue() != etablissement)
                throw new SecurityException("Cette inscription n'appartient pas à votre établissement ou n'est plus exploitable.");
            Long version = moteur.calculer(inscription, semestre, utilisateur, motif);
            idVersionCalculee = version.toString();
            operationResult = "SUCCESS|Calcul termine. Version " + version + " creee et conservee dans l'historique.";
        } catch (IllegalArgumentException | IllegalStateException | SecurityException ex) {
            operationResult = "ERROR|" + ex.getMessage();
        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            operationResult = "ERROR|Le calcul a echoue. Aucune version partielle n'a ete conservee.";
        }
    }

    private static Long convertirId(String valeur, String libelle) {
        if (valeur == null || valeur.isBlank())
            throw new IllegalArgumentException(libelle + " obligatoire.");
        try {
            long id = Long.parseLong(valeur.trim());
            if (id <= 0) throw new NumberFormatException();
            return id;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(libelle + " invalide.");
        }
    }

    public String getIdInscription() { return idInscription; }
    public void setIdInscription(String value) { idInscription = value; }
    public String getIdSemestre() { return idSemestre; }
    public void setIdSemestre(String value) { idSemestre = value; }
    public String getMotif() { return motif; }
    public void setMotif(String value) { motif = value; }
    public String getOperationResult() { return operationResult; }
    public String getIdVersionCalculee() { return idVersionCalculee; }

    /** Liste JSON des inscriptions de l'etablissement connecte, y compris les inscriptions terminees. */
    public String getInscriptionsJson() {
        try {
            Object etab = FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().get("idEtablissementConnecte");
            if (!(etab instanceof Number)) return "[]";
            @SuppressWarnings("unchecked")
            List<Object[]> lignes = em.createNativeQuery(
                    "SELECT i.id_inscription, et.matricule, u.nom, u.prenom, c.libelle, a.libelle, i.statut " +
                    "FROM inscription i JOIN etudiant et ON et.id_etudiant=i.id_etudiant " +
                    "JOIN utilisateur u ON u.id_utilisateur=et.id_utilisateur " +
                    "JOIN classe c ON c.id_classe=i.id_classe " +
                    "JOIN filiere f ON f.id_filiere=c.id_filiere " +
                    "JOIN annee_academique a ON a.id_annee=i.id_annee " +
                    "WHERE f.id_etablissement=:e AND i.statut IN ('ACTIVE','TERMINEE') " +
                    "ORDER BY a.date_debut DESC, u.nom, u.prenom")
                    .setParameter("e", ((Number) etab).longValue()).getResultList();
            StringBuilder json = new StringBuilder("[");
            for (Object[] r : lignes) {
                if (json.length() > 1) json.append(',');
                json.append("{\"id\":\"").append(r[0]).append("\",\"label\":\"")
                    .append(jsonEscape(r[1] + " — " + r[3] + " " + r[2] + " — " + r[4] + " — " + r[5]))
                    .append("\"}");
            }
            return json.append(']').toString();
        } catch (Exception ex) {
            return "[]";
        }
    }

    public String getSemestresJson() {
        try {
            @SuppressWarnings("unchecked")
            List<Object[]> lignes = em.createNativeQuery(
                    "SELECT id_semestre, numero, libelle FROM semestre ORDER BY numero")
                    .getResultList();
            StringBuilder json = new StringBuilder("[");
            for (Object[] r : lignes) {
                if (json.length() > 1) json.append(',');
                json.append("{\"id\":\"").append(r[0]).append("\",\"label\":\"")
                    .append(jsonEscape(r[2] + " (S" + r[1] + ")"))
                    .append("\"}");
            }
            return json.append(']').toString();
        } catch (Exception ex) {
            return "[]";
        }
    }

    private static String jsonEscape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", " ").replace("\r", " ");
    }
}

