/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.Utilisateur;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Named("gestionUtilisateurController")
@ViewScoped
public class GestionUtilisateurController implements Serializable {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private List<Utilisateur> utilisateurs = new ArrayList<>();
    private String recherche;

    @PostConstruct
    public void initialiser() {
        chargerUtilisateurs();
    }

    /**
     * Récupération des utilisateurs depuis PostgreSQL.
     */
    public void chargerUtilisateurs() {

        try {

            utilisateurs = em.createQuery(
                "SELECT DISTINCT u FROM Utilisateur u "
                + "JOIN FETCH u.idRole "
                + "JOIN FETCH u.idEtablissement "
                + "ORDER BY u.idUtilisateur DESC",
                Utilisateur.class
            ).getResultList();

        } catch (Exception e) {

            utilisateurs = new ArrayList<>();

            e.printStackTrace();

            FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Erreur de chargement",
                    "Impossible de récupérer les utilisateurs."
                )
            );
        }
    }

    /**
     * Liste filtrée selon le texte de recherche.
     */
    public List<Utilisateur> getUtilisateursFiltres() {

        if (recherche == null || recherche.trim().isEmpty()) {
            return utilisateurs;
        }

        String terme = recherche.trim().toLowerCase(Locale.ROOT);

        List<Utilisateur> resultat = new ArrayList<>();

        for (Utilisateur u : utilisateurs) {

            String nom = valeur(u.getNom());
            String prenom = valeur(u.getPrenom());
            String email = valeur(u.getEmail());

            if (nom.contains(terme)
                    || prenom.contains(terme)
                    || email.contains(terme)) {

                resultat.add(u);
            }
        }

        return resultat;
    }

    private String valeur(String texte) {
        return texte == null
                ? ""
                : texte.toLowerCase(Locale.ROOT);
    }

    /**
     * Nombre total de comptes.
     */
    public int getNombreUtilisateurs() {
        return utilisateurs.size();
    }

    /**
     * Nombre de comptes actifs.
     */
    public long getNombreComptesActifs() {

        return utilisateurs.stream()
                .filter(u -> "ACTIF".equalsIgnoreCase(u.getStatut()))
                .count();
    }

    /**
     * Nombre de comptes inactifs ou suspendus.
     */
    public long getNombreComptesInactifs() {

        return utilisateurs.stream()
                .filter(u -> !"ACTIF".equalsIgnoreCase(u.getStatut()))
                .count();
    }

    public List<Utilisateur> getUtilisateurs() {
        return utilisateurs;
    }

    public String getRecherche() {
        return recherche;
    }

    public void setRecherche(String recherche) {
        this.recherche = recherche;
    }
}

