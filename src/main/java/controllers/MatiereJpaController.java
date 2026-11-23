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
import com.mycompany.myexam.test.Matiere;
import com.mycompany.myexam.test.UeMatiere;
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
public class MatiereJpaController implements Serializable {

    public MatiereJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Matiere matiere) throws RollbackFailureException, Exception {
        if (matiere.getUeMatiereCollection() == null) {
            matiere.setUeMatiereCollection(new ArrayList<UeMatiere>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = matiere.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                matiere.setIdEtablissement(idEtablissement);
            }
            Collection<UeMatiere> attachedUeMatiereCollection = new ArrayList<UeMatiere>();
            for (UeMatiere ueMatiereCollectionUeMatiereToAttach : matiere.getUeMatiereCollection()) {
                ueMatiereCollectionUeMatiereToAttach = em.getReference(ueMatiereCollectionUeMatiereToAttach.getClass(), ueMatiereCollectionUeMatiereToAttach.getIdUeMatiere());
                attachedUeMatiereCollection.add(ueMatiereCollectionUeMatiereToAttach);
            }
            matiere.setUeMatiereCollection(attachedUeMatiereCollection);
            em.persist(matiere);
            if (idEtablissement != null) {
                idEtablissement.getMatiereCollection().add(matiere);
                idEtablissement = em.merge(idEtablissement);
            }
            for (UeMatiere ueMatiereCollectionUeMatiere : matiere.getUeMatiereCollection()) {
                Matiere oldIdMatiereOfUeMatiereCollectionUeMatiere = ueMatiereCollectionUeMatiere.getIdMatiere();
                ueMatiereCollectionUeMatiere.setIdMatiere(matiere);
                ueMatiereCollectionUeMatiere = em.merge(ueMatiereCollectionUeMatiere);
                if (oldIdMatiereOfUeMatiereCollectionUeMatiere != null) {
                    oldIdMatiereOfUeMatiereCollectionUeMatiere.getUeMatiereCollection().remove(ueMatiereCollectionUeMatiere);
                    oldIdMatiereOfUeMatiereCollectionUeMatiere = em.merge(oldIdMatiereOfUeMatiereCollectionUeMatiere);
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

    public void edit(Matiere matiere) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Matiere persistentMatiere = em.find(Matiere.class, matiere.getIdMatiere());
            Etablissement idEtablissementOld = persistentMatiere.getIdEtablissement();
            Etablissement idEtablissementNew = matiere.getIdEtablissement();
            Collection<UeMatiere> ueMatiereCollectionOld = persistentMatiere.getUeMatiereCollection();
            Collection<UeMatiere> ueMatiereCollectionNew = matiere.getUeMatiereCollection();
            List<String> illegalOrphanMessages = null;
            for (UeMatiere ueMatiereCollectionOldUeMatiere : ueMatiereCollectionOld) {
                if (!ueMatiereCollectionNew.contains(ueMatiereCollectionOldUeMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain UeMatiere " + ueMatiereCollectionOldUeMatiere + " since its idMatiere field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                matiere.setIdEtablissement(idEtablissementNew);
            }
            Collection<UeMatiere> attachedUeMatiereCollectionNew = new ArrayList<UeMatiere>();
            for (UeMatiere ueMatiereCollectionNewUeMatiereToAttach : ueMatiereCollectionNew) {
                ueMatiereCollectionNewUeMatiereToAttach = em.getReference(ueMatiereCollectionNewUeMatiereToAttach.getClass(), ueMatiereCollectionNewUeMatiereToAttach.getIdUeMatiere());
                attachedUeMatiereCollectionNew.add(ueMatiereCollectionNewUeMatiereToAttach);
            }
            ueMatiereCollectionNew = attachedUeMatiereCollectionNew;
            matiere.setUeMatiereCollection(ueMatiereCollectionNew);
            matiere = em.merge(matiere);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getMatiereCollection().remove(matiere);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getMatiereCollection().add(matiere);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (UeMatiere ueMatiereCollectionNewUeMatiere : ueMatiereCollectionNew) {
                if (!ueMatiereCollectionOld.contains(ueMatiereCollectionNewUeMatiere)) {
                    Matiere oldIdMatiereOfUeMatiereCollectionNewUeMatiere = ueMatiereCollectionNewUeMatiere.getIdMatiere();
                    ueMatiereCollectionNewUeMatiere.setIdMatiere(matiere);
                    ueMatiereCollectionNewUeMatiere = em.merge(ueMatiereCollectionNewUeMatiere);
                    if (oldIdMatiereOfUeMatiereCollectionNewUeMatiere != null && !oldIdMatiereOfUeMatiereCollectionNewUeMatiere.equals(matiere)) {
                        oldIdMatiereOfUeMatiereCollectionNewUeMatiere.getUeMatiereCollection().remove(ueMatiereCollectionNewUeMatiere);
                        oldIdMatiereOfUeMatiereCollectionNewUeMatiere = em.merge(oldIdMatiereOfUeMatiereCollectionNewUeMatiere);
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
                Long id = matiere.getIdMatiere();
                if (findMatiere(id) == null) {
                    throw new NonexistentEntityException("The matiere with id " + id + " no longer exists.");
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
            Matiere matiere;
            try {
                matiere = em.getReference(Matiere.class, id);
                matiere.getIdMatiere();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The matiere with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<UeMatiere> ueMatiereCollectionOrphanCheck = matiere.getUeMatiereCollection();
            for (UeMatiere ueMatiereCollectionOrphanCheckUeMatiere : ueMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Matiere (" + matiere + ") cannot be destroyed since the UeMatiere " + ueMatiereCollectionOrphanCheckUeMatiere + " in its ueMatiereCollection field has a non-nullable idMatiere field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = matiere.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getMatiereCollection().remove(matiere);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(matiere);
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

    public List<Matiere> findMatiereEntities() {
        return findMatiereEntities(true, -1, -1);
    }

    public List<Matiere> findMatiereEntities(int maxResults, int firstResult) {
        return findMatiereEntities(false, maxResults, firstResult);
    }

    private List<Matiere> findMatiereEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Matiere.class));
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

    public Matiere findMatiere(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Matiere.class, id);
        } finally {
            em.close();
        }
    }

    public int getMatiereCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Matiere> rt = cq.from(Matiere.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
