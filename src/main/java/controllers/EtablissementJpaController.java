/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Conseil;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.Matiere;
import com.mycompany.myexam.test.SessionEvaluation;
import com.mycompany.myexam.test.RegleValidation;
import com.mycompany.myexam.test.Filiere;
import com.mycompany.myexam.test.Salle;
import com.mycompany.myexam.test.Utilisateur;
import com.mycompany.myexam.test.UniteEnseignement;
import com.mycompany.myexam.test.RegleNotation;
import com.mycompany.myexam.test.Niveau;
import com.mycompany.myexam.test.AnneeAcademique;
import com.mycompany.myexam.test.Etablissement;
import controllers.exceptions.IllegalOrphanException;
import controllers.exceptions.NonexistentEntityException;
import controllers.exceptions.RollbackFailureException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class EtablissementJpaController implements Serializable {

    public EtablissementJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Etablissement etablissement) throws RollbackFailureException, Exception {
        if (etablissement.getConseilCollection() == null) {
            etablissement.setConseilCollection(new ArrayList<Conseil>());
        }
        if (etablissement.getMatiereCollection() == null) {
            etablissement.setMatiereCollection(new ArrayList<Matiere>());
        }
        if (etablissement.getSessionEvaluationCollection() == null) {
            etablissement.setSessionEvaluationCollection(new ArrayList<SessionEvaluation>());
        }
        if (etablissement.getRegleValidationCollection() == null) {
            etablissement.setRegleValidationCollection(new ArrayList<RegleValidation>());
        }
        if (etablissement.getFiliereCollection() == null) {
            etablissement.setFiliereCollection(new ArrayList<Filiere>());
        }
        if (etablissement.getSalleCollection() == null) {
            etablissement.setSalleCollection(new ArrayList<Salle>());
        }
        if (etablissement.getUtilisateurCollection() == null) {
            etablissement.setUtilisateurCollection(new ArrayList<Utilisateur>());
        }
        if (etablissement.getUniteEnseignementCollection() == null) {
            etablissement.setUniteEnseignementCollection(new ArrayList<UniteEnseignement>());
        }
        if (etablissement.getRegleNotationCollection() == null) {
            etablissement.setRegleNotationCollection(new ArrayList<RegleNotation>());
        }
        if (etablissement.getNiveauCollection() == null) {
            etablissement.setNiveauCollection(new ArrayList<Niveau>());
        }
        if (etablissement.getAnneeAcademiqueCollection() == null) {
            etablissement.setAnneeAcademiqueCollection(new ArrayList<AnneeAcademique>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Collection<Conseil> attachedConseilCollection = new ArrayList<Conseil>();
            for (Conseil conseilCollectionConseilToAttach : etablissement.getConseilCollection()) {
                conseilCollectionConseilToAttach = em.getReference(conseilCollectionConseilToAttach.getClass(), conseilCollectionConseilToAttach.getIdConseil());
                attachedConseilCollection.add(conseilCollectionConseilToAttach);
            }
            etablissement.setConseilCollection(attachedConseilCollection);
            Collection<Matiere> attachedMatiereCollection = new ArrayList<Matiere>();
            for (Matiere matiereCollectionMatiereToAttach : etablissement.getMatiereCollection()) {
                matiereCollectionMatiereToAttach = em.getReference(matiereCollectionMatiereToAttach.getClass(), matiereCollectionMatiereToAttach.getIdMatiere());
                attachedMatiereCollection.add(matiereCollectionMatiereToAttach);
            }
            etablissement.setMatiereCollection(attachedMatiereCollection);
            Collection<SessionEvaluation> attachedSessionEvaluationCollection = new ArrayList<SessionEvaluation>();
            for (SessionEvaluation sessionEvaluationCollectionSessionEvaluationToAttach : etablissement.getSessionEvaluationCollection()) {
                sessionEvaluationCollectionSessionEvaluationToAttach = em.getReference(sessionEvaluationCollectionSessionEvaluationToAttach.getClass(), sessionEvaluationCollectionSessionEvaluationToAttach.getIdSession());
                attachedSessionEvaluationCollection.add(sessionEvaluationCollectionSessionEvaluationToAttach);
            }
            etablissement.setSessionEvaluationCollection(attachedSessionEvaluationCollection);
            Collection<RegleValidation> attachedRegleValidationCollection = new ArrayList<RegleValidation>();
            for (RegleValidation regleValidationCollectionRegleValidationToAttach : etablissement.getRegleValidationCollection()) {
                regleValidationCollectionRegleValidationToAttach = em.getReference(regleValidationCollectionRegleValidationToAttach.getClass(), regleValidationCollectionRegleValidationToAttach.getIdRegleValidation());
                attachedRegleValidationCollection.add(regleValidationCollectionRegleValidationToAttach);
            }
            etablissement.setRegleValidationCollection(attachedRegleValidationCollection);
            Collection<Filiere> attachedFiliereCollection = new ArrayList<Filiere>();
            for (Filiere filiereCollectionFiliereToAttach : etablissement.getFiliereCollection()) {
                filiereCollectionFiliereToAttach = em.getReference(filiereCollectionFiliereToAttach.getClass(), filiereCollectionFiliereToAttach.getIdFiliere());
                attachedFiliereCollection.add(filiereCollectionFiliereToAttach);
            }
            etablissement.setFiliereCollection(attachedFiliereCollection);
            Collection<Salle> attachedSalleCollection = new ArrayList<Salle>();
            for (Salle salleCollectionSalleToAttach : etablissement.getSalleCollection()) {
                salleCollectionSalleToAttach = em.getReference(salleCollectionSalleToAttach.getClass(), salleCollectionSalleToAttach.getIdSalle());
                attachedSalleCollection.add(salleCollectionSalleToAttach);
            }
            etablissement.setSalleCollection(attachedSalleCollection);
            Collection<Utilisateur> attachedUtilisateurCollection = new ArrayList<Utilisateur>();
            for (Utilisateur utilisateurCollectionUtilisateurToAttach : etablissement.getUtilisateurCollection()) {
                utilisateurCollectionUtilisateurToAttach = em.getReference(utilisateurCollectionUtilisateurToAttach.getClass(), utilisateurCollectionUtilisateurToAttach.getIdUtilisateur());
                attachedUtilisateurCollection.add(utilisateurCollectionUtilisateurToAttach);
            }
            etablissement.setUtilisateurCollection(attachedUtilisateurCollection);
            Collection<UniteEnseignement> attachedUniteEnseignementCollection = new ArrayList<UniteEnseignement>();
            for (UniteEnseignement uniteEnseignementCollectionUniteEnseignementToAttach : etablissement.getUniteEnseignementCollection()) {
                uniteEnseignementCollectionUniteEnseignementToAttach = em.getReference(uniteEnseignementCollectionUniteEnseignementToAttach.getClass(), uniteEnseignementCollectionUniteEnseignementToAttach.getIdUe());
                attachedUniteEnseignementCollection.add(uniteEnseignementCollectionUniteEnseignementToAttach);
            }
            etablissement.setUniteEnseignementCollection(attachedUniteEnseignementCollection);
            Collection<RegleNotation> attachedRegleNotationCollection = new ArrayList<RegleNotation>();
            for (RegleNotation regleNotationCollectionRegleNotationToAttach : etablissement.getRegleNotationCollection()) {
                regleNotationCollectionRegleNotationToAttach = em.getReference(regleNotationCollectionRegleNotationToAttach.getClass(), regleNotationCollectionRegleNotationToAttach.getIdRegleNotation());
                attachedRegleNotationCollection.add(regleNotationCollectionRegleNotationToAttach);
            }
            etablissement.setRegleNotationCollection(attachedRegleNotationCollection);
            Collection<Niveau> attachedNiveauCollection = new ArrayList<Niveau>();
            for (Niveau niveauCollectionNiveauToAttach : etablissement.getNiveauCollection()) {
                niveauCollectionNiveauToAttach = em.getReference(niveauCollectionNiveauToAttach.getClass(), niveauCollectionNiveauToAttach.getIdNiveau());
                attachedNiveauCollection.add(niveauCollectionNiveauToAttach);
            }
            etablissement.setNiveauCollection(attachedNiveauCollection);
            Collection<AnneeAcademique> attachedAnneeAcademiqueCollection = new ArrayList<AnneeAcademique>();
            for (AnneeAcademique anneeAcademiqueCollectionAnneeAcademiqueToAttach : etablissement.getAnneeAcademiqueCollection()) {
                anneeAcademiqueCollectionAnneeAcademiqueToAttach = em.getReference(anneeAcademiqueCollectionAnneeAcademiqueToAttach.getClass(), anneeAcademiqueCollectionAnneeAcademiqueToAttach.getIdAnnee());
                attachedAnneeAcademiqueCollection.add(anneeAcademiqueCollectionAnneeAcademiqueToAttach);
            }
            etablissement.setAnneeAcademiqueCollection(attachedAnneeAcademiqueCollection);
            em.persist(etablissement);
            for (Conseil conseilCollectionConseil : etablissement.getConseilCollection()) {
                Etablissement oldIdEtablissementOfConseilCollectionConseil = conseilCollectionConseil.getIdEtablissement();
                conseilCollectionConseil.setIdEtablissement(etablissement);
                conseilCollectionConseil = em.merge(conseilCollectionConseil);
                if (oldIdEtablissementOfConseilCollectionConseil != null) {
                    oldIdEtablissementOfConseilCollectionConseil.getConseilCollection().remove(conseilCollectionConseil);
                    oldIdEtablissementOfConseilCollectionConseil = em.merge(oldIdEtablissementOfConseilCollectionConseil);
                }
            }
            for (Matiere matiereCollectionMatiere : etablissement.getMatiereCollection()) {
                Etablissement oldIdEtablissementOfMatiereCollectionMatiere = matiereCollectionMatiere.getIdEtablissement();
                matiereCollectionMatiere.setIdEtablissement(etablissement);
                matiereCollectionMatiere = em.merge(matiereCollectionMatiere);
                if (oldIdEtablissementOfMatiereCollectionMatiere != null) {
                    oldIdEtablissementOfMatiereCollectionMatiere.getMatiereCollection().remove(matiereCollectionMatiere);
                    oldIdEtablissementOfMatiereCollectionMatiere = em.merge(oldIdEtablissementOfMatiereCollectionMatiere);
                }
            }
            for (SessionEvaluation sessionEvaluationCollectionSessionEvaluation : etablissement.getSessionEvaluationCollection()) {
                Etablissement oldIdEtablissementOfSessionEvaluationCollectionSessionEvaluation = sessionEvaluationCollectionSessionEvaluation.getIdEtablissement();
                sessionEvaluationCollectionSessionEvaluation.setIdEtablissement(etablissement);
                sessionEvaluationCollectionSessionEvaluation = em.merge(sessionEvaluationCollectionSessionEvaluation);
                if (oldIdEtablissementOfSessionEvaluationCollectionSessionEvaluation != null) {
                    oldIdEtablissementOfSessionEvaluationCollectionSessionEvaluation.getSessionEvaluationCollection().remove(sessionEvaluationCollectionSessionEvaluation);
                    oldIdEtablissementOfSessionEvaluationCollectionSessionEvaluation = em.merge(oldIdEtablissementOfSessionEvaluationCollectionSessionEvaluation);
                }
            }
            for (RegleValidation regleValidationCollectionRegleValidation : etablissement.getRegleValidationCollection()) {
                Etablissement oldIdEtablissementOfRegleValidationCollectionRegleValidation = regleValidationCollectionRegleValidation.getIdEtablissement();
                regleValidationCollectionRegleValidation.setIdEtablissement(etablissement);
                regleValidationCollectionRegleValidation = em.merge(regleValidationCollectionRegleValidation);
                if (oldIdEtablissementOfRegleValidationCollectionRegleValidation != null) {
                    oldIdEtablissementOfRegleValidationCollectionRegleValidation.getRegleValidationCollection().remove(regleValidationCollectionRegleValidation);
                    oldIdEtablissementOfRegleValidationCollectionRegleValidation = em.merge(oldIdEtablissementOfRegleValidationCollectionRegleValidation);
                }
            }
            for (Filiere filiereCollectionFiliere : etablissement.getFiliereCollection()) {
                Etablissement oldIdEtablissementOfFiliereCollectionFiliere = filiereCollectionFiliere.getIdEtablissement();
                filiereCollectionFiliere.setIdEtablissement(etablissement);
                filiereCollectionFiliere = em.merge(filiereCollectionFiliere);
                if (oldIdEtablissementOfFiliereCollectionFiliere != null) {
                    oldIdEtablissementOfFiliereCollectionFiliere.getFiliereCollection().remove(filiereCollectionFiliere);
                    oldIdEtablissementOfFiliereCollectionFiliere = em.merge(oldIdEtablissementOfFiliereCollectionFiliere);
                }
            }
            for (Salle salleCollectionSalle : etablissement.getSalleCollection()) {
                Etablissement oldIdEtablissementOfSalleCollectionSalle = salleCollectionSalle.getIdEtablissement();
                salleCollectionSalle.setIdEtablissement(etablissement);
                salleCollectionSalle = em.merge(salleCollectionSalle);
                if (oldIdEtablissementOfSalleCollectionSalle != null) {
                    oldIdEtablissementOfSalleCollectionSalle.getSalleCollection().remove(salleCollectionSalle);
                    oldIdEtablissementOfSalleCollectionSalle = em.merge(oldIdEtablissementOfSalleCollectionSalle);
                }
            }
            for (Utilisateur utilisateurCollectionUtilisateur : etablissement.getUtilisateurCollection()) {
                Etablissement oldIdEtablissementOfUtilisateurCollectionUtilisateur = utilisateurCollectionUtilisateur.getIdEtablissement();
                utilisateurCollectionUtilisateur.setIdEtablissement(etablissement);
                utilisateurCollectionUtilisateur = em.merge(utilisateurCollectionUtilisateur);
                if (oldIdEtablissementOfUtilisateurCollectionUtilisateur != null) {
                    oldIdEtablissementOfUtilisateurCollectionUtilisateur.getUtilisateurCollection().remove(utilisateurCollectionUtilisateur);
                    oldIdEtablissementOfUtilisateurCollectionUtilisateur = em.merge(oldIdEtablissementOfUtilisateurCollectionUtilisateur);
                }
            }
            for (UniteEnseignement uniteEnseignementCollectionUniteEnseignement : etablissement.getUniteEnseignementCollection()) {
                Etablissement oldIdEtablissementOfUniteEnseignementCollectionUniteEnseignement = uniteEnseignementCollectionUniteEnseignement.getIdEtablissement();
                uniteEnseignementCollectionUniteEnseignement.setIdEtablissement(etablissement);
                uniteEnseignementCollectionUniteEnseignement = em.merge(uniteEnseignementCollectionUniteEnseignement);
                if (oldIdEtablissementOfUniteEnseignementCollectionUniteEnseignement != null) {
                    oldIdEtablissementOfUniteEnseignementCollectionUniteEnseignement.getUniteEnseignementCollection().remove(uniteEnseignementCollectionUniteEnseignement);
                    oldIdEtablissementOfUniteEnseignementCollectionUniteEnseignement = em.merge(oldIdEtablissementOfUniteEnseignementCollectionUniteEnseignement);
                }
            }
            for (RegleNotation regleNotationCollectionRegleNotation : etablissement.getRegleNotationCollection()) {
                Etablissement oldIdEtablissementOfRegleNotationCollectionRegleNotation = regleNotationCollectionRegleNotation.getIdEtablissement();
                regleNotationCollectionRegleNotation.setIdEtablissement(etablissement);
                regleNotationCollectionRegleNotation = em.merge(regleNotationCollectionRegleNotation);
                if (oldIdEtablissementOfRegleNotationCollectionRegleNotation != null) {
                    oldIdEtablissementOfRegleNotationCollectionRegleNotation.getRegleNotationCollection().remove(regleNotationCollectionRegleNotation);
                    oldIdEtablissementOfRegleNotationCollectionRegleNotation = em.merge(oldIdEtablissementOfRegleNotationCollectionRegleNotation);
                }
            }
            for (Niveau niveauCollectionNiveau : etablissement.getNiveauCollection()) {
                Etablissement oldIdEtablissementOfNiveauCollectionNiveau = niveauCollectionNiveau.getIdEtablissement();
                niveauCollectionNiveau.setIdEtablissement(etablissement);
                niveauCollectionNiveau = em.merge(niveauCollectionNiveau);
                if (oldIdEtablissementOfNiveauCollectionNiveau != null) {
                    oldIdEtablissementOfNiveauCollectionNiveau.getNiveauCollection().remove(niveauCollectionNiveau);
                    oldIdEtablissementOfNiveauCollectionNiveau = em.merge(oldIdEtablissementOfNiveauCollectionNiveau);
                }
            }
            for (AnneeAcademique anneeAcademiqueCollectionAnneeAcademique : etablissement.getAnneeAcademiqueCollection()) {
                Etablissement oldIdEtablissementOfAnneeAcademiqueCollectionAnneeAcademique = anneeAcademiqueCollectionAnneeAcademique.getIdEtablissement();
                anneeAcademiqueCollectionAnneeAcademique.setIdEtablissement(etablissement);
                anneeAcademiqueCollectionAnneeAcademique = em.merge(anneeAcademiqueCollectionAnneeAcademique);
                if (oldIdEtablissementOfAnneeAcademiqueCollectionAnneeAcademique != null) {
                    oldIdEtablissementOfAnneeAcademiqueCollectionAnneeAcademique.getAnneeAcademiqueCollection().remove(anneeAcademiqueCollectionAnneeAcademique);
                    oldIdEtablissementOfAnneeAcademiqueCollectionAnneeAcademique = em.merge(oldIdEtablissementOfAnneeAcademiqueCollectionAnneeAcademique);
                }
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Etablissement etablissement) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement persistentEtablissement = em.find(Etablissement.class, etablissement.getIdEtablissement());
            Collection<Conseil> conseilCollectionOld = persistentEtablissement.getConseilCollection();
            Collection<Conseil> conseilCollectionNew = etablissement.getConseilCollection();
            Collection<Matiere> matiereCollectionOld = persistentEtablissement.getMatiereCollection();
            Collection<Matiere> matiereCollectionNew = etablissement.getMatiereCollection();
            Collection<SessionEvaluation> sessionEvaluationCollectionOld = persistentEtablissement.getSessionEvaluationCollection();
            Collection<SessionEvaluation> sessionEvaluationCollectionNew = etablissement.getSessionEvaluationCollection();
            Collection<RegleValidation> regleValidationCollectionOld = persistentEtablissement.getRegleValidationCollection();
            Collection<RegleValidation> regleValidationCollectionNew = etablissement.getRegleValidationCollection();
            Collection<Filiere> filiereCollectionOld = persistentEtablissement.getFiliereCollection();
            Collection<Filiere> filiereCollectionNew = etablissement.getFiliereCollection();
            Collection<Salle> salleCollectionOld = persistentEtablissement.getSalleCollection();
            Collection<Salle> salleCollectionNew = etablissement.getSalleCollection();
            Collection<Utilisateur> utilisateurCollectionOld = persistentEtablissement.getUtilisateurCollection();
            Collection<Utilisateur> utilisateurCollectionNew = etablissement.getUtilisateurCollection();
            Collection<UniteEnseignement> uniteEnseignementCollectionOld = persistentEtablissement.getUniteEnseignementCollection();
            Collection<UniteEnseignement> uniteEnseignementCollectionNew = etablissement.getUniteEnseignementCollection();
            Collection<RegleNotation> regleNotationCollectionOld = persistentEtablissement.getRegleNotationCollection();
            Collection<RegleNotation> regleNotationCollectionNew = etablissement.getRegleNotationCollection();
            Collection<Niveau> niveauCollectionOld = persistentEtablissement.getNiveauCollection();
            Collection<Niveau> niveauCollectionNew = etablissement.getNiveauCollection();
            Collection<AnneeAcademique> anneeAcademiqueCollectionOld = persistentEtablissement.getAnneeAcademiqueCollection();
            Collection<AnneeAcademique> anneeAcademiqueCollectionNew = etablissement.getAnneeAcademiqueCollection();
            List<String> illegalOrphanMessages = null;
            for (Conseil conseilCollectionOldConseil : conseilCollectionOld) {
                if (!conseilCollectionNew.contains(conseilCollectionOldConseil)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Conseil " + conseilCollectionOldConseil + " since its idEtablissement field is not nullable.");
                }
            }
            for (Matiere matiereCollectionOldMatiere : matiereCollectionOld) {
                if (!matiereCollectionNew.contains(matiereCollectionOldMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Matiere " + matiereCollectionOldMatiere + " since its idEtablissement field is not nullable.");
                }
            }
            for (SessionEvaluation sessionEvaluationCollectionOldSessionEvaluation : sessionEvaluationCollectionOld) {
                if (!sessionEvaluationCollectionNew.contains(sessionEvaluationCollectionOldSessionEvaluation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain SessionEvaluation " + sessionEvaluationCollectionOldSessionEvaluation + " since its idEtablissement field is not nullable.");
                }
            }
            for (RegleValidation regleValidationCollectionOldRegleValidation : regleValidationCollectionOld) {
                if (!regleValidationCollectionNew.contains(regleValidationCollectionOldRegleValidation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain RegleValidation " + regleValidationCollectionOldRegleValidation + " since its idEtablissement field is not nullable.");
                }
            }
            for (Filiere filiereCollectionOldFiliere : filiereCollectionOld) {
                if (!filiereCollectionNew.contains(filiereCollectionOldFiliere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Filiere " + filiereCollectionOldFiliere + " since its idEtablissement field is not nullable.");
                }
            }
            for (Salle salleCollectionOldSalle : salleCollectionOld) {
                if (!salleCollectionNew.contains(salleCollectionOldSalle)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Salle " + salleCollectionOldSalle + " since its idEtablissement field is not nullable.");
                }
            }
            for (Utilisateur utilisateurCollectionOldUtilisateur : utilisateurCollectionOld) {
                if (!utilisateurCollectionNew.contains(utilisateurCollectionOldUtilisateur)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Utilisateur " + utilisateurCollectionOldUtilisateur + " since its idEtablissement field is not nullable.");
                }
            }
            for (UniteEnseignement uniteEnseignementCollectionOldUniteEnseignement : uniteEnseignementCollectionOld) {
                if (!uniteEnseignementCollectionNew.contains(uniteEnseignementCollectionOldUniteEnseignement)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain UniteEnseignement " + uniteEnseignementCollectionOldUniteEnseignement + " since its idEtablissement field is not nullable.");
                }
            }
            for (RegleNotation regleNotationCollectionOldRegleNotation : regleNotationCollectionOld) {
                if (!regleNotationCollectionNew.contains(regleNotationCollectionOldRegleNotation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain RegleNotation " + regleNotationCollectionOldRegleNotation + " since its idEtablissement field is not nullable.");
                }
            }
            for (Niveau niveauCollectionOldNiveau : niveauCollectionOld) {
                if (!niveauCollectionNew.contains(niveauCollectionOldNiveau)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Niveau " + niveauCollectionOldNiveau + " since its idEtablissement field is not nullable.");
                }
            }
            for (AnneeAcademique anneeAcademiqueCollectionOldAnneeAcademique : anneeAcademiqueCollectionOld) {
                if (!anneeAcademiqueCollectionNew.contains(anneeAcademiqueCollectionOldAnneeAcademique)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain AnneeAcademique " + anneeAcademiqueCollectionOldAnneeAcademique + " since its idEtablissement field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Conseil> attachedConseilCollectionNew = new ArrayList<Conseil>();
            for (Conseil conseilCollectionNewConseilToAttach : conseilCollectionNew) {
                conseilCollectionNewConseilToAttach = em.getReference(conseilCollectionNewConseilToAttach.getClass(), conseilCollectionNewConseilToAttach.getIdConseil());
                attachedConseilCollectionNew.add(conseilCollectionNewConseilToAttach);
            }
            conseilCollectionNew = attachedConseilCollectionNew;
            etablissement.setConseilCollection(conseilCollectionNew);
            Collection<Matiere> attachedMatiereCollectionNew = new ArrayList<Matiere>();
            for (Matiere matiereCollectionNewMatiereToAttach : matiereCollectionNew) {
                matiereCollectionNewMatiereToAttach = em.getReference(matiereCollectionNewMatiereToAttach.getClass(), matiereCollectionNewMatiereToAttach.getIdMatiere());
                attachedMatiereCollectionNew.add(matiereCollectionNewMatiereToAttach);
            }
            matiereCollectionNew = attachedMatiereCollectionNew;
            etablissement.setMatiereCollection(matiereCollectionNew);
            Collection<SessionEvaluation> attachedSessionEvaluationCollectionNew = new ArrayList<SessionEvaluation>();
            for (SessionEvaluation sessionEvaluationCollectionNewSessionEvaluationToAttach : sessionEvaluationCollectionNew) {
                sessionEvaluationCollectionNewSessionEvaluationToAttach = em.getReference(sessionEvaluationCollectionNewSessionEvaluationToAttach.getClass(), sessionEvaluationCollectionNewSessionEvaluationToAttach.getIdSession());
                attachedSessionEvaluationCollectionNew.add(sessionEvaluationCollectionNewSessionEvaluationToAttach);
            }
            sessionEvaluationCollectionNew = attachedSessionEvaluationCollectionNew;
            etablissement.setSessionEvaluationCollection(sessionEvaluationCollectionNew);
            Collection<RegleValidation> attachedRegleValidationCollectionNew = new ArrayList<RegleValidation>();
            for (RegleValidation regleValidationCollectionNewRegleValidationToAttach : regleValidationCollectionNew) {
                regleValidationCollectionNewRegleValidationToAttach = em.getReference(regleValidationCollectionNewRegleValidationToAttach.getClass(), regleValidationCollectionNewRegleValidationToAttach.getIdRegleValidation());
                attachedRegleValidationCollectionNew.add(regleValidationCollectionNewRegleValidationToAttach);
            }
            regleValidationCollectionNew = attachedRegleValidationCollectionNew;
            etablissement.setRegleValidationCollection(regleValidationCollectionNew);
            Collection<Filiere> attachedFiliereCollectionNew = new ArrayList<Filiere>();
            for (Filiere filiereCollectionNewFiliereToAttach : filiereCollectionNew) {
                filiereCollectionNewFiliereToAttach = em.getReference(filiereCollectionNewFiliereToAttach.getClass(), filiereCollectionNewFiliereToAttach.getIdFiliere());
                attachedFiliereCollectionNew.add(filiereCollectionNewFiliereToAttach);
            }
            filiereCollectionNew = attachedFiliereCollectionNew;
            etablissement.setFiliereCollection(filiereCollectionNew);
            Collection<Salle> attachedSalleCollectionNew = new ArrayList<Salle>();
            for (Salle salleCollectionNewSalleToAttach : salleCollectionNew) {
                salleCollectionNewSalleToAttach = em.getReference(salleCollectionNewSalleToAttach.getClass(), salleCollectionNewSalleToAttach.getIdSalle());
                attachedSalleCollectionNew.add(salleCollectionNewSalleToAttach);
            }
            salleCollectionNew = attachedSalleCollectionNew;
            etablissement.setSalleCollection(salleCollectionNew);
            Collection<Utilisateur> attachedUtilisateurCollectionNew = new ArrayList<Utilisateur>();
            for (Utilisateur utilisateurCollectionNewUtilisateurToAttach : utilisateurCollectionNew) {
                utilisateurCollectionNewUtilisateurToAttach = em.getReference(utilisateurCollectionNewUtilisateurToAttach.getClass(), utilisateurCollectionNewUtilisateurToAttach.getIdUtilisateur());
                attachedUtilisateurCollectionNew.add(utilisateurCollectionNewUtilisateurToAttach);
            }
            utilisateurCollectionNew = attachedUtilisateurCollectionNew;
            etablissement.setUtilisateurCollection(utilisateurCollectionNew);
            Collection<UniteEnseignement> attachedUniteEnseignementCollectionNew = new ArrayList<UniteEnseignement>();
            for (UniteEnseignement uniteEnseignementCollectionNewUniteEnseignementToAttach : uniteEnseignementCollectionNew) {
                uniteEnseignementCollectionNewUniteEnseignementToAttach = em.getReference(uniteEnseignementCollectionNewUniteEnseignementToAttach.getClass(), uniteEnseignementCollectionNewUniteEnseignementToAttach.getIdUe());
                attachedUniteEnseignementCollectionNew.add(uniteEnseignementCollectionNewUniteEnseignementToAttach);
            }
            uniteEnseignementCollectionNew = attachedUniteEnseignementCollectionNew;
            etablissement.setUniteEnseignementCollection(uniteEnseignementCollectionNew);
            Collection<RegleNotation> attachedRegleNotationCollectionNew = new ArrayList<RegleNotation>();
            for (RegleNotation regleNotationCollectionNewRegleNotationToAttach : regleNotationCollectionNew) {
                regleNotationCollectionNewRegleNotationToAttach = em.getReference(regleNotationCollectionNewRegleNotationToAttach.getClass(), regleNotationCollectionNewRegleNotationToAttach.getIdRegleNotation());
                attachedRegleNotationCollectionNew.add(regleNotationCollectionNewRegleNotationToAttach);
            }
            regleNotationCollectionNew = attachedRegleNotationCollectionNew;
            etablissement.setRegleNotationCollection(regleNotationCollectionNew);
            Collection<Niveau> attachedNiveauCollectionNew = new ArrayList<Niveau>();
            for (Niveau niveauCollectionNewNiveauToAttach : niveauCollectionNew) {
                niveauCollectionNewNiveauToAttach = em.getReference(niveauCollectionNewNiveauToAttach.getClass(), niveauCollectionNewNiveauToAttach.getIdNiveau());
                attachedNiveauCollectionNew.add(niveauCollectionNewNiveauToAttach);
            }
            niveauCollectionNew = attachedNiveauCollectionNew;
            etablissement.setNiveauCollection(niveauCollectionNew);
            Collection<AnneeAcademique> attachedAnneeAcademiqueCollectionNew = new ArrayList<AnneeAcademique>();
            for (AnneeAcademique anneeAcademiqueCollectionNewAnneeAcademiqueToAttach : anneeAcademiqueCollectionNew) {
                anneeAcademiqueCollectionNewAnneeAcademiqueToAttach = em.getReference(anneeAcademiqueCollectionNewAnneeAcademiqueToAttach.getClass(), anneeAcademiqueCollectionNewAnneeAcademiqueToAttach.getIdAnnee());
                attachedAnneeAcademiqueCollectionNew.add(anneeAcademiqueCollectionNewAnneeAcademiqueToAttach);
            }
            anneeAcademiqueCollectionNew = attachedAnneeAcademiqueCollectionNew;
            etablissement.setAnneeAcademiqueCollection(anneeAcademiqueCollectionNew);
            etablissement = em.merge(etablissement);
            for (Conseil conseilCollectionNewConseil : conseilCollectionNew) {
                if (!conseilCollectionOld.contains(conseilCollectionNewConseil)) {
                    Etablissement oldIdEtablissementOfConseilCollectionNewConseil = conseilCollectionNewConseil.getIdEtablissement();
                    conseilCollectionNewConseil.setIdEtablissement(etablissement);
                    conseilCollectionNewConseil = em.merge(conseilCollectionNewConseil);
                    if (oldIdEtablissementOfConseilCollectionNewConseil != null && !oldIdEtablissementOfConseilCollectionNewConseil.equals(etablissement)) {
                        oldIdEtablissementOfConseilCollectionNewConseil.getConseilCollection().remove(conseilCollectionNewConseil);
                        oldIdEtablissementOfConseilCollectionNewConseil = em.merge(oldIdEtablissementOfConseilCollectionNewConseil);
                    }
                }
            }
            for (Matiere matiereCollectionNewMatiere : matiereCollectionNew) {
                if (!matiereCollectionOld.contains(matiereCollectionNewMatiere)) {
                    Etablissement oldIdEtablissementOfMatiereCollectionNewMatiere = matiereCollectionNewMatiere.getIdEtablissement();
                    matiereCollectionNewMatiere.setIdEtablissement(etablissement);
                    matiereCollectionNewMatiere = em.merge(matiereCollectionNewMatiere);
                    if (oldIdEtablissementOfMatiereCollectionNewMatiere != null && !oldIdEtablissementOfMatiereCollectionNewMatiere.equals(etablissement)) {
                        oldIdEtablissementOfMatiereCollectionNewMatiere.getMatiereCollection().remove(matiereCollectionNewMatiere);
                        oldIdEtablissementOfMatiereCollectionNewMatiere = em.merge(oldIdEtablissementOfMatiereCollectionNewMatiere);
                    }
                }
            }
            for (SessionEvaluation sessionEvaluationCollectionNewSessionEvaluation : sessionEvaluationCollectionNew) {
                if (!sessionEvaluationCollectionOld.contains(sessionEvaluationCollectionNewSessionEvaluation)) {
                    Etablissement oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation = sessionEvaluationCollectionNewSessionEvaluation.getIdEtablissement();
                    sessionEvaluationCollectionNewSessionEvaluation.setIdEtablissement(etablissement);
                    sessionEvaluationCollectionNewSessionEvaluation = em.merge(sessionEvaluationCollectionNewSessionEvaluation);
                    if (oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation != null && !oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation.equals(etablissement)) {
                        oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation.getSessionEvaluationCollection().remove(sessionEvaluationCollectionNewSessionEvaluation);
                        oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation = em.merge(oldIdEtablissementOfSessionEvaluationCollectionNewSessionEvaluation);
                    }
                }
            }
            for (RegleValidation regleValidationCollectionNewRegleValidation : regleValidationCollectionNew) {
                if (!regleValidationCollectionOld.contains(regleValidationCollectionNewRegleValidation)) {
                    Etablissement oldIdEtablissementOfRegleValidationCollectionNewRegleValidation = regleValidationCollectionNewRegleValidation.getIdEtablissement();
                    regleValidationCollectionNewRegleValidation.setIdEtablissement(etablissement);
                    regleValidationCollectionNewRegleValidation = em.merge(regleValidationCollectionNewRegleValidation);
                    if (oldIdEtablissementOfRegleValidationCollectionNewRegleValidation != null && !oldIdEtablissementOfRegleValidationCollectionNewRegleValidation.equals(etablissement)) {
                        oldIdEtablissementOfRegleValidationCollectionNewRegleValidation.getRegleValidationCollection().remove(regleValidationCollectionNewRegleValidation);
                        oldIdEtablissementOfRegleValidationCollectionNewRegleValidation = em.merge(oldIdEtablissementOfRegleValidationCollectionNewRegleValidation);
                    }
                }
            }
            for (Filiere filiereCollectionNewFiliere : filiereCollectionNew) {
                if (!filiereCollectionOld.contains(filiereCollectionNewFiliere)) {
                    Etablissement oldIdEtablissementOfFiliereCollectionNewFiliere = filiereCollectionNewFiliere.getIdEtablissement();
                    filiereCollectionNewFiliere.setIdEtablissement(etablissement);
                    filiereCollectionNewFiliere = em.merge(filiereCollectionNewFiliere);
                    if (oldIdEtablissementOfFiliereCollectionNewFiliere != null && !oldIdEtablissementOfFiliereCollectionNewFiliere.equals(etablissement)) {
                        oldIdEtablissementOfFiliereCollectionNewFiliere.getFiliereCollection().remove(filiereCollectionNewFiliere);
                        oldIdEtablissementOfFiliereCollectionNewFiliere = em.merge(oldIdEtablissementOfFiliereCollectionNewFiliere);
                    }
                }
            }
            for (Salle salleCollectionNewSalle : salleCollectionNew) {
                if (!salleCollectionOld.contains(salleCollectionNewSalle)) {
                    Etablissement oldIdEtablissementOfSalleCollectionNewSalle = salleCollectionNewSalle.getIdEtablissement();
                    salleCollectionNewSalle.setIdEtablissement(etablissement);
                    salleCollectionNewSalle = em.merge(salleCollectionNewSalle);
                    if (oldIdEtablissementOfSalleCollectionNewSalle != null && !oldIdEtablissementOfSalleCollectionNewSalle.equals(etablissement)) {
                        oldIdEtablissementOfSalleCollectionNewSalle.getSalleCollection().remove(salleCollectionNewSalle);
                        oldIdEtablissementOfSalleCollectionNewSalle = em.merge(oldIdEtablissementOfSalleCollectionNewSalle);
                    }
                }
            }
            for (Utilisateur utilisateurCollectionNewUtilisateur : utilisateurCollectionNew) {
                if (!utilisateurCollectionOld.contains(utilisateurCollectionNewUtilisateur)) {
                    Etablissement oldIdEtablissementOfUtilisateurCollectionNewUtilisateur = utilisateurCollectionNewUtilisateur.getIdEtablissement();
                    utilisateurCollectionNewUtilisateur.setIdEtablissement(etablissement);
                    utilisateurCollectionNewUtilisateur = em.merge(utilisateurCollectionNewUtilisateur);
                    if (oldIdEtablissementOfUtilisateurCollectionNewUtilisateur != null && !oldIdEtablissementOfUtilisateurCollectionNewUtilisateur.equals(etablissement)) {
                        oldIdEtablissementOfUtilisateurCollectionNewUtilisateur.getUtilisateurCollection().remove(utilisateurCollectionNewUtilisateur);
                        oldIdEtablissementOfUtilisateurCollectionNewUtilisateur = em.merge(oldIdEtablissementOfUtilisateurCollectionNewUtilisateur);
                    }
                }
            }
            for (UniteEnseignement uniteEnseignementCollectionNewUniteEnseignement : uniteEnseignementCollectionNew) {
                if (!uniteEnseignementCollectionOld.contains(uniteEnseignementCollectionNewUniteEnseignement)) {
                    Etablissement oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement = uniteEnseignementCollectionNewUniteEnseignement.getIdEtablissement();
                    uniteEnseignementCollectionNewUniteEnseignement.setIdEtablissement(etablissement);
                    uniteEnseignementCollectionNewUniteEnseignement = em.merge(uniteEnseignementCollectionNewUniteEnseignement);
                    if (oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement != null && !oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement.equals(etablissement)) {
                        oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement.getUniteEnseignementCollection().remove(uniteEnseignementCollectionNewUniteEnseignement);
                        oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement = em.merge(oldIdEtablissementOfUniteEnseignementCollectionNewUniteEnseignement);
                    }
                }
            }
            for (RegleNotation regleNotationCollectionNewRegleNotation : regleNotationCollectionNew) {
                if (!regleNotationCollectionOld.contains(regleNotationCollectionNewRegleNotation)) {
                    Etablissement oldIdEtablissementOfRegleNotationCollectionNewRegleNotation = regleNotationCollectionNewRegleNotation.getIdEtablissement();
                    regleNotationCollectionNewRegleNotation.setIdEtablissement(etablissement);
                    regleNotationCollectionNewRegleNotation = em.merge(regleNotationCollectionNewRegleNotation);
                    if (oldIdEtablissementOfRegleNotationCollectionNewRegleNotation != null && !oldIdEtablissementOfRegleNotationCollectionNewRegleNotation.equals(etablissement)) {
                        oldIdEtablissementOfRegleNotationCollectionNewRegleNotation.getRegleNotationCollection().remove(regleNotationCollectionNewRegleNotation);
                        oldIdEtablissementOfRegleNotationCollectionNewRegleNotation = em.merge(oldIdEtablissementOfRegleNotationCollectionNewRegleNotation);
                    }
                }
            }
            for (Niveau niveauCollectionNewNiveau : niveauCollectionNew) {
                if (!niveauCollectionOld.contains(niveauCollectionNewNiveau)) {
                    Etablissement oldIdEtablissementOfNiveauCollectionNewNiveau = niveauCollectionNewNiveau.getIdEtablissement();
                    niveauCollectionNewNiveau.setIdEtablissement(etablissement);
                    niveauCollectionNewNiveau = em.merge(niveauCollectionNewNiveau);
                    if (oldIdEtablissementOfNiveauCollectionNewNiveau != null && !oldIdEtablissementOfNiveauCollectionNewNiveau.equals(etablissement)) {
                        oldIdEtablissementOfNiveauCollectionNewNiveau.getNiveauCollection().remove(niveauCollectionNewNiveau);
                        oldIdEtablissementOfNiveauCollectionNewNiveau = em.merge(oldIdEtablissementOfNiveauCollectionNewNiveau);
                    }
                }
            }
            for (AnneeAcademique anneeAcademiqueCollectionNewAnneeAcademique : anneeAcademiqueCollectionNew) {
                if (!anneeAcademiqueCollectionOld.contains(anneeAcademiqueCollectionNewAnneeAcademique)) {
                    Etablissement oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique = anneeAcademiqueCollectionNewAnneeAcademique.getIdEtablissement();
                    anneeAcademiqueCollectionNewAnneeAcademique.setIdEtablissement(etablissement);
                    anneeAcademiqueCollectionNewAnneeAcademique = em.merge(anneeAcademiqueCollectionNewAnneeAcademique);
                    if (oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique != null && !oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique.equals(etablissement)) {
                        oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique.getAnneeAcademiqueCollection().remove(anneeAcademiqueCollectionNewAnneeAcademique);
                        oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique = em.merge(oldIdEtablissementOfAnneeAcademiqueCollectionNewAnneeAcademique);
                    }
                }
            }
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Long id = etablissement.getIdEtablissement();
                if (findEtablissement(id) == null) {
                    throw new NonexistentEntityException("The etablissement with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Long id) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement etablissement;
            try {
                etablissement = em.getReference(Etablissement.class, id);
                etablissement.getIdEtablissement();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The etablissement with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Conseil> conseilCollectionOrphanCheck = etablissement.getConseilCollection();
            for (Conseil conseilCollectionOrphanCheckConseil : conseilCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Conseil " + conseilCollectionOrphanCheckConseil + " in its conseilCollection field has a non-nullable idEtablissement field.");
            }
            Collection<Matiere> matiereCollectionOrphanCheck = etablissement.getMatiereCollection();
            for (Matiere matiereCollectionOrphanCheckMatiere : matiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Matiere " + matiereCollectionOrphanCheckMatiere + " in its matiereCollection field has a non-nullable idEtablissement field.");
            }
            Collection<SessionEvaluation> sessionEvaluationCollectionOrphanCheck = etablissement.getSessionEvaluationCollection();
            for (SessionEvaluation sessionEvaluationCollectionOrphanCheckSessionEvaluation : sessionEvaluationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the SessionEvaluation " + sessionEvaluationCollectionOrphanCheckSessionEvaluation + " in its sessionEvaluationCollection field has a non-nullable idEtablissement field.");
            }
            Collection<RegleValidation> regleValidationCollectionOrphanCheck = etablissement.getRegleValidationCollection();
            for (RegleValidation regleValidationCollectionOrphanCheckRegleValidation : regleValidationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the RegleValidation " + regleValidationCollectionOrphanCheckRegleValidation + " in its regleValidationCollection field has a non-nullable idEtablissement field.");
            }
            Collection<Filiere> filiereCollectionOrphanCheck = etablissement.getFiliereCollection();
            for (Filiere filiereCollectionOrphanCheckFiliere : filiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Filiere " + filiereCollectionOrphanCheckFiliere + " in its filiereCollection field has a non-nullable idEtablissement field.");
            }
            Collection<Salle> salleCollectionOrphanCheck = etablissement.getSalleCollection();
            for (Salle salleCollectionOrphanCheckSalle : salleCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Salle " + salleCollectionOrphanCheckSalle + " in its salleCollection field has a non-nullable idEtablissement field.");
            }
            Collection<Utilisateur> utilisateurCollectionOrphanCheck = etablissement.getUtilisateurCollection();
            for (Utilisateur utilisateurCollectionOrphanCheckUtilisateur : utilisateurCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Utilisateur " + utilisateurCollectionOrphanCheckUtilisateur + " in its utilisateurCollection field has a non-nullable idEtablissement field.");
            }
            Collection<UniteEnseignement> uniteEnseignementCollectionOrphanCheck = etablissement.getUniteEnseignementCollection();
            for (UniteEnseignement uniteEnseignementCollectionOrphanCheckUniteEnseignement : uniteEnseignementCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the UniteEnseignement " + uniteEnseignementCollectionOrphanCheckUniteEnseignement + " in its uniteEnseignementCollection field has a non-nullable idEtablissement field.");
            }
            Collection<RegleNotation> regleNotationCollectionOrphanCheck = etablissement.getRegleNotationCollection();
            for (RegleNotation regleNotationCollectionOrphanCheckRegleNotation : regleNotationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the RegleNotation " + regleNotationCollectionOrphanCheckRegleNotation + " in its regleNotationCollection field has a non-nullable idEtablissement field.");
            }
            Collection<Niveau> niveauCollectionOrphanCheck = etablissement.getNiveauCollection();
            for (Niveau niveauCollectionOrphanCheckNiveau : niveauCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the Niveau " + niveauCollectionOrphanCheckNiveau + " in its niveauCollection field has a non-nullable idEtablissement field.");
            }
            Collection<AnneeAcademique> anneeAcademiqueCollectionOrphanCheck = etablissement.getAnneeAcademiqueCollection();
            for (AnneeAcademique anneeAcademiqueCollectionOrphanCheckAnneeAcademique : anneeAcademiqueCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etablissement (" + etablissement + ") cannot be destroyed since the AnneeAcademique " + anneeAcademiqueCollectionOrphanCheckAnneeAcademique + " in its anneeAcademiqueCollection field has a non-nullable idEtablissement field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(etablissement);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Etablissement> findEtablissementEntities() {
        return findEtablissementEntities(true, -1, -1);
    }

    public List<Etablissement> findEtablissementEntities(int maxResults, int firstResult) {
        return findEtablissementEntities(false, maxResults, firstResult);
    }

    private List<Etablissement> findEtablissementEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Etablissement.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Etablissement findEtablissement(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Etablissement.class, id);
        } finally {
            em.close();
        }
    }

    public int getEtablissementCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Etablissement> rt = cq.from(Etablissement.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
