/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.Classe;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Filiere;
import com.mycompany.myexam.test.Niveau;
import com.mycompany.myexam.test.ProgrammeAcademique;
import java.util.ArrayList;
import java.util.Collection;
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
public class ClasseJpaController implements Serializable {

    public ClasseJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Classe classe) throws RollbackFailureException, Exception {
        if (classe.getProgrammeAcademiqueCollection() == null) {
            classe.setProgrammeAcademiqueCollection(new ArrayList<ProgrammeAcademique>());
        }
        if (classe.getInscriptionCollection() == null) {
            classe.setInscriptionCollection(new ArrayList<Inscription>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Filiere idFiliere = classe.getIdFiliere();
            if (idFiliere != null) {
                idFiliere = em.getReference(idFiliere.getClass(), idFiliere.getIdFiliere());
                classe.setIdFiliere(idFiliere);
            }
            Niveau idNiveau = classe.getIdNiveau();
            if (idNiveau != null) {
                idNiveau = em.getReference(idNiveau.getClass(), idNiveau.getIdNiveau());
                classe.setIdNiveau(idNiveau);
            }
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollection = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademiqueToAttach : classe.getProgrammeAcademiqueCollection()) {
                programmeAcademiqueCollectionProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollection.add(programmeAcademiqueCollectionProgrammeAcademiqueToAttach);
            }
            classe.setProgrammeAcademiqueCollection(attachedProgrammeAcademiqueCollection);
            Collection<Inscription> attachedInscriptionCollection = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionInscriptionToAttach : classe.getInscriptionCollection()) {
                inscriptionCollectionInscriptionToAttach = em.getReference(inscriptionCollectionInscriptionToAttach.getClass(), inscriptionCollectionInscriptionToAttach.getIdInscription());
                attachedInscriptionCollection.add(inscriptionCollectionInscriptionToAttach);
            }
            classe.setInscriptionCollection(attachedInscriptionCollection);
            em.persist(classe);
            if (idFiliere != null) {
                idFiliere.getClasseCollection().add(classe);
                idFiliere = em.merge(idFiliere);
            }
            if (idNiveau != null) {
                idNiveau.getClasseCollection().add(classe);
                idNiveau = em.merge(idNiveau);
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademique : classe.getProgrammeAcademiqueCollection()) {
                Classe oldIdClasseOfProgrammeAcademiqueCollectionProgrammeAcademique = programmeAcademiqueCollectionProgrammeAcademique.getIdClasse();
                programmeAcademiqueCollectionProgrammeAcademique.setIdClasse(classe);
                programmeAcademiqueCollectionProgrammeAcademique = em.merge(programmeAcademiqueCollectionProgrammeAcademique);
                if (oldIdClasseOfProgrammeAcademiqueCollectionProgrammeAcademique != null) {
                    oldIdClasseOfProgrammeAcademiqueCollectionProgrammeAcademique.getProgrammeAcademiqueCollection().remove(programmeAcademiqueCollectionProgrammeAcademique);
                    oldIdClasseOfProgrammeAcademiqueCollectionProgrammeAcademique = em.merge(oldIdClasseOfProgrammeAcademiqueCollectionProgrammeAcademique);
                }
            }
            for (Inscription inscriptionCollectionInscription : classe.getInscriptionCollection()) {
                Classe oldIdClasseOfInscriptionCollectionInscription = inscriptionCollectionInscription.getIdClasse();
                inscriptionCollectionInscription.setIdClasse(classe);
                inscriptionCollectionInscription = em.merge(inscriptionCollectionInscription);
                if (oldIdClasseOfInscriptionCollectionInscription != null) {
                    oldIdClasseOfInscriptionCollectionInscription.getInscriptionCollection().remove(inscriptionCollectionInscription);
                    oldIdClasseOfInscriptionCollectionInscription = em.merge(oldIdClasseOfInscriptionCollectionInscription);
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

    public void edit(Classe classe) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Classe persistentClasse = em.find(Classe.class, classe.getIdClasse());
            Filiere idFiliereOld = persistentClasse.getIdFiliere();
            Filiere idFiliereNew = classe.getIdFiliere();
            Niveau idNiveauOld = persistentClasse.getIdNiveau();
            Niveau idNiveauNew = classe.getIdNiveau();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionOld = persistentClasse.getProgrammeAcademiqueCollection();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionNew = classe.getProgrammeAcademiqueCollection();
            Collection<Inscription> inscriptionCollectionOld = persistentClasse.getInscriptionCollection();
            Collection<Inscription> inscriptionCollectionNew = classe.getInscriptionCollection();
            List<String> illegalOrphanMessages = null;
            for (ProgrammeAcademique programmeAcademiqueCollectionOldProgrammeAcademique : programmeAcademiqueCollectionOld) {
                if (!programmeAcademiqueCollectionNew.contains(programmeAcademiqueCollectionOldProgrammeAcademique)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ProgrammeAcademique " + programmeAcademiqueCollectionOldProgrammeAcademique + " since its idClasse field is not nullable.");
                }
            }
            for (Inscription inscriptionCollectionOldInscription : inscriptionCollectionOld) {
                if (!inscriptionCollectionNew.contains(inscriptionCollectionOldInscription)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Inscription " + inscriptionCollectionOldInscription + " since its idClasse field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idFiliereNew != null) {
                idFiliereNew = em.getReference(idFiliereNew.getClass(), idFiliereNew.getIdFiliere());
                classe.setIdFiliere(idFiliereNew);
            }
            if (idNiveauNew != null) {
                idNiveauNew = em.getReference(idNiveauNew.getClass(), idNiveauNew.getIdNiveau());
                classe.setIdNiveau(idNiveauNew);
            }
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollectionNew = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach : programmeAcademiqueCollectionNew) {
                programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollectionNew.add(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach);
            }
            programmeAcademiqueCollectionNew = attachedProgrammeAcademiqueCollectionNew;
            classe.setProgrammeAcademiqueCollection(programmeAcademiqueCollectionNew);
            Collection<Inscription> attachedInscriptionCollectionNew = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionNewInscriptionToAttach : inscriptionCollectionNew) {
                inscriptionCollectionNewInscriptionToAttach = em.getReference(inscriptionCollectionNewInscriptionToAttach.getClass(), inscriptionCollectionNewInscriptionToAttach.getIdInscription());
                attachedInscriptionCollectionNew.add(inscriptionCollectionNewInscriptionToAttach);
            }
            inscriptionCollectionNew = attachedInscriptionCollectionNew;
            classe.setInscriptionCollection(inscriptionCollectionNew);
            classe = em.merge(classe);
            if (idFiliereOld != null && !idFiliereOld.equals(idFiliereNew)) {
                idFiliereOld.getClasseCollection().remove(classe);
                idFiliereOld = em.merge(idFiliereOld);
            }
            if (idFiliereNew != null && !idFiliereNew.equals(idFiliereOld)) {
                idFiliereNew.getClasseCollection().add(classe);
                idFiliereNew = em.merge(idFiliereNew);
            }
            if (idNiveauOld != null && !idNiveauOld.equals(idNiveauNew)) {
                idNiveauOld.getClasseCollection().remove(classe);
                idNiveauOld = em.merge(idNiveauOld);
            }
            if (idNiveauNew != null && !idNiveauNew.equals(idNiveauOld)) {
                idNiveauNew.getClasseCollection().add(classe);
                idNiveauNew = em.merge(idNiveauNew);
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademique : programmeAcademiqueCollectionNew) {
                if (!programmeAcademiqueCollectionOld.contains(programmeAcademiqueCollectionNewProgrammeAcademique)) {
                    Classe oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique = programmeAcademiqueCollectionNewProgrammeAcademique.getIdClasse();
                    programmeAcademiqueCollectionNewProgrammeAcademique.setIdClasse(classe);
                    programmeAcademiqueCollectionNewProgrammeAcademique = em.merge(programmeAcademiqueCollectionNewProgrammeAcademique);
                    if (oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique != null && !oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique.equals(classe)) {
                        oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique.getProgrammeAcademiqueCollection().remove(programmeAcademiqueCollectionNewProgrammeAcademique);
                        oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique = em.merge(oldIdClasseOfProgrammeAcademiqueCollectionNewProgrammeAcademique);
                    }
                }
            }
            for (Inscription inscriptionCollectionNewInscription : inscriptionCollectionNew) {
                if (!inscriptionCollectionOld.contains(inscriptionCollectionNewInscription)) {
                    Classe oldIdClasseOfInscriptionCollectionNewInscription = inscriptionCollectionNewInscription.getIdClasse();
                    inscriptionCollectionNewInscription.setIdClasse(classe);
                    inscriptionCollectionNewInscription = em.merge(inscriptionCollectionNewInscription);
                    if (oldIdClasseOfInscriptionCollectionNewInscription != null && !oldIdClasseOfInscriptionCollectionNewInscription.equals(classe)) {
                        oldIdClasseOfInscriptionCollectionNewInscription.getInscriptionCollection().remove(inscriptionCollectionNewInscription);
                        oldIdClasseOfInscriptionCollectionNewInscription = em.merge(oldIdClasseOfInscriptionCollectionNewInscription);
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
                Long id = classe.getIdClasse();
                if (findClasse(id) == null) {
                    throw new NonexistentEntityException("The classe with id " + id + " no longer exists.");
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
            Classe classe;
            try {
                classe = em.getReference(Classe.class, id);
                classe.getIdClasse();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The classe with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionOrphanCheck = classe.getProgrammeAcademiqueCollection();
            for (ProgrammeAcademique programmeAcademiqueCollectionOrphanCheckProgrammeAcademique : programmeAcademiqueCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Classe (" + classe + ") cannot be destroyed since the ProgrammeAcademique " + programmeAcademiqueCollectionOrphanCheckProgrammeAcademique + " in its programmeAcademiqueCollection field has a non-nullable idClasse field.");
            }
            Collection<Inscription> inscriptionCollectionOrphanCheck = classe.getInscriptionCollection();
            for (Inscription inscriptionCollectionOrphanCheckInscription : inscriptionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Classe (" + classe + ") cannot be destroyed since the Inscription " + inscriptionCollectionOrphanCheckInscription + " in its inscriptionCollection field has a non-nullable idClasse field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Filiere idFiliere = classe.getIdFiliere();
            if (idFiliere != null) {
                idFiliere.getClasseCollection().remove(classe);
                idFiliere = em.merge(idFiliere);
            }
            Niveau idNiveau = classe.getIdNiveau();
            if (idNiveau != null) {
                idNiveau.getClasseCollection().remove(classe);
                idNiveau = em.merge(idNiveau);
            }
            em.remove(classe);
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

    public List<Classe> findClasseEntities() {
        return findClasseEntities(true, -1, -1);
    }

    public List<Classe> findClasseEntities(int maxResults, int firstResult) {
        return findClasseEntities(false, maxResults, firstResult);
    }

    private List<Classe> findClasseEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Classe.class));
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

    public Classe findClasse(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Classe.class, id);
        } finally {
            em.close();
        }
    }

    public int getClasseCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Classe> rt = cq.from(Classe.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
