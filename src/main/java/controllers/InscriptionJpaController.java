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
import com.mycompany.myexam.test.Classe;
import com.mycompany.myexam.test.Etudiant;
import com.mycompany.myexam.test.Note;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.VersionCalcul;
import com.mycompany.myexam.test.DecisionConseil;
import com.mycompany.myexam.test.Bulletin;
import com.mycompany.myexam.test.Inscription;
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
public class InscriptionJpaController implements Serializable {

    public InscriptionJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Inscription inscription) throws RollbackFailureException, Exception {
        if (inscription.getNoteCollection() == null) {
            inscription.setNoteCollection(new ArrayList<Note>());
        }
        if (inscription.getVersionCalculCollection() == null) {
            inscription.setVersionCalculCollection(new ArrayList<VersionCalcul>());
        }
        if (inscription.getDecisionConseilCollection() == null) {
            inscription.setDecisionConseilCollection(new ArrayList<DecisionConseil>());
        }
        if (inscription.getBulletinCollection() == null) {
            inscription.setBulletinCollection(new ArrayList<Bulletin>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AnneeAcademique idAnnee = inscription.getIdAnnee();
            if (idAnnee != null) {
                idAnnee = em.getReference(idAnnee.getClass(), idAnnee.getIdAnnee());
                inscription.setIdAnnee(idAnnee);
            }
            Classe idClasse = inscription.getIdClasse();
            if (idClasse != null) {
                idClasse = em.getReference(idClasse.getClass(), idClasse.getIdClasse());
                inscription.setIdClasse(idClasse);
            }
            Etudiant idEtudiant = inscription.getIdEtudiant();
            if (idEtudiant != null) {
                idEtudiant = em.getReference(idEtudiant.getClass(), idEtudiant.getIdEtudiant());
                inscription.setIdEtudiant(idEtudiant);
            }
            Collection<Note> attachedNoteCollection = new ArrayList<Note>();
            for (Note noteCollectionNoteToAttach : inscription.getNoteCollection()) {
                noteCollectionNoteToAttach = em.getReference(noteCollectionNoteToAttach.getClass(), noteCollectionNoteToAttach.getIdNote());
                attachedNoteCollection.add(noteCollectionNoteToAttach);
            }
            inscription.setNoteCollection(attachedNoteCollection);
            Collection<VersionCalcul> attachedVersionCalculCollection = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionVersionCalculToAttach : inscription.getVersionCalculCollection()) {
                versionCalculCollectionVersionCalculToAttach = em.getReference(versionCalculCollectionVersionCalculToAttach.getClass(), versionCalculCollectionVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollection.add(versionCalculCollectionVersionCalculToAttach);
            }
            inscription.setVersionCalculCollection(attachedVersionCalculCollection);
            Collection<DecisionConseil> attachedDecisionConseilCollection = new ArrayList<DecisionConseil>();
            for (DecisionConseil decisionConseilCollectionDecisionConseilToAttach : inscription.getDecisionConseilCollection()) {
                decisionConseilCollectionDecisionConseilToAttach = em.getReference(decisionConseilCollectionDecisionConseilToAttach.getClass(), decisionConseilCollectionDecisionConseilToAttach.getIdDecision());
                attachedDecisionConseilCollection.add(decisionConseilCollectionDecisionConseilToAttach);
            }
            inscription.setDecisionConseilCollection(attachedDecisionConseilCollection);
            Collection<Bulletin> attachedBulletinCollection = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionBulletinToAttach : inscription.getBulletinCollection()) {
                bulletinCollectionBulletinToAttach = em.getReference(bulletinCollectionBulletinToAttach.getClass(), bulletinCollectionBulletinToAttach.getIdBulletin());
                attachedBulletinCollection.add(bulletinCollectionBulletinToAttach);
            }
            inscription.setBulletinCollection(attachedBulletinCollection);
            em.persist(inscription);
            if (idAnnee != null) {
                idAnnee.getInscriptionCollection().add(inscription);
                idAnnee = em.merge(idAnnee);
            }
            if (idClasse != null) {
                idClasse.getInscriptionCollection().add(inscription);
                idClasse = em.merge(idClasse);
            }
            if (idEtudiant != null) {
                idEtudiant.getInscriptionCollection().add(inscription);
                idEtudiant = em.merge(idEtudiant);
            }
            for (Note noteCollectionNote : inscription.getNoteCollection()) {
                Inscription oldIdInscriptionOfNoteCollectionNote = noteCollectionNote.getIdInscription();
                noteCollectionNote.setIdInscription(inscription);
                noteCollectionNote = em.merge(noteCollectionNote);
                if (oldIdInscriptionOfNoteCollectionNote != null) {
                    oldIdInscriptionOfNoteCollectionNote.getNoteCollection().remove(noteCollectionNote);
                    oldIdInscriptionOfNoteCollectionNote = em.merge(oldIdInscriptionOfNoteCollectionNote);
                }
            }
            for (VersionCalcul versionCalculCollectionVersionCalcul : inscription.getVersionCalculCollection()) {
                Inscription oldIdInscriptionOfVersionCalculCollectionVersionCalcul = versionCalculCollectionVersionCalcul.getIdInscription();
                versionCalculCollectionVersionCalcul.setIdInscription(inscription);
                versionCalculCollectionVersionCalcul = em.merge(versionCalculCollectionVersionCalcul);
                if (oldIdInscriptionOfVersionCalculCollectionVersionCalcul != null) {
                    oldIdInscriptionOfVersionCalculCollectionVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionVersionCalcul);
                    oldIdInscriptionOfVersionCalculCollectionVersionCalcul = em.merge(oldIdInscriptionOfVersionCalculCollectionVersionCalcul);
                }
            }
            for (DecisionConseil decisionConseilCollectionDecisionConseil : inscription.getDecisionConseilCollection()) {
                Inscription oldIdInscriptionOfDecisionConseilCollectionDecisionConseil = decisionConseilCollectionDecisionConseil.getIdInscription();
                decisionConseilCollectionDecisionConseil.setIdInscription(inscription);
                decisionConseilCollectionDecisionConseil = em.merge(decisionConseilCollectionDecisionConseil);
                if (oldIdInscriptionOfDecisionConseilCollectionDecisionConseil != null) {
                    oldIdInscriptionOfDecisionConseilCollectionDecisionConseil.getDecisionConseilCollection().remove(decisionConseilCollectionDecisionConseil);
                    oldIdInscriptionOfDecisionConseilCollectionDecisionConseil = em.merge(oldIdInscriptionOfDecisionConseilCollectionDecisionConseil);
                }
            }
            for (Bulletin bulletinCollectionBulletin : inscription.getBulletinCollection()) {
                Inscription oldIdInscriptionOfBulletinCollectionBulletin = bulletinCollectionBulletin.getIdInscription();
                bulletinCollectionBulletin.setIdInscription(inscription);
                bulletinCollectionBulletin = em.merge(bulletinCollectionBulletin);
                if (oldIdInscriptionOfBulletinCollectionBulletin != null) {
                    oldIdInscriptionOfBulletinCollectionBulletin.getBulletinCollection().remove(bulletinCollectionBulletin);
                    oldIdInscriptionOfBulletinCollectionBulletin = em.merge(oldIdInscriptionOfBulletinCollectionBulletin);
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

    public void edit(Inscription inscription) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Inscription persistentInscription = em.find(Inscription.class, inscription.getIdInscription());
            AnneeAcademique idAnneeOld = persistentInscription.getIdAnnee();
            AnneeAcademique idAnneeNew = inscription.getIdAnnee();
            Classe idClasseOld = persistentInscription.getIdClasse();
            Classe idClasseNew = inscription.getIdClasse();
            Etudiant idEtudiantOld = persistentInscription.getIdEtudiant();
            Etudiant idEtudiantNew = inscription.getIdEtudiant();
            Collection<Note> noteCollectionOld = persistentInscription.getNoteCollection();
            Collection<Note> noteCollectionNew = inscription.getNoteCollection();
            Collection<VersionCalcul> versionCalculCollectionOld = persistentInscription.getVersionCalculCollection();
            Collection<VersionCalcul> versionCalculCollectionNew = inscription.getVersionCalculCollection();
            Collection<DecisionConseil> decisionConseilCollectionOld = persistentInscription.getDecisionConseilCollection();
            Collection<DecisionConseil> decisionConseilCollectionNew = inscription.getDecisionConseilCollection();
            Collection<Bulletin> bulletinCollectionOld = persistentInscription.getBulletinCollection();
            Collection<Bulletin> bulletinCollectionNew = inscription.getBulletinCollection();
            List<String> illegalOrphanMessages = null;
            for (Note noteCollectionOldNote : noteCollectionOld) {
                if (!noteCollectionNew.contains(noteCollectionOldNote)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Note " + noteCollectionOldNote + " since its idInscription field is not nullable.");
                }
            }
            for (VersionCalcul versionCalculCollectionOldVersionCalcul : versionCalculCollectionOld) {
                if (!versionCalculCollectionNew.contains(versionCalculCollectionOldVersionCalcul)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain VersionCalcul " + versionCalculCollectionOldVersionCalcul + " since its idInscription field is not nullable.");
                }
            }
            for (DecisionConseil decisionConseilCollectionOldDecisionConseil : decisionConseilCollectionOld) {
                if (!decisionConseilCollectionNew.contains(decisionConseilCollectionOldDecisionConseil)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain DecisionConseil " + decisionConseilCollectionOldDecisionConseil + " since its idInscription field is not nullable.");
                }
            }
            for (Bulletin bulletinCollectionOldBulletin : bulletinCollectionOld) {
                if (!bulletinCollectionNew.contains(bulletinCollectionOldBulletin)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Bulletin " + bulletinCollectionOldBulletin + " since its idInscription field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idAnneeNew != null) {
                idAnneeNew = em.getReference(idAnneeNew.getClass(), idAnneeNew.getIdAnnee());
                inscription.setIdAnnee(idAnneeNew);
            }
            if (idClasseNew != null) {
                idClasseNew = em.getReference(idClasseNew.getClass(), idClasseNew.getIdClasse());
                inscription.setIdClasse(idClasseNew);
            }
            if (idEtudiantNew != null) {
                idEtudiantNew = em.getReference(idEtudiantNew.getClass(), idEtudiantNew.getIdEtudiant());
                inscription.setIdEtudiant(idEtudiantNew);
            }
            Collection<Note> attachedNoteCollectionNew = new ArrayList<Note>();
            for (Note noteCollectionNewNoteToAttach : noteCollectionNew) {
                noteCollectionNewNoteToAttach = em.getReference(noteCollectionNewNoteToAttach.getClass(), noteCollectionNewNoteToAttach.getIdNote());
                attachedNoteCollectionNew.add(noteCollectionNewNoteToAttach);
            }
            noteCollectionNew = attachedNoteCollectionNew;
            inscription.setNoteCollection(noteCollectionNew);
            Collection<VersionCalcul> attachedVersionCalculCollectionNew = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionNewVersionCalculToAttach : versionCalculCollectionNew) {
                versionCalculCollectionNewVersionCalculToAttach = em.getReference(versionCalculCollectionNewVersionCalculToAttach.getClass(), versionCalculCollectionNewVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollectionNew.add(versionCalculCollectionNewVersionCalculToAttach);
            }
            versionCalculCollectionNew = attachedVersionCalculCollectionNew;
            inscription.setVersionCalculCollection(versionCalculCollectionNew);
            Collection<DecisionConseil> attachedDecisionConseilCollectionNew = new ArrayList<DecisionConseil>();
            for (DecisionConseil decisionConseilCollectionNewDecisionConseilToAttach : decisionConseilCollectionNew) {
                decisionConseilCollectionNewDecisionConseilToAttach = em.getReference(decisionConseilCollectionNewDecisionConseilToAttach.getClass(), decisionConseilCollectionNewDecisionConseilToAttach.getIdDecision());
                attachedDecisionConseilCollectionNew.add(decisionConseilCollectionNewDecisionConseilToAttach);
            }
            decisionConseilCollectionNew = attachedDecisionConseilCollectionNew;
            inscription.setDecisionConseilCollection(decisionConseilCollectionNew);
            Collection<Bulletin> attachedBulletinCollectionNew = new ArrayList<Bulletin>();
            for (Bulletin bulletinCollectionNewBulletinToAttach : bulletinCollectionNew) {
                bulletinCollectionNewBulletinToAttach = em.getReference(bulletinCollectionNewBulletinToAttach.getClass(), bulletinCollectionNewBulletinToAttach.getIdBulletin());
                attachedBulletinCollectionNew.add(bulletinCollectionNewBulletinToAttach);
            }
            bulletinCollectionNew = attachedBulletinCollectionNew;
            inscription.setBulletinCollection(bulletinCollectionNew);
            inscription = em.merge(inscription);
            if (idAnneeOld != null && !idAnneeOld.equals(idAnneeNew)) {
                idAnneeOld.getInscriptionCollection().remove(inscription);
                idAnneeOld = em.merge(idAnneeOld);
            }
            if (idAnneeNew != null && !idAnneeNew.equals(idAnneeOld)) {
                idAnneeNew.getInscriptionCollection().add(inscription);
                idAnneeNew = em.merge(idAnneeNew);
            }
            if (idClasseOld != null && !idClasseOld.equals(idClasseNew)) {
                idClasseOld.getInscriptionCollection().remove(inscription);
                idClasseOld = em.merge(idClasseOld);
            }
            if (idClasseNew != null && !idClasseNew.equals(idClasseOld)) {
                idClasseNew.getInscriptionCollection().add(inscription);
                idClasseNew = em.merge(idClasseNew);
            }
            if (idEtudiantOld != null && !idEtudiantOld.equals(idEtudiantNew)) {
                idEtudiantOld.getInscriptionCollection().remove(inscription);
                idEtudiantOld = em.merge(idEtudiantOld);
            }
            if (idEtudiantNew != null && !idEtudiantNew.equals(idEtudiantOld)) {
                idEtudiantNew.getInscriptionCollection().add(inscription);
                idEtudiantNew = em.merge(idEtudiantNew);
            }
            for (Note noteCollectionNewNote : noteCollectionNew) {
                if (!noteCollectionOld.contains(noteCollectionNewNote)) {
                    Inscription oldIdInscriptionOfNoteCollectionNewNote = noteCollectionNewNote.getIdInscription();
                    noteCollectionNewNote.setIdInscription(inscription);
                    noteCollectionNewNote = em.merge(noteCollectionNewNote);
                    if (oldIdInscriptionOfNoteCollectionNewNote != null && !oldIdInscriptionOfNoteCollectionNewNote.equals(inscription)) {
                        oldIdInscriptionOfNoteCollectionNewNote.getNoteCollection().remove(noteCollectionNewNote);
                        oldIdInscriptionOfNoteCollectionNewNote = em.merge(oldIdInscriptionOfNoteCollectionNewNote);
                    }
                }
            }
            for (VersionCalcul versionCalculCollectionNewVersionCalcul : versionCalculCollectionNew) {
                if (!versionCalculCollectionOld.contains(versionCalculCollectionNewVersionCalcul)) {
                    Inscription oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul = versionCalculCollectionNewVersionCalcul.getIdInscription();
                    versionCalculCollectionNewVersionCalcul.setIdInscription(inscription);
                    versionCalculCollectionNewVersionCalcul = em.merge(versionCalculCollectionNewVersionCalcul);
                    if (oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul != null && !oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul.equals(inscription)) {
                        oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionNewVersionCalcul);
                        oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul = em.merge(oldIdInscriptionOfVersionCalculCollectionNewVersionCalcul);
                    }
                }
            }
            for (DecisionConseil decisionConseilCollectionNewDecisionConseil : decisionConseilCollectionNew) {
                if (!decisionConseilCollectionOld.contains(decisionConseilCollectionNewDecisionConseil)) {
                    Inscription oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil = decisionConseilCollectionNewDecisionConseil.getIdInscription();
                    decisionConseilCollectionNewDecisionConseil.setIdInscription(inscription);
                    decisionConseilCollectionNewDecisionConseil = em.merge(decisionConseilCollectionNewDecisionConseil);
                    if (oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil != null && !oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil.equals(inscription)) {
                        oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil.getDecisionConseilCollection().remove(decisionConseilCollectionNewDecisionConseil);
                        oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil = em.merge(oldIdInscriptionOfDecisionConseilCollectionNewDecisionConseil);
                    }
                }
            }
            for (Bulletin bulletinCollectionNewBulletin : bulletinCollectionNew) {
                if (!bulletinCollectionOld.contains(bulletinCollectionNewBulletin)) {
                    Inscription oldIdInscriptionOfBulletinCollectionNewBulletin = bulletinCollectionNewBulletin.getIdInscription();
                    bulletinCollectionNewBulletin.setIdInscription(inscription);
                    bulletinCollectionNewBulletin = em.merge(bulletinCollectionNewBulletin);
                    if (oldIdInscriptionOfBulletinCollectionNewBulletin != null && !oldIdInscriptionOfBulletinCollectionNewBulletin.equals(inscription)) {
                        oldIdInscriptionOfBulletinCollectionNewBulletin.getBulletinCollection().remove(bulletinCollectionNewBulletin);
                        oldIdInscriptionOfBulletinCollectionNewBulletin = em.merge(oldIdInscriptionOfBulletinCollectionNewBulletin);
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
                Long id = inscription.getIdInscription();
                if (findInscription(id) == null) {
                    throw new NonexistentEntityException("The inscription with id " + id + " no longer exists.");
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
            Inscription inscription;
            try {
                inscription = em.getReference(Inscription.class, id);
                inscription.getIdInscription();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The inscription with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Note> noteCollectionOrphanCheck = inscription.getNoteCollection();
            for (Note noteCollectionOrphanCheckNote : noteCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Inscription (" + inscription + ") cannot be destroyed since the Note " + noteCollectionOrphanCheckNote + " in its noteCollection field has a non-nullable idInscription field.");
            }
            Collection<VersionCalcul> versionCalculCollectionOrphanCheck = inscription.getVersionCalculCollection();
            for (VersionCalcul versionCalculCollectionOrphanCheckVersionCalcul : versionCalculCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Inscription (" + inscription + ") cannot be destroyed since the VersionCalcul " + versionCalculCollectionOrphanCheckVersionCalcul + " in its versionCalculCollection field has a non-nullable idInscription field.");
            }
            Collection<DecisionConseil> decisionConseilCollectionOrphanCheck = inscription.getDecisionConseilCollection();
            for (DecisionConseil decisionConseilCollectionOrphanCheckDecisionConseil : decisionConseilCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Inscription (" + inscription + ") cannot be destroyed since the DecisionConseil " + decisionConseilCollectionOrphanCheckDecisionConseil + " in its decisionConseilCollection field has a non-nullable idInscription field.");
            }
            Collection<Bulletin> bulletinCollectionOrphanCheck = inscription.getBulletinCollection();
            for (Bulletin bulletinCollectionOrphanCheckBulletin : bulletinCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Inscription (" + inscription + ") cannot be destroyed since the Bulletin " + bulletinCollectionOrphanCheckBulletin + " in its bulletinCollection field has a non-nullable idInscription field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            AnneeAcademique idAnnee = inscription.getIdAnnee();
            if (idAnnee != null) {
                idAnnee.getInscriptionCollection().remove(inscription);
                idAnnee = em.merge(idAnnee);
            }
            Classe idClasse = inscription.getIdClasse();
            if (idClasse != null) {
                idClasse.getInscriptionCollection().remove(inscription);
                idClasse = em.merge(idClasse);
            }
            Etudiant idEtudiant = inscription.getIdEtudiant();
            if (idEtudiant != null) {
                idEtudiant.getInscriptionCollection().remove(inscription);
                idEtudiant = em.merge(idEtudiant);
            }
            em.remove(inscription);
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

    public List<Inscription> findInscriptionEntities() {
        return findInscriptionEntities(true, -1, -1);
    }

    public List<Inscription> findInscriptionEntities(int maxResults, int firstResult) {
        return findInscriptionEntities(false, maxResults, firstResult);
    }

    private List<Inscription> findInscriptionEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Inscription.class));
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

    public Inscription findInscription(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Inscription.class, id);
        } finally {
            em.close();
        }
    }

    public int getInscriptionCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Inscription> rt = cq.from(Inscription.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
