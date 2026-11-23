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
import com.mycompany.myexam.test.Evaluation;
import com.mycompany.myexam.test.Salle;
import controllers.exceptions.IllegalOrphanException;
import controllers.exceptions.NonexistentEntityException;
import controllers.exceptions.RollbackFailureException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.transaction.UserTransaction;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class SalleJpaController implements Serializable {

    public SalleJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Salle salle) throws RollbackFailureException, Exception {
        if (salle.getEvaluationCollection() == null) {
            salle.setEvaluationCollection(new ArrayList<Evaluation>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = salle.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                salle.setIdEtablissement(idEtablissement);
            }
            Collection<Evaluation> attachedEvaluationCollection = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionEvaluationToAttach : salle.getEvaluationCollection()) {
                evaluationCollectionEvaluationToAttach = em.getReference(evaluationCollectionEvaluationToAttach.getClass(), evaluationCollectionEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollection.add(evaluationCollectionEvaluationToAttach);
            }
            salle.setEvaluationCollection(attachedEvaluationCollection);
            em.persist(salle);
            if (idEtablissement != null) {
                idEtablissement.getSalleCollection().add(salle);
                idEtablissement = em.merge(idEtablissement);
            }
            for (Evaluation evaluationCollectionEvaluation : salle.getEvaluationCollection()) {
                Salle oldIdSalleOfEvaluationCollectionEvaluation = evaluationCollectionEvaluation.getIdSalle();
                evaluationCollectionEvaluation.setIdSalle(salle);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
                if (oldIdSalleOfEvaluationCollectionEvaluation != null) {
                    oldIdSalleOfEvaluationCollectionEvaluation.getEvaluationCollection().remove(evaluationCollectionEvaluation);
                    oldIdSalleOfEvaluationCollectionEvaluation = em.merge(oldIdSalleOfEvaluationCollectionEvaluation);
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

    public void edit(Salle salle) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Salle persistentSalle = em.find(Salle.class, salle.getIdSalle());
            Etablissement idEtablissementOld = persistentSalle.getIdEtablissement();
            Etablissement idEtablissementNew = salle.getIdEtablissement();
            Collection<Evaluation> evaluationCollectionOld = persistentSalle.getEvaluationCollection();
            Collection<Evaluation> evaluationCollectionNew = salle.getEvaluationCollection();
            List<String> illegalOrphanMessages = null;
            for (Evaluation evaluationCollectionOldEvaluation : evaluationCollectionOld) {
                if (!evaluationCollectionNew.contains(evaluationCollectionOldEvaluation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Evaluation " + evaluationCollectionOldEvaluation + " since its idSalle field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                salle.setIdEtablissement(idEtablissementNew);
            }
            Collection<Evaluation> attachedEvaluationCollectionNew = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionNewEvaluationToAttach : evaluationCollectionNew) {
                evaluationCollectionNewEvaluationToAttach = em.getReference(evaluationCollectionNewEvaluationToAttach.getClass(), evaluationCollectionNewEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollectionNew.add(evaluationCollectionNewEvaluationToAttach);
            }
            evaluationCollectionNew = attachedEvaluationCollectionNew;
            salle.setEvaluationCollection(evaluationCollectionNew);
            salle = em.merge(salle);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getSalleCollection().remove(salle);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getSalleCollection().add(salle);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (Evaluation evaluationCollectionNewEvaluation : evaluationCollectionNew) {
                if (!evaluationCollectionOld.contains(evaluationCollectionNewEvaluation)) {
                    Salle oldIdSalleOfEvaluationCollectionNewEvaluation = evaluationCollectionNewEvaluation.getIdSalle();
                    evaluationCollectionNewEvaluation.setIdSalle(salle);
                    evaluationCollectionNewEvaluation = em.merge(evaluationCollectionNewEvaluation);
                    if (oldIdSalleOfEvaluationCollectionNewEvaluation != null && !oldIdSalleOfEvaluationCollectionNewEvaluation.equals(salle)) {
                        oldIdSalleOfEvaluationCollectionNewEvaluation.getEvaluationCollection().remove(evaluationCollectionNewEvaluation);
                        oldIdSalleOfEvaluationCollectionNewEvaluation = em.merge(oldIdSalleOfEvaluationCollectionNewEvaluation);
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
                Long id = salle.getIdSalle();
                if (findSalle(id) == null) {
                    throw new NonexistentEntityException("The salle with id " + id + " no longer exists.");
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
            Salle salle;
            try {
                salle = em.getReference(Salle.class, id);
                salle.getIdSalle();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The salle with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Evaluation> evaluationCollectionOrphanCheck = salle.getEvaluationCollection();
            for (Evaluation evaluationCollectionOrphanCheckEvaluation : evaluationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Salle (" + salle + ") cannot be destroyed since the Evaluation " + evaluationCollectionOrphanCheckEvaluation + " in its evaluationCollection field has a non-nullable idSalle field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = salle.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getSalleCollection().remove(salle);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(salle);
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

    public List<Salle> findSalleEntities() {
        return findSalleEntities(true, -1, -1);
    }

    public List<Salle> findSalleEntities(int maxResults, int firstResult) {
        return findSalleEntities(false, maxResults, firstResult);
    }

    private List<Salle> findSalleEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Salle.class));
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

    public Salle findSalle(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Salle.class, id);
        } finally {
            em.close();
        }
    }

    public int getSalleCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Salle> rt = cq.from(Salle.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
