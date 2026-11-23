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
import com.mycompany.myexam.test.RegleNotation;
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
public class RegleNotationJpaController implements Serializable {

    public RegleNotationJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(RegleNotation regleNotation) throws RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = regleNotation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                regleNotation.setIdEtablissement(idEtablissement);
            }
            ProgrammeAcademique idProgramme = regleNotation.getIdProgramme();
            if (idProgramme != null) {
                idProgramme = em.getReference(idProgramme.getClass(), idProgramme.getIdProgramme());
                regleNotation.setIdProgramme(idProgramme);
            }
            em.persist(regleNotation);
            if (idEtablissement != null) {
                idEtablissement.getRegleNotationCollection().add(regleNotation);
                idEtablissement = em.merge(idEtablissement);
            }
            if (idProgramme != null) {
                idProgramme.getRegleNotationCollection().add(regleNotation);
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

    public void edit(RegleNotation regleNotation) throws NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            RegleNotation persistentRegleNotation = em.find(RegleNotation.class, regleNotation.getIdRegleNotation());
            Etablissement idEtablissementOld = persistentRegleNotation.getIdEtablissement();
            Etablissement idEtablissementNew = regleNotation.getIdEtablissement();
            ProgrammeAcademique idProgrammeOld = persistentRegleNotation.getIdProgramme();
            ProgrammeAcademique idProgrammeNew = regleNotation.getIdProgramme();
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                regleNotation.setIdEtablissement(idEtablissementNew);
            }
            if (idProgrammeNew != null) {
                idProgrammeNew = em.getReference(idProgrammeNew.getClass(), idProgrammeNew.getIdProgramme());
                regleNotation.setIdProgramme(idProgrammeNew);
            }
            regleNotation = em.merge(regleNotation);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getRegleNotationCollection().remove(regleNotation);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getRegleNotationCollection().add(regleNotation);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            if (idProgrammeOld != null && !idProgrammeOld.equals(idProgrammeNew)) {
                idProgrammeOld.getRegleNotationCollection().remove(regleNotation);
                idProgrammeOld = em.merge(idProgrammeOld);
            }
            if (idProgrammeNew != null && !idProgrammeNew.equals(idProgrammeOld)) {
                idProgrammeNew.getRegleNotationCollection().add(regleNotation);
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
                Long id = regleNotation.getIdRegleNotation();
                if (findRegleNotation(id) == null) {
                    throw new NonexistentEntityException("The regleNotation with id " + id + " no longer exists.");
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
            RegleNotation regleNotation;
            try {
                regleNotation = em.getReference(RegleNotation.class, id);
                regleNotation.getIdRegleNotation();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The regleNotation with id " + id + " no longer exists.", enfe);
            }
            Etablissement idEtablissement = regleNotation.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getRegleNotationCollection().remove(regleNotation);
                idEtablissement = em.merge(idEtablissement);
            }
            ProgrammeAcademique idProgramme = regleNotation.getIdProgramme();
            if (idProgramme != null) {
                idProgramme.getRegleNotationCollection().remove(regleNotation);
                idProgramme = em.merge(idProgramme);
            }
            em.remove(regleNotation);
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

    public List<RegleNotation> findRegleNotationEntities() {
        return findRegleNotationEntities(true, -1, -1);
    }

    public List<RegleNotation> findRegleNotationEntities(int maxResults, int firstResult) {
        return findRegleNotationEntities(false, maxResults, firstResult);
    }

    private List<RegleNotation> findRegleNotationEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(RegleNotation.class));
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

    public RegleNotation findRegleNotation(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(RegleNotation.class, id);
        } finally {
            em.close();
        }
    }

    public int getRegleNotationCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<RegleNotation> rt = cq.from(RegleNotation.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
