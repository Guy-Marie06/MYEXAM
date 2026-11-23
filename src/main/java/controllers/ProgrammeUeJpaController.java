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
import com.mycompany.myexam.test.ProgrammeAcademique;
import com.mycompany.myexam.test.ProgrammeUe;
import com.mycompany.myexam.test.Semestre;
import com.mycompany.myexam.test.UniteEnseignement;
import com.mycompany.myexam.test.UeMatiere;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.ResultatUe;
import controllers.exceptions.IllegalOrphanException;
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
public class ProgrammeUeJpaController implements Serializable {

    public ProgrammeUeJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(ProgrammeUe programmeUe) throws RollbackFailureException, Exception {
        if (programmeUe.getUeMatiereCollection() == null) {
            programmeUe.setUeMatiereCollection(new ArrayList<UeMatiere>());
        }
        if (programmeUe.getResultatUeCollection() == null) {
            programmeUe.setResultatUeCollection(new ArrayList<ResultatUe>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ProgrammeAcademique idProgramme = programmeUe.getIdProgramme();
            if (idProgramme != null) {
                idProgramme = em.getReference(idProgramme.getClass(), idProgramme.getIdProgramme());
                programmeUe.setIdProgramme(idProgramme);
            }
            Semestre idSemestre = programmeUe.getIdSemestre();
            if (idSemestre != null) {
                idSemestre = em.getReference(idSemestre.getClass(), idSemestre.getIdSemestre());
                programmeUe.setIdSemestre(idSemestre);
            }
            UniteEnseignement idUe = programmeUe.getIdUe();
            if (idUe != null) {
                idUe = em.getReference(idUe.getClass(), idUe.getIdUe());
                programmeUe.setIdUe(idUe);
            }
            Collection<UeMatiere> attachedUeMatiereCollection = new ArrayList<UeMatiere>();
            for (UeMatiere ueMatiereCollectionUeMatiereToAttach : programmeUe.getUeMatiereCollection()) {
                ueMatiereCollectionUeMatiereToAttach = em.getReference(ueMatiereCollectionUeMatiereToAttach.getClass(), ueMatiereCollectionUeMatiereToAttach.getIdUeMatiere());
                attachedUeMatiereCollection.add(ueMatiereCollectionUeMatiereToAttach);
            }
            programmeUe.setUeMatiereCollection(attachedUeMatiereCollection);
            Collection<ResultatUe> attachedResultatUeCollection = new ArrayList<ResultatUe>();
            for (ResultatUe resultatUeCollectionResultatUeToAttach : programmeUe.getResultatUeCollection()) {
                resultatUeCollectionResultatUeToAttach = em.getReference(resultatUeCollectionResultatUeToAttach.getClass(), resultatUeCollectionResultatUeToAttach.getIdResultatUe());
                attachedResultatUeCollection.add(resultatUeCollectionResultatUeToAttach);
            }
            programmeUe.setResultatUeCollection(attachedResultatUeCollection);
            em.persist(programmeUe);
            if (idProgramme != null) {
                idProgramme.getProgrammeUeCollection().add(programmeUe);
                idProgramme = em.merge(idProgramme);
            }
            if (idSemestre != null) {
                idSemestre.getProgrammeUeCollection().add(programmeUe);
                idSemestre = em.merge(idSemestre);
            }
            if (idUe != null) {
                idUe.getProgrammeUeCollection().add(programmeUe);
                idUe = em.merge(idUe);
            }
            for (UeMatiere ueMatiereCollectionUeMatiere : programmeUe.getUeMatiereCollection()) {
                ProgrammeUe oldIdProgrammeUeOfUeMatiereCollectionUeMatiere = ueMatiereCollectionUeMatiere.getIdProgrammeUe();
                ueMatiereCollectionUeMatiere.setIdProgrammeUe(programmeUe);
                ueMatiereCollectionUeMatiere = em.merge(ueMatiereCollectionUeMatiere);
                if (oldIdProgrammeUeOfUeMatiereCollectionUeMatiere != null) {
                    oldIdProgrammeUeOfUeMatiereCollectionUeMatiere.getUeMatiereCollection().remove(ueMatiereCollectionUeMatiere);
                    oldIdProgrammeUeOfUeMatiereCollectionUeMatiere = em.merge(oldIdProgrammeUeOfUeMatiereCollectionUeMatiere);
                }
            }
            for (ResultatUe resultatUeCollectionResultatUe : programmeUe.getResultatUeCollection()) {
                ProgrammeUe oldIdProgrammeUeOfResultatUeCollectionResultatUe = resultatUeCollectionResultatUe.getIdProgrammeUe();
                resultatUeCollectionResultatUe.setIdProgrammeUe(programmeUe);
                resultatUeCollectionResultatUe = em.merge(resultatUeCollectionResultatUe);
                if (oldIdProgrammeUeOfResultatUeCollectionResultatUe != null) {
                    oldIdProgrammeUeOfResultatUeCollectionResultatUe.getResultatUeCollection().remove(resultatUeCollectionResultatUe);
                    oldIdProgrammeUeOfResultatUeCollectionResultatUe = em.merge(oldIdProgrammeUeOfResultatUeCollectionResultatUe);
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

    public void edit(ProgrammeUe programmeUe) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            ProgrammeUe persistentProgrammeUe = em.find(ProgrammeUe.class, programmeUe.getIdProgrammeUe());
            ProgrammeAcademique idProgrammeOld = persistentProgrammeUe.getIdProgramme();
            ProgrammeAcademique idProgrammeNew = programmeUe.getIdProgramme();
            Semestre idSemestreOld = persistentProgrammeUe.getIdSemestre();
            Semestre idSemestreNew = programmeUe.getIdSemestre();
            UniteEnseignement idUeOld = persistentProgrammeUe.getIdUe();
            UniteEnseignement idUeNew = programmeUe.getIdUe();
            Collection<UeMatiere> ueMatiereCollectionOld = persistentProgrammeUe.getUeMatiereCollection();
            Collection<UeMatiere> ueMatiereCollectionNew = programmeUe.getUeMatiereCollection();
            Collection<ResultatUe> resultatUeCollectionOld = persistentProgrammeUe.getResultatUeCollection();
            Collection<ResultatUe> resultatUeCollectionNew = programmeUe.getResultatUeCollection();
            List<String> illegalOrphanMessages = null;
            for (UeMatiere ueMatiereCollectionOldUeMatiere : ueMatiereCollectionOld) {
                if (!ueMatiereCollectionNew.contains(ueMatiereCollectionOldUeMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain UeMatiere " + ueMatiereCollectionOldUeMatiere + " since its idProgrammeUe field is not nullable.");
                }
            }
            for (ResultatUe resultatUeCollectionOldResultatUe : resultatUeCollectionOld) {
                if (!resultatUeCollectionNew.contains(resultatUeCollectionOldResultatUe)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatUe " + resultatUeCollectionOldResultatUe + " since its idProgrammeUe field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idProgrammeNew != null) {
                idProgrammeNew = em.getReference(idProgrammeNew.getClass(), idProgrammeNew.getIdProgramme());
                programmeUe.setIdProgramme(idProgrammeNew);
            }
            if (idSemestreNew != null) {
                idSemestreNew = em.getReference(idSemestreNew.getClass(), idSemestreNew.getIdSemestre());
                programmeUe.setIdSemestre(idSemestreNew);
            }
            if (idUeNew != null) {
                idUeNew = em.getReference(idUeNew.getClass(), idUeNew.getIdUe());
                programmeUe.setIdUe(idUeNew);
            }
            Collection<UeMatiere> attachedUeMatiereCollectionNew = new ArrayList<UeMatiere>();
            for (UeMatiere ueMatiereCollectionNewUeMatiereToAttach : ueMatiereCollectionNew) {
                ueMatiereCollectionNewUeMatiereToAttach = em.getReference(ueMatiereCollectionNewUeMatiereToAttach.getClass(), ueMatiereCollectionNewUeMatiereToAttach.getIdUeMatiere());
                attachedUeMatiereCollectionNew.add(ueMatiereCollectionNewUeMatiereToAttach);
            }
            ueMatiereCollectionNew = attachedUeMatiereCollectionNew;
            programmeUe.setUeMatiereCollection(ueMatiereCollectionNew);
            Collection<ResultatUe> attachedResultatUeCollectionNew = new ArrayList<ResultatUe>();
            for (ResultatUe resultatUeCollectionNewResultatUeToAttach : resultatUeCollectionNew) {
                resultatUeCollectionNewResultatUeToAttach = em.getReference(resultatUeCollectionNewResultatUeToAttach.getClass(), resultatUeCollectionNewResultatUeToAttach.getIdResultatUe());
                attachedResultatUeCollectionNew.add(resultatUeCollectionNewResultatUeToAttach);
            }
            resultatUeCollectionNew = attachedResultatUeCollectionNew;
            programmeUe.setResultatUeCollection(resultatUeCollectionNew);
            programmeUe = em.merge(programmeUe);
            if (idProgrammeOld != null && !idProgrammeOld.equals(idProgrammeNew)) {
                idProgrammeOld.getProgrammeUeCollection().remove(programmeUe);
                idProgrammeOld = em.merge(idProgrammeOld);
            }
            if (idProgrammeNew != null && !idProgrammeNew.equals(idProgrammeOld)) {
                idProgrammeNew.getProgrammeUeCollection().add(programmeUe);
                idProgrammeNew = em.merge(idProgrammeNew);
            }
            if (idSemestreOld != null && !idSemestreOld.equals(idSemestreNew)) {
                idSemestreOld.getProgrammeUeCollection().remove(programmeUe);
                idSemestreOld = em.merge(idSemestreOld);
            }
            if (idSemestreNew != null && !idSemestreNew.equals(idSemestreOld)) {
                idSemestreNew.getProgrammeUeCollection().add(programmeUe);
                idSemestreNew = em.merge(idSemestreNew);
            }
            if (idUeOld != null && !idUeOld.equals(idUeNew)) {
                idUeOld.getProgrammeUeCollection().remove(programmeUe);
                idUeOld = em.merge(idUeOld);
            }
            if (idUeNew != null && !idUeNew.equals(idUeOld)) {
                idUeNew.getProgrammeUeCollection().add(programmeUe);
                idUeNew = em.merge(idUeNew);
            }
            for (UeMatiere ueMatiereCollectionNewUeMatiere : ueMatiereCollectionNew) {
                if (!ueMatiereCollectionOld.contains(ueMatiereCollectionNewUeMatiere)) {
                    ProgrammeUe oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere = ueMatiereCollectionNewUeMatiere.getIdProgrammeUe();
                    ueMatiereCollectionNewUeMatiere.setIdProgrammeUe(programmeUe);
                    ueMatiereCollectionNewUeMatiere = em.merge(ueMatiereCollectionNewUeMatiere);
                    if (oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere != null && !oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere.equals(programmeUe)) {
                        oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere.getUeMatiereCollection().remove(ueMatiereCollectionNewUeMatiere);
                        oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere = em.merge(oldIdProgrammeUeOfUeMatiereCollectionNewUeMatiere);
                    }
                }
            }
            for (ResultatUe resultatUeCollectionNewResultatUe : resultatUeCollectionNew) {
                if (!resultatUeCollectionOld.contains(resultatUeCollectionNewResultatUe)) {
                    ProgrammeUe oldIdProgrammeUeOfResultatUeCollectionNewResultatUe = resultatUeCollectionNewResultatUe.getIdProgrammeUe();
                    resultatUeCollectionNewResultatUe.setIdProgrammeUe(programmeUe);
                    resultatUeCollectionNewResultatUe = em.merge(resultatUeCollectionNewResultatUe);
                    if (oldIdProgrammeUeOfResultatUeCollectionNewResultatUe != null && !oldIdProgrammeUeOfResultatUeCollectionNewResultatUe.equals(programmeUe)) {
                        oldIdProgrammeUeOfResultatUeCollectionNewResultatUe.getResultatUeCollection().remove(resultatUeCollectionNewResultatUe);
                        oldIdProgrammeUeOfResultatUeCollectionNewResultatUe = em.merge(oldIdProgrammeUeOfResultatUeCollectionNewResultatUe);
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
                Long id = programmeUe.getIdProgrammeUe();
                if (findProgrammeUe(id) == null) {
                    throw new NonexistentEntityException("The programmeUe with id " + id + " no longer exists.");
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
            ProgrammeUe programmeUe;
            try {
                programmeUe = em.getReference(ProgrammeUe.class, id);
                programmeUe.getIdProgrammeUe();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The programmeUe with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<UeMatiere> ueMatiereCollectionOrphanCheck = programmeUe.getUeMatiereCollection();
            for (UeMatiere ueMatiereCollectionOrphanCheckUeMatiere : ueMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This ProgrammeUe (" + programmeUe + ") cannot be destroyed since the UeMatiere " + ueMatiereCollectionOrphanCheckUeMatiere + " in its ueMatiereCollection field has a non-nullable idProgrammeUe field.");
            }
            Collection<ResultatUe> resultatUeCollectionOrphanCheck = programmeUe.getResultatUeCollection();
            for (ResultatUe resultatUeCollectionOrphanCheckResultatUe : resultatUeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This ProgrammeUe (" + programmeUe + ") cannot be destroyed since the ResultatUe " + resultatUeCollectionOrphanCheckResultatUe + " in its resultatUeCollection field has a non-nullable idProgrammeUe field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            ProgrammeAcademique idProgramme = programmeUe.getIdProgramme();
            if (idProgramme != null) {
                idProgramme.getProgrammeUeCollection().remove(programmeUe);
                idProgramme = em.merge(idProgramme);
            }
            Semestre idSemestre = programmeUe.getIdSemestre();
            if (idSemestre != null) {
                idSemestre.getProgrammeUeCollection().remove(programmeUe);
                idSemestre = em.merge(idSemestre);
            }
            UniteEnseignement idUe = programmeUe.getIdUe();
            if (idUe != null) {
                idUe.getProgrammeUeCollection().remove(programmeUe);
                idUe = em.merge(idUe);
            }
            em.remove(programmeUe);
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

    public List<ProgrammeUe> findProgrammeUeEntities() {
        return findProgrammeUeEntities(true, -1, -1);
    }

    public List<ProgrammeUe> findProgrammeUeEntities(int maxResults, int firstResult) {
        return findProgrammeUeEntities(false, maxResults, firstResult);
    }

    private List<ProgrammeUe> findProgrammeUeEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(ProgrammeUe.class));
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

    public ProgrammeUe findProgrammeUe(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(ProgrammeUe.class, id);
        } finally {
            em.close();
        }
    }

    public int getProgrammeUeCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<ProgrammeUe> rt = cq.from(ProgrammeUe.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
