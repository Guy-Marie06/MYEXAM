/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.DetailResultatMatiere;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Note;
import com.mycompany.myexam.test.ResultatMatiere;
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
public class DetailResultatMatiereJpaController implements Serializable {

    public DetailResultatMatiereJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(DetailResultatMatiere detailResultatMatiere) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Note idNote = detailResultatMatiere.getIdNote();
            if (idNote != null) {
                idNote = em.getReference(idNote.getClass(), idNote.getIdNote());
                detailResultatMatiere.setIdNote(idNote);
            }
            ResultatMatiere idResultatMatiere = detailResultatMatiere.getIdResultatMatiere();
            if (idResultatMatiere != null) {
                idResultatMatiere = em.getReference(idResultatMatiere.getClass(), idResultatMatiere.getIdResultatMatiere());
                detailResultatMatiere.setIdResultatMatiere(idResultatMatiere);
            }
            em.persist(detailResultatMatiere);
            if (idNote != null) {
                idNote.getDetailResultatMatiereCollection().add(detailResultatMatiere);
                idNote = em.merge(idNote);
            }
            if (idResultatMatiere != null) {
                idResultatMatiere.getDetailResultatMatiereCollection().add(detailResultatMatiere);
                idResultatMatiere = em.merge(idResultatMatiere);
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

    public void edit(DetailResultatMatiere detailResultatMatiere) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            DetailResultatMatiere persistentDetailResultatMatiere = em.find(DetailResultatMatiere.class, detailResultatMatiere.getIdDetail());
            Note idNoteOld = persistentDetailResultatMatiere.getIdNote();
            Note idNoteNew = detailResultatMatiere.getIdNote();
            ResultatMatiere idResultatMatiereOld = persistentDetailResultatMatiere.getIdResultatMatiere();
            ResultatMatiere idResultatMatiereNew = detailResultatMatiere.getIdResultatMatiere();
            if (idNoteNew != null) {
                idNoteNew = em.getReference(idNoteNew.getClass(), idNoteNew.getIdNote());
                detailResultatMatiere.setIdNote(idNoteNew);
            }
            if (idResultatMatiereNew != null) {
                idResultatMatiereNew = em.getReference(idResultatMatiereNew.getClass(), idResultatMatiereNew.getIdResultatMatiere());
                detailResultatMatiere.setIdResultatMatiere(idResultatMatiereNew);
            }
            detailResultatMatiere = em.merge(detailResultatMatiere);
            if (idNoteOld != null && !idNoteOld.equals(idNoteNew)) {
                idNoteOld.getDetailResultatMatiereCollection().remove(detailResultatMatiere);
                idNoteOld = em.merge(idNoteOld);
            }
            if (idNoteNew != null && !idNoteNew.equals(idNoteOld)) {
                idNoteNew.getDetailResultatMatiereCollection().add(detailResultatMatiere);
                idNoteNew = em.merge(idNoteNew);
            }
            if (idResultatMatiereOld != null && !idResultatMatiereOld.equals(idResultatMatiereNew)) {
                idResultatMatiereOld.getDetailResultatMatiereCollection().remove(detailResultatMatiere);
                idResultatMatiereOld = em.merge(idResultatMatiereOld);
            }
            if (idResultatMatiereNew != null && !idResultatMatiereNew.equals(idResultatMatiereOld)) {
                idResultatMatiereNew.getDetailResultatMatiereCollection().add(detailResultatMatiere);
                idResultatMatiereNew = em.merge(idResultatMatiereNew);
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
                Long id = detailResultatMatiere.getIdDetail();
                if (findDetailResultatMatiere(id) == null) {
                    throw new NonexistentEntityException("The detailResultatMatiere with id " + id + " no longer exists.");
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
            DetailResultatMatiere detailResultatMatiere;
            try {
                detailResultatMatiere = em.getReference(DetailResultatMatiere.class, id);
                detailResultatMatiere.getIdDetail();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The detailResultatMatiere with id " + id + " no longer exists.", enfe);
            }
            Note idNote = detailResultatMatiere.getIdNote();
            if (idNote != null) {
                idNote.getDetailResultatMatiereCollection().remove(detailResultatMatiere);
                idNote = em.merge(idNote);
            }
            ResultatMatiere idResultatMatiere = detailResultatMatiere.getIdResultatMatiere();
            if (idResultatMatiere != null) {
                idResultatMatiere.getDetailResultatMatiereCollection().remove(detailResultatMatiere);
                idResultatMatiere = em.merge(idResultatMatiere);
            }
            em.remove(detailResultatMatiere);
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

    public List<DetailResultatMatiere> findDetailResultatMatiereEntities() {
        return findDetailResultatMatiereEntities(true, -1, -1);
    }

    public List<DetailResultatMatiere> findDetailResultatMatiereEntities(int maxResults, int firstResult) {
        return findDetailResultatMatiereEntities(false, maxResults, firstResult);
    }

    private List<DetailResultatMatiere> findDetailResultatMatiereEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(DetailResultatMatiere.class));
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

    public DetailResultatMatiere findDetailResultatMatiere(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(DetailResultatMatiere.class, id);
        } finally {
            em.close();
        }
    }

    public int getDetailResultatMatiereCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<DetailResultatMatiere> rt = cq.from(DetailResultatMatiere.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
