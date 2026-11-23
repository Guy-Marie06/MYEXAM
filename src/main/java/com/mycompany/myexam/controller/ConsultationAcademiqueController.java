/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.Serializable;
import java.util.List;
import java.util.UUID;

/** Expose uniquement l'historique et les bulletins de l'etablissement connecte. */
@Named("consultationAcademiqueController")
@ViewScoped
public class ConsultationAcademiqueController implements Serializable {
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    /** Jeton de session utilise pour proteger la generation (POST) contre les requetes CSRF. */
    public String getCsrfToken() {
        java.util.Map<String, Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        Object token = session.get("bulletinCsrfToken");
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.put("bulletinCsrfToken", token);
        }
        return token.toString();
    }

    public String getHistoriqueJson() {
        Object etab = etablissementSession();
        if (!(etab instanceof Number)) return "[]";
        List<Object[]> rows = em.createNativeQuery(
            "SELECT vc.id_version_calcul, vc.numero_version, vc.date_calcul, COALESCE(vc.motif,''), vc.statut, " +
            "et.matricule, u.prenom, u.nom, c.libelle, aa.libelle, s.libelle, " +
            "COALESCE(rs.moyenne,0), COALESCE(rs.credits_totaux,0), COALESCE(rs.credits_acquis,0), COALESCE(rs.statut_validation,'NON_EVALUE') " +
            "FROM version_calcul vc JOIN inscription i ON i.id_inscription=vc.id_inscription " +
            "JOIN etudiant et ON et.id_etudiant=i.id_etudiant JOIN utilisateur u ON u.id_utilisateur=et.id_utilisateur " +
            "JOIN classe c ON c.id_classe=i.id_classe JOIN filiere f ON f.id_filiere=c.id_filiere " +
            "JOIN annee_academique aa ON aa.id_annee=i.id_annee JOIN semestre s ON s.id_semestre=vc.id_semestre " +
            "LEFT JOIN resultat_semestre rs ON rs.id_version_calcul=vc.id_version_calcul AND rs.id_semestre=vc.id_semestre " +
            "WHERE f.id_etablissement=:e ORDER BY vc.date_calcul DESC, vc.id_version_calcul DESC")
            .setParameter("e", ((Number) etab).longValue()).getResultList();
        StringBuilder out = new StringBuilder("[");
        for (Object[] r : rows) {
            if (out.length() > 1) out.append(',');
            out.append("{\"id\":\"").append(r[0]).append("\",\"version\":").append(r[1])
                .append(",\"date\":\"").append(escape(date(r[2])))
                .append("\",\"motif\":\"").append(escape(String.valueOf(r[3])))
                .append("\",\"statut\":\"").append(escape(String.valueOf(r[4])))
                .append("\",\"matricule\":\"").append(escape(String.valueOf(r[5])))
                .append("\",\"etudiant\":\"").append(escape(String.valueOf(r[6]) + " " + String.valueOf(r[7])))
                .append("\",\"classe\":\"").append(escape(String.valueOf(r[8])))
                .append("\",\"annee\":\"").append(escape(String.valueOf(r[9])))
                .append("\",\"semestre\":\"").append(escape(String.valueOf(r[10])))
                .append("\",\"moyenne\":\"").append(escape(String.valueOf(r[11])))
                .append("\",\"creditsTotaux\":\"").append(escape(String.valueOf(r[12])))
                .append("\",\"creditsAcquis\":\"").append(escape(String.valueOf(r[13])))
                .append("\",\"resultat\":\"").append(escape(String.valueOf(r[14]))).append("\"}");
        }
        return out.append(']').toString();
    }

    public String getBulletinsJson() {
        Object etab = etablissementSession();
        if (!(etab instanceof Number)) return "[]";
        List<Object[]> rows = em.createNativeQuery(
            "SELECT b.id_bulletin, et.matricule, u.prenom, u.nom, c.libelle, aa.libelle, s.libelle, " +
            "b.date_generation, b.statut, b.version, vc.numero_version " +
            "FROM bulletin b JOIN inscription i ON i.id_inscription=b.id_inscription " +
            "JOIN etudiant et ON et.id_etudiant=i.id_etudiant JOIN utilisateur u ON u.id_utilisateur=et.id_utilisateur " +
            "JOIN classe c ON c.id_classe=i.id_classe JOIN filiere f ON f.id_filiere=c.id_filiere " +
            "JOIN annee_academique aa ON aa.id_annee=i.id_annee JOIN semestre s ON s.id_semestre=b.id_semestre " +
            "JOIN version_calcul vc ON vc.id_version_calcul=b.id_version_calcul " +
            "WHERE f.id_etablissement=:e ORDER BY b.date_generation DESC, b.id_bulletin DESC")
            .setParameter("e", ((Number) etab).longValue()).getResultList();
        StringBuilder out = new StringBuilder("[");
        for (Object[] r : rows) {
            if (out.length() > 1) out.append(',');
            out.append("{\"id\":\"").append(r[0]).append("\",\"matricule\":\"").append(escape(String.valueOf(r[1])))
                .append("\",\"student\":\"").append(escape(String.valueOf(r[2]) + " " + String.valueOf(r[3])))
                .append("\",\"program\":\"").append(escape(String.valueOf(r[4])))
                .append("\",\"year\":\"").append(escape(String.valueOf(r[5])))
                .append("\",\"semester\":\"").append(escape(String.valueOf(r[6])))
                .append("\",\"date\":\"").append(escape(date(r[7])))
                .append("\",\"status\":\"").append(escape(String.valueOf(r[8])))
                .append("\",\"version\":\"").append(r[9]).append("\",\"calculationVersion\":\"").append(r[10])
                .append("\",\"downloadUrl\":\"bulletins?action=telecharger&amp;id=").append(r[0]).append("\"}");
        }
        return out.append(']').toString();
    }

    private Object etablissementSession() {
        return FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("idEtablissementConnecte");
    }
    private static String date(Object value) { return value == null ? "" : value.toString(); }
    private static String escape(String value) {
        if (value == null) return "";
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
            .replace("\n", " ").replace("\r", " ").replace("\t", " ");
    }
}
