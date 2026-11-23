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
import com.mycompany.myexam.test.ProgrammeAcademique;
import com.mycompany.myexam.test.RegleValidation;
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
public class RegleValidationJpaController implements Serializable {

    public RegleValidationJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(RegleValidation regleValidation) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = regleValidation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                regleValidation.setIdEtablissement(idEtablissement);
            }
            ProgrammeAcademique idProgramme = regleValidation.getIdProgramme();
            if (idProgramme != null) {
                idProgramme = em.getReference(idProgramme.getClass(), idProgramme.getIdProgramme());
                regleValidation.setIdProgramme(idProgramme);
            }
            em.persist(regleValidation);
            if (idEtablissement != null) {
                idEtablissement.getRegleValidationCollection().add(regleValidation);
                idEtablissement = em.merge(idEtablissement);
            }
            if (idProgramme != null) {
                idProgramme.getRegleValidationCollection().add(regleValidation);
                idProgramme = em.merge(idProgramme);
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

    public void edit(RegleValidation regleValidation) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            RegleValidation persistentRegleValidation = em.find(RegleValidation.class, regleValidation.getIdRegleValidation());
            Etablissement idEtablissementOld = persistentRegleValidation.getIdEtablissement();
            Etablissement idEtablissementNew = regleValidation.getIdEtablissement();
            ProgrammeAcademique idProgrammeOld = persistentRegleValidation.getIdProgramme();
            ProgrammeAcademique idProgrammeNew = regleValidation.getIdProgramme();
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                regleValidation.setIdEtablissement(idEtablissementNew);
            }
            if (idProgrammeNew != null) {
                idProgrammeNew = em.getReference(idProgrammeNew.getClass(), idProgrammeNew.getIdProgramme());
                regleValidation.setIdProgramme(idProgrammeNew);
            }
            regleValidation = em.merge(regleValidation);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getRegleValidationCollection().remove(regleValidation);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getRegleValidationCollection().add(regleValidation);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            if (idProgrammeOld != null && !idProgrammeOld.equals(idProgrammeNew)) {
                idProgrammeOld.getRegleValidationCollection().remove(regleValidation);
                idProgrammeOld = em.merge(idProgrammeOld);
            }
            if (idProgrammeNew != null && !idProgrammeNew.equals(idProgrammeOld)) {
                idProgrammeNew.getRegleValidationCollection().add(regleValidation);
                idProgrammeNew = em.merge(idProgrammeNew);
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
                Long id = regleValidation.getIdRegleValidation();
                if (findRegleValidation(id) == null) {
                    throw new NonexistentEntityException("The regleValidation with id " + id + " no longer exists.");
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
            RegleValidation regleValidation;
            try {
                regleValidation = em.getReference(RegleValidation.class, id);
                regleValidation.getIdRegleValidation();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The regleValidation with id " + id + " no longer exists.", enfe);
            }
            Etablissement idEtablissement = regleValidation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getRegleValidationCollection().remove(regleValidation);
                idEtablissement = em.merge(idEtablissement);
            }
            ProgrammeAcademique idProgramme = regleValidation.getIdProgramme();
            if (idProgramme != null) {
                idProgramme.getRegleValidationCollection().remove(regleValidation);
                idProgramme = em.merge(idProgramme);
            }
            em.remove(regleValidation);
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

    public List<RegleValidation> findRegleValidationEntities() {
        return findRegleValidationEntities(true, -1, -1);
    }

    public List<RegleValidation> findRegleValidationEntities(int maxResults, int firstResult) {
        return findRegleValidationEntities(false, maxResults, firstResult);
    }

    private List<RegleValidation> findRegleValidationEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(RegleValidation.class));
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

    public RegleValidation findRegleValidation(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(RegleValidation.class, id);
        } finally {
            em.close();
        }
    }

    public int getRegleValidationCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<RegleValidation> rt = cq.from(RegleValidation.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
