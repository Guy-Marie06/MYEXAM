/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.mycompany.myexam.test.AnneeAcademique;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.Conseil;
import java.util.ArrayList;
import java.util.Collection;
import com.mycompany.myexam.test.ProgrammeAcademique;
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
public class AnneeAcademiqueJpaController implements Serializable {

    public AnneeAcademiqueJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(AnneeAcademique anneeAcademique) throws RollbackFailureException, Exception {
        if (anneeAcademique.getConseilCollection() == null) {
            anneeAcademique.setConseilCollection(new ArrayList<Conseil>());
        }
        if (anneeAcademique.getProgrammeAcademiqueCollection() == null) {
            anneeAcademique.setProgrammeAcademiqueCollection(new ArrayList<ProgrammeAcademique>());
        }
        if (anneeAcademique.getInscriptionCollection() == null) {
            anneeAcademique.setInscriptionCollection(new ArrayList<Inscription>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = anneeAcademique.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                anneeAcademique.setIdEtablissement(idEtablissement);
            }
            Collection<Conseil> attachedConseilCollection = new ArrayList<Conseil>();
            for (Conseil conseilCollectionConseilToAttach : anneeAcademique.getConseilCollection()) {
                conseilCollectionConseilToAttach = em.getReference(conseilCollectionConseilToAttach.getClass(), conseilCollectionConseilToAttach.getIdConseil());
                attachedConseilCollection.add(conseilCollectionConseilToAttach);
            }
            anneeAcademique.setConseilCollection(attachedConseilCollection);
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollection = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademiqueToAttach : anneeAcademique.getProgrammeAcademiqueCollection()) {
                programmeAcademiqueCollectionProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollection.add(programmeAcademiqueCollectionProgrammeAcademiqueToAttach);
            }
            anneeAcademique.setProgrammeAcademiqueCollection(attachedProgrammeAcademiqueCollection);
            Collection<Inscription> attachedInscriptionCollection = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionInscriptionToAttach : anneeAcademique.getInscriptionCollection()) {
                inscriptionCollectionInscriptionToAttach = em.getReference(inscriptionCollectionInscriptionToAttach.getClass(), inscriptionCollectionInscriptionToAttach.getIdInscription());
                attachedInscriptionCollection.add(inscriptionCollectionInscriptionToAttach);
            }
            anneeAcademique.setInscriptionCollection(attachedInscriptionCollection);
            em.persist(anneeAcademique);
            if (idEtablissement != null) {
                idEtablissement.getAnneeAcademiqueCollection().add(anneeAcademique);
                idEtablissement = em.merge(idEtablissement);
            }
            for (Conseil conseilCollectionConseil : anneeAcademique.getConseilCollection()) {
                AnneeAcademique oldIdAnneeOfConseilCollectionConseil = conseilCollectionConseil.getIdAnnee();
                conseilCollectionConseil.setIdAnnee(anneeAcademique);
                conseilCollectionConseil = em.merge(conseilCollectionConseil);
                if (oldIdAnneeOfConseilCollectionConseil != null) {
                    oldIdAnneeOfConseilCollectionConseil.getConseilCollection().remove(conseilCollectionConseil);
                    oldIdAnneeOfConseilCollectionConseil = em.merge(oldIdAnneeOfConseilCollectionConseil);
                }
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionProgrammeAcademique : anneeAcademique.getProgrammeAcademiqueCollection()) {
                AnneeAcademique oldIdAnneeOfProgrammeAcademiqueCollectionProgrammeAcademique = programmeAcademiqueCollectionProgrammeAcademique.getIdAnnee();
                programmeAcademiqueCollectionProgrammeAcademique.setIdAnnee(anneeAcademique);
                programmeAcademiqueCollectionProgrammeAcademique = em.merge(programmeAcademiqueCollectionProgrammeAcademique);
                if (oldIdAnneeOfProgrammeAcademiqueCollectionProgrammeAcademique != null) {
                    oldIdAnneeOfProgrammeAcademiqueCollectionProgrammeAcademique.getProgrammeAcademiqueCollection().remove(programmeAcademiqueCollectionProgrammeAcademique);
                    oldIdAnneeOfProgrammeAcademiqueCollectionProgrammeAcademique = em.merge(oldIdAnneeOfProgrammeAcademiqueCollectionProgrammeAcademique);
                }
            }
            for (Inscription inscriptionCollectionInscription : anneeAcademique.getInscriptionCollection()) {
                AnneeAcademique oldIdAnneeOfInscriptionCollectionInscription = inscriptionCollectionInscription.getIdAnnee();
                inscriptionCollectionInscription.setIdAnnee(anneeAcademique);
                inscriptionCollectionInscription = em.merge(inscriptionCollectionInscription);
                if (oldIdAnneeOfInscriptionCollectionInscription != null) {
                    oldIdAnneeOfInscriptionCollectionInscription.getInscriptionCollection().remove(inscriptionCollectionInscription);
                    oldIdAnneeOfInscriptionCollectionInscription = em.merge(oldIdAnneeOfInscriptionCollectionInscription);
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

    public void edit(AnneeAcademique anneeAcademique) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            AnneeAcademique persistentAnneeAcademique = em.find(AnneeAcademique.class, anneeAcademique.getIdAnnee());
            Etablissement idEtablissementOld = persistentAnneeAcademique.getIdEtablissement();
            Etablissement idEtablissementNew = anneeAcademique.getIdEtablissement();
            Collection<Conseil> conseilCollectionOld = persistentAnneeAcademique.getConseilCollection();
            Collection<Conseil> conseilCollectionNew = anneeAcademique.getConseilCollection();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionOld = persistentAnneeAcademique.getProgrammeAcademiqueCollection();
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionNew = anneeAcademique.getProgrammeAcademiqueCollection();
            Collection<Inscription> inscriptionCollectionOld = persistentAnneeAcademique.getInscriptionCollection();
            Collection<Inscription> inscriptionCollectionNew = anneeAcademique.getInscriptionCollection();
            List<String> illegalOrphanMessages = null;
            for (Conseil conseilCollectionOldConseil : conseilCollectionOld) {
                if (!conseilCollectionNew.contains(conseilCollectionOldConseil)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Conseil " + conseilCollectionOldConseil + " since its idAnnee field is not nullable.");
                }
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionOldProgrammeAcademique : programmeAcademiqueCollectionOld) {
                if (!programmeAcademiqueCollectionNew.contains(programmeAcademiqueCollectionOldProgrammeAcademique)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain ProgrammeAcademique " + programmeAcademiqueCollectionOldProgrammeAcademique + " since its idAnnee field is not nullable.");
                }
            }
            for (Inscription inscriptionCollectionOldInscription : inscriptionCollectionOld) {
                if (!inscriptionCollectionNew.contains(inscriptionCollectionOldInscription)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Inscription " + inscriptionCollectionOldInscription + " since its idAnnee field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                anneeAcademique.setIdEtablissement(idEtablissementNew);
            }
            Collection<Conseil> attachedConseilCollectionNew = new ArrayList<Conseil>();
            for (Conseil conseilCollectionNewConseilToAttach : conseilCollectionNew) {
                conseilCollectionNewConseilToAttach = em.getReference(conseilCollectionNewConseilToAttach.getClass(), conseilCollectionNewConseilToAttach.getIdConseil());
                attachedConseilCollectionNew.add(conseilCollectionNewConseilToAttach);
            }
            conseilCollectionNew = attachedConseilCollectionNew;
            anneeAcademique.setConseilCollection(conseilCollectionNew);
            Collection<ProgrammeAcademique> attachedProgrammeAcademiqueCollectionNew = new ArrayList<ProgrammeAcademique>();
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach : programmeAcademiqueCollectionNew) {
                programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach = em.getReference(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getClass(), programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach.getIdProgramme());
                attachedProgrammeAcademiqueCollectionNew.add(programmeAcademiqueCollectionNewProgrammeAcademiqueToAttach);
            }
            programmeAcademiqueCollectionNew = attachedProgrammeAcademiqueCollectionNew;
            anneeAcademique.setProgrammeAcademiqueCollection(programmeAcademiqueCollectionNew);
            Collection<Inscription> attachedInscriptionCollectionNew = new ArrayList<Inscription>();
            for (Inscription inscriptionCollectionNewInscriptionToAttach : inscriptionCollectionNew) {
                inscriptionCollectionNewInscriptionToAttach = em.getReference(inscriptionCollectionNewInscriptionToAttach.getClass(), inscriptionCollectionNewInscriptionToAttach.getIdInscription());
                attachedInscriptionCollectionNew.add(inscriptionCollectionNewInscriptionToAttach);
            }
            inscriptionCollectionNew = attachedInscriptionCollectionNew;
            anneeAcademique.setInscriptionCollection(inscriptionCollectionNew);
            anneeAcademique = em.merge(anneeAcademique);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getAnneeAcademiqueCollection().remove(anneeAcademique);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getAnneeAcademiqueCollection().add(anneeAcademique);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            for (Conseil conseilCollectionNewConseil : conseilCollectionNew) {
                if (!conseilCollectionOld.contains(conseilCollectionNewConseil)) {
                    AnneeAcademique oldIdAnneeOfConseilCollectionNewConseil = conseilCollectionNewConseil.getIdAnnee();
                    conseilCollectionNewConseil.setIdAnnee(anneeAcademique);
                    conseilCollectionNewConseil = em.merge(conseilCollectionNewConseil);
                    if (oldIdAnneeOfConseilCollectionNewConseil != null && !oldIdAnneeOfConseilCollectionNewConseil.equals(anneeAcademique)) {
                        oldIdAnneeOfConseilCollectionNewConseil.getConseilCollection().remove(conseilCollectionNewConseil);
                        oldIdAnneeOfConseilCollectionNewConseil = em.merge(oldIdAnneeOfConseilCollectionNewConseil);
                    }
                }
            }
            for (ProgrammeAcademique programmeAcademiqueCollectionNewProgrammeAcademique : programmeAcademiqueCollectionNew) {
                if (!programmeAcademiqueCollectionOld.contains(programmeAcademiqueCollectionNewProgrammeAcademique)) {
                    AnneeAcademique oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique = programmeAcademiqueCollectionNewProgrammeAcademique.getIdAnnee();
                    programmeAcademiqueCollectionNewProgrammeAcademique.setIdAnnee(anneeAcademique);
                    programmeAcademiqueCollectionNewProgrammeAcademique = em.merge(programmeAcademiqueCollectionNewProgrammeAcademique);
                    if (oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique != null && !oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique.equals(anneeAcademique)) {
                        oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique.getProgrammeAcademiqueCollection().remove(programmeAcademiqueCollectionNewProgrammeAcademique);
                        oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique = em.merge(oldIdAnneeOfProgrammeAcademiqueCollectionNewProgrammeAcademique);
                    }
                }
            }
            for (Inscription inscriptionCollectionNewInscription : inscriptionCollectionNew) {
                if (!inscriptionCollectionOld.contains(inscriptionCollectionNewInscription)) {
                    AnneeAcademique oldIdAnneeOfInscriptionCollectionNewInscription = inscriptionCollectionNewInscription.getIdAnnee();
                    inscriptionCollectionNewInscription.setIdAnnee(anneeAcademique);
                    inscriptionCollectionNewInscription = em.merge(inscriptionCollectionNewInscription);
                    if (oldIdAnneeOfInscriptionCollectionNewInscription != null && !oldIdAnneeOfInscriptionCollectionNewInscription.equals(anneeAcademique)) {
                        oldIdAnneeOfInscriptionCollectionNewInscription.getInscriptionCollection().remove(inscriptionCollectionNewInscription);
                        oldIdAnneeOfInscriptionCollectionNewInscription = em.merge(oldIdAnneeOfInscriptionCollectionNewInscription);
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
                Long id = anneeAcademique.getIdAnnee();
                if (findAnneeAcademique(id) == null) {
                    throw new NonexistentEntityException("The anneeAcademique with id " + id + " no longer exists.");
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
            AnneeAcademique anneeAcademique;
            try {
                anneeAcademique = em.getReference(AnneeAcademique.class, id);
                anneeAcademique.getIdAnnee();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The anneeAcademique with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Collection<Conseil> conseilCollectionOrphanCheck = anneeAcademique.getConseilCollection();
            for (Conseil conseilCollectionOrphanCheckConseil : conseilCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This AnneeAcademique (" + anneeAcademique + ") cannot be destroyed since the Conseil " + conseilCollectionOrphanCheckConseil + " in its conseilCollection field has a non-nullable idAnnee field.");
            }
            Collection<ProgrammeAcademique> programmeAcademiqueCollectionOrphanCheck = anneeAcademique.getProgrammeAcademiqueCollection();
            for (ProgrammeAcademique programmeAcademiqueCollectionOrphanCheckProgrammeAcademique : programmeAcademiqueCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This AnneeAcademique (" + anneeAcademique + ") cannot be destroyed since the ProgrammeAcademique " + programmeAcademiqueCollectionOrphanCheckProgrammeAcademique + " in its programmeAcademiqueCollection field has a non-nullable idAnnee field.");
            }
            Collection<Inscription> inscriptionCollectionOrphanCheck = anneeAcademique.getInscriptionCollection();
            for (Inscription inscriptionCollectionOrphanCheckInscription : inscriptionCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This AnneeAcademique (" + anneeAcademique + ") cannot be destroyed since the Inscription " + inscriptionCollectionOrphanCheckInscription + " in its inscriptionCollection field has a non-nullable idAnnee field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = anneeAcademique.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getAnneeAcademiqueCollection().remove(anneeAcademique);
                idEtablissement = em.merge(idEtablissement);
            }
            em.remove(anneeAcademique);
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

    public List<AnneeAcademique> findAnneeAcademiqueEntities() {
        return findAnneeAcademiqueEntities(true, -1, -1);
    }

    public List<AnneeAcademique> findAnneeAcademiqueEntities(int maxResults, int firstResult) {
        return findAnneeAcademiqueEntities(false, maxResults, firstResult);
    }

    private List<AnneeAcademique> findAnneeAcademiqueEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(AnneeAcademique.class));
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

    public AnneeAcademique findAnneeAcademique(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(AnneeAcademique.class, id);
        } finally {
            em.close();
        }
    }

    public int getAnneeAcademiqueCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<AnneeAcademique> rt = cq.from(AnneeAcademique.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
