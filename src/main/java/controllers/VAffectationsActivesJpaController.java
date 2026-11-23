/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.VAffectationsActives;
import controllers.exceptions.NonexistentEntityException;
import controllers.exceptions.RollbackFailureException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.UserTransaction;
import java.math.BigInteger;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class VAffectationsActivesJpaController implements Serializable {

    public VAffectationsActivesJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(VAffectationsActives VAffectationsActives) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            em.persist(VAffectationsActives);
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

    public void edit(VAffectationsActives VAffectationsActives) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            VAffectationsActives = em.merge(VAffectationsActives);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                BigInteger id = VAffectationsActives.getIdAffectation();
                if (findVAffectationsActives(id) == null) {
                    throw new NonexistentEntityException("The vAffectationsActives with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(BigInteger id) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            VAffectationsActives VAffectationsActives;
            try {
                VAffectationsActives = em.getReference(VAffectationsActives.class, id);
                VAffectationsActives.getIdAffectation();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The VAffectationsActives with id " + id + " no longer exists.", enfe);
            }
            em.remove(VAffectationsActives);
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

    public List<VAffectationsActives> findVAffectationsActivesEntities() {
        return findVAffectationsActivesEntities(true, -1, -1);
    }

    public List<VAffectationsActives> findVAffectationsActivesEntities(int maxResults, int firstResult) {
        return findVAffectationsActivesEntities(false, maxResults, firstResult);
    }

    private List<VAffectationsActives> findVAffectationsActivesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(VAffectationsActives.class));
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

    public VAffectationsActives findVAffectationsActives(BigInteger id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(VAffectationsActives.class, id);
        } finally {
            em.close();
        }
    }

    public int getVAffectationsActivesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<VAffectationsActives> rt = cq.from(VAffectationsActives.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
