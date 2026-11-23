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
import com.mycompany.myexam.test.Inscription;
import com.mycompany.myexam.test.ProgrammeAcademique;
import com.mycompany.myexam.test.Semestre;
import com.mycompany.myexam.test.Utilisateur;
import com.mycompany.myexam.test.ResultatUe;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.ResultatMatiere;
import com.mycompany.myexam.test.ResultatSemestre;
import com.mycompany.myexam.test.Bulletin;
import com.mycompany.myexam.test.VersionCalcul;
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
public class VersionCalculJpaController implements Serializable {

    public VersionCalculJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(VersionCalcul versionCalcul) throws RollbackFailureException, Exception {
        if (versionCalcul.getResultatUeCollection() == null) {
            versionCalcul.setResultatUeCollection(new ArrayList<ResultatUe>());
        }
        if (versionCalcul.getResultatMatiereCollection() == null) {
            versionCalcul.setResultatMatiereCollection(new ArrayList<ResultatMatiere>());
        }
        if (versionCalcul.getResultatSemestreCollection() == null) {
            versionCalcul.setResultatSemestreCollection(new ArrayList<ResultatSemestre>());
        }
        if (versionCalcul.getBulletinCollection() == null) {
            versionCalcul.setBulletinCollection(new ArrayList<Bulletin>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Inscription idInscription = versionCalcul.getIdInscription();
            if (idInscription != null) {
                idInscription = em.getReference(idInscription.getClass(), idInscription.getIdInscription());
                versionCalcul.setIdInscription(idInscription);
            }
            ProgrammeAcademique idProgramme = versionCalcul.getIdProgramme();
            if (idProgramme != null) {
                idProgramme = em.getReference(idProgramme.getClass(), idProgramme.getIdProgramme());
                versionCalcul.setIdProgramme(idProgramme);
            }
            Semestre idSemestre = versionCalcul.getIdSemestre();
            if (idSemestre != null) {
                idSemestre = em.getReference(idSemestre.getClass(), idSemestre.getIdSemestre());
                versionCalcul.setIdSemestre(idSemestre);
            }
            Utilisateur idUtilisateur = versionCalcul.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur = em.getReference(idUtilisateur.getClass(), idUtilisateur.getIdUtilisateur());
                versionCalcul.setIdUtilisateur(idUtilisateur);
            }
            Collection<ResultatUe> attachedResultatUeCollection = new ArrayList<ResultatUe>();
            for (ResultatUe resultatUeCollectionResultatUeToAttach : versionCalcul.getResultatUeCollection()) {
                resultatUeCollectionResultatUeToAttach = em.getReference(resultatUeCollectionResultatUeToAttach.getClass(), resultatUeCollectionResultatUeToAttach.getIdResultatUe());
                attachedResultatUeCollection.add(resultatUeCollectionResultatUeToAttach);
            }
            versionCalcul.setResultatUeCollection(attachedResultatUeCollection);
            Collection<ResultatMatiere> attachedResultatMatiereCollection = new ArrayList<ResultatMatiere>();
            for (ResultatMatiere resultatMatiereCollectionResultatMatiereToAttach : versionCalcul.getResultatMatiereCollection()) {
                resultatMatiereCollectionResultatMatiereToAttach = em.getReference(resultatMatiereCollectionResultatMatiereToAttach.getClass(), resultatMatiereCollectionResultatMatiereToAttach.getIdResultatMatiere());
                attachedResultatMatiereCollection.add(resultatMatiereCollectionResultatMatiereToAttach);
            }
            versionCalcul.setResultatMatiereCollection(attachedResultatMatiereCollection);
            Collection<ResultatSemestre> attachedResultatSemestreCollection = new ArrayList<ResultatSemestre>();
            for (ResultatSemestre resultatSemestreCollectionResultatSemestreToAttach : versionCalcul.getResultatSemestreCollection()) {
                resultatSemestreCollectionResultatSemestreToAttach = em.getReference(resultatSemestreCollectionResultatSemestreToAttach.getClass(), resultatSemestreCollectionResultatSemestreToAttach.getIdResultatSemestre());
                attachedResultatSemestreCollection.add(resultatSemestreCollectionResultatSemestreToAttach);
            }
            versionCalcul.setResultatSemestreCollection(attachedResultatSemestreCollection);
            Collection<Bulletin> attachedBulletinCollection = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionBulletinToAttach : versionCalcul.getBulletinCollection()) {
                bulletinCollectionBulletinToAttach = em.getReference(bulletinCollectionBulletinToAttach.getClass(), bulletinCollectionBulletinToAttach.getIdBulletin());
                attachedBulletinCollection.add(bulletinCollectionBulletinToAttach);
            }
            versionCalcul.setBulletinCollection(attachedBulletinCollection);
            em.persist(versionCalcul);
            if (idInscription != null) {
                idInscription.getVersionCalculCollection().add(versionCalcul);
                idInscription = em.merge(idInscription);
            }
            if (idProgramme != null) {
                idProgramme.getVersionCalculCollection().add(versionCalcul);
                idProgramme = em.merge(idProgramme);
            }
            if (idSemestre != null) {
                idSemestre.getVersionCalculCollection().add(versionCalcul);
                idSemestre = em.merge(idSemestre);
            }
            if (idUtilisateur != null) {
                idUtilisateur.getVersionCalculCollection().add(versionCalcul);
                idUtilisateur = em.merge(idUtilisateur);
            }
            for (ResultatUe resultatUeCollectionResultatUe : versionCalcul.getResultatUeCollection()) {
                VersionCalcul oldIdVersionCalculOfResultatUeCollectionResultatUe = resultatUeCollectionResultatUe.getIdVersionCalcul();
                resultatUeCollectionResultatUe.setIdVersionCalcul(versionCalcul);
                resultatUeCollectionResultatUe = em.merge(resultatUeCollectionResultatUe);
                if (oldIdVersionCalculOfResultatUeCollectionResultatUe != null) {
                    oldIdVersionCalculOfResultatUeCollectionResultatUe.getResultatUeCollection().remove(resultatUeCollectionResultatUe);
                    oldIdVersionCalculOfResultatUeCollectionResultatUe = em.merge(oldIdVersionCalculOfResultatUeCollectionResultatUe);
                }
            }
            for (ResultatMatiere resultatMatiereCollectionResultatMatiere : versionCalcul.getResultatMatiereCollection()) {
                VersionCalcul oldIdVersionCalculOfResultatMatiereCollectionResultatMatiere = resultatMatiereCollectionResultatMatiere.getIdVersionCalcul();
                resultatMatiereCollectionResultatMatiere.setIdVersionCalcul(versionCalcul);
                resultatMatiereCollectionResultatMatiere = em.merge(resultatMatiereCollectionResultatMatiere);
                if (oldIdVersionCalculOfResultatMatiereCollectionResultatMatiere != null) {
                    oldIdVersionCalculOfResultatMatiereCollectionResultatMatiere.getResultatMatiereCollection().remove(resultatMatiereCollectionResultatMatiere);
                    oldIdVersionCalculOfResultatMatiereCollectionResultatMatiere = em.merge(oldIdVersionCalculOfResultatMatiereCollectionResultatMatiere);
                }
            }
            for (ResultatSemestre resultatSemestreCollectionResultatSemestre : versionCalcul.getResultatSemestreCollection()) {
                VersionCalcul oldIdVersionCalculOfResultatSemestreCollectionResultatSemestre = resultatSemestreCollectionResultatSemestre.getIdVersionCalcul();
                resultatSemestreCollectionResultatSemestre.setIdVersionCalcul(versionCalcul);
                resultatSemestreCollectionResultatSemestre = em.merge(resultatSemestreCollectionResultatSemestre);
                if (oldIdVersionCalculOfResultatSemestreCollectionResultatSemestre != null) {
                    oldIdVersionCalculOfResultatSemestreCollectionResultatSemestre.getResultatSemestreCollection().remove(resultatSemestreCollectionResultatSemestre);
                    oldIdVersionCalculOfResultatSemestreCollectionResultatSemestre = em.merge(oldIdVersionCalculOfResultatSemestreCollectionResultatSemestre);
                }
            }
            for (Bulletin bulletinCollectionBulletin : versionCalcul.getBulletinCollection()) {
                VersionCalcul oldIdVersionCalculOfBulletinCollectionBulletin = bulletinCollectionBulletin.getIdVersionCalcul();
                bulletinCollectionBulletin.setIdVersionCalcul(versionCalcul);
                bulletinCollectionBulletin = em.merge(bulletinCollectionBulletin);
                if (oldIdVersionCalculOfBulletinCollectionBulletin != null) {
                    oldIdVersionCalculOfBulletinCollectionBulletin.getBulletinCollection().remove(bulletinCollectionBulletin);
                    oldIdVersionCalculOfBulletinCollectionBulletin = em.merge(oldIdVersionCalculOfBulletinCollectionBulletin);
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

    public void edit(VersionCalcul versionCalcul) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            VersionCalcul persistentVersionCalcul = em.find(VersionCalcul.class, versionCalcul.getIdVersionCalcul());
            Inscription idInscriptionOld = persistentVersionCalcul.getIdInscription();
            Inscription idInscriptionNew = versionCalcul.getIdInscription();
            ProgrammeAcademique idProgrammeOld = persistentVersionCalcul.getIdProgramme();
            ProgrammeAcademique idProgrammeNew = versionCalcul.getIdProgramme();
            Semestre idSemestreOld = persistentVersionCalcul.getIdSemestre();
            Semestre idSemestreNew = versionCalcul.getIdSemestre();
            Utilisateur idUtilisateurOld = persistentVersionCalcul.getIdUtilisateur();
            Utilisateur idUtilisateurNew = versionCalcul.getIdUtilisateur();
            Collection<ResultatUe> resultatUeCollectionOld = persistentVersionCalcul.getResultatUeCollection();
            Collection<ResultatUe> resultatUeCollectionNew = versionCalcul.getResultatUeCollection();
            Collection<ResultatMatiere> resultatMatiereCollectionOld = persistentVersionCalcul.getResultatMatiereCollection();
            Collection<ResultatMatiere> resultatMatiereCollectionNew = versionCalcul.getResultatMatiereCollection();
            Collection<ResultatSemestre> resultatSemestreCollectionOld = persistentVersionCalcul.getResultatSemestreCollection();
            Collection<ResultatSemestre> resultatSemestreCollectionNew = versionCalcul.getResultatSemestreCollection();
            Collection<Bulletin> bulletinCollectionOld = persistentVersionCalcul.getBulletinCollection();
            Collection<Bulletin> bulletinCollectionNew = versionCalcul.getBulletinCollection();
            List<String> illegalOrphanMessages = null;
            for (ResultatUe resultatUeCollectionOldResultatUe : resultatUeCollectionOld) {
                if (!resultatUeCollectionNew.contains(resultatUeCollectionOldResultatUe)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatUe " + resultatUeCollectionOldResultatUe + " since its idVersionCalcul field is not nullable.");
                }
            }
            for (ResultatMatiere resultatMatiereCollectionOldResultatMatiere : resultatMatiereCollectionOld) {
                if (!resultatMatiereCollectionNew.contains(resultatMatiereCollectionOldResultatMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatMatiere " + resultatMatiereCollectionOldResultatMatiere + " since its idVersionCalcul field is not nullable.");
                }
            }
            for (ResultatSemestre resultatSemestreCollectionOldResultatSemestre : resultatSemestreCollectionOld) {
                if (!resultatSemestreCollectionNew.contains(resultatSemestreCollectionOldResultatSemestre)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ResultatSemestre " + resultatSemestreCollectionOldResultatSemestre + " since its idVersionCalcul field is not nullable.");
                }
            }
            for (Bulletin bulletinCollectionOldBulletin : bulletinCollectionOld) {
                if (!bulletinCollectionNew.contains(bulletinCollectionOldBulletin)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Bulletin " + bulletinCollectionOldBulletin + " since its idVersionCalcul field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idInscriptionNew != null) {
                idInscriptionNew = em.getReference(idInscriptionNew.getClass(), idInscriptionNew.getIdInscription());
                versionCalcul.setIdInscription(idInscriptionNew);
            }
            if (idProgrammeNew != null) {
                idProgrammeNew = em.getReference(idProgrammeNew.getClass(), idProgrammeNew.getIdProgramme());
                versionCalcul.setIdProgramme(idProgrammeNew);
            }
            if (idSemestreNew != null) {
                idSemestreNew = em.getReference(idSemestreNew.getClass(), idSemestreNew.getIdSemestre());
                versionCalcul.setIdSemestre(idSemestreNew);
            }
            if (idUtilisateurNew != null) {
                idUtilisateurNew = em.getReference(idUtilisateurNew.getClass(), idUtilisateurNew.getIdUtilisateur());
                versionCalcul.setIdUtilisateur(idUtilisateurNew);
            }
            Collection<ResultatUe> attachedResultatUeCollectionNew = new ArrayList<ResultatUe>();
            for (ResultatUe resultatUeCollectionNewResultatUeToAttach : resultatUeCollectionNew) {
                resultatUeCollectionNewResultatUeToAttach = em.getReference(resultatUeCollectionNewResultatUeToAttach.getClass(), resultatUeCollectionNewResultatUeToAttach.getIdResultatUe());
                attachedResultatUeCollectionNew.add(resultatUeCollectionNewResultatUeToAttach);
            }
            resultatUeCollectionNew = attachedResultatUeCollectionNew;
            versionCalcul.setResultatUeCollection(resultatUeCollectionNew);
            Collection<ResultatMatiere> attachedResultatMatiereCollectionNew = new ArrayList<ResultatMatiere>();
            for (ResultatMatiere resultatMatiereCollectionNewResultatMatiereToAttach : resultatMatiereCollectionNew) {
                resultatMatiereCollectionNewResultatMatiereToAttach = em.getReference(resultatMatiereCollectionNewResultatMatiereToAttach.getClass(), resultatMatiereCollectionNewResultatMatiereToAttach.getIdResultatMatiere());
                attachedResultatMatiereCollectionNew.add(resultatMatiereCollectionNewResultatMatiereToAttach);
            }
            resultatMatiereCollectionNew = attachedResultatMatiereCollectionNew;
            versionCalcul.setResultatMatiereCollection(resultatMatiereCollectionNew);
            Collection<ResultatSemestre> attachedResultatSemestreCollectionNew = new ArrayList<ResultatSemestre>();
            for (ResultatSemestre resultatSemestreCollectionNewResultatSemestreToAttach : resultatSemestreCollectionNew) {
                resultatSemestreCollectionNewResultatSemestreToAttach = em.getReference(resultatSemestreCollectionNewResultatSemestreToAttach.getClass(), resultatSemestreCollectionNewResultatSemestreToAttach.getIdResultatSemestre());
                attachedResultatSemestreCollectionNew.add(resultatSemestreCollectionNewResultatSemestreToAttach);
            }
            resultatSemestreCollectionNew = attachedResultatSemestreCollectionNew;
            versionCalcul.setResultatSemestreCollection(resultatSemestreCollectionNew);
            Collection<Bulletin> attachedBulletinCollectionNew = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionNewBulletinToAttach : bulletinCollectionNew) {
                bulletinCollectionNewBulletinToAttach = em.getReference(bulletinCollectionNewBulletinToAttach.getClass(), bulletinCollectionNewBulletinToAttach.getIdBulletin());
                attachedBulletinCollectionNew.add(bulletinCollectionNewBulletinToAttach);
            }
            bulletinCollectionNew = attachedBulletinCollectionNew;
            versionCalcul.setBulletinCollection(bulletinCollectionNew);
            versionCalcul = em.merge(versionCalcul);
            if (idInscriptionOld != null && !idInscriptionOld.equals(idInscriptionNew)) {
                idInscriptionOld.getVersionCalculCollection().remove(versionCalcul);
                idInscriptionOld = em.merge(idInscriptionOld);
            }
            if (idInscriptionNew != null && !idInscriptionNew.equals(idInscriptionOld)) {
                idInscriptionNew.getVersionCalculCollection().add(versionCalcul);
                idInscriptionNew = em.merge(idInscriptionNew);
            }
            if (idProgrammeOld != null && !idProgrammeOld.equals(idProgrammeNew)) {
                idProgrammeOld.getVersionCalculCollection().remove(versionCalcul);
                idProgrammeOld = em.merge(idProgrammeOld);
            }
            if (idProgrammeNew != null && !idProgrammeNew.equals(idProgrammeOld)) {
                idProgrammeNew.getVersionCalculCollection().add(versionCalcul);
                idProgrammeNew = em.merge(idProgrammeNew);
            }
            if (idSemestreOld != null && !idSemestreOld.equals(idSemestreNew)) {
                idSemestreOld.getVersionCalculCollection().remove(versionCalcul);
                idSemestreOld = em.merge(idSemestreOld);
            }
            if (idSemestreNew != null && !idSemestreNew.equals(idSemestreOld)) {
                idSemestreNew.getVersionCalculCollection().add(versionCalcul);
                idSemestreNew = em.merge(idSemestreNew);
            }
            if (idUtilisateurOld != null && !idUtilisateurOld.equals(idUtilisateurNew)) {
                idUtilisateurOld.getVersionCalculCollection().remove(versionCalcul);
                idUtilisateurOld = em.merge(idUtilisateurOld);
            }
            if (idUtilisateurNew != null && !idUtilisateurNew.equals(idUtilisateurOld)) {
                idUtilisateurNew.getVersionCalculCollection().add(versionCalcul);
                idUtilisateurNew = em.merge(idUtilisateurNew);
            }
            for (ResultatUe resultatUeCollectionNewResultatUe : resultatUeCollectionNew) {
                if (!resultatUeCollectionOld.contains(resultatUeCollectionNewResultatUe)) {
                    VersionCalcul oldIdVersionCalculOfResultatUeCollectionNewResultatUe = resultatUeCollectionNewResultatUe.getIdVersionCalcul();
                    resultatUeCollectionNewResultatUe.setIdVersionCalcul(versionCalcul);
                    resultatUeCollectionNewResultatUe = em.merge(resultatUeCollectionNewResultatUe);
                    if (oldIdVersionCalculOfResultatUeCollectionNewResultatUe != null && !oldIdVersionCalculOfResultatUeCollectionNewResultatUe.equals(versionCalcul)) {
                        oldIdVersionCalculOfResultatUeCollectionNewResultatUe.getResultatUeCollection().remove(resultatUeCollectionNewResultatUe);
                        oldIdVersionCalculOfResultatUeCollectionNewResultatUe = em.merge(oldIdVersionCalculOfResultatUeCollectionNewResultatUe);
                    }
                }
            }
            for (ResultatMatiere resultatMatiereCollectionNewResultatMatiere : resultatMatiereCollectionNew) {
                if (!resultatMatiereCollectionOld.contains(resultatMatiereCollectionNewResultatMatiere)) {
                    VersionCalcul oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere = resultatMatiereCollectionNewResultatMatiere.getIdVersionCalcul();
                    resultatMatiereCollectionNewResultatMatiere.setIdVersionCalcul(versionCalcul);
                    resultatMatiereCollectionNewResultatMatiere = em.merge(resultatMatiereCollectionNewResultatMatiere);
                    if (oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere != null && !oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere.equals(versionCalcul)) {
                        oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere.getResultatMatiereCollection().remove(resultatMatiereCollectionNewResultatMatiere);
                        oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere = em.merge(oldIdVersionCalculOfResultatMatiereCollectionNewResultatMatiere);
                    }
                }
            }
            for (ResultatSemestre resultatSemestreCollectionNewResultatSemestre : resultatSemestreCollectionNew) {
                if (!resultatSemestreCollectionOld.contains(resultatSemestreCollectionNewResultatSemestre)) {
                    VersionCalcul oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre = resultatSemestreCollectionNewResultatSemestre.getIdVersionCalcul();
                    resultatSemestreCollectionNewResultatSemestre.setIdVersionCalcul(versionCalcul);
                    resultatSemestreCollectionNewResultatSemestre = em.merge(resultatSemestreCollectionNewResultatSemestre);
                    if (oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre != null && !oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre.equals(versionCalcul)) {
                        oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre.getResultatSemestreCollection().remove(resultatSemestreCollectionNewResultatSemestre);
                        oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre = em.merge(oldIdVersionCalculOfResultatSemestreCollectionNewResultatSemestre);
                    }
                }
            }
            for (Bulletin bulletinCollectionNewBulletin : bulletinCollectionNew) {
                if (!bulletinCollectionOld.contains(bulletinCollectionNewBulletin)) {
                    VersionCalcul oldIdVersionCalculOfBulletinCollectionNewBulletin = bulletinCollectionNewBulletin.getIdVersionCalcul();
                    bulletinCollectionNewBulletin.setIdVersionCalcul(versionCalcul);
                    bulletinCollectionNewBulletin = em.merge(bulletinCollectionNewBulletin);
                    if (oldIdVersionCalculOfBulletinCollectionNewBulletin != null && !oldIdVersionCalculOfBulletinCollectionNewBulletin.equals(versionCalcul)) {
                        oldIdVersionCalculOfBulletinCollectionNewBulletin.getBulletinCollection().remove(bulletinCollectionNewBulletin);
                        oldIdVersionCalculOfBulletinCollectionNewBulletin = em.merge(oldIdVersionCalculOfBulletinCollectionNewBulletin);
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
                Long id = versionCalcul.getIdVersionCalcul();
                if (findVersionCalcul(id) == null) {
                    throw new NonexistentEntityException("The versionCalcul with id " + id + " no longer exists.");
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
            VersionCalcul versionCalcul;
            try {
                versionCalcul = em.getReference(VersionCalcul.class, id);
                versionCalcul.getIdVersionCalcul();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The versionCalcul with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<ResultatUe> resultatUeCollectionOrphanCheck = versionCalcul.getResultatUeCollection();
            for (ResultatUe resultatUeCollectionOrphanCheckResultatUe : resultatUeCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This VersionCalcul (" + versionCalcul + ") cannot be destroyed since the ResultatUe " + resultatUeCollectionOrphanCheckResultatUe + " in its resultatUeCollection field has a non-nullable idVersionCalcul field.");
            }
            Collection<ResultatMatiere> resultatMatiereCollectionOrphanCheck = versionCalcul.getResultatMatiereCollection();
            for (ResultatMatiere resultatMatiereCollectionOrphanCheckResultatMatiere : resultatMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This VersionCalcul (" + versionCalcul + ") cannot be destroyed since the ResultatMatiere " + resultatMatiereCollectionOrphanCheckResultatMatiere + " in its resultatMatiereCollection field has a non-nullable idVersionCalcul field.");
            }
            Collection<ResultatSemestre> resultatSemestreCollectionOrphanCheck = versionCalcul.getResultatSemestreCollection();
            for (ResultatSemestre resultatSemestreCollectionOrphanCheckResultatSemestre : resultatSemestreCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This VersionCalcul (" + versionCalcul + ") cannot be destroyed since the ResultatSemestre " + resultatSemestreCollectionOrphanCheckResultatSemestre + " in its resultatSemestreCollection field has a non-nullable idVersionCalcul field.");
            }
            Collection<Bulletin> bulletinCollectionOrphanCheck = versionCalcul.getBulletinCollection();
            for (Bulletin bulletinCollectionOrphanCheckBulletin : bulletinCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This VersionCalcul (" + versionCalcul + ") cannot be destroyed since the Bulletin " + bulletinCollectionOrphanCheckBulletin + " in its bulletinCollection field has a non-nullable idVersionCalcul field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Inscription idInscription = versionCalcul.getIdInscription();
            if (idInscription != null) {
                idInscription.getVersionCalculCollection().remove(versionCalcul);
                idInscription = em.merge(idInscription);
            }
            ProgrammeAcademique idProgramme = versionCalcul.getIdProgramme();
            if (idProgramme != null) {
                idProgramme.getVersionCalculCollection().remove(versionCalcul);
                idProgramme = em.merge(idProgramme);
            }
            Semestre idSemestre = versionCalcul.getIdSemestre();
            if (idSemestre != null) {
                idSemestre.getVersionCalculCollection().remove(versionCalcul);
                idSemestre = em.merge(idSemestre);
            }
            Utilisateur idUtilisateur = versionCalcul.getIdUtilisateur();
            if (idUtilisateur != null) {
                idUtilisateur.getVersionCalculCollection().remove(versionCalcul);
                idUtilisateur = em.merge(idUtilisateur);
            }
            em.remove(versionCalcul);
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

    public List<VersionCalcul> findVersionCalculEntities() {
        return findVersionCalculEntities(true, -1, -1);
    }

    public List<VersionCalcul> findVersionCalculEntities(int maxResults, int firstResult) {
        return findVersionCalculEntities(false, maxResults, firstResult);
    }

    private List<VersionCalcul> findVersionCalculEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(VersionCalcul.class));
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

    public VersionCalcul findVersionCalcul(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(VersionCalcul.class, id);
        } finally {
            em.close();
        }
    }

    public int getVersionCalculCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<VersionCalcul> rt = cq.from(VersionCalcul.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
