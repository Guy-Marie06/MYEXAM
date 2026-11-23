/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.Bulletin;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Inscription;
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
public class BulletinJpaController implements Serializable {

    public BulletinJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Bulletin bulletin) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Inscription idInscription = bulletin.getIdInscription();
            if (idInscription != null) {
                idInscription = em.getReference(idInscription.getClass(), idInscription.getIdInscription());
                bulletin.setIdInscription(idInscription);
            }
            Semestre idSemestre = bulletin.getIdSemestre();
            if (idSemestre != null) {
                idSemestre = em.getReference(idSemestre.getClass(), idSemestre.getIdSemestre());
                bulletin.setIdSemestre(idSemestre);
            }
            VersionCalcul idVersionCalcul = bulletin.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul = em.getReference(idVersionCalcul.getClass(), idVersionCalcul.getIdVersionCalcul());
                bulletin.setIdVersionCalcul(idVersionCalcul);
            }
            em.persist(bulletin);
            if (idInscription != null) {
                idInscription.getBulletinCollection().add(bulletin);
                idInscription = em.merge(idInscription);
            }
            if (idSemestre != null) {
                idSemestre.getBulletinCollection().add(bulletin);
                idSemestre = em.merge(idSemestre);
            }
            if (idVersionCalcul != null) {
                idVersionCalcul.getBulletinCollection().add(bulletin);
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

    public void edit(Bulletin bulletin) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Bulletin persistentBulletin = em.find(Bulletin.class, bulletin.getIdBulletin());
            Inscription idInscriptionOld = persistentBulletin.getIdInscription();
            Inscription idInscriptionNew = bulletin.getIdInscription();
            Semestre idSemestreOld = persistentBulletin.getIdSemestre();
            Semestre idSemestreNew = bulletin.getIdSemestre();
            VersionCalcul idVersionCalculOld = persistentBulletin.getIdVersionCalcul();
            VersionCalcul idVersionCalculNew = bulletin.getIdVersionCalcul();
            if (idInscriptionNew != null) {
                idInscriptionNew = em.getReference(idInscriptionNew.getClass(), idInscriptionNew.getIdInscription());
                bulletin.setIdInscription(idInscriptionNew);
            }
            if (idSemestreNew != null) {
                idSemestreNew = em.getReference(idSemestreNew.getClass(), idSemestreNew.getIdSemestre());
                bulletin.setIdSemestre(idSemestreNew);
            }
            if (idVersionCalculNew != null) {
                idVersionCalculNew = em.getReference(idVersionCalculNew.getClass(), idVersionCalculNew.getIdVersionCalcul());
                bulletin.setIdVersionCalcul(idVersionCalculNew);
            }
            bulletin = em.merge(bulletin);
            if (idInscriptionOld != null && !idInscriptionOld.equals(idInscriptionNew)) {
                idInscriptionOld.getBulletinCollection().remove(bulletin);
                idInscriptionOld = em.merge(idInscriptionOld);
            }
            if (idInscriptionNew != null && !idInscriptionNew.equals(idInscriptionOld)) {
                idInscriptionNew.getBulletinCollection().add(bulletin);
                idInscriptionNew = em.merge(idInscriptionNew);
            }
            if (idSemestreOld != null && !idSemestreOld.equals(idSemestreNew)) {
                idSemestreOld.getBulletinCollection().remove(bulletin);
                idSemestreOld = em.merge(idSemestreOld);
            }
            if (idSemestreNew != null && !idSemestreNew.equals(idSemestreOld)) {
                idSemestreNew.getBulletinCollection().add(bulletin);
                idSemestreNew = em.merge(idSemestreNew);
            }
            if (idVersionCalculOld != null && !idVersionCalculOld.equals(idVersionCalculNew)) {
                idVersionCalculOld.getBulletinCollection().remove(bulletin);
                idVersionCalculOld = em.merge(idVersionCalculOld);
            }
            if (idVersionCalculNew != null && !idVersionCalculNew.equals(idVersionCalculOld)) {
                idVersionCalculNew.getBulletinCollection().add(bulletin);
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
                Long id = bulletin.getIdBulletin();
                if (findBulletin(id) == null) {
                    throw new NonexistentEntityException("The bulletin with id " + id + " no longer exists.");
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
            Bulletin bulletin;
            try {
                bulletin = em.getReference(Bulletin.class, id);
                bulletin.getIdBulletin();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The bulletin with id " + id + " no longer exists.", enfe);
            }
            Inscription idInscription = bulletin.getIdInscription();
            if (idInscription != null) {
                idInscription.getBulletinCollection().remove(bulletin);
                idInscription = em.merge(idInscription);
            }
            Semestre idSemestre = bulletin.getIdSemestre();
            if (idSemestre != null) {
                idSemestre.getBulletinCollection().remove(bulletin);
                idSemestre = em.merge(idSemestre);
            }
            VersionCalcul idVersionCalcul = bulletin.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul.getBulletinCollection().remove(bulletin);
                idVersionCalcul = em.merge(idVersionCalcul);
            }
            em.remove(bulletin);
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

    public List<Bulletin> findBulletinEntities() {
        return findBulletinEntities(true, -1, -1);
    }

    public List<Bulletin> findBulletinEntities(int maxResults, int firstResult) {
        return findBulletinEntities(false, maxResults, firstResult);
    }

    private List<Bulletin> findBulletinEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Bulletin.class));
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

    public Bulletin findBulletin(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Bulletin.class, id);
        } finally {
            em.close();
        }
    }

    public int getBulletinCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Bulletin> rt = cq.from(Bulletin.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
