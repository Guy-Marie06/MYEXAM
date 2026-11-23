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
import com.mycompany.myexam.test.Evaluation;
import com.mycompany.myexam.test.Inscription;
import com.mycompany.myexam.test.Utilisateur;
import com.mycompany.myexam.test.DetailResultatMatiere;
import com.mycompany.myexam.test.Note;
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
public class NoteJpaController implements Serializable {

    public NoteJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Note note) throws RollbackFailureException, Exception {
        if (note.getDetailResultatMatiereCollection() == null) {
            note.setDetailResultatMatiereCollection(new ArrayList<DetailResultatMatiere>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Evaluation idEvaluation = note.getIdEvaluation();
            if (idEvaluation != null) {
                idEvaluation = em.getReference(idEvaluation.getClass(), idEvaluation.getIdEvaluation());
                note.setIdEvaluation(idEvaluation);
            }
            Inscription idInscription = note.getIdInscription();
            if (idInscription != null) {
                idInscription = em.getReference(idInscription.getClass(), idInscription.getIdInscription());
                note.setIdInscription(idInscription);
            }
            Utilisateur idSaisiePar = note.getIdSaisiePar();
            if (idSaisiePar != null) {
                idSaisiePar = em.getReference(idSaisiePar.getClass(), idSaisiePar.getIdUtilisateur());
                note.setIdSaisiePar(idSaisiePar);
            }
            Collection<DetailResultatMatiere> attachedDetailResultatMatiereCollection = new ArrayList<DetailResultatMatiere>();
            for (DetailResultatMatiere detailResultatMatiereCollectionDetailResultatMatiereToAttach : note.getDetailResultatMatiereCollection()) {
                detailResultatMatiereCollectionDetailResultatMatiereToAttach = em.getReference(detailResultatMatiereCollectionDetailResultatMatiereToAttach.getClass(), detailResultatMatiereCollectionDetailResultatMatiereToAttach.getIdDetail());
                attachedDetailResultatMatiereCollection.add(detailResultatMatiereCollectionDetailResultatMatiereToAttach);
            }
            note.setDetailResultatMatiereCollection(attachedDetailResultatMatiereCollection);
            em.persist(note);
            if (idEvaluation != null) {
                idEvaluation.getNoteCollection().add(note);
                idEvaluation = em.merge(idEvaluation);
            }
            if (idInscription != null) {
                idInscription.getNoteCollection().add(note);
                idInscription = em.merge(idInscription);
            }
            if (idSaisiePar != null) {
                idSaisiePar.getNoteCollection().add(note);
                idSaisiePar = em.merge(idSaisiePar);
            }
            for (DetailResultatMatiere detailResultatMatiereCollectionDetailResultatMatiere : note.getDetailResultatMatiereCollection()) {
                Note oldIdNoteOfDetailResultatMatiereCollectionDetailResultatMatiere = detailResultatMatiereCollectionDetailResultatMatiere.getIdNote();
                detailResultatMatiereCollectionDetailResultatMatiere.setIdNote(note);
                detailResultatMatiereCollectionDetailResultatMatiere = em.merge(detailResultatMatiereCollectionDetailResultatMatiere);
                if (oldIdNoteOfDetailResultatMatiereCollectionDetailResultatMatiere != null) {
                    oldIdNoteOfDetailResultatMatiereCollectionDetailResultatMatiere.getDetailResultatMatiereCollection().remove(detailResultatMatiereCollectionDetailResultatMatiere);
                    oldIdNoteOfDetailResultatMatiereCollectionDetailResultatMatiere = em.merge(oldIdNoteOfDetailResultatMatiereCollectionDetailResultatMatiere);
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

    public void edit(Note note) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Note persistentNote = em.find(Note.class, note.getIdNote());
            Evaluation idEvaluationOld = persistentNote.getIdEvaluation();
            Evaluation idEvaluationNew = note.getIdEvaluation();
            Inscription idInscriptionOld = persistentNote.getIdInscription();
            Inscription idInscriptionNew = note.getIdInscription();
            Utilisateur idSaisieParOld = persistentNote.getIdSaisiePar();
            Utilisateur idSaisieParNew = note.getIdSaisiePar();
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionOld = persistentNote.getDetailResultatMatiereCollection();
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionNew = note.getDetailResultatMatiereCollection();
            List<String> illegalOrphanMessages = null;
            for (DetailResultatMatiere detailResultatMatiereCollectionOldDetailResultatMatiere : detailResultatMatiereCollectionOld) {
                if (!detailResultatMatiereCollectionNew.contains(detailResultatMatiereCollectionOldDetailResultatMatiere)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain DetailResultatMatiere " + detailResultatMatiereCollectionOldDetailResultatMatiere + " since its idNote field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEvaluationNew != null) {
                idEvaluationNew = em.getReference(idEvaluationNew.getClass(), idEvaluationNew.getIdEvaluation());
                note.setIdEvaluation(idEvaluationNew);
            }
            if (idInscriptionNew != null) {
                idInscriptionNew = em.getReference(idInscriptionNew.getClass(), idInscriptionNew.getIdInscription());
                note.setIdInscription(idInscriptionNew);
            }
            if (idSaisieParNew != null) {
                idSaisieParNew = em.getReference(idSaisieParNew.getClass(), idSaisieParNew.getIdUtilisateur());
                note.setIdSaisiePar(idSaisieParNew);
            }
            Collection<DetailResultatMatiere> attachedDetailResultatMatiereCollectionNew = new ArrayList<DetailResultatMatiere>();
            for (DetailResultatMatiere detailResultatMatiereCollectionNewDetailResultatMatiereToAttach : detailResultatMatiereCollectionNew) {
                detailResultatMatiereCollectionNewDetailResultatMatiereToAttach = em.getReference(detailResultatMatiereCollectionNewDetailResultatMatiereToAttach.getClass(), detailResultatMatiereCollectionNewDetailResultatMatiereToAttach.getIdDetail());
                attachedDetailResultatMatiereCollectionNew.add(detailResultatMatiereCollectionNewDetailResultatMatiereToAttach);
            }
            detailResultatMatiereCollectionNew = attachedDetailResultatMatiereCollectionNew;
            note.setDetailResultatMatiereCollection(detailResultatMatiereCollectionNew);
            note = em.merge(note);
            if (idEvaluationOld != null && !idEvaluationOld.equals(idEvaluationNew)) {
                idEvaluationOld.getNoteCollection().remove(note);
                idEvaluationOld = em.merge(idEvaluationOld);
            }
            if (idEvaluationNew != null && !idEvaluationNew.equals(idEvaluationOld)) {
                idEvaluationNew.getNoteCollection().add(note);
                idEvaluationNew = em.merge(idEvaluationNew);
            }
            if (idInscriptionOld != null && !idInscriptionOld.equals(idInscriptionNew)) {
                idInscriptionOld.getNoteCollection().remove(note);
                idInscriptionOld = em.merge(idInscriptionOld);
            }
            if (idInscriptionNew != null && !idInscriptionNew.equals(idInscriptionOld)) {
                idInscriptionNew.getNoteCollection().add(note);
                idInscriptionNew = em.merge(idInscriptionNew);
            }
            if (idSaisieParOld != null && !idSaisieParOld.equals(idSaisieParNew)) {
                idSaisieParOld.getNoteCollection().remove(note);
                idSaisieParOld = em.merge(idSaisieParOld);
            }
            if (idSaisieParNew != null && !idSaisieParNew.equals(idSaisieParOld)) {
                idSaisieParNew.getNoteCollection().add(note);
                idSaisieParNew = em.merge(idSaisieParNew);
            }
            for (DetailResultatMatiere detailResultatMatiereCollectionNewDetailResultatMatiere : detailResultatMatiereCollectionNew) {
                if (!detailResultatMatiereCollectionOld.contains(detailResultatMatiereCollectionNewDetailResultatMatiere)) {
                    Note oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere = detailResultatMatiereCollectionNewDetailResultatMatiere.getIdNote();
                    detailResultatMatiereCollectionNewDetailResultatMatiere.setIdNote(note);
                    detailResultatMatiereCollectionNewDetailResultatMatiere = em.merge(detailResultatMatiereCollectionNewDetailResultatMatiere);
                    if (oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere != null && !oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere.equals(note)) {
                        oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere.getDetailResultatMatiereCollection().remove(detailResultatMatiereCollectionNewDetailResultatMatiere);
                        oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere = em.merge(oldIdNoteOfDetailResultatMatiereCollectionNewDetailResultatMatiere);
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
                Long id = note.getIdNote();
                if (findNote(id) == null) {
                    throw new NonexistentEntityException("The note with id " + id + " no longer exists.");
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
            Note note;
            try {
                note = em.getReference(Note.class, id);
                note.getIdNote();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The note with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<DetailResultatMatiere> detailResultatMatiereCollectionOrphanCheck = note.getDetailResultatMatiereCollection();
            for (DetailResultatMatiere detailResultatMatiereCollectionOrphanCheckDetailResultatMatiere : detailResultatMatiereCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Note (" + note + ") cannot be destroyed since the DetailResultatMatiere " + detailResultatMatiereCollectionOrphanCheckDetailResultatMatiere + " in its detailResultatMatiereCollection field has a non-nullable idNote field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Evaluation idEvaluation = note.getIdEvaluation();
            if (idEvaluation != null) {
                idEvaluation.getNoteCollection().remove(note);
                idEvaluation = em.merge(idEvaluation);
            }
            Inscription idInscription = note.getIdInscription();
            if (idInscription != null) {
                idInscription.getNoteCollection().remove(note);
                idInscription = em.merge(idInscription);
            }
            Utilisateur idSaisiePar = note.getIdSaisiePar();
            if (idSaisiePar != null) {
                idSaisiePar.getNoteCollection().remove(note);
                idSaisiePar = em.merge(idSaisiePar);
            }
            em.remove(note);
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

    public List<Note> findNoteEntities() {
        return findNoteEntities(true, -1, -1);
    }

    public List<Note> findNoteEntities(int maxResults, int firstResult) {
        return findNoteEntities(false, maxResults, firstResult);
    }

    private List<Note> findNoteEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Note.class));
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

    public Note findNote(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Note.class, id);
        } finally {
            em.close();
        }
    }

    public int getNoteCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Note> rt = cq.from(Note.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
