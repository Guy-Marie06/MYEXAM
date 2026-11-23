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
import com.mycompany.myexam.test.ProgrammeUe;
import com.mycompany.myexam.test.UniteEnseignement;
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
public class UniteEnseignementJpaController implements Serializable {

    public UniteEnseignementJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(UniteEnseignement uniteEnseignement) throws RollbackFailureException, Exception {
        if (uniteEnseignement.getProgrammeUeCollection() == null) {
            uniteEnseignement.setProgrammeUeCollection(new ArrayList<ProgrammeUe>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = uniteEnseignement.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                uniteEnseignement.setIdEtablissement(idEtablissement);
            }
            Collection<ProgrammeUe> attachedProgrammeUeCollection = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionProgrammeUeToAttach : uniteEnseignement.getProgrammeUeCollection()) {
                programmeUeCollectionProgrammeUeToAttach = em.getReference(programmeUeCollectionProgrammeUeToAttach.getClass(), programmeUeCollectionProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollection.add(programmeUeCollectionProgrammeUeToAttach);
            }
            uniteEnseignement.setProgrammeUeCollection(attachedProgrammeUeCollection);
            em.persist(uniteEnseignement);
            if (idEtablissement != null) {
                idEtablissement.getUniteEnseignementCollection().add(uniteEnseignement);
                idEtablissement = em.merge(idEtablissement);
            }
            for (ProgrammeUe programmeUeCollectionProgrammeUe : uniteEnseignement.getProgrammeUeCollection()) {
                UniteEnseignement oldIdUeOfProgrammeUeCollectionProgrammeUe = programmeUeCollectionProgrammeUe.getIdUe();
                programmeUeCollectionProgrammeUe.setIdUe(uniteEnseignement);
                programmeUeCollectionProgrammeUe = em.merge(programmeUeCollectionProgrammeUe);
                if (oldIdUeOfProgrammeUeCollectionProgrammeUe != null) {
                    oldIdUeOfProgrammeUeCollectionProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionProgrammeUe);
                    oldIdUeOfProgrammeUeCollectionProgrammeUe = em.merge(oldIdUeOfProgrammeUeCollectionProgrammeUe);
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

    public void edit(UniteEnseignement uniteEnseignement) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            UniteEnseignement persistentUniteEnseignement = em.find(UniteEnseignement.class, uniteEnseignement.getIdUe());
            Etablissement idEtablissementOld = persistentUniteEnseignement.getIdEtablissement();
            Etablissement idEtablissementNew = uniteEnseignement.getIdEtablissement();
            Collection<ProgrammeUe> programmeUeCollectionOld = persistentUniteEnseignement.getProgrammeUeCollection();
            Collection<ProgrammeUe> programmeUeCollectionNew = uniteEnseignement.getProgrammeUeCollection();
            List<String> illegalOrphanMessages = null;
            for (ProgrammeUe programmeUeCollectionOldProgrammeUe : programmeUeCollectionOld) {
                if (!programmeUeCollectionNew.contains(programmeUeCollectionOldProgrammeUe)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ProgrammeUe " + programmeUeCollectionOldProgrammeUe + " since its idUe field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                uniteEnseignement.setIdEtablissement(idEtablissementNew);
            }
            Collection<ProgrammeUe> attachedProgrammeUeCollectionNew = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionNewProgrammeUeToAttach : programmeUeCollectionNew) {
                programmeUeCollectionNewProgrammeUeToAttach = em.getReference(programmeUeCollectionNewProgrammeUeToAttach.getClass(), programmeUeCollectionNewProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollectionNew.add(programmeUeCollectionNewProgrammeUeToAttach);
            }
            programmeUeCollectionNew = attachedProgrammeUeCollectionNew;
            uniteEnseignement.setProgrammeUeCollection(programmeUeCollectionNew);
            uniteEnseignement = em.merge(uniteEnseignement);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getUniteEnseignementCollection().remove(uniteEnseignement);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getUniteEnseignementCollection().add(uniteEnseignement);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (ProgrammeUe programmeUeCollectionNewProgrammeUe : programmeUeCollectionNew) {
                if (!programmeUeCollectionOld.contains(programmeUeCollectionNewProgrammeUe)) {
                    UniteEnseignement oldIdUeOfProgrammeUeCollectionNewProgrammeUe = programmeUeCollectionNewProgrammeUe.getIdUe();
                    programmeUeCollectionNewProgrammeUe.setIdUe(uniteEnseignement);
                    programmeUeCollectionNewProgrammeUe = em.merge(programmeUeCollectionNewProgrammeUe);
                    if (oldIdUeOfProgrammeUeCollectionNewProgrammeUe != null && !oldIdUeOfProgrammeUeCollectionNewProgrammeUe.equals(uniteEnseignement)) {
                        oldIdUeOfProgrammeUeCollectionNewProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionNewProgrammeUe);
                        oldIdUeOfProgrammeUeCollectionNewProgrammeUe = em.merge(oldIdUeOfProgrammeUeCollectionNewProgrammeUe);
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
                Long id = uniteEnseignement.getIdUe();
                if (findUniteEnseignement(id) == null) {
                    throw new NonexistentEntityException("The uniteEnseignement with id " + id + " no longer exists.");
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
            UniteEnseignement uniteEnseignement;
            try {
                uniteEnseignement = em.getReference(UniteEnseignement.class, id);
                uniteEnseignement.getIdUe();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The uniteEnseignement with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<ProgrammeUe> programmeUeCollectionOrphanCheck = uniteEnseignement.getProgrammeUeCollection();
            for (ProgrammeUe programmeUeCollectionOrphanCheckProgrammeUe : programmeUeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This UniteEnseignement (" + uniteEnseignement + ") cannot be destroyed since the ProgrammeUe " + programmeUeCollectionOrphanCheckProgrammeUe + " in its programmeUeCollection field has a non-nullable idUe field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = uniteEnseignement.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getUniteEnseignementCollection().remove(uniteEnseignement);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(uniteEnseignement);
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

    public List<UniteEnseignement> findUniteEnseignementEntities() {
        return findUniteEnseignementEntities(true, -1, -1);
    }

    public List<UniteEnseignement> findUniteEnseignementEntities(int maxResults, int firstResult) {
        return findUniteEnseignementEntities(false, maxResults, firstResult);
    }

    private List<UniteEnseignement> findUniteEnseignementEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(UniteEnseignement.class));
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

    public UniteEnseignement findUniteEnseignement(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(UniteEnseignement.class, id);
        } finally {
            em.close();
        }
    }

    public int getUniteEnseignementCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<UniteEnseignement> rt = cq.from(UniteEnseignement.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
