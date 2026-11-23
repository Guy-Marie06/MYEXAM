/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.VVersionsCalculCourantes;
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
public class VVersionsCalculCourantesJpaController implements Serializable {

    public VVersionsCalculCourantesJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(VVersionsCalculCourantes VVersionsCalculCourantes) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            em.persist(VVersionsCalculCourantes);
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

    public void edit(VVersionsCalculCourantes VVersionsCalculCourantes) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            VVersionsCalculCourantes = em.merge(VVersionsCalculCourantes);
            utx.commit();
        } catch (Exception ex) {
            try {
                utx.rollback();
            } catch (Exception re) {
                throw new RollbackFailureException("An error occurred attempting to roll back the transaction.", re);
            }
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                BigInteger id = VVersionsCalculCourantes.getIdVersionCalcul();
                if (findVVersionsCalculCourantes(id) == null) {
                    throw new NonexistentEntityException("The vVersionsCalculCourantes with id " + id + " no longer exists.");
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
            VVersionsCalculCourantes VVersionsCalculCourantes;
            try {
                VVersionsCalculCourantes = em.getReference(VVersionsCalculCourantes.class, id);
                VVersionsCalculCourantes.getIdVersionCalcul();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The VVersionsCalculCourantes with id " + id + " no longer exists.", enfe);
            }
            em.remove(VVersionsCalculCourantes);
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

    public List<VVersionsCalculCourantes> findVVersionsCalculCourantesEntities() {
        return findVVersionsCalculCourantesEntities(true, -1, -1);
    }

    public List<VVersionsCalculCourantes> findVVersionsCalculCourantesEntities(int maxResults, int firstResult) {
        return findVVersionsCalculCourantesEntities(false, maxResults, firstResult);
    }

    private List<VVersionsCalculCourantes> findVVersionsCalculCourantesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(VVersionsCalculCourantes.class));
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

    public VVersionsCalculCourantes findVVersionsCalculCourantes(BigInteger id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(VVersionsCalculCourantes.class, id);
        } finally {
            em.close();
        }
    }

    public int getVVersionsCalculCourantesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<VVersionsCalculCourantes> rt = cq.from(VVersionsCalculCourantes.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
