/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.AffectationEnseignant;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Enseignant;
import com.mycompany.myexam.test.UeMatiere;
import com.mycompany.myexam.test.Evaluation;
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
public class AffectationEnseignantJpaController implements Serializable {

    public AffectationEnseignantJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(AffectationEnseignant affectationEnseignant) throws RollbackFailureException, Exception {
        if (affectationEnseignant.getEvaluationCollection() == null) {
            affectationEnseignant.setEvaluationCollection(new ArrayList<Evaluation>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Enseignant idEnseignant = affectationEnseignant.getIdEnseignant();
            if (idEnseignant != null) {
                idEnseignant = em.getReference(idEnseignant.getClass(), idEnseignant.getIdEnseignant());
                affectationEnseignant.setIdEnseignant(idEnseignant);
            }
            UeMatiere idUeMatiere = affectationEnseignant.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere = em.getReference(idUeMatiere.getClass(), idUeMatiere.getIdUeMatiere());
                affectationEnseignant.setIdUeMatiere(idUeMatiere);
            }
            Collection<Evaluation> attachedEvaluationCollection = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionEvaluationToAttach : affectationEnseignant.getEvaluationCollection()) {
                evaluationCollectionEvaluationToAttach = em.getReference(evaluationCollectionEvaluationToAttach.getClass(), evaluationCollectionEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollection.add(evaluationCollectionEvaluationToAttach);
            }
            affectationEnseignant.setEvaluationCollection(attachedEvaluationCollection);
            em.persist(affectationEnseignant);
            if (idEnseignant != null) {
                idEnseignant.getAffectationEnseignantCollection().add(affectationEnseignant);
                idEnseignant = em.merge(idEnseignant);
            }
            if (idUeMatiere != null) {
                idUeMatiere.getAffectationEnseignantCollection().add(affectationEnseignant);
                idUeMatiere = em.merge(idUeMatiere);
            }
            for (Evaluation evaluationCollectionEvaluation : affectationEnseignant.getEvaluationCollection()) {
                AffectationEnseignant oldIdAffectationOfEvaluationCollectionEvaluation = evaluationCollectionEvaluation.getIdAffectation();
                evaluationCollectionEvaluation.setIdAffectation(affectationEnseignant);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
                if (oldIdAffectationOfEvaluationCollectionEvaluation != null) {
                    oldIdAffectationOfEvaluationCollectionEvaluation.getEvaluationCollection().remove(evaluationCollectionEvaluation);
                    oldIdAffectationOfEvaluationCollectionEvaluation = em.merge(oldIdAffectationOfEvaluationCollectionEvaluation);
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

    public void edit(AffectationEnseignant affectationEnseignant) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AffectationEnseignant persistentAffectationEnseignant = em.find(AffectationEnseignant.class, affectationEnseignant.getIdAffectation());
            Enseignant idEnseignantOld = persistentAffectationEnseignant.getIdEnseignant();
            Enseignant idEnseignantNew = affectationEnseignant.getIdEnseignant();
            UeMatiere idUeMatiereOld = persistentAffectationEnseignant.getIdUeMatiere();
            UeMatiere idUeMatiereNew = affectationEnseignant.getIdUeMatiere();
            Collection<Evaluation> evaluationCollectionOld = persistentAffectationEnseignant.getEvaluationCollection();
            Collection<Evaluation> evaluationCollectionNew = affectationEnseignant.getEvaluationCollection();
            List<String> illegalOrphanMessages = null;
            for (Evaluation evaluationCollectionOldEvaluation : evaluationCollectionOld) {
                if (!evaluationCollectionNew.contains(evaluationCollectionOldEvaluation)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Evaluation " + evaluationCollectionOldEvaluation + " since its idAffectation field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEnseignantNew != null) {
                idEnseignantNew = em.getReference(idEnseignantNew.getClass(), idEnseignantNew.getIdEnseignant());
                affectationEnseignant.setIdEnseignant(idEnseignantNew);
            }
            if (idUeMatiereNew != null) {
                idUeMatiereNew = em.getReference(idUeMatiereNew.getClass(), idUeMatiereNew.getIdUeMatiere());
                affectationEnseignant.setIdUeMatiere(idUeMatiereNew);
            }
            Collection<Evaluation> attachedEvaluationCollectionNew = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionNewEvaluationToAttach : evaluationCollectionNew) {
                evaluationCollectionNewEvaluationToAttach = em.getReference(evaluationCollectionNewEvaluationToAttach.getClass(), evaluationCollectionNewEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollectionNew.add(evaluationCollectionNewEvaluationToAttach);
            }
            evaluationCollectionNew = attachedEvaluationCollectionNew;
            affectationEnseignant.setEvaluationCollection(evaluationCollectionNew);
            affectationEnseignant = em.merge(affectationEnseignant);
            if (idEnseignantOld != null && !idEnseignantOld.equals(idEnseignantNew)) {
                idEnseignantOld.getAffectationEnseignantCollection().remove(affectationEnseignant);
                idEnseignantOld = em.merge(idEnseignantOld);
            }
            if (idEnseignantNew != null && !idEnseignantNew.equals(idEnseignantOld)) {
                idEnseignantNew.getAffectationEnseignantCollection().add(affectationEnseignant);
                idEnseignantNew = em.merge(idEnseignantNew);
            }
            if (idUeMatiereOld != null && !idUeMatiereOld.equals(idUeMatiereNew)) {
                idUeMatiereOld.getAffectationEnseignantCollection().remove(affectationEnseignant);
                idUeMatiereOld = em.merge(idUeMatiereOld);
            }
            if (idUeMatiereNew != null && !idUeMatiereNew.equals(idUeMatiereOld)) {
                idUeMatiereNew.getAffectationEnseignantCollection().add(affectationEnseignant);
                idUeMatiereNew = em.merge(idUeMatiereNew);
            }
            for (Evaluation evaluationCollectionNewEvaluation : evaluationCollectionNew) {
                if (!evaluationCollectionOld.contains(evaluationCollectionNewEvaluation)) {
                    AffectationEnseignant oldIdAffectationOfEvaluationCollectionNewEvaluation = evaluationCollectionNewEvaluation.getIdAffectation();
                    evaluationCollectionNewEvaluation.setIdAffectation(affectationEnseignant);
                    evaluationCollectionNewEvaluation = em.merge(evaluationCollectionNewEvaluation);
                    if (oldIdAffectationOfEvaluationCollectionNewEvaluation != null && !oldIdAffectationOfEvaluationCollectionNewEvaluation.equals(affectationEnseignant)) {
                        oldIdAffectationOfEvaluationCollectionNewEvaluation.getEvaluationCollection().remove(evaluationCollectionNewEvaluation);
                        oldIdAffectationOfEvaluationCollectionNewEvaluation = em.merge(oldIdAffectationOfEvaluationCollectionNewEvaluation);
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
                Long id = affectationEnseignant.getIdAffectation();
                if (findAffectationEnseignant(id) == null) {
                    throw new NonexistentEntityException("The affectationEnseignant with id " + id + " no longer exists.");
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
            AffectationEnseignant affectationEnseignant;
            try {
                affectationEnseignant = em.getReference(AffectationEnseignant.class, id);
                affectationEnseignant.getIdAffectation();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The affectationEnseignant with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Evaluation> evaluationCollectionOrphanCheck = affectationEnseignant.getEvaluationCollection();
            for (Evaluation evaluationCollectionOrphanCheckEvaluation : evaluationCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This AffectationEnseignant (" + affectationEnseignant + ") cannot be destroyed since the Evaluation " + evaluationCollectionOrphanCheckEvaluation + " in its evaluationCollection field has a non-nullable idAffectation field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Enseignant idEnseignant = affectationEnseignant.getIdEnseignant();
            if (idEnseignant != null) {
                idEnseignant.getAffectationEnseignantCollection().remove(affectationEnseignant);
                idEnseignant = em.merge(idEnseignant);
            }
            UeMatiere idUeMatiere = affectationEnseignant.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere.getAffectationEnseignantCollection().remove(affectationEnseignant);
                idUeMatiere = em.merge(idUeMatiere);
            }
            em.remove(affectationEnseignant);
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

    public List<AffectationEnseignant> findAffectationEnseignantEntities() {
        return findAffectationEnseignantEntities(true, -1, -1);
    }

    public List<AffectationEnseignant> findAffectationEnseignantEntities(int maxResults, int firstResult) {
        return findAffectationEnseignantEntities(false, maxResults, firstResult);
    }

    private List<AffectationEnseignant> findAffectationEnseignantEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(AffectationEnseignant.class));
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

    public AffectationEnseignant findAffectationEnseignant(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(AffectationEnseignant.class, id);
        } finally {
            em.close();
        }
    }

    public int getAffectationEnseignantCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<AffectationEnseignant> rt = cq.from(AffectationEnseignant.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
