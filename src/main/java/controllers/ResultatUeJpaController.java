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
import com.mycompany.myexam.test.ProgrammeUe;
import com.mycompany.myexam.test.ResultatUe;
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
public class ResultatUeJpaController implements Serializable {

    public ResultatUeJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(ResultatUe resultatUe) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ProgrammeUe idProgrammeUe = resultatUe.getIdProgrammeUe();
            if (idProgrammeUe != null) {
                idProgrammeUe = em.getReference(idProgrammeUe.getClass(), idProgrammeUe.getIdProgrammeUe());
                resultatUe.setIdProgrammeUe(idProgrammeUe);
            }
            VersionCalcul idVersionCalcul = resultatUe.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul = em.getReference(idVersionCalcul.getClass(), idVersionCalcul.getIdVersionCalcul());
                resultatUe.setIdVersionCalcul(idVersionCalcul);
            }
            em.persist(resultatUe);
            if (idProgrammeUe != null) {
                idProgrammeUe.getResultatUeCollection().add(resultatUe);
                idProgrammeUe = em.merge(idProgrammeUe);
            }
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatUeCollection().add(resultatUe);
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

    public void edit(ResultatUe resultatUe) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ResultatUe persistentResultatUe = em.find(ResultatUe.class, resultatUe.getIdResultatUe());
            ProgrammeUe idProgrammeUeOld = persistentResultatUe.getIdProgrammeUe();
            ProgrammeUe idProgrammeUeNew = resultatUe.getIdProgrammeUe();
            VersionCalcul idVersionCalculOld = persistentResultatUe.getIdVersionCalcul();
            VersionCalcul idVersionCalculNew = resultatUe.getIdVersionCalcul();
            if (idProgrammeUeNew != null) {
                idProgrammeUeNew = em.getReference(idProgrammeUeNew.getClass(), idProgrammeUeNew.getIdProgrammeUe());
                resultatUe.setIdProgrammeUe(idProgrammeUeNew);
            }
            if (idVersionCalculNew != null) {
                idVersionCalculNew = em.getReference(idVersionCalculNew.getClass(), idVersionCalculNew.getIdVersionCalcul());
                resultatUe.setIdVersionCalcul(idVersionCalculNew);
            }
            resultatUe = em.merge(resultatUe);
            if (idProgrammeUeOld != null && !idProgrammeUeOld.equals(idProgrammeUeNew)) {
                idProgrammeUeOld.getResultatUeCollection().remove(resultatUe);
                idProgrammeUeOld = em.merge(idProgrammeUeOld);
            }
            if (idProgrammeUeNew != null && !idProgrammeUeNew.equals(idProgrammeUeOld)) {
                idProgrammeUeNew.getResultatUeCollection().add(resultatUe);
                idProgrammeUeNew = em.merge(idProgrammeUeNew);
            }
            if (idVersionCalculOld != null && !idVersionCalculOld.equals(idVersionCalculNew)) {
                idVersionCalculOld.getResultatUeCollection().remove(resultatUe);
                idVersionCalculOld = em.merge(idVersionCalculOld);
            }
            if (idVersionCalculNew != null && !idVersionCalculNew.equals(idVersionCalculOld)) {
                idVersionCalculNew.getResultatUeCollection().add(resultatUe);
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
                Long id = resultatUe.getIdResultatUe();
                if (findResultatUe(id) == null) {
                    throw new NonexistentEntityException("The resultatUe with id " + id + " no longer exists.");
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
            ResultatUe resultatUe;
            try {
                resultatUe = em.getReference(ResultatUe.class, id);
                resultatUe.getIdResultatUe();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The resultatUe with id " + id + " no longer exists.", enfe);
            }
            ProgrammeUe idProgrammeUe = resultatUe.getIdProgrammeUe();
            if (idProgrammeUe != null) {
                idProgrammeUe.getResultatUeCollection().remove(resultatUe);
                idProgrammeUe = em.merge(idProgrammeUe);
            }
            VersionCalcul idVersionCalcul = resultatUe.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatUeCollection().remove(resultatUe);
                idVersionCalcul = em.merge(idVersionCalcul);
            }
            em.remove(resultatUe);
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

    public List<ResultatUe> findResultatUeEntities() {
        return findResultatUeEntities(true, -1, -1);
    }

    public List<ResultatUe> findResultatUeEntities(int maxResults, int firstResult) {
        return findResultatUeEntities(false, maxResults, firstResult);
    }

    private List<ResultatUe> findResultatUeEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(ResultatUe.class));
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

    public ResultatUe findResultatUe(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(ResultatUe.class, id);
        } finally {
            em.close();
        }
    }

    public int getResultatUeCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<ResultatUe> rt = cq.from(ResultatUe.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
