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
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import java.io.Serializable;
import java.util.Map;
import java.util.regex.Pattern;

@Named("gestionEtablissementController")
@ViewScoped
public class GestionEtablissementController implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String etablissementJson = "{}";
    private String nom, sigle, adresse, email, telephone;
    private String operationResult = "";

    @PostConstruct
    public void initialiser() { chargerDonnees(); }

    public void chargerDonnees() {
        try {
            Etablissement e = em.find(Etablissement.class, obtenirIdEtablissementConnecte());
            if (e == null) throw new IllegalStateException("Établissement connecté introuvable.");
            nom = e.getNom(); sigle = valeur(e.getSigle()); adresse = valeur(e.getAdresse());
            email = valeur(e.getEmail()); telephone = valeur(e.getTelephone());
            etablissementJson = "{\"nom\":\"" + j(nom) + "\",\"sigle\":\"" + j(sigle)
                    + "\",\"adresse\":\"" + j(adresse) + "\",\"email\":\"" + j(email)
                    + "\",\"telephone\":\"" + j(telephone) + "\",\"statut\":\"" + j(e.getStatut()) + "\"}";
        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            etablissementJson = "{}";
            operationResult = "ERROR|Impossible de charger les informations de l'établissement.";
        }
    }

    @Transactional
    public void enregistrer() {
        try {
            Long id = obtenirIdEtablissementConnecte();
            Etablissement e = em.find(Etablissement.class, id);
            if (e == null) throw new IllegalArgumentException("Établissement connecté introuvable.");
            String nomValide = obligatoire(nom, "Le nom de l'établissement");
            String sigleValide = limiter(sigle, 30, "Le sigle");
            String emailValide = limiter(email, 150, "L'adresse e-mail");
            String telephoneValide = limiter(telephone, 30, "Le téléphone");
            if (nomValide.length() > 150) throw new IllegalArgumentException("Le nom ne doit pas dépasser 150 caractères.");
            if (emailValide.length() > 0 && !EMAIL.matcher(emailValide).matches()) throw new IllegalArgumentException("L'adresse e-mail de l'établissement est invalide.");
            if (em.createQuery("SELECT COUNT(e) FROM Etablissement e WHERE LOWER(e.nom) = LOWER(:nom) AND e.idEtablissement <> :id", Long.class)
                    .setParameter("nom", nomValide).setParameter("id", id).getSingleResult() > 0) {
                throw new IllegalArgumentException("Un autre établissement utilise déjà ce nom.");
            }
            e.setNom(nomValide);
            e.setSigle(sigleValide.isEmpty() ? null : sigleValide);
            e.setAdresse(limiter(adresse, Integer.MAX_VALUE, "L'adresse"));
            e.setEmail(emailValide.isEmpty() ? null : emailValide);
            e.setTelephone(telephoneValide.isEmpty() ? null : telephoneValide);
            em.flush();
            chargerDonnees();
            operationResult = "SUCCESS|Les informations de l'établissement ont été mises à jour.";
        } catch (IllegalArgumentException ex) {
            operationResult = "ERROR|" + ex.getMessage();
        } catch (PersistenceException ex) {
            ex.printStackTrace(System.err);
            operationResult = "ERROR|La mise à jour a échoué à cause d'une contrainte de la base de données.";
        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            operationResult = "ERROR|Une erreur est survenue pendant la mise à jour.";
        }
    }

    private Long obtenirIdEtablissementConnecte() {
        Map<String,Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        Object value = session.get("idEtablissementConnecte");
        if (value instanceof Number) return ((Number)value).longValue();
        if (value instanceof Etablissement) return ((Etablissement)value).getIdEtablissement();
        try { return Long.valueOf(String.valueOf(value)); }
        catch (Exception ex) { throw new IllegalStateException("Aucun établissement valide n'est associé à la session."); }
    }
    private static String obligatoire(String s, String label) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(label + " est obligatoire.");
        return s.trim();
    }
    private static String limiter(String s, int max, String label) {
        String v = valeur(s).trim();
        if (v.length() > max) throw new IllegalArgumentException(label + " dépasse la longueur autorisée.");
        return v;
    }
    private static String valeur(String s) { return s == null ? "" : s; }
    private static String j(String s) {
        return valeur(s).replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r").replace("</", "<\\/");
    }

    public String getEtablissementJson(){return etablissementJson;} public void setEtablissementJson(String v){etablissementJson=v;}
    public String getNom(){return nom;} public void setNom(String v){nom=v;}
    public String getSigle(){return sigle;} public void setSigle(String v){sigle=v;}
    public String getAdresse(){return adresse;} public void setAdresse(String v){adresse=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getTelephone(){return telephone;} public void setTelephone(String v){telephone=v;}
    public String getOperationResult(){return operationResult;} public void setOperationResult(String v){operationResult=v;}
}
