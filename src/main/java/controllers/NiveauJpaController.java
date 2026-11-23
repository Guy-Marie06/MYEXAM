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
import com.mycompany.myexam.test.Niveau;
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
public class NiveauJpaController implements Serializable {

    public NiveauJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Niveau niveau) throws RollbackFailureException, Exception {
        if (niveau.getClasseCollection() == null) {
            niveau.setClasseCollection(new ArrayList<Classe>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = niveau.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                niveau.setIdEtablissement(idEtablissement);
            }
            Collection<Classe> attachedClasseCollection = new ArrayList<Classe>();
            for (Classe classeCollectionClasseToAttach : niveau.getClasseCollection()) {
                classeCollectionClasseToAttach = em.getReference(classeCollectionClasseToAttach.getClass(), classeCollectionClasseToAttach.getIdClasse());
                attachedClasseCollection.add(classeCollectionClasseToAttach);
            }
            niveau.setClasseCollection(attachedClasseCollection);
            em.persist(niveau);
            if (idEtablissement != null) {
                idEtablissement.getNiveauCollection().add(niveau);
                idEtablissement = em.merge(idEtablissement);
            }
            for (Classe classeCollectionClasse : niveau.getClasseCollection()) {
                Niveau oldIdNiveauOfClasseCollectionClasse = classeCollectionClasse.getIdNiveau();
                classeCollectionClasse.setIdNiveau(niveau);
                classeCollectionClasse = em.merge(classeCollectionClasse);
                if (oldIdNiveauOfClasseCollectionClasse != null) {
                    oldIdNiveauOfClasseCollectionClasse.getClasseCollection().remove(classeCollectionClasse);
                    oldIdNiveauOfClasseCollectionClasse = em.merge(oldIdNiveauOfClasseCollectionClasse);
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

    public void edit(Niveau niveau) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Niveau persistentNiveau = em.find(Niveau.class, niveau.getIdNiveau());
            Etablissement idEtablissementOld = persistentNiveau.getIdEtablissement();
            Etablissement idEtablissementNew = niveau.getIdEtablissement();
            Collection<Classe> classeCollectionOld = persistentNiveau.getClasseCollection();
            Collection<Classe> classeCollectionNew = niveau.getClasseCollection();
            List<String> illegalOrphanMessages = null;
            for (Classe classeCollectionOldClasse : classeCollectionOld) {
                if (!classeCollectionNew.contains(classeCollectionOldClasse)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Classe " + classeCollectionOldClasse + " since its idNiveau field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                niveau.setIdEtablissement(idEtablissementNew);
            }
            Collection<Classe> attachedClasseCollectionNew = new ArrayList<Classe>();
            for (Classe classeCollectionNewClasseToAttach : classeCollectionNew) {
                classeCollectionNewClasseToAttach = em.getReference(classeCollectionNewClasseToAttach.getClass(), classeCollectionNewClasseToAttach.getIdClasse());
                attachedClasseCollectionNew.add(classeCollectionNewClasseToAttach);
            }
            classeCollectionNew = attachedClasseCollectionNew;
            niveau.setClasseCollection(classeCollectionNew);
            niveau = em.merge(niveau);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getNiveauCollection().remove(niveau);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getNiveauCollection().add(niveau);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (Classe classeCollectionNewClasse : classeCollectionNew) {
                if (!classeCollectionOld.contains(classeCollectionNewClasse)) {
                    Niveau oldIdNiveauOfClasseCollectionNewClasse = classeCollectionNewClasse.getIdNiveau();
                    classeCollectionNewClasse.setIdNiveau(niveau);
                    classeCollectionNewClasse = em.merge(classeCollectionNewClasse);
                    if (oldIdNiveauOfClasseCollectionNewClasse != null && !oldIdNiveauOfClasseCollectionNewClasse.equals(niveau)) {
                        oldIdNiveauOfClasseCollectionNewClasse.getClasseCollection().remove(classeCollectionNewClasse);
                        oldIdNiveauOfClasseCollectionNewClasse = em.merge(oldIdNiveauOfClasseCollectionNewClasse);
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
                Long id = niveau.getIdNiveau();
                if (findNiveau(id) == null) {
                    throw new NonexistentEntityException("The niveau with id " + id + " no longer exists.");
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
            Niveau niveau;
            try {
                niveau = em.getReference(Niveau.class, id);
                niveau.getIdNiveau();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The niveau with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Classe> classeCollectionOrphanCheck = niveau.getClasseCollection();
            for (Classe classeCollectionOrphanCheckClasse : classeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Niveau (" + niveau + ") cannot be destroyed since the Classe " + classeCollectionOrphanCheckClasse + " in its classeCollection field has a non-nullable idNiveau field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = niveau.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getNiveauCollection().remove(niveau);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(niveau);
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

    public List<Niveau> findNiveauEntities() {
        return findNiveauEntities(true, -1, -1);
    }

    public List<Niveau> findNiveauEntities(int maxResults, int firstResult) {
        return findNiveauEntities(false, maxResults, firstResult);
    }

    private List<Niveau> findNiveauEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Niveau.class));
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

    public Niveau findNiveau(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Niveau.class, id);
        } finally {
            em.close();
        }
    }

    public int getNiveauCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Niveau> rt = cq.from(Niveau.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
