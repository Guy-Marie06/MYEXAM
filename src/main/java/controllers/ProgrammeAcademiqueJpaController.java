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
import com.mycompany.myexam.test.AnneeAcademique;
import com.mycompany.myexam.test.Classe;
import com.mycompany.myexam.test.ProgrammeAcademique;
import com.mycompany.myexam.test.SessionEvaluation;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.VersionCalcul;
import com.mycompany.myexam.test.RegleValidation;
import com.mycompany.myexam.test.RegleNotation;
import com.mycompany.myexam.test.ProgrammeUe;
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
public class ProgrammeAcademiqueJpaController implements Serializable {

    public ProgrammeAcademiqueJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(ProgrammeAcademique programmeAcademique) throws RollbackFailureException, Exception {
        if (programmeAcademique.getSessionEvaluationCollection() == null) {
            programmeAcademique.setSessionEvaluationCollection(new ArrayList<SessionEvaluation>());
        }
        if (programmeAcademique.getVersionCalculCollection() == null) {
            programmeAcademique.setVersionCalculCollection(new ArrayList<VersionCalcul>());
        }
        if (programmeAcademique.getRegleValidationCollection() == null) {
            programmeAcademique.setRegleValidationCollection(new ArrayList<RegleValidation>());
        }
        if (programmeAcademique.getRegleNotationCollection() == null) {
            programmeAcademique.setRegleNotationCollection(new ArrayList<RegleNotation>());
        }
        if (programmeAcademique.getProgrammeUeCollection() == null) {
            programmeAcademique.setProgrammeUeCollection(new ArrayList<ProgrammeUe>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AnneeAcademique idAnnee = programmeAcademique.getIdAnnee();
            if (idAnnee != null) {
                idAnnee = em.getReference(idAnnee.getClass(), idAnnee.getIdAnnee());
                programmeAcademique.setIdAnnee(idAnnee);
            }
            Classe idClasse = programmeAcademique.getIdClasse();
            if (idClasse != null) {
                idClasse = em.getReference(idClasse.getClass(), idClasse.getIdClasse());
                programmeAcademique.setIdClasse(idClasse);
            }
            Collection<SessionEvaluation> attachedSessionEvaluationCollection = new ArrayList<SessionEvaluation>();
            for (SessionEvaluation sessionEvaluationCollectionSessionEvaluationToAttach : programmeAcademique.getSessionEvaluationCollection()) {
                sessionEvaluationCollectionSessionEvaluationToAttach = em.getReference(sessionEvaluationCollectionSessionEvaluationToAttach.getClass(), sessionEvaluationCollectionSessionEvaluationToAttach.getIdSession());
                attachedSessionEvaluationCollection.add(sessionEvaluationCollectionSessionEvaluationToAttach);
            }
            programmeAcademique.setSessionEvaluationCollection(attachedSessionEvaluationCollection);
            Collection<VersionCalcul> attachedVersionCalculCollection = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionVersionCalculToAttach : programmeAcademique.getVersionCalculCollection()) {
                versionCalculCollectionVersionCalculToAttach = em.getReference(versionCalculCollectionVersionCalculToAttach.getClass(), versionCalculCollectionVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollection.add(versionCalculCollectionVersionCalculToAttach);
            }
            programmeAcademique.setVersionCalculCollection(attachedVersionCalculCollection);
            Collection<RegleValidation> attachedRegleValidationCollection = new ArrayList<RegleValidation>();
            for (RegleValidation regleValidationCollectionRegleValidationToAttach : programmeAcademique.getRegleValidationCollection()) {
                regleValidationCollectionRegleValidationToAttach = em.getReference(regleValidationCollectionRegleValidationToAttach.getClass(), regleValidationCollectionRegleValidationToAttach.getIdRegleValidation());
                attachedRegleValidationCollection.add(regleValidationCollectionRegleValidationToAttach);
            }
            programmeAcademique.setRegleValidationCollection(attachedRegleValidationCollection);
            Collection<RegleNotation> attachedRegleNotationCollection = new ArrayList<RegleNotation>();
            for (RegleNotation regleNotationCollectionRegleNotationToAttach : programmeAcademique.getRegleNotationCollection()) {
                regleNotationCollectionRegleNotationToAttach = em.getReference(regleNotationCollectionRegleNotationToAttach.getClass(), regleNotationCollectionRegleNotationToAttach.getIdRegleNotation());
                attachedRegleNotationCollection.add(regleNotationCollectionRegleNotationToAttach);
            }
            programmeAcademique.setRegleNotationCollection(attachedRegleNotationCollection);
            Collection<ProgrammeUe> attachedProgrammeUeCollection = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionProgrammeUeToAttach : programmeAcademique.getProgrammeUeCollection()) {
                programmeUeCollectionProgrammeUeToAttach = em.getReference(programmeUeCollectionProgrammeUeToAttach.getClass(), programmeUeCollectionProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollection.add(programmeUeCollectionProgrammeUeToAttach);
            }
            programmeAcademique.setProgrammeUeCollection(attachedProgrammeUeCollection);
            em.persist(programmeAcademique);
            if (idAnnee != null) {
                idAnnee.getProgrammeAcademiqueCollection().add(programmeAcademique);
                idAnnee = em.merge(idAnnee);
            }
            if (idClasse != null) {
                idClasse.getProgrammeAcademiqueCollection().add(programmeAcademique);
                idClasse = em.merge(idClasse);
            }
            for (SessionEvaluation sessionEvaluationCollectionSessionEvaluation : programmeAcademique.getSessionEvaluationCollection()) {
                sessionEvaluationCollectionSessionEvaluation.getProgrammeAcademiqueCollection().add(programmeAcademique);
                sessionEvaluationCollectionSessionEvaluation = em.merge(sessionEvaluationCollectionSessionEvaluation);
            }
            for (VersionCalcul versionCalculCollectionVersionCalcul : programmeAcademique.getVersionCalculCollection()) {
                ProgrammeAcademique oldIdProgrammeOfVersionCalculCollectionVersionCalcul = versionCalculCollectionVersionCalcul.getIdProgramme();
                versionCalculCollectionVersionCalcul.setIdProgramme(programmeAcademique);
                versionCalculCollectionVersionCalcul = em.merge(versionCalculCollectionVersionCalcul);
                if (oldIdProgrammeOfVersionCalculCollectionVersionCalcul != null) {
                    oldIdProgrammeOfVersionCalculCollectionVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionVersionCalcul);
                    oldIdProgrammeOfVersionCalculCollectionVersionCalcul = em.merge(oldIdProgrammeOfVersionCalculCollectionVersionCalcul);
                }
            }
            for (RegleValidation regleValidationCollectionRegleValidation : programmeAcademique.getRegleValidationCollection()) {
                ProgrammeAcademique oldIdProgrammeOfRegleValidationCollectionRegleValidation = regleValidationCollectionRegleValidation.getIdProgramme();
                regleValidationCollectionRegleValidation.setIdProgramme(programmeAcademique);
                regleValidationCollectionRegleValidation = em.merge(regleValidationCollectionRegleValidation);
                if (oldIdProgrammeOfRegleValidationCollectionRegleValidation != null) {
                    oldIdProgrammeOfRegleValidationCollectionRegleValidation.getRegleValidationCollection().remove(regleValidationCollectionRegleValidation);
                    oldIdProgrammeOfRegleValidationCollectionRegleValidation = em.merge(oldIdProgrammeOfRegleValidationCollectionRegleValidation);
                }
            }
            for (RegleNotation regleNotationCollectionRegleNotation : programmeAcademique.getRegleNotationCollection()) {
                ProgrammeAcademique oldIdProgrammeOfRegleNotationCollectionRegleNotation = regleNotationCollectionRegleNotation.getIdProgramme();
                regleNotationCollectionRegleNotation.setIdProgramme(programmeAcademique);
                regleNotationCollectionRegleNotation = em.merge(regleNotationCollectionRegleNotation);
                if (oldIdProgrammeOfRegleNotationCollectionRegleNotation != null) {
                    oldIdProgrammeOfRegleNotationCollectionRegleNotation.getRegleNotationCollection().remove(regleNotationCollectionRegleNotation);
                    oldIdProgrammeOfRegleNotationCollectionRegleNotation = em.merge(oldIdProgrammeOfRegleNotationCollectionRegleNotation);
                }
            }
            for (ProgrammeUe programmeUeCollectionProgrammeUe : programmeAcademique.getProgrammeUeCollection()) {
                ProgrammeAcademique oldIdProgrammeOfProgrammeUeCollectionProgrammeUe = programmeUeCollectionProgrammeUe.getIdProgramme();
                programmeUeCollectionProgrammeUe.setIdProgramme(programmeAcademique);
                programmeUeCollectionProgrammeUe = em.merge(programmeUeCollectionProgrammeUe);
                if (oldIdProgrammeOfProgrammeUeCollectionProgrammeUe != null) {
                    oldIdProgrammeOfProgrammeUeCollectionProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionProgrammeUe);
                    oldIdProgrammeOfProgrammeUeCollectionProgrammeUe = em.merge(oldIdProgrammeOfProgrammeUeCollectionProgrammeUe);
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

    public void edit(ProgrammeAcademique programmeAcademique) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ProgrammeAcademique persistentProgrammeAcademique = em.find(ProgrammeAcademique.class, programmeAcademique.getIdProgramme());
            AnneeAcademique idAnneeOld = persistentProgrammeAcademique.getIdAnnee();
            AnneeAcademique idAnneeNew = programmeAcademique.getIdAnnee();
            Classe idClasseOld = persistentProgrammeAcademique.getIdClasse();
            Classe idClasseNew = programmeAcademique.getIdClasse();
            Collection<SessionEvaluation> sessionEvaluationCollectionOld = persistentProgrammeAcademique.getSessionEvaluationCollection();
            Collection<SessionEvaluation> sessionEvaluationCollectionNew = programmeAcademique.getSessionEvaluationCollection();
            Collection<VersionCalcul> versionCalculCollectionOld = persistentProgrammeAcademique.getVersionCalculCollection();
            Collection<VersionCalcul> versionCalculCollectionNew = programmeAcademique.getVersionCalculCollection();
            Collection<RegleValidation> regleValidationCollectionOld = persistentProgrammeAcademique.getRegleValidationCollection();
            Collection<RegleValidation> regleValidationCollectionNew = programmeAcademique.getRegleValidationCollection();
            Collection<RegleNotation> regleNotationCollectionOld = persistentProgrammeAcademique.getRegleNotationCollection();
            Collection<RegleNotation> regleNotationCollectionNew = programmeAcademique.getRegleNotationCollection();
            Collection<ProgrammeUe> programmeUeCollectionOld = persistentProgrammeAcademique.getProgrammeUeCollection();
            Collection<ProgrammeUe> programmeUeCollectionNew = programmeAcademique.getProgrammeUeCollection();
            List<String> illegalOrphanMessages = null;
            for (VersionCalcul versionCalculCollectionOldVersionCalcul : versionCalculCollectionOld) {
                if (!versionCalculCollectionNew.contains(versionCalculCollectionOldVersionCalcul)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain VersionCalcul " + versionCalculCollectionOldVersionCalcul + " since its idProgramme field is not nullable.");
                }
            }
            for (ProgrammeUe programmeUeCollectionOldProgrammeUe : programmeUeCollectionOld) {
                if (!programmeUeCollectionNew.contains(programmeUeCollectionOldProgrammeUe)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ProgrammeUe " + programmeUeCollectionOldProgrammeUe + " since its idProgramme field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idAnneeNew != null) {
                idAnneeNew = em.getReference(idAnneeNew.getClass(), idAnneeNew.getIdAnnee());
                programmeAcademique.setIdAnnee(idAnneeNew);
            }
            if (idClasseNew != null) {
                idClasseNew = em.getReference(idClasseNew.getClass(), idClasseNew.getIdClasse());
                programmeAcademique.setIdClasse(idClasseNew);
            }
            Collection<SessionEvaluation> attachedSessionEvaluationCollectionNew = new ArrayList<SessionEvaluation>();
            for (SessionEvaluation sessionEvaluationCollectionNewSessionEvaluationToAttach : sessionEvaluationCollectionNew) {
                sessionEvaluationCollectionNewSessionEvaluationToAttach = em.getReference(sessionEvaluationCollectionNewSessionEvaluationToAttach.getClass(), sessionEvaluationCollectionNewSessionEvaluationToAttach.getIdSession());
                attachedSessionEvaluationCollectionNew.add(sessionEvaluationCollectionNewSessionEvaluationToAttach);
            }
            sessionEvaluationCollectionNew = attachedSessionEvaluationCollectionNew;
            programmeAcademique.setSessionEvaluationCollection(sessionEvaluationCollectionNew);
            Collection<VersionCalcul> attachedVersionCalculCollectionNew = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionNewVersionCalculToAttach : versionCalculCollectionNew) {
                versionCalculCollectionNewVersionCalculToAttach = em.getReference(versionCalculCollectionNewVersionCalculToAttach.getClass(), versionCalculCollectionNewVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollectionNew.add(versionCalculCollectionNewVersionCalculToAttach);
            }
            versionCalculCollectionNew = attachedVersionCalculCollectionNew;
            programmeAcademique.setVersionCalculCollection(versionCalculCollectionNew);
            Collection<RegleValidation> attachedRegleValidationCollectionNew = new ArrayList<RegleValidation>();
            for (RegleValidation regleValidationCollectionNewRegleValidationToAttach : regleValidationCollectionNew) {
                regleValidationCollectionNewRegleValidationToAttach = em.getReference(regleValidationCollectionNewRegleValidationToAttach.getClass(), regleValidationCollectionNewRegleValidationToAttach.getIdRegleValidation());
                attachedRegleValidationCollectionNew.add(regleValidationCollectionNewRegleValidationToAttach);
            }
            regleValidationCollectionNew = attachedRegleValidationCollectionNew;
            programmeAcademique.setRegleValidationCollection(regleValidationCollectionNew);
            Collection<RegleNotation> attachedRegleNotationCollectionNew = new ArrayList<RegleNotation>();
            for (RegleNotation regleNotationCollectionNewRegleNotationToAttach : regleNotationCollectionNew) {
                regleNotationCollectionNewRegleNotationToAttach = em.getReference(regleNotationCollectionNewRegleNotationToAttach.getClass(), regleNotationCollectionNewRegleNotationToAttach.getIdRegleNotation());
                attachedRegleNotationCollectionNew.add(regleNotationCollectionNewRegleNotationToAttach);
            }
            regleNotationCollectionNew = attachedRegleNotationCollectionNew;
            programmeAcademique.setRegleNotationCollection(regleNotationCollectionNew);
            Collection<ProgrammeUe> attachedProgrammeUeCollectionNew = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionNewProgrammeUeToAttach : programmeUeCollectionNew) {
                programmeUeCollectionNewProgrammeUeToAttach = em.getReference(programmeUeCollectionNewProgrammeUeToAttach.getClass(), programmeUeCollectionNewProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollectionNew.add(programmeUeCollectionNewProgrammeUeToAttach);
            }
            programmeUeCollectionNew = attachedProgrammeUeCollectionNew;
            programmeAcademique.setProgrammeUeCollection(programmeUeCollectionNew);
            programmeAcademique = em.merge(programmeAcademique);
            if (idAnneeOld != null && !idAnneeOld.equals(idAnneeNew)) {
                idAnneeOld.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                idAnneeOld = em.merge(idAnneeOld);
            }
            if (idAnneeNew != null && !idAnneeNew.equals(idAnneeOld)) {
                idAnneeNew.getProgrammeAcademiqueCollection().add(programmeAcademique);
                idAnneeNew = em.merge(idAnneeNew);
            }
            if (idClasseOld != null && !idClasseOld.equals(idClasseNew)) {
                idClasseOld.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                idClasseOld = em.merge(idClasseOld);
            }
            if (idClasseNew != null && !idClasseNew.equals(idClasseOld)) {
                idClasseNew.getProgrammeAcademiqueCollection().add(programmeAcademique);
                idClasseNew = em.merge(idClasseNew);
            }
            for (SessionEvaluation sessionEvaluationCollectionOldSessionEvaluation : sessionEvaluationCollectionOld) {
                if (!sessionEvaluationCollectionNew.contains(sessionEvaluationCollectionOldSessionEvaluation)) {
                    sessionEvaluationCollectionOldSessionEvaluation.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                    sessionEvaluationCollectionOldSessionEvaluation = em.merge(sessionEvaluationCollectionOldSessionEvaluation);
                }
            }
            for (SessionEvaluation sessionEvaluationCollectionNewSessionEvaluation : sessionEvaluationCollectionNew) {
                if (!sessionEvaluationCollectionOld.contains(sessionEvaluationCollectionNewSessionEvaluation)) {
                    sessionEvaluationCollectionNewSessionEvaluation.getProgrammeAcademiqueCollection().add(programmeAcademique);
                    sessionEvaluationCollectionNewSessionEvaluation = em.merge(sessionEvaluationCollectionNewSessionEvaluation);
                }
            }
            for (VersionCalcul versionCalculCollectionNewVersionCalcul : versionCalculCollectionNew) {
                if (!versionCalculCollectionOld.contains(versionCalculCollectionNewVersionCalcul)) {
                    ProgrammeAcademique oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul = versionCalculCollectionNewVersionCalcul.getIdProgramme();
                    versionCalculCollectionNewVersionCalcul.setIdProgramme(programmeAcademique);
                    versionCalculCollectionNewVersionCalcul = em.merge(versionCalculCollectionNewVersionCalcul);
                    if (oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul != null && !oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul.equals(programmeAcademique)) {
                        oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionNewVersionCalcul);
                        oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul = em.merge(oldIdProgrammeOfVersionCalculCollectionNewVersionCalcul);
                    }
                }
            }
            for (RegleValidation regleValidationCollectionOldRegleValidation : regleValidationCollectionOld) {
                if (!regleValidationCollectionNew.contains(regleValidationCollectionOldRegleValidation)) {
                    regleValidationCollectionOldRegleValidation.setIdProgramme(null);
                    regleValidationCollectionOldRegleValidation = em.merge(regleValidationCollectionOldRegleValidation);
                }
            }
            for (RegleValidation regleValidationCollectionNewRegleValidation : regleValidationCollectionNew) {
                if (!regleValidationCollectionOld.contains(regleValidationCollectionNewRegleValidation)) {
                    ProgrammeAcademique oldIdProgrammeOfRegleValidationCollectionNewRegleValidation = regleValidationCollectionNewRegleValidation.getIdProgramme();
                    regleValidationCollectionNewRegleValidation.setIdProgramme(programmeAcademique);
                    regleValidationCollectionNewRegleValidation = em.merge(regleValidationCollectionNewRegleValidation);
                    if (oldIdProgrammeOfRegleValidationCollectionNewRegleValidation != null && !oldIdProgrammeOfRegleValidationCollectionNewRegleValidation.equals(programmeAcademique)) {
                        oldIdProgrammeOfRegleValidationCollectionNewRegleValidation.getRegleValidationCollection().remove(regleValidationCollectionNewRegleValidation);
                        oldIdProgrammeOfRegleValidationCollectionNewRegleValidation = em.merge(oldIdProgrammeOfRegleValidationCollectionNewRegleValidation);
                    }
                }
            }
            for (RegleNotation regleNotationCollectionOldRegleNotation : regleNotationCollectionOld) {
                if (!regleNotationCollectionNew.contains(regleNotationCollectionOldRegleNotation)) {
                    regleNotationCollectionOldRegleNotation.setIdProgramme(null);
                    regleNotationCollectionOldRegleNotation = em.merge(regleNotationCollectionOldRegleNotation);
                }
            }
            for (RegleNotation regleNotationCollectionNewRegleNotation : regleNotationCollectionNew) {
                if (!regleNotationCollectionOld.contains(regleNotationCollectionNewRegleNotation)) {
                    ProgrammeAcademique oldIdProgrammeOfRegleNotationCollectionNewRegleNotation = regleNotationCollectionNewRegleNotation.getIdProgramme();
                    regleNotationCollectionNewRegleNotation.setIdProgramme(programmeAcademique);
                    regleNotationCollectionNewRegleNotation = em.merge(regleNotationCollectionNewRegleNotation);
                    if (oldIdProgrammeOfRegleNotationCollectionNewRegleNotation != null && !oldIdProgrammeOfRegleNotationCollectionNewRegleNotation.equals(programmeAcademique)) {
                        oldIdProgrammeOfRegleNotationCollectionNewRegleNotation.getRegleNotationCollection().remove(regleNotationCollectionNewRegleNotation);
                        oldIdProgrammeOfRegleNotationCollectionNewRegleNotation = em.merge(oldIdProgrammeOfRegleNotationCollectionNewRegleNotation);
                    }
                }
            }
            for (ProgrammeUe programmeUeCollectionNewProgrammeUe : programmeUeCollectionNew) {
                if (!programmeUeCollectionOld.contains(programmeUeCollectionNewProgrammeUe)) {
                    ProgrammeAcademique oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe = programmeUeCollectionNewProgrammeUe.getIdProgramme();
                    programmeUeCollectionNewProgrammeUe.setIdProgramme(programmeAcademique);
                    programmeUeCollectionNewProgrammeUe = em.merge(programmeUeCollectionNewProgrammeUe);
                    if (oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe != null && !oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe.equals(programmeAcademique)) {
                        oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionNewProgrammeUe);
                        oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe = em.merge(oldIdProgrammeOfProgrammeUeCollectionNewProgrammeUe);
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
                Long id = programmeAcademique.getIdProgramme();
                if (findProgrammeAcademique(id) == null) {
                    throw new NonexistentEntityException("The programmeAcademique with id " + id + " no longer exists.");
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
            ProgrammeAcademique programmeAcademique;
            try {
                programmeAcademique = em.getReference(ProgrammeAcademique.class, id);
                programmeAcademique.getIdProgramme();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The programmeAcademique with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<VersionCalcul> versionCalculCollectionOrphanCheck = programmeAcademique.getVersionCalculCollection();
            for (VersionCalcul versionCalculCollectionOrphanCheckVersionCalcul : versionCalculCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This ProgrammeAcademique (" + programmeAcademique + ") cannot be destroyed since the VersionCalcul " + versionCalculCollectionOrphanCheckVersionCalcul + " in its versionCalculCollection field has a non-nullable idProgramme field.");
            }
            Collection<ProgrammeUe> programmeUeCollectionOrphanCheck = programmeAcademique.getProgrammeUeCollection();
            for (ProgrammeUe programmeUeCollectionOrphanCheckProgrammeUe : programmeUeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This ProgrammeAcademique (" + programmeAcademique + ") cannot be destroyed since the ProgrammeUe " + programmeUeCollectionOrphanCheckProgrammeUe + " in its programmeUeCollection field has a non-nullable idProgramme field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            AnneeAcademique idAnnee = programmeAcademique.getIdAnnee();
            if (idAnnee != null) {
                idAnnee.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                idAnnee = em.merge(idAnnee);
            }
            Classe idClasse = programmeAcademique.getIdClasse();
            if (idClasse != null) {
                idClasse.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                idClasse = em.merge(idClasse);
            }
            Collection<SessionEvaluation> sessionEvaluationCollection = programmeAcademique.getSessionEvaluationCollection();
            for (SessionEvaluation sessionEvaluationCollectionSessionEvaluation : sessionEvaluationCollection) {
                sessionEvaluationCollectionSessionEvaluation.getProgrammeAcademiqueCollection().remove(programmeAcademique);
                sessionEvaluationCollectionSessionEvaluation = em.merge(sessionEvaluationCollectionSessionEvaluation);
            }
            Collection<RegleValidation> regleValidationCollection = programmeAcademique.getRegleValidationCollection();
            for (RegleValidation regleValidationCollectionRegleValidation : regleValidationCollection) {
                regleValidationCollectionRegleValidation.setIdProgramme(null);
                regleValidationCollectionRegleValidation = em.merge(regleValidationCollectionRegleValidation);
            }
            Collection<RegleNotation> regleNotationCollection = programmeAcademique.getRegleNotationCollection();
            for (RegleNotation regleNotationCollectionRegleNotation : regleNotationCollection) {
                regleNotationCollectionRegleNotation.setIdProgramme(null);
                regleNotationCollectionRegleNotation = em.merge(regleNotationCollectionRegleNotation);
            }
            em.remove(programmeAcademique);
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

    public List<ProgrammeAcademique> findProgrammeAcademiqueEntities() {
        return findProgrammeAcademiqueEntities(true, -1, -1);
    }

    public List<ProgrammeAcademique> findProgrammeAcademiqueEntities(int maxResults, int firstResult) {
        return findProgrammeAcademiqueEntities(false, maxResults, firstResult);
    }

    private List<ProgrammeAcademique> findProgrammeAcademiqueEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(ProgrammeAcademique.class));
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

    public ProgrammeAcademique findProgrammeAcademique(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(ProgrammeAcademique.class, id);
        } finally {
            em.close();
        }
    }

    public int getProgrammeAcademiqueCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<ProgrammeAcademique> rt = cq.from(ProgrammeAcademique.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
