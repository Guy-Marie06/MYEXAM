/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.Etudiant;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Utilisateur;
import com.mycompany.myexam.test.Inscription;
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
public class EtudiantJpaController implements Serializable {

    public EtudiantJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Etudiant etudiant) throws IllegalOrphanException, RollbackFailureException, Exception {
        if (etudiant.getInscriptionCollection() == null) {
            etudiant.setInscriptionCollection(new ArrayList<Inscription>());
        }
        List<String> illegalOrphanMessages = null;
        Utilisateur idUtilisateurOrphanCheck = etudiant.getIdUtilisateur();
        if (idUtilisateurOrphanCheck != null) {
            Etudiant oldEtudiantOfIdUtilisateur = idUtilisateurOrphanCheck.getEtudiant();
            if (oldEtudiantOfIdUtilisateur != null) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("The Utilisateur " + idUtilisateurOrphanCheck + " already has an item of type Etudiant whose idUtilisateur column cannot be null. Please make another selection for the idUtilisateur field.");
            }
        }
        if (illegalOrphanMessages != null) {
            throw new IllegalOrphanException(illegalOrphanMessages);
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Utilisateur idUtilisateur = etudiant.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur = em.getReference(idUtilisateur.getClass(), idUtilisateur.getIdUtilisateur());
                etudiant.setIdUtilisateur(idUtilisateur);
            }
            Collection<Inscription> attachedInscriptionCollection = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionInscriptionToAttach : etudiant.getInscriptionCollection()) {
                inscriptionCollectionInscriptionToAttach = em.getReference(inscriptionCollectionInscriptionToAttach.getClass(), inscriptionCollectionInscriptionToAttach.getIdInscription());
                attachedInscriptionCollection.add(inscriptionCollectionInscriptionToAttach);
            }
            etudiant.setInscriptionCollection(attachedInscriptionCollection);
            em.persist(etudiant);
            if (idUtilisateur != null) {
                idUtilisateur.setEtudiant(etudiant);
                idUtilisateur = em.merge(idUtilisateur);
            }
            for (Inscription inscriptionCollectionInscription : etudiant.getInscriptionCollection()) {
                Etudiant oldIdEtudiantOfInscriptionCollectionInscription = inscriptionCollectionInscription.getIdEtudiant();
                inscriptionCollectionInscription.setIdEtudiant(etudiant);
                inscriptionCollectionInscription = em.merge(inscriptionCollectionInscription);
                if (oldIdEtudiantOfInscriptionCollectionInscription != null) {
                    oldIdEtudiantOfInscriptionCollectionInscription.getInscriptionCollection().remove(inscriptionCollectionInscription);
                    oldIdEtudiantOfInscriptionCollectionInscription = em.merge(oldIdEtudiantOfInscriptionCollectionInscription);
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

    public void edit(Etudiant etudiant) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etudiant persistentEtudiant = em.find(Etudiant.class, etudiant.getIdEtudiant());
            Utilisateur idUtilisateurOld = persistentEtudiant.getIdUtilisateur();
            Utilisateur idUtilisateurNew = etudiant.getIdUtilisateur();
            Collection<Inscription> inscriptionCollectionOld = persistentEtudiant.getInscriptionCollection();
            Collection<Inscription> inscriptionCollectionNew = etudiant.getInscriptionCollection();
            List<String> illegalOrphanMessages = null;
            if (idUtilisateurNew != null && !idUtilisateurNew.equals(idUtilisateurOld)) {
                Etudiant oldEtudiantOfIdUtilisateur = idUtilisateurNew.getEtudiant();
                if (oldEtudiantOfIdUtilisateur != null) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("The Utilisateur " + idUtilisateurNew + " already has an item of type Etudiant whose idUtilisateur column cannot be null. Please make another selection for the idUtilisateur field.");
                }
            }
            for (Inscription inscriptionCollectionOldInscription : inscriptionCollectionOld) {
                if (!inscriptionCollectionNew.contains(inscriptionCollectionOldInscription)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Inscription " + inscriptionCollectionOldInscription + " since its idEtudiant field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idUtilisateurNew != null) {
                idUtilisateurNew = em.getReference(idUtilisateurNew.getClass(), idUtilisateurNew.getIdUtilisateur());
                etudiant.setIdUtilisateur(idUtilisateurNew);
            }
            Collection<Inscription> attachedInscriptionCollectionNew = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionNewInscriptionToAttach : inscriptionCollectionNew) {
                inscriptionCollectionNewInscriptionToAttach = em.getReference(inscriptionCollectionNewInscriptionToAttach.getClass(), inscriptionCollectionNewInscriptionToAttach.getIdInscription());
                attachedInscriptionCollectionNew.add(inscriptionCollectionNewInscriptionToAttach);
            }
            inscriptionCollectionNew = attachedInscriptionCollectionNew;
            etudiant.setInscriptionCollection(inscriptionCollectionNew);
            etudiant = em.merge(etudiant);
            if (idUtilisateurOld != null && !idUtilisateurOld.equals(idUtilisateurNew)) {
                idUtilisateurOld.setEtudiant(null);
                idUtilisateurOld = em.merge(idUtilisateurOld);
            }
            if (idUtilisateurNew != null && !idUtilisateurNew.equals(idUtilisateurOld)) {
                idUtilisateurNew.setEtudiant(etudiant);
                idUtilisateurNew = em.merge(idUtilisateurNew);
            }
            for (Inscription inscriptionCollectionNewInscription : inscriptionCollectionNew) {
                if (!inscriptionCollectionOld.contains(inscriptionCollectionNewInscription)) {
                    Etudiant oldIdEtudiantOfInscriptionCollectionNewInscription = inscriptionCollectionNewInscription.getIdEtudiant();
                    inscriptionCollectionNewInscription.setIdEtudiant(etudiant);
                    inscriptionCollectionNewInscription = em.merge(inscriptionCollectionNewInscription);
                    if (oldIdEtudiantOfInscriptionCollectionNewInscription != null && !oldIdEtudiantOfInscriptionCollectionNewInscription.equals(etudiant)) {
                        oldIdEtudiantOfInscriptionCollectionNewInscription.getInscriptionCollection().remove(inscriptionCollectionNewInscription);
                        oldIdEtudiantOfInscriptionCollectionNewInscription = em.merge(oldIdEtudiantOfInscriptionCollectionNewInscription);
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
                Long id = etudiant.getIdEtudiant();
                if (findEtudiant(id) == null) {
                    throw new NonexistentEntityException("The etudiant with id " + id + " no longer exists.");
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
            Etudiant etudiant;
            try {
                etudiant = em.getReference(Etudiant.class, id);
                etudiant.getIdEtudiant();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The etudiant with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Inscription> inscriptionCollectionOrphanCheck = etudiant.getInscriptionCollection();
            for (Inscription inscriptionCollectionOrphanCheckInscription : inscriptionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Etudiant (" + etudiant + ") cannot be destroyed since the Inscription " + inscriptionCollectionOrphanCheckInscription + " in its inscriptionCollection field has a non-nullable idEtudiant field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Utilisateur idUtilisateur = etudiant.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur.setEtudiant(null);
                idUtilisateur = em.merge(idUtilisateur);
            }
            em.remove(etudiant);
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

    public List<Etudiant> findEtudiantEntities() {
        return findEtudiantEntities(true, -1, -1);
    }

    public List<Etudiant> findEtudiantEntities(int maxResults, int firstResult) {
        return findEtudiantEntities(false, maxResults, firstResult);
    }

    private List<Etudiant> findEtudiantEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Etudiant.class));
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

    public Etudiant findEtudiant(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Etudiant.class, id);
        } finally {
            em.close();
        }
    }

    public int getEtudiantCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Etudiant> rt = cq.from(Etudiant.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
