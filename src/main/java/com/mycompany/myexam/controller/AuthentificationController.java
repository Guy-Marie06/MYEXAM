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
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import java.io.IOException;
import java.io.Serializable;
import java.util.Locale;

@Named("authentificationController")
@SessionScoped
public class AuthentificationController implements Serializable {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String email;
    private String motDePasse;
    
    @Transactional
    public void seConnecter() {

        FacesContext facesContext = FacesContext.getCurrentInstance();
        ExternalContext externalContext =
                facesContext.getExternalContext();

        try {

            // Vérification des champs
            if (email == null || email.trim().isEmpty()
                    || motDePasse == null || motDePasse.isEmpty()) {

                afficherMessage(
                        FacesMessage.SEVERITY_WARN,
                        "Champs obligatoires",
                        "Veuillez saisir votre adresse e-mail et votre mot de passe."
                );
                return;
            }

            String emailSaisi = email.trim().toLowerCase(Locale.ROOT);

            // Recherche de l'utilisateur et récupération de son rôle
            Utilisateur utilisateur = em.createQuery(
                    "SELECT u FROM Utilisateur u "
                    + "JOIN FETCH u.idRole "
                    + "WHERE LOWER(u.email) = :email",
                    Utilisateur.class
            )
            .setParameter("email", emailSaisi)
            .getSingleResult();

            // Vérification du mot de passe (stockage en clair)
            if (!PasswordUtil.verify(
                    motDePasse,
                    utilisateur.getMotDePasse())) {

                afficherMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Adresse e-mail ou mot de passe incorrect.",
                        "Connexion impossible"
                );
                return;
            }

            // Vérification du statut
            if (!"ACTIF".equalsIgnoreCase(utilisateur.getStatut())) {

                afficherMessage(
                        FacesMessage.SEVERITY_WARN,
                        "Compte non trouvé",
                        "Votre compte n'est pas actif. Veuillez contacter l'administrateur."
                );
                return;
            }

            // Récupération du rôle
            String role = utilisateur.getIdRole()
                    .getLibelle()
                    .trim()
                    .toUpperCase(Locale.ROOT);

            String destination;

            switch (role) {

                case "ADMINISTRATEUR":
                    destination = "/faces/interfaces/EspacesRoles/EspaceAdmin.xhtml";
                    break;

                case "RESPONSABLE":
                    destination = "/faces/interfaces/EspacesRoles/EspaceResponsable.xhtml";
                    break;

                case "ENSEIGNANT":
                    destination = "/faces/interfaces/EspacesRoles/EspaceEnseignant.xhtml";
                    break;

                case "ETUDIANT":
                    destination = "/faces/interfaces/EspacesRoles/EspaceEtudiant.xhtml";
                    break;

                default:
                    afficherMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Vous n'avez pas les droits d'accès requis.",
                            "Rôle inconnu"
                    );
                    return;
            }

            // Création de la session utilisateur
            externalContext.getSessionMap().put(
                    "idUtilisateurConnecte",
                    utilisateur.getIdUtilisateur()
            );

            externalContext.getSessionMap().put(
                    "nomUtilisateurConnecte",
                    utilisateur.getPrenom() + " " + utilisateur.getNom()
            );

            externalContext.getSessionMap().put(
                    "emailUtilisateurConnecte",
                    utilisateur.getEmail()
            );

            externalContext.getSessionMap().put(
                    "roleConnecte",
                    role
            );

            externalContext.getSessionMap().put(
                    "idEtablissementConnecte",
                    utilisateur.getIdEtablissement().getIdEtablissement()
            );

            // Redirection vers l'espace correspondant
            externalContext.redirect(
                    externalContext.getRequestContextPath() + destination
            );

            facesContext.responseComplete();

        } catch (NoResultException e) {

            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Adresse e-mail ou mot de passe incorrect.",
                    "Connexion refusée"
            );

        } catch (IOException e) {

            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Impossible d'accéder à l'espace de travail.",
                    "Erreur"
            );
        }
    }
    
                        
    public void seDeconnecter() {

    FacesContext facesContext = FacesContext.getCurrentInstance();
    ExternalContext externalContext = facesContext.getExternalContext();

        try {

        // Invalider la session actuelle
            externalContext.invalidateSession();

        // Rediriger vers la page de connexion
            String url = externalContext.getRequestContextPath()
                   + "/faces/interfaces/auth/Login.xhtml";

            externalContext.redirect(url);

        // Terminer le traitement JSF
            facesContext.responseComplete();

        } catch (IOException e) {

            e.printStackTrace();

            afficherMessage(
                FacesMessage.SEVERITY_ERROR,
                "Erreur de déconnexion",
                "Impossible de terminer la déconnexion."
            );
        }
    }


    private void afficherMessage(
            FacesMessage.Severity severite,
            String titre,
            String detail) {

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(severite, titre, detail)
        );
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
