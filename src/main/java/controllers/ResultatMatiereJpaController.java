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
import com.mycompany.myexam.test.UeMatiere;
import com.mycompany.myexam.test.VersionCalcul;
import com.mycompany.myexam.test.DetailResultatMatiere;
import com.mycompany.myexam.test.ResultatMatiere;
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
public class ResultatMatiereJpaController implements Serializable {

    public ResultatMatiereJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(ResultatMatiere resultatMatiere) throws RollbackFailureException, Exception {
        if (resultatMatiere.getDetailResultatMatiereCollection() == null) {
            resultatMatiere.setDetailResultatMatiereCollection(new ArrayList<DetailResultatMatiere>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            UeMatiere idUeMatiere = resultatMatiere.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere = em.getReference(idUeMatiere.getClass(), idUeMatiere.getIdUeMatiere());
                resultatMatiere.setIdUeMatiere(idUeMatiere);
            }
            VersionCalcul idVersionCalcul = resultatMatiere.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul = em.getReference(idVersionCalcul.getClass(), idVersionCalcul.getIdVersionCalcul());
                resultatMatiere.setIdVersionCalcul(idVersionCalcul);
            }
            Collection<DetailResultatMatiere> attachedDetailResultatMatiereCollection = new ArrayList<DetailResultatMatiere>();
            for (DetailResultatMatiere detailResultatMatiereCollectionDetailResultatMatiereToAttach : resultatMatiere.getDetailResultatMatiereCollection()) {
                detailResultatMatiereCollectionDetailResultatMatiereToAttach = em.getReference(detailResultatMatiereCollectionDetailResultatMatiereToAttach.getClass(), detailResultatMatiereCollectionDetailResultatMatiereToAttach.getIdDetail());
                attachedDetailResultatMatiereCollection.add(detailResultatMatiereCollectionDetailResultatMatiereToAttach);
            }
            resultatMatiere.setDetailResultatMatiereCollection(attachedDetailResultatMatiereCollection);
            em.persist(resultatMatiere);
            if (idUeMatiere != null) {
                idUeMatiere.getResultatMatiereCollection().add(resultatMatiere);
                idUeMatiere = em.merge(idUeMatiere);
            }
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatMatiereCollection().add(resultatMatiere);
                idVersionCalcul = em.merge(idVersionCalcul);
            }
            for (DetailResultatMatiere detailResultatMatiereCollectionDetailResultatMatiere : resultatMatiere.getDetailResultatMatiereCollection()) {
                ResultatMatiere oldIdResultatMatiereOfDetailResultatMatiereCollectionDetailResultatMatiere = detailResultatMatiereCollectionDetailResultatMatiere.getIdResultatMatiere();
                detailResultatMatiereCollectionDetailResultatMatiere.setIdResultatMatiere(resultatMatiere);
                detailResultatMatiereCollectionDetailResultatMatiere = em.merge(detailResultatMatiereCollectionDetailResultatMatiere);
                if (oldIdResultatMatiereOfDetailResultatMatiereCollectionDetailResultatMatiere != null) {
                    oldIdResultatMatiereOfDetailResultatMatiereCollectionDetailResultatMatiere.getDetailResultatMatiereCollection().remove(detailResultatMatiereCollectionDetailResultatMatiere);
                    oldIdResultatMatiereOfDetailResultatMatiereCollectionDetailResultatMatiere = em.merge(oldIdResultatMatiereOfDetailResultatMatiereCollectionDetailResultatMatiere);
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

    public void edit(ResultatMatiere resultatMatiere) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ResultatMatiere persistentResultatMatiere = em.find(ResultatMatiere.class, resultatMatiere.getIdResultatMatiere());
            UeMatiere idUeMatiereOld = persistentResultatMatiere.getIdUeMatiere();
            UeMatiere idUeMatiereNew = resultatMatiere.getIdUeMatiere();
            VersionCalcul idVersionCalculOld = persistentResultatMatiere.getIdVersionCalcul();
            VersionCalcul idVersionCalculNew = resultatMatiere.getIdVersionCalcul();
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionOld = persistentResultatMatiere.getDetailResultatMatiereCollection();
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionNew = resultatMatiere.getDetailResultatMatiereCollection();
            List<String> illegalOrphanMessages = null;
            for (DetailResultatMatiere detailResultatMatiereCollectionOldDetailResultatMatiere : detailResultatMatiereCollectionOld) {
                if (!detailResultatMatiereCollectionNew.contains(detailResultatMatiereCollectionOldDetailResultatMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain DetailResultatMatiere " + detailResultatMatiereCollectionOldDetailResultatMatiere + " since its idResultatMatiere field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idUeMatiereNew != null) {
                idUeMatiereNew = em.getReference(idUeMatiereNew.getClass(), idUeMatiereNew.getIdUeMatiere());
                resultatMatiere.setIdUeMatiere(idUeMatiereNew);
            }
            if (idVersionCalculNew != null) {
                idVersionCalculNew = em.getReference(idVersionCalculNew.getClass(), idVersionCalculNew.getIdVersionCalcul());
                resultatMatiere.setIdVersionCalcul(idVersionCalculNew);
            }
            Collection<DetailResultatMatiere> attachedDetailResultatMatiereCollectionNew = new ArrayList<DetailResultatMatiere>();
            for (DetailResultatMatiere detailResultatMatiereCollectionNewDetailResultatMatiereToAttach : detailResultatMatiereCollectionNew) {
                detailResultatMatiereCollectionNewDetailResultatMatiereToAttach = em.getReference(detailResultatMatiereCollectionNewDetailResultatMatiereToAttach.getClass(), detailResultatMatiereCollectionNewDetailResultatMatiereToAttach.getIdDetail());
                attachedDetailResultatMatiereCollectionNew.add(detailResultatMatiereCollectionNewDetailResultatMatiereToAttach);
            }
            detailResultatMatiereCollectionNew = attachedDetailResultatMatiereCollectionNew;
            resultatMatiere.setDetailResultatMatiereCollection(detailResultatMatiereCollectionNew);
            resultatMatiere = em.merge(resultatMatiere);
            if (idUeMatiereOld != null && !idUeMatiereOld.equals(idUeMatiereNew)) {
                idUeMatiereOld.getResultatMatiereCollection().remove(resultatMatiere);
                idUeMatiereOld = em.merge(idUeMatiereOld);
            }
            if (idUeMatiereNew != null && !idUeMatiereNew.equals(idUeMatiereOld)) {
                idUeMatiereNew.getResultatMatiereCollection().add(resultatMatiere);
                idUeMatiereNew = em.merge(idUeMatiereNew);
            }
            if (idVersionCalculOld != null && !idVersionCalculOld.equals(idVersionCalculNew)) {
                idVersionCalculOld.getResultatMatiereCollection().remove(resultatMatiere);
                idVersionCalculOld = em.merge(idVersionCalculOld);
            }
            if (idVersionCalculNew != null && !idVersionCalculNew.equals(idVersionCalculOld)) {
                idVersionCalculNew.getResultatMatiereCollection().add(resultatMatiere);
                idVersionCalculNew = em.merge(idVersionCalculNew);
            }
            for (DetailResultatMatiere detailResultatMatiereCollectionNewDetailResultatMatiere : detailResultatMatiereCollectionNew) {
                if (!detailResultatMatiereCollectionOld.contains(detailResultatMatiereCollectionNewDetailResultatMatiere)) {
                    ResultatMatiere oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere = detailResultatMatiereCollectionNewDetailResultatMatiere.getIdResultatMatiere();
                    detailResultatMatiereCollectionNewDetailResultatMatiere.setIdResultatMatiere(resultatMatiere);
                    detailResultatMatiereCollectionNewDetailResultatMatiere = em.merge(detailResultatMatiereCollectionNewDetailResultatMatiere);
                    if (oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere != null && !oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere.equals(resultatMatiere)) {
                        oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere.getDetailResultatMatiereCollection().remove(detailResultatMatiereCollectionNewDetailResultatMatiere);
                        oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere = em.merge(oldIdResultatMatiereOfDetailResultatMatiereCollectionNewDetailResultatMatiere);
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
                Long id = resultatMatiere.getIdResultatMatiere();
                if (findResultatMatiere(id) == null) {
                    throw new NonexistentEntityException("The resultatMatiere with id " + id + " no longer exists.");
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
            ResultatMatiere resultatMatiere;
            try {
                resultatMatiere = em.getReference(ResultatMatiere.class, id);
                resultatMatiere.getIdResultatMatiere();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The resultatMatiere with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionOrphanCheck = resultatMatiere.getDetailResultatMatiereCollection();
            for (DetailResultatMatiere detailResultatMatiereCollectionOrphanCheckDetailResultatMatiere : detailResultatMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This ResultatMatiere (" + resultatMatiere + ") cannot be destroyed since the DetailResultatMatiere " + detailResultatMatiereCollectionOrphanCheckDetailResultatMatiere + " in its detailResultatMatiereCollection field has a non-nullable idResultatMatiere field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            UeMatiere idUeMatiere = resultatMatiere.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere.getResultatMatiereCollection().remove(resultatMatiere);
                idUeMatiere = em.merge(idUeMatiere);
            }
            VersionCalcul idVersionCalcul = resultatMatiere.getIdVersionCalcul();
            if (idVersionCalcul != null) {
                idVersionCalcul.getResultatMatiereCollection().remove(resultatMatiere);
                idVersionCalcul = em.merge(idVersionCalcul);
            }
            em.remove(resultatMatiere);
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

    public List<ResultatMatiere> findResultatMatiereEntities() {
        return findResultatMatiereEntities(true, -1, -1);
    }

    public List<ResultatMatiere> findResultatMatiereEntities(int maxResults, int firstResult) {
        return findResultatMatiereEntities(false, maxResults, firstResult);
    }

    private List<ResultatMatiere> findResultatMatiereEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(ResultatMatiere.class));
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

    public ResultatMatiere findResultatMatiere(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(ResultatMatiere.class, id);
        } finally {
            em.close();
        }
    }

    public int getResultatMatiereCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<ResultatMatiere> rt = cq.from(ResultatMatiere.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
