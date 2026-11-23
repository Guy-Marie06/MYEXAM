/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.ResultatSemestre;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Semestre;
import com.mycompany.myexam.test.VersionCalcul;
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
public class ResultatSemestreJpaController implements Serializable {

    public ResultatSemestreJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(ResultatSemestre resultatSemestre) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Semestre idSemestre = resultatSemestre.getIdSemestre();
            if (idSemestre != null) {
                idSemestre = em.getReference(idSemestre.getClass(), idSemestre.getIdSemestre());
                resultatSemestre.setIdSemestre(idSemestre);
            }
            VersionCalcul idVersionCalcul = resultatSemestre.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul = em.getReference(idVersionCalcul.getClass(), idVersionCalcul.getIdVersionCalcul());
                resultatSemestre.setIdVersionCalcul(idVersionCalcul);
            }
            em.persist(resultatSemestre);
            if (idSemestre != null) {
                idSemestre.getResultatSemestreCollection().add(resultatSemestre);
                idSemestre = em.merge(idSemestre);
            }
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatSemestreCollection().add(resultatSemestre);
                idVersionCalcul = em.merge(idVersionCalcul);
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

    public void edit(ResultatSemestre resultatSemestre) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ResultatSemestre persistentResultatSemestre = em.find(ResultatSemestre.class, resultatSemestre.getIdResultatSemestre());
            Semestre idSemestreOld = persistentResultatSemestre.getIdSemestre();
            Semestre idSemestreNew = resultatSemestre.getIdSemestre();
            VersionCalcul idVersionCalculOld = persistentResultatSemestre.getIdVersionCalcul();
            VersionCalcul idVersionCalculNew = resultatSemestre.getIdVersionCalcul();
            if (idSemestreNew != null) {
                idSemestreNew = em.getReference(idSemestreNew.getClass(), idSemestreNew.getIdSemestre());
                resultatSemestre.setIdSemestre(idSemestreNew);
            }
            if (idVersionCalculNew != null) {
                idVersionCalculNew = em.getReference(idVersionCalculNew.getClass(), idVersionCalculNew.getIdVersionCalcul());
                resultatSemestre.setIdVersionCalcul(idVersionCalculNew);
            }
            resultatSemestre = em.merge(resultatSemestre);
            if (idSemestreOld != null && !idSemestreOld.equals(idSemestreNew)) {
                idSemestreOld.getResultatSemestreCollection().remove(resultatSemestre);
                idSemestreOld = em.merge(idSemestreOld);
            }
            if (idSemestreNew != null && !idSemestreNew.equals(idSemestreOld)) {
                idSemestreNew.getResultatSemestreCollection().add(resultatSemestre);
                idSemestreNew = em.merge(idSemestreNew);
            }
            if (idVersionCalculOld != null && !idVersionCalculOld.equals(idVersionCalculNew)) {
                idVersionCalculOld.getResultatSemestreCollection().remove(resultatSemestre);
                idVersionCalculOld = em.merge(idVersionCalculOld);
            }
            if (idVersionCalculNew != null && !idVersionCalculNew.equals(idVersionCalculOld)) {
                idVersionCalculNew.getResultatSemestreCollection().add(resultatSemestre);
                idVersionCalculNew = em.merge(idVersionCalculNew);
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
                Long id = resultatSemestre.getIdResultatSemestre();
                if (findResultatSemestre(id) == null) {
                    throw new NonexistentEntityException("The resultatSemestre with id " + id + " no longer exists.");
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
            ResultatSemestre resultatSemestre;
            try {
                resultatSemestre = em.getReference(ResultatSemestre.class, id);
                resultatSemestre.getIdResultatSemestre();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The resultatSemestre with id " + id + " no longer exists.", enfe);
            }
            Semestre idSemestre = resultatSemestre.getIdSemestre();
            if (idSemestre != null) {
                idSemestre.getResultatSemestreCollection().remove(resultatSemestre);
                idSemestre = em.merge(idSemestre);
            }
            VersionCalcul idVersionCalcul = resultatSemestre.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatSemestreCollection().remove(resultatSemestre);
                idVersionCalcul = em.merge(idVersionCalcul);
            }
            em.remove(resultatSemestre);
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

    public List<ResultatSemestre> findResultatSemestreEntities() {
        return findResultatSemestreEntities(true, -1, -1);
    }

    public List<ResultatSemestre> findResultatSemestreEntities(int maxResults, int firstResult) {
        return findResultatSemestreEntities(false, maxResults, firstResult);
    }

    private List<ResultatSemestre> findResultatSemestreEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(ResultatSemestre.class));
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

    public ResultatSemestre findResultatSemestre(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(ResultatSemestre.class, id);
        } finally {
            em.close();
        }
    }

    public int getResultatSemestreCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<ResultatSemestre> rt = cq.from(ResultatSemestre.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
