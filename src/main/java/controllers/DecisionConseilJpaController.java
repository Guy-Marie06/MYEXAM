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
import com.mycompany.myexam.test.DecisionConseil;
import com.mycompany.myexam.test.Inscription;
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
public class DecisionConseilJpaController implements Serializable {

    public DecisionConseilJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DecisionConseil decisionConseil) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Conseil idConseil = decisionConseil.getIdConseil();
            if (idConseil != null) {
                idConseil = em.getReference(idConseil.getClass(), idConseil.getIdConseil());
                decisionConseil.setIdConseil(idConseil);
            }
            Inscription idInscription = decisionConseil.getIdInscription();
            if (idInscription != null) {
                idInscription = em.getReference(idInscription.getClass(), idInscription.getIdInscription());
                decisionConseil.setIdInscription(idInscription);
            }
            em.persist(decisionConseil);
            if (idConseil != null) {
                idConseil.getDecisionConseilCollection().add(decisionConseil);
                idConseil = em.merge(idConseil);
            }
            if (idInscription != null) {
                idInscription.getDecisionConseilCollection().add(decisionConseil);
                idInscription = em.merge(idInscription);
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

    public void edit(DecisionConseil decisionConseil) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            DecisionConseil persistentDecisionConseil = em.find(DecisionConseil.class, decisionConseil.getIdDecision());
            Conseil idConseilOld = persistentDecisionConseil.getIdConseil();
            Conseil idConseilNew = decisionConseil.getIdConseil();
            Inscription idInscriptionOld = persistentDecisionConseil.getIdInscription();
            Inscription idInscriptionNew = decisionConseil.getIdInscription();
            if (idConseilNew != null) {
                idConseilNew = em.getReference(idConseilNew.getClass(), idConseilNew.getIdConseil());
                decisionConseil.setIdConseil(idConseilNew);
            }
            if (idInscriptionNew != null) {
                idInscriptionNew = em.getReference(idInscriptionNew.getClass(), idInscriptionNew.getIdInscription());
                decisionConseil.setIdInscription(idInscriptionNew);
            }
            decisionConseil = em.merge(decisionConseil);
            if (idConseilOld != null && !idConseilOld.equals(idConseilNew)) {
                idConseilOld.getDecisionConseilCollection().remove(decisionConseil);
                idConseilOld = em.merge(idConseilOld);
            }
            if (idConseilNew != null && !idConseilNew.equals(idConseilOld)) {
                idConseilNew.getDecisionConseilCollection().add(decisionConseil);
                idConseilNew = em.merge(idConseilNew);
            }
            if (idInscriptionOld != null && !idInscriptionOld.equals(idInscriptionNew)) {
                idInscriptionOld.getDecisionConseilCollection().remove(decisionConseil);
                idInscriptionOld = em.merge(idInscriptionOld);
            }
            if (idInscriptionNew != null && !idInscriptionNew.equals(idInscriptionOld)) {
                idInscriptionNew.getDecisionConseilCollection().add(decisionConseil);
                idInscriptionNew = em.merge(idInscriptionNew);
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
                Long id = decisionConseil.getIdDecision();
                if (findDecisionConseil(id) == null) {
                    throw new NonexistentEntityException("The decisionConseil with id " + id + " no longer exists.");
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
            DecisionConseil decisionConseil;
            try {
                decisionConseil = em.getReference(DecisionConseil.class, id);
                decisionConseil.getIdDecision();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The decisionConseil with id " + id + " no longer exists.", enfe);
            }
            Conseil idConseil = decisionConseil.getIdConseil();
            if (idConseil != null) {
                idConseil.getDecisionConseilCollection().remove(decisionConseil);
                idConseil = em.merge(idConseil);
            }
            Inscription idInscription = decisionConseil.getIdInscription();
            if (idInscription != null) {
                idInscription.getDecisionConseilCollection().remove(decisionConseil);
                idInscription = em.merge(idInscription);
            }
            em.remove(decisionConseil);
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

    public List<DecisionConseil> findDecisionConseilEntities() {
        return findDecisionConseilEntities(true, -1, -1);
    }

    public List<DecisionConseil> findDecisionConseilEntities(int maxResults, int firstResult) {
        return findDecisionConseilEntities(false, maxResults, firstResult);
    }

    private List<DecisionConseil> findDecisionConseilEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(DecisionConseil.class));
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

    public DecisionConseil findDecisionConseil(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DecisionConseil.class, id);
        } finally {
            em.close();
        }
    }

    public int getDecisionConseilCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<DecisionConseil> rt = cq.from(DecisionConseil.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
