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
import com.mycompany.myexam.test.Classe;
import com.mycompany.myexam.test.Filiere;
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
public class FiliereJpaController implements Serializable {

    public FiliereJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Filiere filiere) throws RollbackFailureException, Exception {
        if (filiere.getClasseCollection() == null) {
            filiere.setClasseCollection(new ArrayList<Classe>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = filiere.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                filiere.setIdEtablissement(idEtablissement);
            }
            Collection<Classe> attachedClasseCollection = new ArrayList<Classe>();
            for (Classe classeCollectionClasseToAttach : filiere.getClasseCollection()) {
                classeCollectionClasseToAttach = em.getReference(classeCollectionClasseToAttach.getClass(), classeCollectionClasseToAttach.getIdClasse());
                attachedClasseCollection.add(classeCollectionClasseToAttach);
            }
            filiere.setClasseCollection(attachedClasseCollection);
            em.persist(filiere);
            if (idEtablissement != null) {
                idEtablissement.getFiliereCollection().add(filiere);
                idEtablissement = em.merge(idEtablissement);
            }
            for (Classe classeCollectionClasse : filiere.getClasseCollection()) {
                Filiere oldIdFiliereOfClasseCollectionClasse = classeCollectionClasse.getIdFiliere();
                classeCollectionClasse.setIdFiliere(filiere);
                classeCollectionClasse = em.merge(classeCollectionClasse);
                if (oldIdFiliereOfClasseCollectionClasse != null) {
                    oldIdFiliereOfClasseCollectionClasse.getClasseCollection().remove(classeCollectionClasse);
                    oldIdFiliereOfClasseCollectionClasse = em.merge(oldIdFiliereOfClasseCollectionClasse);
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

    public void edit(Filiere filiere) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Filiere persistentFiliere = em.find(Filiere.class, filiere.getIdFiliere());
            Etablissement idEtablissementOld = persistentFiliere.getIdEtablissement();
            Etablissement idEtablissementNew = filiere.getIdEtablissement();
            Collection<Classe> classeCollectionOld = persistentFiliere.getClasseCollection();
            Collection<Classe> classeCollectionNew = filiere.getClasseCollection();
            List<String> illegalOrphanMessages = null;
            for (Classe classeCollectionOldClasse : classeCollectionOld) {
                if (!classeCollectionNew.contains(classeCollectionOldClasse)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Classe " + classeCollectionOldClasse + " since its idFiliere field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                filiere.setIdEtablissement(idEtablissementNew);
            }
            Collection<Classe> attachedClasseCollectionNew = new ArrayList<Classe>();
            for (Classe classeCollectionNewClasseToAttach : classeCollectionNew) {
                classeCollectionNewClasseToAttach = em.getReference(classeCollectionNewClasseToAttach.getClass(), classeCollectionNewClasseToAttach.getIdClasse());
                attachedClasseCollectionNew.add(classeCollectionNewClasseToAttach);
            }
            classeCollectionNew = attachedClasseCollectionNew;
            filiere.setClasseCollection(classeCollectionNew);
            filiere = em.merge(filiere);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getFiliereCollection().remove(filiere);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getFiliereCollection().add(filiere);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (Classe classeCollectionNewClasse : classeCollectionNew) {
                if (!classeCollectionOld.contains(classeCollectionNewClasse)) {
                    Filiere oldIdFiliereOfClasseCollectionNewClasse = classeCollectionNewClasse.getIdFiliere();
                    classeCollectionNewClasse.setIdFiliere(filiere);
                    classeCollectionNewClasse = em.merge(classeCollectionNewClasse);
                    if (oldIdFiliereOfClasseCollectionNewClasse != null && !oldIdFiliereOfClasseCollectionNewClasse.equals(filiere)) {
                        oldIdFiliereOfClasseCollectionNewClasse.getClasseCollection().remove(classeCollectionNewClasse);
                        oldIdFiliereOfClasseCollectionNewClasse = em.merge(oldIdFiliereOfClasseCollectionNewClasse);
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
                Long id = filiere.getIdFiliere();
                if (findFiliere(id) == null) {
                    throw new NonexistentEntityException("The filiere with id " + id + " no longer exists.");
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
            Filiere filiere;
            try {
                filiere = em.getReference(Filiere.class, id);
                filiere.getIdFiliere();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The filiere with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Classe> classeCollectionOrphanCheck = filiere.getClasseCollection();
            for (Classe classeCollectionOrphanCheckClasse : classeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Filiere (" + filiere + ") cannot be destroyed since the Classe " + classeCollectionOrphanCheckClasse + " in its classeCollection field has a non-nullable idFiliere field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = filiere.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getFiliereCollection().remove(filiere);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(filiere);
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

    public List<Filiere> findFiliereEntities() {
        return findFiliereEntities(true, -1, -1);
    }

    public List<Filiere> findFiliereEntities(int maxResults, int firstResult) {
        return findFiliereEntities(false, maxResults, firstResult);
    }

    private List<Filiere> findFiliereEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Filiere.class));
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

    public Filiere findFiliere(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Filiere.class, id);
        } finally {
            em.close();
        }
    }

    public int getFiliereCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Filiere> rt = cq.from(Filiere.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
