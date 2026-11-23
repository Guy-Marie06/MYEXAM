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
import com.mycompany.myexam.test.Utilisateur;
import com.mycompany.myexam.test.AffectationEnseignant;
import com.mycompany.myexam.test.Enseignant;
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
public class EnseignantJpaController implements Serializable {

    public EnseignantJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Enseignant enseignant) throws IllegalOrphanException, RollbackFailureException, Exception {
        if (enseignant.getAffectationEnseignantCollection() == null) {
            enseignant.setAffectationEnseignantCollection(new ArrayList<AffectationEnseignant>());
        }
        List<String> illegalOrphanMessages = null;
        Utilisateur idUtilisateurOrphanCheck = enseignant.getIdUtilisateur();
        if (idUtilisateurOrphanCheck != null) {
            Enseignant oldEnseignantOfIdUtilisateur = idUtilisateurOrphanCheck.getEnseignant();
            if (oldEnseignantOfIdUtilisateur != null) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("The Utilisateur " + idUtilisateurOrphanCheck + " already has an item of type Enseignant whose idUtilisateur column cannot be null. Please make another selection for the idUtilisateur field.");
            }
        }
        if (illegalOrphanMessages != null) {
            throw new IllegalOrphanException(illegalOrphanMessages);
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Utilisateur idUtilisateur = enseignant.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur = em.getReference(idUtilisateur.getClass(), idUtilisateur.getIdUtilisateur());
                enseignant.setIdUtilisateur(idUtilisateur);
            }
            Collection<AffectationEnseignant> attachedAffectationEnseignantCollection = new ArrayList<AffectationEnseignant>();
            for (AffectationEnseignant affectationEnseignantCollectionAffectationEnseignantToAttach : enseignant.getAffectationEnseignantCollection()) {
                affectationEnseignantCollectionAffectationEnseignantToAttach = em.getReference(affectationEnseignantCollectionAffectationEnseignantToAttach.getClass(), affectationEnseignantCollectionAffectationEnseignantToAttach.getIdAffectation());
                attachedAffectationEnseignantCollection.add(affectationEnseignantCollectionAffectationEnseignantToAttach);
            }
            enseignant.setAffectationEnseignantCollection(attachedAffectationEnseignantCollection);
            em.persist(enseignant);
            if (idUtilisateur != null) {
                idUtilisateur.setEnseignant(enseignant);
                idUtilisateur = em.merge(idUtilisateur);
            }
            for (AffectationEnseignant affectationEnseignantCollectionAffectationEnseignant : enseignant.getAffectationEnseignantCollection()) {
                Enseignant oldIdEnseignantOfAffectationEnseignantCollectionAffectationEnseignant = affectationEnseignantCollectionAffectationEnseignant.getIdEnseignant();
                affectationEnseignantCollectionAffectationEnseignant.setIdEnseignant(enseignant);
                affectationEnseignantCollectionAffectationEnseignant = em.merge(affectationEnseignantCollectionAffectationEnseignant);
                if (oldIdEnseignantOfAffectationEnseignantCollectionAffectationEnseignant != null) {
                    oldIdEnseignantOfAffectationEnseignantCollectionAffectationEnseignant.getAffectationEnseignantCollection().remove(affectationEnseignantCollectionAffectationEnseignant);
                    oldIdEnseignantOfAffectationEnseignantCollectionAffectationEnseignant = em.merge(oldIdEnseignantOfAffectationEnseignantCollectionAffectationEnseignant);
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

    public void edit(Enseignant enseignant) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Enseignant persistentEnseignant = em.find(Enseignant.class, enseignant.getIdEnseignant());
            Utilisateur idUtilisateurOld = persistentEnseignant.getIdUtilisateur();
            Utilisateur idUtilisateurNew = enseignant.getIdUtilisateur();
            Collection<AffectationEnseignant> affectationEnseignantCollectionOld = persistentEnseignant.getAffectationEnseignantCollection();
            Collection<AffectationEnseignant> affectationEnseignantCollectionNew = enseignant.getAffectationEnseignantCollection();
            List<String> illegalOrphanMessages = null;
            if (idUtilisateurNew != null && !idUtilisateurNew.equals(idUtilisateurOld)) {
                Enseignant oldEnseignantOfIdUtilisateur = idUtilisateurNew.getEnseignant();
                if (oldEnseignantOfIdUtilisateur != null) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("The Utilisateur " + idUtilisateurNew + " already has an item of type Enseignant whose idUtilisateur column cannot be null. Please make another selection for the idUtilisateur field.");
                }
            }
            for (AffectationEnseignant affectationEnseignantCollectionOldAffectationEnseignant : affectationEnseignantCollectionOld) {
                if (!affectationEnseignantCollectionNew.contains(affectationEnseignantCollectionOldAffectationEnseignant)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain AffectationEnseignant " + affectationEnseignantCollectionOldAffectationEnseignant + " since its idEnseignant field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idUtilisateurNew != null) {
                idUtilisateurNew = em.getReference(idUtilisateurNew.getClass(), idUtilisateurNew.getIdUtilisateur());
                enseignant.setIdUtilisateur(idUtilisateurNew);
            }
            Collection<AffectationEnseignant> attachedAffectationEnseignantCollectionNew = new ArrayList<AffectationEnseignant>();
            for (AffectationEnseignant affectationEnseignantCollectionNewAffectationEnseignantToAttach : affectationEnseignantCollectionNew) {
                affectationEnseignantCollectionNewAffectationEnseignantToAttach = em.getReference(affectationEnseignantCollectionNewAffectationEnseignantToAttach.getClass(), affectationEnseignantCollectionNewAffectationEnseignantToAttach.getIdAffectation());
                attachedAffectationEnseignantCollectionNew.add(affectationEnseignantCollectionNewAffectationEnseignantToAttach);
            }
            affectationEnseignantCollectionNew = attachedAffectationEnseignantCollectionNew;
            enseignant.setAffectationEnseignantCollection(affectationEnseignantCollectionNew);
            enseignant = em.merge(enseignant);
            if (idUtilisateurOld != null && !idUtilisateurOld.equals(idUtilisateurNew)) {
                idUtilisateurOld.setEnseignant(null);
                idUtilisateurOld = em.merge(idUtilisateurOld);
            }
            if (idUtilisateurNew != null && !idUtilisateurNew.equals(idUtilisateurOld)) {
                idUtilisateurNew.setEnseignant(enseignant);
                idUtilisateurNew = em.merge(idUtilisateurNew);
            }
            for (AffectationEnseignant affectationEnseignantCollectionNewAffectationEnseignant : affectationEnseignantCollectionNew) {
                if (!affectationEnseignantCollectionOld.contains(affectationEnseignantCollectionNewAffectationEnseignant)) {
                    Enseignant oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant = affectationEnseignantCollectionNewAffectationEnseignant.getIdEnseignant();
                    affectationEnseignantCollectionNewAffectationEnseignant.setIdEnseignant(enseignant);
                    affectationEnseignantCollectionNewAffectationEnseignant = em.merge(affectationEnseignantCollectionNewAffectationEnseignant);
                    if (oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant != null && !oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant.equals(enseignant)) {
                        oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant.getAffectationEnseignantCollection().remove(affectationEnseignantCollectionNewAffectationEnseignant);
                        oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant = em.merge(oldIdEnseignantOfAffectationEnseignantCollectionNewAffectationEnseignant);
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
                Long id = enseignant.getIdEnseignant();
                if (findEnseignant(id) == null) {
                    throw new NonexistentEntityException("The enseignant with id " + id + " no longer exists.");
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
            Enseignant enseignant;
            try {
                enseignant = em.getReference(Enseignant.class, id);
                enseignant.getIdEnseignant();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The enseignant with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<AffectationEnseignant> affectationEnseignantCollectionOrphanCheck = enseignant.getAffectationEnseignantCollection();
            for (AffectationEnseignant affectationEnseignantCollectionOrphanCheckAffectationEnseignant : affectationEnseignantCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Enseignant (" + enseignant + ") cannot be destroyed since the AffectationEnseignant " + affectationEnseignantCollectionOrphanCheckAffectationEnseignant + " in its affectationEnseignantCollection field has a non-nullable idEnseignant field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Utilisateur idUtilisateur = enseignant.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur.setEnseignant(null);
                idUtilisateur = em.merge(idUtilisateur);
            }
            em.remove(enseignant);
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

    public List<Enseignant> findEnseignantEntities() {
        return findEnseignantEntities(true, -1, -1);
    }

    public List<Enseignant> findEnseignantEntities(int maxResults, int firstResult) {
        return findEnseignantEntities(false, maxResults, firstResult);
    }

    private List<Enseignant> findEnseignantEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Enseignant.class));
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

    public Enseignant findEnseignant(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Enseignant.class, id);
        } finally {
            em.close();
        }
    }

    public int getEnseignantCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Enseignant> rt = cq.from(Enseignant.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
