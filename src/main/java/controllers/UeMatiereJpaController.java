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
import com.mycompany.myexam.test.Matiere;
import com.mycompany.myexam.test.ProgrammeUe;
import com.mycompany.myexam.test.Evaluation;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.ResultatMatiere;
import com.mycompany.myexam.test.AffectationEnseignant;
import com.mycompany.myexam.test.UeMatiere;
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
public class UeMatiereJpaController implements Serializable {

    public UeMatiereJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(UeMatiere ueMatiere) throws RollbackFailureException, Exception {
        if (ueMatiere.getEvaluationCollection() == null) {
            ueMatiere.setEvaluationCollection(new ArrayList<Evaluation>());
        }
        if (ueMatiere.getResultatMatiereCollection() == null) {
            ueMatiere.setResultatMatiereCollection(new ArrayList<ResultatMatiere>());
        }
        if (ueMatiere.getAffectationEnseignantCollection() == null) {
            ueMatiere.setAffectationEnseignantCollection(new ArrayList<AffectationEnseignant>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Matiere idMatiere = ueMatiere.getIdMatiere();
            if (idMatiere != null) {
                idMatiere = em.getReference(idMatiere.getClass(), idMatiere.getIdMatiere());
                ueMatiere.setIdMatiere(idMatiere);
            }
            ProgrammeUe idProgrammeUe = ueMatiere.getIdProgrammeUe();
            if (idProgrammeUe != null) {
                idProgrammeUe = em.getReference(idProgrammeUe.getClass(), idProgrammeUe.getIdProgrammeUe());
                ueMatiere.setIdProgrammeUe(idProgrammeUe);
            }
            Collection<Evaluation> attachedEvaluationCollection = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionEvaluationToAttach : ueMatiere.getEvaluationCollection()) {
                evaluationCollectionEvaluationToAttach = em.getReference(evaluationCollectionEvaluationToAttach.getClass(), evaluationCollectionEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollection.add(evaluationCollectionEvaluationToAttach);
            }
            ueMatiere.setEvaluationCollection(attachedEvaluationCollection);
            Collection<ResultatMatiere> attachedResultatMatiereCollection = new ArrayList<ResultatMatiere>();
            for (ResultatMatiere resultatMatiereCollectionResultatMatiereToAttach : ueMatiere.getResultatMatiereCollection()) {
                resultatMatiereCollectionResultatMatiereToAttach = em.getReference(resultatMatiereCollectionResultatMatiereToAttach.getClass(), resultatMatiereCollectionResultatMatiereToAttach.getIdResultatMatiere());
                attachedResultatMatiereCollection.add(resultatMatiereCollectionResultatMatiereToAttach);
            }
            ueMatiere.setResultatMatiereCollection(attachedResultatMatiereCollection);
            Collection<AffectationEnseignant> attachedAffectationEnseignantCollection = new ArrayList<AffectationEnseignant>();
            for (AffectationEnseignant affectationEnseignantCollectionAffectationEnseignantToAttach : ueMatiere.getAffectationEnseignantCollection()) {
                affectationEnseignantCollectionAffectationEnseignantToAttach = em.getReference(affectationEnseignantCollectionAffectationEnseignantToAttach.getClass(), affectationEnseignantCollectionAffectationEnseignantToAttach.getIdAffectation());
                attachedAffectationEnseignantCollection.add(affectationEnseignantCollectionAffectationEnseignantToAttach);
            }
            ueMatiere.setAffectationEnseignantCollection(attachedAffectationEnseignantCollection);
            em.persist(ueMatiere);
            if (idMatiere != null) {
                idMatiere.getUeMatiereCollection().add(ueMatiere);
                idMatiere = em.merge(idMatiere);
            }
            if (idProgrammeUe != null) {
                idProgrammeUe.getUeMatiereCollection().add(ueMatiere);
                idProgrammeUe = em.merge(idProgrammeUe);
            }
            for (Evaluation evaluationCollectionEvaluation : ueMatiere.getEvaluationCollection()) {
                UeMatiere oldIdUeMatiereOfEvaluationCollectionEvaluation = evaluationCollectionEvaluation.getIdUeMatiere();
                evaluationCollectionEvaluation.setIdUeMatiere(ueMatiere);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
                if (oldIdUeMatiereOfEvaluationCollectionEvaluation != null) {
                    oldIdUeMatiereOfEvaluationCollectionEvaluation.getEvaluationCollection().remove(evaluationCollectionEvaluation);
                    oldIdUeMatiereOfEvaluationCollectionEvaluation = em.merge(oldIdUeMatiereOfEvaluationCollectionEvaluation);
                }
            }
            for (ResultatMatiere resultatMatiereCollectionResultatMatiere : ueMatiere.getResultatMatiereCollection()) {
                UeMatiere oldIdUeMatiereOfResultatMatiereCollectionResultatMatiere = resultatMatiereCollectionResultatMatiere.getIdUeMatiere();
                resultatMatiereCollectionResultatMatiere.setIdUeMatiere(ueMatiere);
                resultatMatiereCollectionResultatMatiere = em.merge(resultatMatiereCollectionResultatMatiere);
                if (oldIdUeMatiereOfResultatMatiereCollectionResultatMatiere != null) {
                    oldIdUeMatiereOfResultatMatiereCollectionResultatMatiere.getResultatMatiereCollection().remove(resultatMatiereCollectionResultatMatiere);
                    oldIdUeMatiereOfResultatMatiereCollectionResultatMatiere = em.merge(oldIdUeMatiereOfResultatMatiereCollectionResultatMatiere);
                }
            }
            for (AffectationEnseignant affectationEnseignantCollectionAffectationEnseignant : ueMatiere.getAffectationEnseignantCollection()) {
                UeMatiere oldIdUeMatiereOfAffectationEnseignantCollectionAffectationEnseignant = affectationEnseignantCollectionAffectationEnseignant.getIdUeMatiere();
                affectationEnseignantCollectionAffectationEnseignant.setIdUeMatiere(ueMatiere);
                affectationEnseignantCollectionAffectationEnseignant = em.merge(affectationEnseignantCollectionAffectationEnseignant);
                if (oldIdUeMatiereOfAffectationEnseignantCollectionAffectationEnseignant != null) {
                    oldIdUeMatiereOfAffectationEnseignantCollectionAffectationEnseignant.getAffectationEnseignantCollection().remove(affectationEnseignantCollectionAffectationEnseignant);
                    oldIdUeMatiereOfAffectationEnseignantCollectionAffectationEnseignant = em.merge(oldIdUeMatiereOfAffectationEnseignantCollectionAffectationEnseignant);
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

    public void edit(UeMatiere ueMatiere) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            UeMatiere persistentUeMatiere = em.find(UeMatiere.class, ueMatiere.getIdUeMatiere());
            Matiere idMatiereOld = persistentUeMatiere.getIdMatiere();
            Matiere idMatiereNew = ueMatiere.getIdMatiere();
            ProgrammeUe idProgrammeUeOld = persistentUeMatiere.getIdProgrammeUe();
            ProgrammeUe idProgrammeUeNew = ueMatiere.getIdProgrammeUe();
            Collection<Evaluation> evaluationCollectionOld = persistentUeMatiere.getEvaluationCollection();
            Collection<Evaluation> evaluationCollectionNew = ueMatiere.getEvaluationCollection();
            Collection<ResultatMatiere> resultatMatiereCollectionOld = persistentUeMatiere.getResultatMatiereCollection();
            Collection<ResultatMatiere> resultatMatiereCollectionNew = ueMatiere.getResultatMatiereCollection();
            Collection<AffectationEnseignant> affectationEnseignantCollectionOld = persistentUeMatiere.getAffectationEnseignantCollection();
            Collection<AffectationEnseignant> affectationEnseignantCollectionNew = ueMatiere.getAffectationEnseignantCollection();
            List<String> illegalOrphanMessages = null;
            for (Evaluation evaluationCollectionOldEvaluation : evaluationCollectionOld) {
                if (!evaluationCollectionNew.contains(evaluationCollectionOldEvaluation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Evaluation " + evaluationCollectionOldEvaluation + " since its idUeMatiere field is not nullable.");
                }
            }
            for (ResultatMatiere resultatMatiereCollectionOldResultatMatiere : resultatMatiereCollectionOld) {
                if (!resultatMatiereCollectionNew.contains(resultatMatiereCollectionOldResultatMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatMatiere " + resultatMatiereCollectionOldResultatMatiere + " since its idUeMatiere field is not nullable.");
                }
            }
            for (AffectationEnseignant affectationEnseignantCollectionOldAffectationEnseignant : affectationEnseignantCollectionOld) {
                if (!affectationEnseignantCollectionNew.contains(affectationEnseignantCollectionOldAffectationEnseignant)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain AffectationEnseignant " + affectationEnseignantCollectionOldAffectationEnseignant + " since its idUeMatiere field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idMatiereNew != null) {
                idMatiereNew = em.getReference(idMatiereNew.getClass(), idMatiereNew.getIdMatiere());
                ueMatiere.setIdMatiere(idMatiereNew);
            }
            if (idProgrammeUeNew != null) {
                idProgrammeUeNew = em.getReference(idProgrammeUeNew.getClass(), idProgrammeUeNew.getIdProgrammeUe());
                ueMatiere.setIdProgrammeUe(idProgrammeUeNew);
            }
            Collection<Evaluation> attachedEvaluationCollectionNew = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionNewEvaluationToAttach : evaluationCollectionNew) {
                evaluationCollectionNewEvaluationToAttach = em.getReference(evaluationCollectionNewEvaluationToAttach.getClass(), evaluationCollectionNewEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollectionNew.add(evaluationCollectionNewEvaluationToAttach);
            }
            evaluationCollectionNew = attachedEvaluationCollectionNew;
            ueMatiere.setEvaluationCollection(evaluationCollectionNew);
            Collection<ResultatMatiere> attachedResultatMatiereCollectionNew = new ArrayList<ResultatMatiere>();
            for (ResultatMatiere resultatMatiereCollectionNewResultatMatiereToAttach : resultatMatiereCollectionNew) {
                resultatMatiereCollectionNewResultatMatiereToAttach = em.getReference(resultatMatiereCollectionNewResultatMatiereToAttach.getClass(), resultatMatiereCollectionNewResultatMatiereToAttach.getIdResultatMatiere());
                attachedResultatMatiereCollectionNew.add(resultatMatiereCollectionNewResultatMatiereToAttach);
            }
            resultatMatiereCollectionNew = attachedResultatMatiereCollectionNew;
            ueMatiere.setResultatMatiereCollection(resultatMatiereCollectionNew);
            Collection<AffectationEnseignant> attachedAffectationEnseignantCollectionNew = new ArrayList<AffectationEnseignant>();
            for (AffectationEnseignant affectationEnseignantCollectionNewAffectationEnseignantToAttach : affectationEnseignantCollectionNew) {
                affectationEnseignantCollectionNewAffectationEnseignantToAttach = em.getReference(affectationEnseignantCollectionNewAffectationEnseignantToAttach.getClass(), affectationEnseignantCollectionNewAffectationEnseignantToAttach.getIdAffectation());
                attachedAffectationEnseignantCollectionNew.add(affectationEnseignantCollectionNewAffectationEnseignantToAttach);
            }
            affectationEnseignantCollectionNew = attachedAffectationEnseignantCollectionNew;
            ueMatiere.setAffectationEnseignantCollection(affectationEnseignantCollectionNew);
            ueMatiere = em.merge(ueMatiere);
            if (idMatiereOld != null && !idMatiereOld.equals(idMatiereNew)) {
                idMatiereOld.getUeMatiereCollection().remove(ueMatiere);
                idMatiereOld = em.merge(idMatiereOld);
            }
            if (idMatiereNew != null && !idMatiereNew.equals(idMatiereOld)) {
                idMatiereNew.getUeMatiereCollection().add(ueMatiere);
                idMatiereNew = em.merge(idMatiereNew);
            }
            if (idProgrammeUeOld != null && !idProgrammeUeOld.equals(idProgrammeUeNew)) {
                idProgrammeUeOld.getUeMatiereCollection().remove(ueMatiere);
                idProgrammeUeOld = em.merge(idProgrammeUeOld);
            }
            if (idProgrammeUeNew != null && !idProgrammeUeNew.equals(idProgrammeUeOld)) {
                idProgrammeUeNew.getUeMatiereCollection().add(ueMatiere);
                idProgrammeUeNew = em.merge(idProgrammeUeNew);
            }
            for (Evaluation evaluationCollectionNewEvaluation : evaluationCollectionNew) {
                if (!evaluationCollectionOld.contains(evaluationCollectionNewEvaluation)) {
                    UeMatiere oldIdUeMatiereOfEvaluationCollectionNewEvaluation = evaluationCollectionNewEvaluation.getIdUeMatiere();
                    evaluationCollectionNewEvaluation.setIdUeMatiere(ueMatiere);
                    evaluationCollectionNewEvaluation = em.merge(evaluationCollectionNewEvaluation);
                    if (oldIdUeMatiereOfEvaluationCollectionNewEvaluation != null && !oldIdUeMatiereOfEvaluationCollectionNewEvaluation.equals(ueMatiere)) {
                        oldIdUeMatiereOfEvaluationCollectionNewEvaluation.getEvaluationCollection().remove(evaluationCollectionNewEvaluation);
                        oldIdUeMatiereOfEvaluationCollectionNewEvaluation = em.merge(oldIdUeMatiereOfEvaluationCollectionNewEvaluation);
                    }
                }
            }
            for (ResultatMatiere resultatMatiereCollectionNewResultatMatiere : resultatMatiereCollectionNew) {
                if (!resultatMatiereCollectionOld.contains(resultatMatiereCollectionNewResultatMatiere)) {
                    UeMatiere oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere = resultatMatiereCollectionNewResultatMatiere.getIdUeMatiere();
                    resultatMatiereCollectionNewResultatMatiere.setIdUeMatiere(ueMatiere);
                    resultatMatiereCollectionNewResultatMatiere = em.merge(resultatMatiereCollectionNewResultatMatiere);
                    if (oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere != null && !oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere.equals(ueMatiere)) {
                        oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere.getResultatMatiereCollection().remove(resultatMatiereCollectionNewResultatMatiere);
                        oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere = em.merge(oldIdUeMatiereOfResultatMatiereCollectionNewResultatMatiere);
                    }
                }
            }
            for (AffectationEnseignant affectationEnseignantCollectionNewAffectationEnseignant : affectationEnseignantCollectionNew) {
                if (!affectationEnseignantCollectionOld.contains(affectationEnseignantCollectionNewAffectationEnseignant)) {
                    UeMatiere oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant = affectationEnseignantCollectionNewAffectationEnseignant.getIdUeMatiere();
                    affectationEnseignantCollectionNewAffectationEnseignant.setIdUeMatiere(ueMatiere);
                    affectationEnseignantCollectionNewAffectationEnseignant = em.merge(affectationEnseignantCollectionNewAffectationEnseignant);
                    if (oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant != null && !oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant.equals(ueMatiere)) {
                        oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant.getAffectationEnseignantCollection().remove(affectationEnseignantCollectionNewAffectationEnseignant);
                        oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant = em.merge(oldIdUeMatiereOfAffectationEnseignantCollectionNewAffectationEnseignant);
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
                Long id = ueMatiere.getIdUeMatiere();
                if (findUeMatiere(id) == null) {
                    throw new NonexistentEntityException("The ueMatiere with id " + id + " no longer exists.");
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
            UeMatiere ueMatiere;
            try {
                ueMatiere = em.getReference(UeMatiere.class, id);
                ueMatiere.getIdUeMatiere();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The ueMatiere with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Evaluation> evaluationCollectionOrphanCheck = ueMatiere.getEvaluationCollection();
            for (Evaluation evaluationCollectionOrphanCheckEvaluation : evaluationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This UeMatiere (" + ueMatiere + ") cannot be destroyed since the Evaluation " + evaluationCollectionOrphanCheckEvaluation + " in its evaluationCollection field has a non-nullable idUeMatiere field.");
            }
            Collection<ResultatMatiere> resultatMatiereCollectionOrphanCheck = ueMatiere.getResultatMatiereCollection();
            for (ResultatMatiere resultatMatiereCollectionOrphanCheckResultatMatiere : resultatMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This UeMatiere (" + ueMatiere + ") cannot be destroyed since the ResultatMatiere " + resultatMatiereCollectionOrphanCheckResultatMatiere + " in its resultatMatiereCollection field has a non-nullable idUeMatiere field.");
            }
            Collection<AffectationEnseignant> affectationEnseignantCollectionOrphanCheck = ueMatiere.getAffectationEnseignantCollection();
            for (AffectationEnseignant affectationEnseignantCollectionOrphanCheckAffectationEnseignant : affectationEnseignantCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This UeMatiere (" + ueMatiere + ") cannot be destroyed since the AffectationEnseignant " + affectationEnseignantCollectionOrphanCheckAffectationEnseignant + " in its affectationEnseignantCollection field has a non-nullable idUeMatiere field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Matiere idMatiere = ueMatiere.getIdMatiere();
            if (idMatiere != null) {
                idMatiere.getUeMatiereCollection().remove(ueMatiere);
                idMatiere = em.merge(idMatiere);
            }
            ProgrammeUe idProgrammeUe = ueMatiere.getIdProgrammeUe();
            if (idProgrammeUe != null) {
                idProgrammeUe.getUeMatiereCollection().remove(ueMatiere);
                idProgrammeUe = em.merge(idProgrammeUe);
            }
            em.remove(ueMatiere);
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

    public List<UeMatiere> findUeMatiereEntities() {
        return findUeMatiereEntities(true, -1, -1);
    }

    public List<UeMatiere> findUeMatiereEntities(int maxResults, int firstResult) {
        return findUeMatiereEntities(false, maxResults, firstResult);
    }

    private List<UeMatiere> findUeMatiereEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(UeMatiere.class));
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

    public UeMatiere findUeMatiere(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(UeMatiere.class, id);
        } finally {
            em.close();
        }
    }

    public int getUeMatiereCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<UeMatiere> rt = cq.from(UeMatiere.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
