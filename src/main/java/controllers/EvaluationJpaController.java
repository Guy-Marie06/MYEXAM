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
import com.mycompany.myexam.test.AffectationEnseignant;
import com.mycompany.myexam.test.Evaluation;
import com.mycompany.myexam.test.Salle;
import com.mycompany.myexam.test.SessionEvaluation;
import com.mycompany.myexam.test.UeMatiere;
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
public class EvaluationJpaController implements Serializable {

    public EvaluationJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Evaluation evaluation) throws RollbackFailureException, Exception {
        if (evaluation.getNoteCollection() == null) {
            evaluation.setNoteCollection(new ArrayList<Note>());
        }
        if (evaluation.getEvaluationCollection() == null) {
            evaluation.setEvaluationCollection(new ArrayList<Evaluation>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AffectationEnseignant idAffectation = evaluation.getIdAffectation();
            if (idAffectation != null) {
                idAffectation = em.getReference(idAffectation.getClass(), idAffectation.getIdAffectation());
                evaluation.setIdAffectation(idAffectation);
            }
            Evaluation idEvaluationOrigine = evaluation.getIdEvaluationOrigine();
            if (idEvaluationOrigine != null) {
                idEvaluationOrigine = em.getReference(idEvaluationOrigine.getClass(), idEvaluationOrigine.getIdEvaluation());
                evaluation.setIdEvaluationOrigine(idEvaluationOrigine);
            }
            Salle idSalle = evaluation.getIdSalle();
            if (idSalle != null) {
                idSalle = em.getReference(idSalle.getClass(), idSalle.getIdSalle());
                evaluation.setIdSalle(idSalle);
            }
            SessionEvaluation idSession = evaluation.getIdSession();
            if (idSession != null) {
                idSession = em.getReference(idSession.getClass(), idSession.getIdSession());
                evaluation.setIdSession(idSession);
            }
            UeMatiere idUeMatiere = evaluation.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere = em.getReference(idUeMatiere.getClass(), idUeMatiere.getIdUeMatiere());
                evaluation.setIdUeMatiere(idUeMatiere);
            }
            Collection<Note> attachedNoteCollection = new ArrayList<Note>();
            for (Note noteCollectionNoteToAttach : evaluation.getNoteCollection()) {
                noteCollectionNoteToAttach = em.getReference(noteCollectionNoteToAttach.getClass(), noteCollectionNoteToAttach.getIdNote());
                attachedNoteCollection.add(noteCollectionNoteToAttach);
            }
            evaluation.setNoteCollection(attachedNoteCollection);
            Collection<Evaluation> attachedEvaluationCollection = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionEvaluationToAttach : evaluation.getEvaluationCollection()) {
                evaluationCollectionEvaluationToAttach = em.getReference(evaluationCollectionEvaluationToAttach.getClass(), evaluationCollectionEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollection.add(evaluationCollectionEvaluationToAttach);
            }
            evaluation.setEvaluationCollection(attachedEvaluationCollection);
            em.persist(evaluation);
            if (idAffectation != null) {
                idAffectation.getEvaluationCollection().add(evaluation);
                idAffectation = em.merge(idAffectation);
            }
            if (idEvaluationOrigine != null) {
                idEvaluationOrigine.getEvaluationCollection().add(evaluation);
                idEvaluationOrigine = em.merge(idEvaluationOrigine);
            }
            if (idSalle != null) {
                idSalle.getEvaluationCollection().add(evaluation);
                idSalle = em.merge(idSalle);
            }
            if (idSession != null) {
                idSession.getEvaluationCollection().add(evaluation);
                idSession = em.merge(idSession);
            }
            if (idUeMatiere != null) {
                idUeMatiere.getEvaluationCollection().add(evaluation);
                idUeMatiere = em.merge(idUeMatiere);
            }
            for (Note noteCollectionNote : evaluation.getNoteCollection()) {
                Evaluation oldIdEvaluationOfNoteCollectionNote = noteCollectionNote.getIdEvaluation();
                noteCollectionNote.setIdEvaluation(evaluation);
                noteCollectionNote = em.merge(noteCollectionNote);
                if (oldIdEvaluationOfNoteCollectionNote != null) {
                    oldIdEvaluationOfNoteCollectionNote.getNoteCollection().remove(noteCollectionNote);
                    oldIdEvaluationOfNoteCollectionNote = em.merge(oldIdEvaluationOfNoteCollectionNote);
                }
            }
            for (Evaluation evaluationCollectionEvaluation : evaluation.getEvaluationCollection()) {
                Evaluation oldIdEvaluationOrigineOfEvaluationCollectionEvaluation = evaluationCollectionEvaluation.getIdEvaluationOrigine();
                evaluationCollectionEvaluation.setIdEvaluationOrigine(evaluation);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
                if (oldIdEvaluationOrigineOfEvaluationCollectionEvaluation != null) {
                    oldIdEvaluationOrigineOfEvaluationCollectionEvaluation.getEvaluationCollection().remove(evaluationCollectionEvaluation);
                    oldIdEvaluationOrigineOfEvaluationCollectionEvaluation = em.merge(oldIdEvaluationOrigineOfEvaluationCollectionEvaluation);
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

    public void edit(Evaluation evaluation) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Evaluation persistentEvaluation = em.find(Evaluation.class, evaluation.getIdEvaluation());
            AffectationEnseignant idAffectationOld = persistentEvaluation.getIdAffectation();
            AffectationEnseignant idAffectationNew = evaluation.getIdAffectation();
            Evaluation idEvaluationOrigineOld = persistentEvaluation.getIdEvaluationOrigine();
            Evaluation idEvaluationOrigineNew = evaluation.getIdEvaluationOrigine();
            Salle idSalleOld = persistentEvaluation.getIdSalle();
            Salle idSalleNew = evaluation.getIdSalle();
            SessionEvaluation idSessionOld = persistentEvaluation.getIdSession();
            SessionEvaluation idSessionNew = evaluation.getIdSession();
            UeMatiere idUeMatiereOld = persistentEvaluation.getIdUeMatiere();
            UeMatiere idUeMatiereNew = evaluation.getIdUeMatiere();
            Collection<Note> noteCollectionOld = persistentEvaluation.getNoteCollection();
            Collection<Note> noteCollectionNew = evaluation.getNoteCollection();
            Collection<Evaluation> evaluationCollectionOld = persistentEvaluation.getEvaluationCollection();
            Collection<Evaluation> evaluationCollectionNew = evaluation.getEvaluationCollection();
            List<String> illegalOrphanMessages = null;
            for (Note noteCollectionOldNote : noteCollectionOld) {
                if (!noteCollectionNew.contains(noteCollectionOldNote)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Note " + noteCollectionOldNote + " since its idEvaluation field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idAffectationNew != null) {
                idAffectationNew = em.getReference(idAffectationNew.getClass(), idAffectationNew.getIdAffectation());
                evaluation.setIdAffectation(idAffectationNew);
            }
            if (idEvaluationOrigineNew != null) {
                idEvaluationOrigineNew = em.getReference(idEvaluationOrigineNew.getClass(), idEvaluationOrigineNew.getIdEvaluation());
                evaluation.setIdEvaluationOrigine(idEvaluationOrigineNew);
            }
            if (idSalleNew != null) {
                idSalleNew = em.getReference(idSalleNew.getClass(), idSalleNew.getIdSalle());
                evaluation.setIdSalle(idSalleNew);
            }
            if (idSessionNew != null) {
                idSessionNew = em.getReference(idSessionNew.getClass(), idSessionNew.getIdSession());
                evaluation.setIdSession(idSessionNew);
            }
            if (idUeMatiereNew != null) {
                idUeMatiereNew = em.getReference(idUeMatiereNew.getClass(), idUeMatiereNew.getIdUeMatiere());
                evaluation.setIdUeMatiere(idUeMatiereNew);
            }
            Collection<Note> attachedNoteCollectionNew = new ArrayList<Note>();
            for (Note noteCollectionNewNoteToAttach : noteCollectionNew) {
                noteCollectionNewNoteToAttach = em.getReference(noteCollectionNewNoteToAttach.getClass(), noteCollectionNewNoteToAttach.getIdNote());
                attachedNoteCollectionNew.add(noteCollectionNewNoteToAttach);
            }
            noteCollectionNew = attachedNoteCollectionNew;
            evaluation.setNoteCollection(noteCollectionNew);
            Collection<Evaluation> attachedEvaluationCollectionNew = new ArrayList<Evaluation>();
            for (Evaluation evaluationCollectionNewEvaluationToAttach : evaluationCollectionNew) {
                evaluationCollectionNewEvaluationToAttach = em.getReference(evaluationCollectionNewEvaluationToAttach.getClass(), evaluationCollectionNewEvaluationToAttach.getIdEvaluation());
                attachedEvaluationCollectionNew.add(evaluationCollectionNewEvaluationToAttach);
            }
            evaluationCollectionNew = attachedEvaluationCollectionNew;
            evaluation.setEvaluationCollection(evaluationCollectionNew);
            evaluation = em.merge(evaluation);
            if (idAffectationOld != null && !idAffectationOld.equals(idAffectationNew)) {
                idAffectationOld.getEvaluationCollection().remove(evaluation);
                idAffectationOld = em.merge(idAffectationOld);
            }
            if (idAffectationNew != null && !idAffectationNew.equals(idAffectationOld)) {
                idAffectationNew.getEvaluationCollection().add(evaluation);
                idAffectationNew = em.merge(idAffectationNew);
            }
            if (idEvaluationOrigineOld != null && !idEvaluationOrigineOld.equals(idEvaluationOrigineNew)) {
                idEvaluationOrigineOld.getEvaluationCollection().remove(evaluation);
                idEvaluationOrigineOld = em.merge(idEvaluationOrigineOld);
            }
            if (idEvaluationOrigineNew != null && !idEvaluationOrigineNew.equals(idEvaluationOrigineOld)) {
                idEvaluationOrigineNew.getEvaluationCollection().add(evaluation);
                idEvaluationOrigineNew = em.merge(idEvaluationOrigineNew);
            }
            if (idSalleOld != null && !idSalleOld.equals(idSalleNew)) {
                idSalleOld.getEvaluationCollection().remove(evaluation);
                idSalleOld = em.merge(idSalleOld);
            }
            if (idSalleNew != null && !idSalleNew.equals(idSalleOld)) {
                idSalleNew.getEvaluationCollection().add(evaluation);
                idSalleNew = em.merge(idSalleNew);
            }
            if (idSessionOld != null && !idSessionOld.equals(idSessionNew)) {
                idSessionOld.getEvaluationCollection().remove(evaluation);
                idSessionOld = em.merge(idSessionOld);
            }
            if (idSessionNew != null && !idSessionNew.equals(idSessionOld)) {
                idSessionNew.getEvaluationCollection().add(evaluation);
                idSessionNew = em.merge(idSessionNew);
            }
            if (idUeMatiereOld != null && !idUeMatiereOld.equals(idUeMatiereNew)) {
                idUeMatiereOld.getEvaluationCollection().remove(evaluation);
                idUeMatiereOld = em.merge(idUeMatiereOld);
            }
            if (idUeMatiereNew != null && !idUeMatiereNew.equals(idUeMatiereOld)) {
                idUeMatiereNew.getEvaluationCollection().add(evaluation);
                idUeMatiereNew = em.merge(idUeMatiereNew);
            }
            for (Note noteCollectionNewNote : noteCollectionNew) {
                if (!noteCollectionOld.contains(noteCollectionNewNote)) {
                    Evaluation oldIdEvaluationOfNoteCollectionNewNote = noteCollectionNewNote.getIdEvaluation();
                    noteCollectionNewNote.setIdEvaluation(evaluation);
                    noteCollectionNewNote = em.merge(noteCollectionNewNote);
                    if (oldIdEvaluationOfNoteCollectionNewNote != null && !oldIdEvaluationOfNoteCollectionNewNote.equals(evaluation)) {
                        oldIdEvaluationOfNoteCollectionNewNote.getNoteCollection().remove(noteCollectionNewNote);
                        oldIdEvaluationOfNoteCollectionNewNote = em.merge(oldIdEvaluationOfNoteCollectionNewNote);
                    }
                }
            }
            for (Evaluation evaluationCollectionOldEvaluation : evaluationCollectionOld) {
                if (!evaluationCollectionNew.contains(evaluationCollectionOldEvaluation)) {
                    evaluationCollectionOldEvaluation.setIdEvaluationOrigine(null);
                    evaluationCollectionOldEvaluation = em.merge(evaluationCollectionOldEvaluation);
                }
            }
            for (Evaluation evaluationCollectionNewEvaluation : evaluationCollectionNew) {
                if (!evaluationCollectionOld.contains(evaluationCollectionNewEvaluation)) {
                    Evaluation oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation = evaluationCollectionNewEvaluation.getIdEvaluationOrigine();
                    evaluationCollectionNewEvaluation.setIdEvaluationOrigine(evaluation);
                    evaluationCollectionNewEvaluation = em.merge(evaluationCollectionNewEvaluation);
                    if (oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation != null && !oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation.equals(evaluation)) {
                        oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation.getEvaluationCollection().remove(evaluationCollectionNewEvaluation);
                        oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation = em.merge(oldIdEvaluationOrigineOfEvaluationCollectionNewEvaluation);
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
                Long id = evaluation.getIdEvaluation();
                if (findEvaluation(id) == null) {
                    throw new NonexistentEntityException("The evaluation with id " + id + " no longer exists.");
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
            Evaluation evaluation;
            try {
                evaluation = em.getReference(Evaluation.class, id);
                evaluation.getIdEvaluation();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The evaluation with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Note> noteCollectionOrphanCheck = evaluation.getNoteCollection();
            for (Note noteCollectionOrphanCheckNote : noteCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Evaluation (" + evaluation + ") cannot be destroyed since the Note " + noteCollectionOrphanCheckNote + " in its noteCollection field has a non-nullable idEvaluation field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            AffectationEnseignant idAffectation = evaluation.getIdAffectation();
            if (idAffectation != null) {
                idAffectation.getEvaluationCollection().remove(evaluation);
                idAffectation = em.merge(idAffectation);
            }
            Evaluation idEvaluationOrigine = evaluation.getIdEvaluationOrigine();
            if (idEvaluationOrigine != null) {
                idEvaluationOrigine.getEvaluationCollection().remove(evaluation);
                idEvaluationOrigine = em.merge(idEvaluationOrigine);
            }
            Salle idSalle = evaluation.getIdSalle();
            if (idSalle != null) {
                idSalle.getEvaluationCollection().remove(evaluation);
                idSalle = em.merge(idSalle);
            }
            SessionEvaluation idSession = evaluation.getIdSession();
            if (idSession != null) {
                idSession.getEvaluationCollection().remove(evaluation);
                idSession = em.merge(idSession);
            }
            UeMatiere idUeMatiere = evaluation.getIdUeMatiere();
            if (idUeMatiere != null) {
                idUeMatiere.getEvaluationCollection().remove(evaluation);
                idUeMatiere = em.merge(idUeMatiere);
            }
            Collection<Evaluation> evaluationCollection = evaluation.getEvaluationCollection();
            for (Evaluation evaluationCollectionEvaluation : evaluationCollection) {
                evaluationCollectionEvaluation.setIdEvaluationOrigine(null);
                evaluationCollectionEvaluation = em.merge(evaluationCollectionEvaluation);
            }
            em.remove(evaluation);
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

    public List<Evaluation> findEvaluationEntities() {
        return findEvaluationEntities(true, -1, -1);
    }

    public List<Evaluation> findEvaluationEntities(int maxResults, int firstResult) {
        return findEvaluationEntities(false, maxResults, firstResult);
    }

    private List<Evaluation> findEvaluationEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Evaluation.class));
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

    public Evaluation findEvaluation(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Evaluation.class, id);
        } finally {
            em.close();
        }
    }

    public int getEvaluationCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Evaluation> rt = cq.from(Evaluation.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
