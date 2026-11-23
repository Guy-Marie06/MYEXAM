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
import com.mycompany.myexam.test.VersionCalcul;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.ProgrammeUe;
import com.mycompany.myexam.test.ResultatSemestre;
import com.mycompany.myexam.test.Bulletin;
import com.mycompany.myexam.test.Semestre;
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
public class SemestreJpaController implements Serializable {

    public SemestreJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Semestre semestre) throws RollbackFailureException, Exception {
        if (semestre.getVersionCalculCollection() == null) {
            semestre.setVersionCalculCollection(new ArrayList<VersionCalcul>());
        }
        if (semestre.getProgrammeUeCollection() == null) {
            semestre.setProgrammeUeCollection(new ArrayList<ProgrammeUe>());
        }
        if (semestre.getResultatSemestreCollection() == null) {
            semestre.setResultatSemestreCollection(new ArrayList<ResultatSemestre>());
        }
        if (semestre.getBulletinCollection() == null) {
            semestre.setBulletinCollection(new ArrayList<Bulletin>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Collection<VersionCalcul> attachedVersionCalculCollection = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionVersionCalculToAttach : semestre.getVersionCalculCollection()) {
                versionCalculCollectionVersionCalculToAttach = em.getReference(versionCalculCollectionVersionCalculToAttach.getClass(), versionCalculCollectionVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollection.add(versionCalculCollectionVersionCalculToAttach);
            }
            semestre.setVersionCalculCollection(attachedVersionCalculCollection);
            Collection<ProgrammeUe> attachedProgrammeUeCollection = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionProgrammeUeToAttach : semestre.getProgrammeUeCollection()) {
                programmeUeCollectionProgrammeUeToAttach = em.getReference(programmeUeCollectionProgrammeUeToAttach.getClass(), programmeUeCollectionProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollection.add(programmeUeCollectionProgrammeUeToAttach);
            }
            semestre.setProgrammeUeCollection(attachedProgrammeUeCollection);
            Collection<ResultatSemestre> attachedResultatSemestreCollection = new ArrayList<ResultatSemestre>();
            for (ResultatSemestre resultatSemestreCollectionResultatSemestreToAttach : semestre.getResultatSemestreCollection()) {
                resultatSemestreCollectionResultatSemestreToAttach = em.getReference(resultatSemestreCollectionResultatSemestreToAttach.getClass(), resultatSemestreCollectionResultatSemestreToAttach.getIdResultatSemestre());
                attachedResultatSemestreCollection.add(resultatSemestreCollectionResultatSemestreToAttach);
            }
            semestre.setResultatSemestreCollection(attachedResultatSemestreCollection);
            Collection<Bulletin> attachedBulletinCollection = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionBulletinToAttach : semestre.getBulletinCollection()) {
                bulletinCollectionBulletinToAttach = em.getReference(bulletinCollectionBulletinToAttach.getClass(), bulletinCollectionBulletinToAttach.getIdBulletin());
                attachedBulletinCollection.add(bulletinCollectionBulletinToAttach);
            }
            semestre.setBulletinCollection(attachedBulletinCollection);
            em.persist(semestre);
            for (VersionCalcul versionCalculCollectionVersionCalcul : semestre.getVersionCalculCollection()) {
                Semestre oldIdSemestreOfVersionCalculCollectionVersionCalcul = versionCalculCollectionVersionCalcul.getIdSemestre();
                versionCalculCollectionVersionCalcul.setIdSemestre(semestre);
                versionCalculCollectionVersionCalcul = em.merge(versionCalculCollectionVersionCalcul);
                if (oldIdSemestreOfVersionCalculCollectionVersionCalcul != null) {
                    oldIdSemestreOfVersionCalculCollectionVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionVersionCalcul);
                    oldIdSemestreOfVersionCalculCollectionVersionCalcul = em.merge(oldIdSemestreOfVersionCalculCollectionVersionCalcul);
                }
            }
            for (ProgrammeUe programmeUeCollectionProgrammeUe : semestre.getProgrammeUeCollection()) {
                Semestre oldIdSemestreOfProgrammeUeCollectionProgrammeUe = programmeUeCollectionProgrammeUe.getIdSemestre();
                programmeUeCollectionProgrammeUe.setIdSemestre(semestre);
                programmeUeCollectionProgrammeUe = em.merge(programmeUeCollectionProgrammeUe);
                if (oldIdSemestreOfProgrammeUeCollectionProgrammeUe != null) {
                    oldIdSemestreOfProgrammeUeCollectionProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionProgrammeUe);
                    oldIdSemestreOfProgrammeUeCollectionProgrammeUe = em.merge(oldIdSemestreOfProgrammeUeCollectionProgrammeUe);
                }
            }
            for (ResultatSemestre resultatSemestreCollectionResultatSemestre : semestre.getResultatSemestreCollection()) {
                Semestre oldIdSemestreOfResultatSemestreCollectionResultatSemestre = resultatSemestreCollectionResultatSemestre.getIdSemestre();
                resultatSemestreCollectionResultatSemestre.setIdSemestre(semestre);
                resultatSemestreCollectionResultatSemestre = em.merge(resultatSemestreCollectionResultatSemestre);
                if (oldIdSemestreOfResultatSemestreCollectionResultatSemestre != null) {
                    oldIdSemestreOfResultatSemestreCollectionResultatSemestre.getResultatSemestreCollection().remove(resultatSemestreCollectionResultatSemestre);
                    oldIdSemestreOfResultatSemestreCollectionResultatSemestre = em.merge(oldIdSemestreOfResultatSemestreCollectionResultatSemestre);
                }
            }
            for (Bulletin bulletinCollectionBulletin : semestre.getBulletinCollection()) {
                Semestre oldIdSemestreOfBulletinCollectionBulletin = bulletinCollectionBulletin.getIdSemestre();
                bulletinCollectionBulletin.setIdSemestre(semestre);
                bulletinCollectionBulletin = em.merge(bulletinCollectionBulletin);
                if (oldIdSemestreOfBulletinCollectionBulletin != null) {
                    oldIdSemestreOfBulletinCollectionBulletin.getBulletinCollection().remove(bulletinCollectionBulletin);
                    oldIdSemestreOfBulletinCollectionBulletin = em.merge(oldIdSemestreOfBulletinCollectionBulletin);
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

    public void edit(Semestre semestre) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Semestre persistentSemestre = em.find(Semestre.class, semestre.getIdSemestre());
            Collection<VersionCalcul> versionCalculCollectionOld = persistentSemestre.getVersionCalculCollection();
            Collection<VersionCalcul> versionCalculCollectionNew = semestre.getVersionCalculCollection();
            Collection<ProgrammeUe> programmeUeCollectionOld = persistentSemestre.getProgrammeUeCollection();
            Collection<ProgrammeUe> programmeUeCollectionNew = semestre.getProgrammeUeCollection();
            Collection<ResultatSemestre> resultatSemestreCollectionOld = persistentSemestre.getResultatSemestreCollection();
            Collection<ResultatSemestre> resultatSemestreCollectionNew = semestre.getResultatSemestreCollection();
            Collection<Bulletin> bulletinCollectionOld = persistentSemestre.getBulletinCollection();
            Collection<Bulletin> bulletinCollectionNew = semestre.getBulletinCollection();
            List<String> illegalOrphanMessages = null;
            for (VersionCalcul versionCalculCollectionOldVersionCalcul : versionCalculCollectionOld) {
                if (!versionCalculCollectionNew.contains(versionCalculCollectionOldVersionCalcul)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain VersionCalcul " + versionCalculCollectionOldVersionCalcul + " since its idSemestre field is not nullable.");
                }
            }
            for (ProgrammeUe programmeUeCollectionOldProgrammeUe : programmeUeCollectionOld) {
                if (!programmeUeCollectionNew.contains(programmeUeCollectionOldProgrammeUe)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ProgrammeUe " + programmeUeCollectionOldProgrammeUe + " since its idSemestre field is not nullable.");
                }
            }
            for (ResultatSemestre resultatSemestreCollectionOldResultatSemestre : resultatSemestreCollectionOld) {
                if (!resultatSemestreCollectionNew.contains(resultatSemestreCollectionOldResultatSemestre)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatSemestre " + resultatSemestreCollectionOldResultatSemestre + " since its idSemestre field is not nullable.");
                }
            }
            for (Bulletin bulletinCollectionOldBulletin : bulletinCollectionOld) {
                if (!bulletinCollectionNew.contains(bulletinCollectionOldBulletin)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Bulletin " + bulletinCollectionOldBulletin + " since its idSemestre field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Collection<VersionCalcul> attachedVersionCalculCollectionNew = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionNewVersionCalculToAttach : versionCalculCollectionNew) {
                versionCalculCollectionNewVersionCalculToAttach = em.getReference(versionCalculCollectionNewVersionCalculToAttach.getClass(), versionCalculCollectionNewVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollectionNew.add(versionCalculCollectionNewVersionCalculToAttach);
            }
            versionCalculCollectionNew = attachedVersionCalculCollectionNew;
            semestre.setVersionCalculCollection(versionCalculCollectionNew);
            Collection<ProgrammeUe> attachedProgrammeUeCollectionNew = new ArrayList<ProgrammeUe>();
            for (ProgrammeUe programmeUeCollectionNewProgrammeUeToAttach : programmeUeCollectionNew) {
                programmeUeCollectionNewProgrammeUeToAttach = em.getReference(programmeUeCollectionNewProgrammeUeToAttach.getClass(), programmeUeCollectionNewProgrammeUeToAttach.getIdProgrammeUe());
                attachedProgrammeUeCollectionNew.add(programmeUeCollectionNewProgrammeUeToAttach);
            }
            programmeUeCollectionNew = attachedProgrammeUeCollectionNew;
            semestre.setProgrammeUeCollection(programmeUeCollectionNew);
            Collection<ResultatSemestre> attachedResultatSemestreCollectionNew = new ArrayList<ResultatSemestre>();
            for (ResultatSemestre resultatSemestreCollectionNewResultatSemestreToAttach : resultatSemestreCollectionNew) {
                resultatSemestreCollectionNewResultatSemestreToAttach = em.getReference(resultatSemestreCollectionNewResultatSemestreToAttach.getClass(), resultatSemestreCollectionNewResultatSemestreToAttach.getIdResultatSemestre());
                attachedResultatSemestreCollectionNew.add(resultatSemestreCollectionNewResultatSemestreToAttach);
            }
            resultatSemestreCollectionNew = attachedResultatSemestreCollectionNew;
            semestre.setResultatSemestreCollection(resultatSemestreCollectionNew);
            Collection<Bulletin> attachedBulletinCollectionNew = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionNewBulletinToAttach : bulletinCollectionNew) {
                bulletinCollectionNewBulletinToAttach = em.getReference(bulletinCollectionNewBulletinToAttach.getClass(), bulletinCollectionNewBulletinToAttach.getIdBulletin());
                attachedBulletinCollectionNew.add(bulletinCollectionNewBulletinToAttach);
            }
            bulletinCollectionNew = attachedBulletinCollectionNew;
            semestre.setBulletinCollection(bulletinCollectionNew);
            semestre = em.merge(semestre);
            for (VersionCalcul versionCalculCollectionNewVersionCalcul : versionCalculCollectionNew) {
                if (!versionCalculCollectionOld.contains(versionCalculCollectionNewVersionCalcul)) {
                    Semestre oldIdSemestreOfVersionCalculCollectionNewVersionCalcul = versionCalculCollectionNewVersionCalcul.getIdSemestre();
                    versionCalculCollectionNewVersionCalcul.setIdSemestre(semestre);
                    versionCalculCollectionNewVersionCalcul = em.merge(versionCalculCollectionNewVersionCalcul);
                    if (oldIdSemestreOfVersionCalculCollectionNewVersionCalcul != null && !oldIdSemestreOfVersionCalculCollectionNewVersionCalcul.equals(semestre)) {
                        oldIdSemestreOfVersionCalculCollectionNewVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionNewVersionCalcul);
                        oldIdSemestreOfVersionCalculCollectionNewVersionCalcul = em.merge(oldIdSemestreOfVersionCalculCollectionNewVersionCalcul);
                    }
                }
            }
            for (ProgrammeUe programmeUeCollectionNewProgrammeUe : programmeUeCollectionNew) {
                if (!programmeUeCollectionOld.contains(programmeUeCollectionNewProgrammeUe)) {
                    Semestre oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe = programmeUeCollectionNewProgrammeUe.getIdSemestre();
                    programmeUeCollectionNewProgrammeUe.setIdSemestre(semestre);
                    programmeUeCollectionNewProgrammeUe = em.merge(programmeUeCollectionNewProgrammeUe);
                    if (oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe != null && !oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe.equals(semestre)) {
                        oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe.getProgrammeUeCollection().remove(programmeUeCollectionNewProgrammeUe);
                        oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe = em.merge(oldIdSemestreOfProgrammeUeCollectionNewProgrammeUe);
                    }
                }
            }
            for (ResultatSemestre resultatSemestreCollectionNewResultatSemestre : resultatSemestreCollectionNew) {
                if (!resultatSemestreCollectionOld.contains(resultatSemestreCollectionNewResultatSemestre)) {
                    Semestre oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre = resultatSemestreCollectionNewResultatSemestre.getIdSemestre();
                    resultatSemestreCollectionNewResultatSemestre.setIdSemestre(semestre);
                    resultatSemestreCollectionNewResultatSemestre = em.merge(resultatSemestreCollectionNewResultatSemestre);
                    if (oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre != null && !oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre.equals(semestre)) {
                        oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre.getResultatSemestreCollection().remove(resultatSemestreCollectionNewResultatSemestre);
                        oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre = em.merge(oldIdSemestreOfResultatSemestreCollectionNewResultatSemestre);
                    }
                }
            }
            for (Bulletin bulletinCollectionNewBulletin : bulletinCollectionNew) {
                if (!bulletinCollectionOld.contains(bulletinCollectionNewBulletin)) {
                    Semestre oldIdSemestreOfBulletinCollectionNewBulletin = bulletinCollectionNewBulletin.getIdSemestre();
                    bulletinCollectionNewBulletin.setIdSemestre(semestre);
                    bulletinCollectionNewBulletin = em.merge(bulletinCollectionNewBulletin);
                    if (oldIdSemestreOfBulletinCollectionNewBulletin != null && !oldIdSemestreOfBulletinCollectionNewBulletin.equals(semestre)) {
                        oldIdSemestreOfBulletinCollectionNewBulletin.getBulletinCollection().remove(bulletinCollectionNewBulletin);
                        oldIdSemestreOfBulletinCollectionNewBulletin = em.merge(oldIdSemestreOfBulletinCollectionNewBulletin);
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
                Long id = semestre.getIdSemestre();
                if (findSemestre(id) == null) {
                    throw new NonexistentEntityException("The semestre with id " + id + " no longer exists.");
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
            Semestre semestre;
            try {
                semestre = em.getReference(Semestre.class, id);
                semestre.getIdSemestre();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The semestre with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<VersionCalcul> versionCalculCollectionOrphanCheck = semestre.getVersionCalculCollection();
            for (VersionCalcul versionCalculCollectionOrphanCheckVersionCalcul : versionCalculCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Semestre (" + semestre + ") cannot be destroyed since the VersionCalcul " + versionCalculCollectionOrphanCheckVersionCalcul + " in its versionCalculCollection field has a non-nullable idSemestre field.");
            }
            Collection<ProgrammeUe> programmeUeCollectionOrphanCheck = semestre.getProgrammeUeCollection();
            for (ProgrammeUe programmeUeCollectionOrphanCheckProgrammeUe : programmeUeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Semestre (" + semestre + ") cannot be destroyed since the ProgrammeUe " + programmeUeCollectionOrphanCheckProgrammeUe + " in its programmeUeCollection field has a non-nullable idSemestre field.");
            }
            Collection<ResultatSemestre> resultatSemestreCollectionOrphanCheck = semestre.getResultatSemestreCollection();
            for (ResultatSemestre resultatSemestreCollectionOrphanCheckResultatSemestre : resultatSemestreCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Semestre (" + semestre + ") cannot be destroyed since the ResultatSemestre " + resultatSemestreCollectionOrphanCheckResultatSemestre + " in its resultatSemestreCollection field has a non-nullable idSemestre field.");
            }
            Collection<Bulletin> bulletinCollectionOrphanCheck = semestre.getBulletinCollection();
            for (Bulletin bulletinCollectionOrphanCheckBulletin : bulletinCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Semestre (" + semestre + ") cannot be destroyed since the Bulletin " + bulletinCollectionOrphanCheckBulletin + " in its bulletinCollection field has a non-nullable idSemestre field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            em.remove(semestre);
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

    public List<Semestre> findSemestreEntities() {
        return findSemestreEntities(true, -1, -1);
    }

    public List<Semestre> findSemestreEntities(int maxResults, int firstResult) {
        return findSemestreEntities(false, maxResults, firstResult);
    }

    private List<Semestre> findSemestreEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Semestre.class));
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

    public Semestre findSemestre(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Semestre.class, id);
        } finally {
            em.close();
        }
    }

    public int getSemestreCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Semestre> rt = cq.from(Semestre.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
