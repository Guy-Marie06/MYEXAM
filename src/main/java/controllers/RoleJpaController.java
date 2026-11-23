/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.Role;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Utilisateur;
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
public class RoleJpaController implements Serializable {

    public RoleJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Role role) throws RollbackFailureException, Exception {
        if (role.getUtilisateurCollection() == null) {
            role.setUtilisateurCollection(new ArrayList<Utilisateur>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Collection<Utilisateur> attachedUtilisateurCollection = new ArrayList<Utilisateur>();
            for (Utilisateur utilisateurCollectionUtilisateurToAttach : role.getUtilisateurCollection()) {
                utilisateurCollectionUtilisateurToAttach = em.getReference(utilisateurCollectionUtilisateurToAttach.getClass(), utilisateurCollectionUtilisateurToAttach.getIdUtilisateur());
                attachedUtilisateurCollection.add(utilisateurCollectionUtilisateurToAttach);
            }
            role.setUtilisateurCollection(attachedUtilisateurCollection);
            em.persist(role);
            for (Utilisateur utilisateurCollectionUtilisateur : role.getUtilisateurCollection()) {
                Role oldIdRoleOfUtilisateurCollectionUtilisateur = utilisateurCollectionUtilisateur.getIdRole();
                utilisateurCollectionUtilisateur.setIdRole(role);
                utilisateurCollectionUtilisateur = em.merge(utilisateurCollectionUtilisateur);
                if (oldIdRoleOfUtilisateurCollectionUtilisateur != null) {
                    oldIdRoleOfUtilisateurCollectionUtilisateur.getUtilisateurCollection().remove(utilisateurCollectionUtilisateur);
                    oldIdRoleOfUtilisateurCollectionUtilisateur = em.merge(oldIdRoleOfUtilisateurCollectionUtilisateur);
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

    public void edit(Role role) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Role persistentRole = em.find(Role.class, role.getIdRole());
            Collection<Utilisateur> utilisateurCollectionOld = persistentRole.getUtilisateurCollection();
            Collection<Utilisateur> utilisateurCollectionNew = role.getUtilisateurCollection();
            List<String> illegalOrphanMessages = null;
            for (Utilisateur utilisateurCollectionOldUtilisateur : utilisateurCollectionOld) {
                if (!utilisateurCollectionNew.contains(utilisateurCollectionOldUtilisateur)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Utilisateur " + utilisateurCollectionOldUtilisateur + " since its idRole field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<Utilisateur> attachedUtilisateurCollectionNew = new ArrayList<Utilisateur>();
            for (Utilisateur utilisateurCollectionNewUtilisateurToAttach : utilisateurCollectionNew) {
                utilisateurCollectionNewUtilisateurToAttach = em.getReference(utilisateurCollectionNewUtilisateurToAttach.getClass(), utilisateurCollectionNewUtilisateurToAttach.getIdUtilisateur());
                attachedUtilisateurCollectionNew.add(utilisateurCollectionNewUtilisateurToAttach);
            }
            utilisateurCollectionNew = attachedUtilisateurCollectionNew;
            role.setUtilisateurCollection(utilisateurCollectionNew);
            role = em.merge(role);
            for (Utilisateur utilisateurCollectionNewUtilisateur : utilisateurCollectionNew) {
                if (!utilisateurCollectionOld.contains(utilisateurCollectionNewUtilisateur)) {
                    Role oldIdRoleOfUtilisateurCollectionNewUtilisateur = utilisateurCollectionNewUtilisateur.getIdRole();
                    utilisateurCollectionNewUtilisateur.setIdRole(role);
                    utilisateurCollectionNewUtilisateur = em.merge(utilisateurCollectionNewUtilisateur);
                    if (oldIdRoleOfUtilisateurCollectionNewUtilisateur != null && !oldIdRoleOfUtilisateurCollectionNewUtilisateur.equals(role)) {
                        oldIdRoleOfUtilisateurCollectionNewUtilisateur.getUtilisateurCollection().remove(utilisateurCollectionNewUtilisateur);
                        oldIdRoleOfUtilisateurCollectionNewUtilisateur = em.merge(oldIdRoleOfUtilisateurCollectionNewUtilisateur);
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
                Long id = role.getIdRole();
                if (findRole(id) == null) {
                    throw new NonexistentEntityException("The role with id " + id + " no longer exists.");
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
            Role role;
            try {
                role = em.getReference(Role.class, id);
                role.getIdRole();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The role with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Utilisateur> utilisateurCollectionOrphanCheck = role.getUtilisateurCollection();
            for (Utilisateur utilisateurCollectionOrphanCheckUtilisateur : utilisateurCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Role (" + role + ") cannot be destroyed since the Utilisateur " + utilisateurCollectionOrphanCheckUtilisateur + " in its utilisateurCollection field has a non-nullable idRole field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(role);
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

    public List<Role> findRoleEntities() {
        return findRoleEntities(true, -1, -1);
    }

    public List<Role> findRoleEntities(int maxResults, int firstResult) {
        return findRoleEntities(false, maxResults, firstResult);
    }

    private List<Role> findRoleEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Role.class));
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

    public Role findRole(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Role.class, id);
        } finally {
            em.close();
        }
    }

    public int getRoleCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Role> rt = cq.from(Role.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
