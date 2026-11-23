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
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.ProgrammeAcademique;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.Evaluation;
import com.mycompany.myexam.test.SessionEvaluation;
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
public class SessionEvaluationJpaController implements Serializable {

    public SessionEvaluationJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(SessionEvaluation sessionEvaluation) throws RollbackFailureException, Exception {
        if (sessionEvaluation.getProgrammeAcademiqueCollection() == null) {
            sessionEvaluation.setProgrammeAcademiqueCollection(new ArrayList<ProgrammeAcademique>());
        }
        if (sessionEvaluation.getEvaluationCollection() == null) {
            sessionEvaluation.setEvaluationCollection(new ArrayList<Evaluation>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = sessionEvaluation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                sessionEvaluation.setIdEtablissement(idEtablissement);
            }
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollection = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademiqueToAttach : sessionEvaluation.getProgrammeAcademiqueCollection()) {
                programmeAcademiqueCollectionProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollection.add(programmeAcademiqueCollectionProgrammeAcademiqueToAttach);
            }
            sessionEvaluation.setProgrammeAcademiqueCollection(attachedProgrammeAcademiqueCollection);
            Collection<Evaluation> attachedEvaluationCollection = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionEvaluationToAttach : sessionEvaluation.getEvaluationCollection()) {
                evaluationCollectionEvaluationToAttach = em.getReference(evaluationCollectionEvaluationToAttach.getClass(), evaluationCollectionEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollection.add(evaluationCollectionEvaluationToAttach);
            }
            sessionEvaluation.setEvaluationCollection(attachedEvaluationCollection);
            em.persist(sessionEvaluation);
            if (idEtablissement != null) {
                idEtablissement.getSessionEvaluationCollection().add(sessionEvaluation);
                idEtablissement = em.merge(idEtablissement);
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademique : sessionEvaluation.getProgrammeAcademiqueCollection()) {
                programmeAcademiqueCollectionProgrammeAcademique.getSessionEvaluationCollection().add(sessionEvaluation);
                programmeAcademiqueCollectionProgrammeAcademique = em.merge(programmeAcademiqueCollectionProgrammeAcademique);
            }
            for (Evaluation evaluationCollectionEvaluation : sessionEvaluation.getEvaluationCollection()) {
                SessionEvaluation oldIdSessionOfEvaluationCollectionEvaluation = evaluationCollectionEvaluation.getIdSession();
                evaluationCollectionEvaluation.setIdSession(sessionEvaluation);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
                if (oldIdSessionOfEvaluationCollectionEvaluation != null) {
                    oldIdSessionOfEvaluationCollectionEvaluation.getEvaluationCollection().remove(evaluationCollectionEvaluation);
                    oldIdSessionOfEvaluationCollectionEvaluation = em.merge(oldIdSessionOfEvaluationCollectionEvaluation);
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

    public void edit(SessionEvaluation sessionEvaluation) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            SessionEvaluation persistentSessionEvaluation = em.find(SessionEvaluation.class, sessionEvaluation.getIdSession());
            Etablissement idEtablissementOld = persistentSessionEvaluation.getIdEtablissement();
            Etablissement idEtablissementNew = sessionEvaluation.getIdEtablissement();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionOld = persistentSessionEvaluation.getProgrammeAcademiqueCollection();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionNew = sessionEvaluation.getProgrammeAcademiqueCollection();
            Collection<Evaluation> evaluationCollectionOld = persistentSessionEvaluation.getEvaluationCollection();
            Collection<Evaluation> evaluationCollectionNew = sessionEvaluation.getEvaluationCollection();
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                sessionEvaluation.setIdEtablissement(idEtablissementNew);
            }
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollectionNew = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach : programmeAcademiqueCollectionNew) {
                programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollectionNew.add(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach);
            }
            programmeAcademiqueCollectionNew = attachedProgrammeAcademiqueCollectionNew;
            sessionEvaluation.setProgrammeAcademiqueCollection(programmeAcademiqueCollectionNew);
            Collection<Evaluation> attachedEvaluationCollectionNew = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionNewEvaluationToAttach : evaluationCollectionNew) {
                evaluationCollectionNewEvaluationToAttach = em.getReference(evaluationCollectionNewEvaluationToAttach.getClass(), evaluationCollectionNewEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollectionNew.add(evaluationCollectionNewEvaluationToAttach);
            }
            evaluationCollectionNew = attachedEvaluationCollectionNew;
            sessionEvaluation.setEvaluationCollection(evaluationCollectionNew);
            sessionEvaluation = em.merge(sessionEvaluation);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getSessionEvaluationCollection().remove(sessionEvaluation);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getSessionEvaluationCollection().add(sessionEvaluation);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionOldProgrammeAcademique : programmeAcademiqueCollectionOld) {
                if (!programmeAcademiqueCollectionNew.contains(programmeAcademiqueCollectionOldProgrammeAcademique)) {
                    programmeAcademiqueCollectionOldProgrammeAcademique.getSessionEvaluationCollection().remove(sessionEvaluation);
                    programmeAcademiqueCollectionOldProgrammeAcademique = em.merge(programmeAcademiqueCollectionOldProgrammeAcademique);
                }
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademique : programmeAcademiqueCollectionNew) {
                if (!programmeAcademiqueCollectionOld.contains(programmeAcademiqueCollectionNewProgrammeAcademique)) {
                    programmeAcademiqueCollectionNewProgrammeAcademique.getSessionEvaluationCollection().add(sessionEvaluation);
                    programmeAcademiqueCollectionNewProgrammeAcademique = em.merge(programmeAcademiqueCollectionNewProgrammeAcademique);
                }
            }
            for (Evaluation evaluationCollectionOldEvaluation : evaluationCollectionOld) {
                if (!evaluationCollectionNew.contains(evaluationCollectionOldEvaluation)) {
                    evaluationCollectionOldEvaluation.setIdSession(null);
                    evaluationCollectionOldEvaluation = em.merge(evaluationCollectionOldEvaluation);
                }
            }
            for (Evaluation evaluationCollectionNewEvaluation : evaluationCollectionNew) {
                if (!evaluationCollectionOld.contains(evaluationCollectionNewEvaluation)) {
                    SessionEvaluation oldIdSessionOfEvaluationCollectionNewEvaluation = evaluationCollectionNewEvaluation.getIdSession();
                    evaluationCollectionNewEvaluation.setIdSession(sessionEvaluation);
                    evaluationCollectionNewEvaluation = em.merge(evaluationCollectionNewEvaluation);
                    if (oldIdSessionOfEvaluationCollectionNewEvaluation != null && !oldIdSessionOfEvaluationCollectionNewEvaluation.equals(sessionEvaluation)) {
                        oldIdSessionOfEvaluationCollectionNewEvaluation.getEvaluationCollection().remove(evaluationCollectionNewEvaluation);
                        oldIdSessionOfEvaluationCollectionNewEvaluation = em.merge(oldIdSessionOfEvaluationCollectionNewEvaluation);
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
                Long id = sessionEvaluation.getIdSession();
                if (findSessionEvaluation(id) == null) {
                    throw new NonexistentEntityException("The sessionEvaluation with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Long id) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            SessionEvaluation sessionEvaluation;
            try {
                sessionEvaluation = em.getReference(SessionEvaluation.class, id);
                sessionEvaluation.getIdSession();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The sessionEvaluation with id " + id + " no longer exists.", enfe);
            }
            Etablissement idEtablissement = sessionEvaluation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getSessionEvaluationCollection().remove(sessionEvaluation);
                idEtablissement = em.merge(idEtablissement);
            }
            Collection<ProgrammeAcademique> programmeAcademiqueCollection = sessionEvaluation.getProgrammeAcademiqueCollection();
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademique : programmeAcademiqueCollection) {
                programmeAcademiqueCollectionProgrammeAcademique.getSessionEvaluationCollection().remove(sessionEvaluation);
                programmeAcademiqueCollectionProgrammeAcademique = em.merge(programmeAcademiqueCollectionProgrammeAcademique);
            }
            Collection<Evaluation> evaluationCollection = sessionEvaluation.getEvaluationCollection();
            for (Evaluation evaluationCollectionEvaluation : evaluationCollection) {
                evaluationCollectionEvaluation.setIdSession(null);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
            }
            em.remove(sessionEvaluation);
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

    public List<SessionEvaluation> findSessionEvaluationEntities() {
        return findSessionEvaluationEntities(true, -1, -1);
    }

    public List<SessionEvaluation> findSessionEvaluationEntities(int maxResults, int firstResult) {
        return findSessionEvaluationEntities(false, maxResults, firstResult);
    }

    private List<SessionEvaluation> findSessionEvaluationEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(SessionEvaluation.class));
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

    public SessionEvaluation findSessionEvaluation(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(SessionEvaluation.class, id);
        } finally {
            em.close();
        }
    }

    public int getSessionEvaluationCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<SessionEvaluation> rt = cq.from(SessionEvaluation.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
