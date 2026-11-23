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
import com.mycompany.myexam.test.Role;
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.Etudiant;
import com.mycompany.myexam.test.Enseignant;
import com.mycompany.myexam.test.Responsable;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.transaction.Transactional;
import jakarta.annotation.Resource;
import jakarta.transaction.TransactionSynchronizationRegistry;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;


@Named("gestionComptesController")
@ViewScoped
public class GestionComptesController implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger LOGGER =
            Logger.getLogger(GestionComptesController.class.getName());

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;
    
    @Resource
    private TransactionSynchronizationRegistry transactionRegistry;

    private String utilisateursJson = "[]";

    // Champs utilisés pour la modification
    private String compteId;
    private String nom;
    private String prenom;
    private String email;
    private String statut;

    // Champs utilisés pour la création
    private String nouveauNom;
    private String nouveauPrenom;
    private String nouvelEmail;
    private String nouveauMotDePasse;
    private String confirmationMotDePasse;
    private String nouveauRole;
    private String matricule;
    private String specialite;

    private String operationResult = "ERREUR";

    @PostConstruct
    public void initialiser() {
        chargerComptes();
    }

    public void chargerComptes() {
        List<Map<String, Object>> lignes = new ArrayList<>();

        try {
            List<Utilisateur> utilisateurs = em.createQuery(
                    "SELECT DISTINCT u FROM Utilisateur u "
                    + "LEFT JOIN FETCH u.idRole "
                    + "LEFT JOIN FETCH u.idEtablissement "
                    + "ORDER BY u.idUtilisateur DESC",
                    Utilisateur.class
            ).getResultList();

            SimpleDateFormat formatDate =
                    new SimpleDateFormat("yyyy-MM-dd");

            for (Utilisateur u : utilisateurs) {
                Map<String, Object> ligne = new LinkedHashMap<>();

                ligne.put("id", u.getIdUtilisateur());
                ligne.put("nom", valeur(u.getNom()));
                ligne.put("prenom", valeur(u.getPrenom()));
                ligne.put("email", valeur(u.getEmail()));

                ligne.put(
                        "role",
                        u.getIdRole() != null
                                ? valeur(u.getIdRole().getLibelle())
                                : "Non défini"
                );

                ligne.put(
                        "etablissement",
                        u.getIdEtablissement() != null
                                ? valeur(u.getIdEtablissement().getNom())
                                : "Non renseigné"
                );

                ligne.put("statut", valeur(u.getStatut()));

                Date dateCreation = u.getDateCreation();

                ligne.put(
                        "dateCreation",
                        dateCreation != null
                                ? formatDate.format(dateCreation)
                                : null
                );

                lignes.add(ligne);
            }

            try (Jsonb jsonb = JsonbBuilder.create()) {
                utilisateursJson = jsonb.toJson(lignes);
            }

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE,
                    "Erreur de chargement des comptes", e);
            utilisateursJson = "[]";
        }
    }

    // ---------------------------------------------------------
    // MODIFICATION D'UN COMPTE : FONCTIONNALITE EXISTANTE
    // ---------------------------------------------------------

    @Transactional
    public void mettreAJourCompte() {

        operationResult = "ERREUR";

        try {
            if (compteId == null || compteId.isBlank()
                    || nom == null || nom.isBlank()
                    || prenom == null || prenom.isBlank()
                    || email == null || email.isBlank()) {

                throw new IllegalArgumentException(
                        "Tous les champs obligatoires doivent être renseignés."
                );
            }

            Long id = Long.valueOf(compteId.trim());

            String nouvelEmailNormalise =
                    email.trim().toLowerCase(Locale.ROOT);

            Long doublons = em.createQuery(
                    "SELECT COUNT(u) FROM Utilisateur u "
                    + "WHERE LOWER(u.email) = :email "
                    + "AND u.idUtilisateur <> :id",
                    Long.class
            )
            .setParameter("email", nouvelEmailNormalise)
            .setParameter("id", id)
            .getSingleResult();

            if (doublons > 0) {
                throw new IllegalArgumentException(
                        "Cette adresse e-mail est déjà utilisée."
                );
            }

            Utilisateur utilisateur =
                    em.find(Utilisateur.class, id);

            if (utilisateur == null) {
                throw new IllegalArgumentException(
                        "Le compte demandé n'existe plus."
                );
            }

            if (!"ACTIF".equalsIgnoreCase(statut)
                    && !"INACTIF".equalsIgnoreCase(statut)) {

                throw new IllegalArgumentException(
                        "Statut de compte invalide."
                );
            }

            utilisateur.setNom(nom.trim());
            utilisateur.setPrenom(prenom.trim());
            utilisateur.setEmail(nouvelEmailNormalise);
            utilisateur.setStatut(statut.toUpperCase(Locale.ROOT));

            em.flush();

            chargerComptes();

            operationResult = "OK";

            afficherMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Succès",
                    "Le compte a été mis à jour."
            );

        } catch (IllegalArgumentException e) {
            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Opération impossible",
                    e.getMessage()
            );

        } catch (Exception e) {
            LOGGER.log(Level.SEVERE,
                    "Erreur lors de la mise à jour du compte", e);

            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Erreur",
                    "La mise à jour du compte a échoué."
            );
        }
    }

    // ---------------------------------------------------------
    // CREATION D'UN COMPTE
    // ---------------------------------------------------------

    @Transactional(rollbackOn = Exception.class)
    public void creerCompte() {

        operationResult = "ERREUR";

        try {
            // 1. Vérification des champs obligatoires
            if (nouveauNom == null || nouveauNom.isBlank()
                    || nouveauPrenom == null || nouveauPrenom.isBlank()
                    || nouvelEmail == null || nouvelEmail.isBlank()
                    || nouveauMotDePasse == null
                    || confirmationMotDePasse == null
                    || nouveauRole == null || nouveauRole.isBlank()) {

                throw new IllegalArgumentException(
                        "Veuillez renseigner tous les champs obligatoires."
                );
            }

            String emailNormalise =
                    nouvelEmail.trim().toLowerCase(Locale.ROOT);

            String roleNormalise =
                    nouveauRole.trim().toUpperCase(Locale.ROOT);

            if (!List.of(
                    "ADMINISTRATEUR",
                    "RESPONSABLE",
                    "ENSEIGNANT",
                    "ETUDIANT"
            ).contains(roleNormalise)) {

                throw new IllegalArgumentException(
                        "Le rôle sélectionné est invalide."
                );
            }

            if (!emailNormalise.matches(
                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                throw new IllegalArgumentException(
                        "L'adresse e-mail n'est pas valide."
                );
            }

            if (nouveauMotDePasse.length() < 8) {
                throw new IllegalArgumentException(
                        "Le mot de passe doit contenir au moins 8 caractères."
                );
            }

            if (!nouveauMotDePasse.equals(confirmationMotDePasse)) {
                throw new IllegalArgumentException(
                        "Les deux mots de passe ne correspondent pas."
                );
            }

            // 2. Vérification du matricule pour les profils concernés
            if ("ETUDIANT".equals(roleNormalise)
                    || "ENSEIGNANT".equals(roleNormalise)) {

                if (matricule == null || matricule.isBlank()) {
                    throw new IllegalArgumentException(
                            "Le matricule est obligatoire pour ce rôle."
                    );
                }

                String matriculeNormalise = matricule.trim();

                if ("ETUDIANT".equals(roleNormalise)) {

                    Long existe = em.createQuery(
                            "SELECT COUNT(e) FROM Etudiant e "
                            + "WHERE e.matricule = :matricule",
                            Long.class
                    )
                    .setParameter("matricule", matriculeNormalise)
                    .getSingleResult();

                    if (existe > 0) {
                        throw new IllegalArgumentException(
                                "Ce matricule étudiant existe déjà."
                        );
                    }

                } else {

                    Long existe = em.createQuery(
                            "SELECT COUNT(e) FROM Enseignant e "
                            + "WHERE e.matricule = :matricule",
                            Long.class
                    )
                    .setParameter("matricule", matriculeNormalise)
                    .getSingleResult();

                    if (existe > 0) {
                        throw new IllegalArgumentException(
                                "Ce matricule enseignant existe déjà."
                        );
                    }
                }
            }

            // 3. Vérification de l'adresse e-mail
            Long emailExiste = em.createQuery(
                    "SELECT COUNT(u) FROM Utilisateur u "
                    + "WHERE LOWER(u.email) = :email",
                    Long.class
            )
            .setParameter("email", emailNormalise)
            .getSingleResult();

            if (emailExiste > 0) {
                throw new IllegalArgumentException(
                        "Cette adresse e-mail est déjà utilisée."
                );
            }

            // 4. Récupération de l'établissement de l'administrateur
            Object valeurEtablissement = FacesContext
                    .getCurrentInstance()
                    .getExternalContext()
                    .getSessionMap()
                    .get("idEtablissementConnecte");

            if (valeurEtablissement == null) {
                throw new IllegalArgumentException(
                        "L'établissement de l'administrateur "
                        + "n'a pas été trouvé dans la session."
                );
            }

            Long idEtablissement;

            if (valeurEtablissement instanceof Number) {
                idEtablissement =
                        ((Number) valeurEtablissement).longValue();
            } else {
                idEtablissement =
                        Long.valueOf(valeurEtablissement.toString());
            }

            Etablissement etablissement =
                    em.find(Etablissement.class, idEtablissement);

            if (etablissement == null) {
                throw new IllegalArgumentException(
                        "L'établissement associé à l'administrateur "
                        + "n'existe plus."
                );
            }

            // 5. Récupération du rôle
            List<Role> roles = em.createQuery(
                    "SELECT r FROM Role r "
                    + "WHERE UPPER(r.libelle) = :libelle",
                    Role.class
            )
            .setParameter("libelle", roleNormalise)
            .getResultList();

            if (roles.isEmpty()) {
                throw new IllegalArgumentException(
                        "Le rôle demandé n'existe pas dans la base."
                );
            }

            Role role = roles.get(0);

            // 6. Création du compte utilisateur
            Utilisateur utilisateur = new Utilisateur();

            utilisateur.setNom(nouveauNom.trim());
            utilisateur.setPrenom(nouveauPrenom.trim());
            utilisateur.setEmail(emailNormalise);
            utilisateur.setMotDePasse(
                    PasswordUtil.hash(nouveauMotDePasse)
            );
            utilisateur.setStatut("ACTIF");
            utilisateur.setDateCreation(new Date());
            utilisateur.setIdRole(role);
            utilisateur.setIdEtablissement(etablissement);

            // 7. Création du profil associé au rôle
            if ("ETUDIANT".equals(roleNormalise)) {

                Etudiant etudiant = new Etudiant();
                etudiant.setMatricule(matricule.trim());
                etudiant.setIdUtilisateur(utilisateur);

                utilisateur.setEtudiant(etudiant);

            } else if ("ENSEIGNANT".equals(roleNormalise)) {

                Enseignant enseignant = new Enseignant();
                enseignant.setMatricule(matricule.trim());
                enseignant.setSpecialite(
                        specialite == null || specialite.isBlank()
                                ? null
                                : specialite.trim()
                );
                enseignant.setIdUtilisateur(utilisateur);

                utilisateur.setEnseignant(enseignant);

            } else if ("RESPONSABLE".equals(roleNormalise)) {

                Responsable responsable = new Responsable();
                responsable.setIdUtilisateur(utilisateur);

                utilisateur.setResponsable(responsable);
            }

            // La cascade ALL de Utilisateur vers le profil associé
            // permet de persister le compte et son profil ensemble.
            em.persist(utilisateur);
            em.flush();

            // 8. Actualisation de la liste
            chargerComptes();

            operationResult = "OK";

            // Réinitialisation des champs de création
            nouveauNom = null;
            nouveauPrenom = null;
            nouvelEmail = null;
            nouveauMotDePasse = null;
            confirmationMotDePasse = null;
            nouveauRole = null;
            matricule = null;
            specialite = null;

            afficherMessage(
                    FacesMessage.SEVERITY_INFO,
                    "Création réussie",
                    "Le nouveau compte a été créé avec succès."
            );

        } catch (IllegalArgumentException e) {

            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Création impossible",
                    e.getMessage()
            );

        } catch (Exception e) {
            
            transactionRegistry.setRollbackOnly();

            LOGGER.log(Level.SEVERE,
                    "Erreur lors de la création du compte", e);

            afficherMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Erreur",
                    "La création du compte a échoué. "
                    + "Vérifiez les données et les contraintes de la base."
            );
        }
    }

    private void afficherMessage(
            FacesMessage.Severity severite,
            String titre,
            String message) {

        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(severite, titre, message)
        );
    }

    private String valeur(String texte) {
        return texte == null ? "" : texte;
    }

    // ---------------------------------------------------------
    // GETTERS ET SETTERS
    // ---------------------------------------------------------

    public String getUtilisateursJson() {
        return utilisateursJson;
    }

    public void setUtilisateursJson(String utilisateursJson) {
        this.utilisateursJson = utilisateursJson;
    }

    public String getCompteId() {
        return compteId;
    }

    public void setCompteId(String compteId) {
        this.compteId = compteId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String operationResult) {
        this.operationResult = operationResult;
    }

    public String getNouveauNom() {
        return nouveauNom;
    }

    public void setNouveauNom(String nouveauNom) {
        this.nouveauNom = nouveauNom;
    }

    public String getNouveauPrenom() {
        return nouveauPrenom;
    }

    public void setNouveauPrenom(String nouveauPrenom) {
        this.nouveauPrenom = nouveauPrenom;
    }

    public String getNouvelEmail() {
        return nouvelEmail;
    }

    public void setNouvelEmail(String nouvelEmail) {
        this.nouvelEmail = nouvelEmail;
    }

    public String getNouveauMotDePasse() {
        return nouveauMotDePasse;
    }

    public void setNouveauMotDePasse(String nouveauMotDePasse) {
        this.nouveauMotDePasse = nouveauMotDePasse;
    }

    public String getConfirmationMotDePasse() {
        return confirmationMotDePasse;
    }

    public void setConfirmationMotDePasse(
            String confirmationMotDePasse) {
        this.confirmationMotDePasse = confirmationMotDePasse;
    }

    public String getNouveauRole() {
        return nouveauRole;
    }

    public void setNouveauRole(String nouveauRole) {
        this.nouveauRole = nouveauRole;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }
}
