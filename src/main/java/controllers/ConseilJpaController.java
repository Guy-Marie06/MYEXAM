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
import com.mycompany.myexam.test.AnneeAcademique;
import com.mycompany.myexam.test.Conseil;
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.DecisionConseil;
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
public class ConseilJpaController implements Serializable {

    public ConseilJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Conseil conseil) throws RollbackFailureException, Exception {
        if (conseil.getDecisionConseilCollection() == null) {
            conseil.setDecisionConseilCollection(new ArrayList<DecisionConseil>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AnneeAcademique idAnnee = conseil.getIdAnnee();
            if (idAnnee != null) {
                idAnnee = em.getReference(idAnnee.getClass(), idAnnee.getIdAnnee());
                conseil.setIdAnnee(idAnnee);
            }
            Etablissement idEtablissement = conseil.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                conseil.setIdEtablissement(idEtablissement);
            }
            Collection<DecisionConseil> attachedDecisionConseilCollection = new ArrayList<DecisionConseil>();
            for (DecisionConseil decisionConseilCollectionDecisionConseilToAttach : conseil.getDecisionConseilCollection()) {
                decisionConseilCollectionDecisionConseilToAttach = em.getReference(decisionConseilCollectionDecisionConseilToAttach.getClass(), decisionConseilCollectionDecisionConseilToAttach.getIdDecision());
                attachedDecisionConseilCollection.add(decisionConseilCollectionDecisionConseilToAttach);
            }
            conseil.setDecisionConseilCollection(attachedDecisionConseilCollection);
            em.persist(conseil);
            if (idAnnee != null) {
                idAnnee.getConseilCollection().add(conseil);
                idAnnee = em.merge(idAnnee);
            }
            if (idEtablissement != null) {
                idEtablissement.getConseilCollection().add(conseil);
                idEtablissement = em.merge(idEtablissement);
            }
            for (DecisionConseil decisionConseilCollectionDecisionConseil : conseil.getDecisionConseilCollection()) {
                Conseil oldIdConseilOfDecisionConseilCollectionDecisionConseil = decisionConseilCollectionDecisionConseil.getIdConseil();
                decisionConseilCollectionDecisionConseil.setIdConseil(conseil);
                decisionConseilCollectionDecisionConseil = em.merge(decisionConseilCollectionDecisionConseil);
                if (oldIdConseilOfDecisionConseilCollectionDecisionConseil != null) {
                    oldIdConseilOfDecisionConseilCollectionDecisionConseil.getDecisionConseilCollection().remove(decisionConseilCollectionDecisionConseil);
                    oldIdConseilOfDecisionConseilCollectionDecisionConseil = em.merge(oldIdConseilOfDecisionConseilCollectionDecisionConseil);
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

    public void edit(Conseil conseil) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Conseil persistentConseil = em.find(Conseil.class, conseil.getIdConseil());
            AnneeAcademique idAnneeOld = persistentConseil.getIdAnnee();
            AnneeAcademique idAnneeNew = conseil.getIdAnnee();
            Etablissement idEtablissementOld = persistentConseil.getIdEtablissement();
            Etablissement idEtablissementNew = conseil.getIdEtablissement();
            Collection<DecisionConseil> decisionConseilCollectionOld = persistentConseil.getDecisionConseilCollection();
            Collection<DecisionConseil> decisionConseilCollectionNew = conseil.getDecisionConseilCollection();
            List<String> illegalOrphanMessages = null;
            for (DecisionConseil decisionConseilCollectionOldDecisionConseil : decisionConseilCollectionOld) {
                if (!decisionConseilCollectionNew.contains(decisionConseilCollectionOldDecisionConseil)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain DecisionConseil " + decisionConseilCollectionOldDecisionConseil + " since its idConseil field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idAnneeNew != null) {
                idAnneeNew = em.getReference(idAnneeNew.getClass(), idAnneeNew.getIdAnnee());
                conseil.setIdAnnee(idAnneeNew);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                conseil.setIdEtablissement(idEtablissementNew);
            }
            Collection<DecisionConseil> attachedDecisionConseilCollectionNew = new ArrayList<DecisionConseil>();
            for (DecisionConseil decisionConseilCollectionNewDecisionConseilToAttach : decisionConseilCollectionNew) {
                decisionConseilCollectionNewDecisionConseilToAttach = em.getReference(decisionConseilCollectionNewDecisionConseilToAttach.getClass(), decisionConseilCollectionNewDecisionConseilToAttach.getIdDecision());
                attachedDecisionConseilCollectionNew.add(decisionConseilCollectionNewDecisionConseilToAttach);
            }
            decisionConseilCollectionNew = attachedDecisionConseilCollectionNew;
            conseil.setDecisionConseilCollection(decisionConseilCollectionNew);
            conseil = em.merge(conseil);
            if (idAnneeOld != null && !idAnneeOld.equals(idAnneeNew)) {
                idAnneeOld.getConseilCollection().remove(conseil);
                idAnneeOld = em.merge(idAnneeOld);
            }
            if (idAnneeNew != null && !idAnneeNew.equals(idAnneeOld)) {
                idAnneeNew.getConseilCollection().add(conseil);
                idAnneeNew = em.merge(idAnneeNew);
            }
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getConseilCollection().remove(conseil);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getConseilCollection().add(conseil);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (DecisionConseil decisionConseilCollectionNewDecisionConseil : decisionConseilCollectionNew) {
                if (!decisionConseilCollectionOld.contains(decisionConseilCollectionNewDecisionConseil)) {
                    Conseil oldIdConseilOfDecisionConseilCollectionNewDecisionConseil = decisionConseilCollectionNewDecisionConseil.getIdConseil();
                    decisionConseilCollectionNewDecisionConseil.setIdConseil(conseil);
                    decisionConseilCollectionNewDecisionConseil = em.merge(decisionConseilCollectionNewDecisionConseil);
                    if (oldIdConseilOfDecisionConseilCollectionNewDecisionConseil != null && !oldIdConseilOfDecisionConseilCollectionNewDecisionConseil.equals(conseil)) {
                        oldIdConseilOfDecisionConseilCollectionNewDecisionConseil.getDecisionConseilCollection().remove(decisionConseilCollectionNewDecisionConseil);
                        oldIdConseilOfDecisionConseilCollectionNewDecisionConseil = em.merge(oldIdConseilOfDecisionConseilCollectionNewDecisionConseil);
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
                Long id = conseil.getIdConseil();
                if (findConseil(id) == null) {
                    throw new NonexistentEntityException("The conseil with id " + id + " no longer exists.");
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
            Conseil conseil;
            try {
                conseil = em.getReference(Conseil.class, id);
                conseil.getIdConseil();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The conseil with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<DecisionConseil> decisionConseilCollectionOrphanCheck = conseil.getDecisionConseilCollection();
            for (DecisionConseil decisionConseilCollectionOrphanCheckDecisionConseil : decisionConseilCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Conseil (" + conseil + ") cannot be destroyed since the DecisionConseil " + decisionConseilCollectionOrphanCheckDecisionConseil + " in its decisionConseilCollection field has a non-nullable idConseil field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            AnneeAcademique idAnnee = conseil.getIdAnnee();
            if (idAnnee != null) {
                idAnnee.getConseilCollection().remove(conseil);
                idAnnee = em.merge(idAnnee);
            }
            Etablissement idEtablissement = conseil.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getConseilCollection().remove(conseil);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(conseil);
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

    public List<Conseil> findConseilEntities() {
        return findConseilEntities(true, -1, -1);
    }

    public List<Conseil> findConseilEntities(int maxResults, int firstResult) {
        return findConseilEntities(false, maxResults, firstResult);
    }

    private List<Conseil> findConseilEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Conseil.class));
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

    public Conseil findConseil(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Conseil.class, id);
        } finally {
            em.close();
        }
    }

    public int getConseilCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Conseil> rt = cq.from(Conseil.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
