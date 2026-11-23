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
import com.mycompany.myexam.test.Role;
import com.mycompany.myexam.test.Etudiant;
import com.mycompany.myexam.test.Responsable;
import com.mycompany.myexam.test.Enseignant;
import com.mycompany.myexam.test.Note;
import com.mycompany.myexam.test.Utilisateur;
import java.util.ArrayList;
import java.util.Collection;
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
public class UtilisateurJpaController implements Serializable {

    public UtilisateurJpaController(UserTransaction utx, EntityManagerFactory emf) {
        this.utx = utx;
        this.emf = emf;
    }
    private UserTransaction utx = null;
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Utilisateur utilisateur) throws RollbackFailureException, Exception {
        if (utilisateur.getNoteCollection() == null) {
            utilisateur.setNoteCollection(new ArrayList<Note>());
        }
        if (utilisateur.getVersionCalculCollection() == null) {
            utilisateur.setVersionCalculCollection(new ArrayList<VersionCalcul>());
        }
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Etablissement idEtablissement = utilisateur.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement = em.getReference(idEtablissement.getClass(), idEtablissement.getIdEtablissement());
                utilisateur.setIdEtablissement(idEtablissement);
            }
            Role idRole = utilisateur.getIdRole();
            if (idRole != null) {
                idRole = em.getReference(idRole.getClass(), idRole.getIdRole());
                utilisateur.setIdRole(idRole);
            }
            Etudiant etudiant = utilisateur.getEtudiant();
            if (etudiant != null) {
                etudiant = em.getReference(etudiant.getClass(), etudiant.getIdEtudiant());
                utilisateur.setEtudiant(etudiant);
            }
            Responsable responsable = utilisateur.getResponsable();
            if (responsable != null) {
                responsable = em.getReference(responsable.getClass(), responsable.getIdResponsable());
                utilisateur.setResponsable(responsable);
            }
            Enseignant enseignant = utilisateur.getEnseignant();
            if (enseignant != null) {
                enseignant = em.getReference(enseignant.getClass(), enseignant.getIdEnseignant());
                utilisateur.setEnseignant(enseignant);
            }
            Collection<Note> attachedNoteCollection = new ArrayList<Note>();
            for (Note noteCollectionNoteToAttach : utilisateur.getNoteCollection()) {
                noteCollectionNoteToAttach = em.getReference(noteCollectionNoteToAttach.getClass(), noteCollectionNoteToAttach.getIdNote());
                attachedNoteCollection.add(noteCollectionNoteToAttach);
            }
            utilisateur.setNoteCollection(attachedNoteCollection);
            Collection<VersionCalcul> attachedVersionCalculCollection = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionVersionCalculToAttach : utilisateur.getVersionCalculCollection()) {
                versionCalculCollectionVersionCalculToAttach = em.getReference(versionCalculCollectionVersionCalculToAttach.getClass(), versionCalculCollectionVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollection.add(versionCalculCollectionVersionCalculToAttach);
            }
            utilisateur.setVersionCalculCollection(attachedVersionCalculCollection);
            em.persist(utilisateur);
            if (idEtablissement != null) {
                idEtablissement.getUtilisateurCollection().add(utilisateur);
                idEtablissement = em.merge(idEtablissement);
            }
            if (idRole != null) {
                idRole.getUtilisateurCollection().add(utilisateur);
                idRole = em.merge(idRole);
            }
            if (etudiant != null) {
                Utilisateur oldIdUtilisateurOfEtudiant = etudiant.getIdUtilisateur();
                if (oldIdUtilisateurOfEtudiant != null) {
                    oldIdUtilisateurOfEtudiant.setEtudiant(null);
                    oldIdUtilisateurOfEtudiant = em.merge(oldIdUtilisateurOfEtudiant);
                }
                etudiant.setIdUtilisateur(utilisateur);
                etudiant = em.merge(etudiant);
            }
            if (responsable != null) {
                Utilisateur oldIdUtilisateurOfResponsable = responsable.getIdUtilisateur();
                if (oldIdUtilisateurOfResponsable != null) {
                    oldIdUtilisateurOfResponsable.setResponsable(null);
                    oldIdUtilisateurOfResponsable = em.merge(oldIdUtilisateurOfResponsable);
                }
                responsable.setIdUtilisateur(utilisateur);
                responsable = em.merge(responsable);
            }
            if (enseignant != null) {
                Utilisateur oldIdUtilisateurOfEnseignant = enseignant.getIdUtilisateur();
                if (oldIdUtilisateurOfEnseignant != null) {
                    oldIdUtilisateurOfEnseignant.setEnseignant(null);
                    oldIdUtilisateurOfEnseignant = em.merge(oldIdUtilisateurOfEnseignant);
                }
                enseignant.setIdUtilisateur(utilisateur);
                enseignant = em.merge(enseignant);
            }
            for (Note noteCollectionNote : utilisateur.getNoteCollection()) {
                Utilisateur oldIdSaisieParOfNoteCollectionNote = noteCollectionNote.getIdSaisiePar();
                noteCollectionNote.setIdSaisiePar(utilisateur);
                noteCollectionNote = em.merge(noteCollectionNote);
                if (oldIdSaisieParOfNoteCollectionNote != null) {
                    oldIdSaisieParOfNoteCollectionNote.getNoteCollection().remove(noteCollectionNote);
                    oldIdSaisieParOfNoteCollectionNote = em.merge(oldIdSaisieParOfNoteCollectionNote);
                }
            }
            for (VersionCalcul versionCalculCollectionVersionCalcul : utilisateur.getVersionCalculCollection()) {
                Utilisateur oldIdUtilisateurOfVersionCalculCollectionVersionCalcul = versionCalculCollectionVersionCalcul.getIdUtilisateur();
                versionCalculCollectionVersionCalcul.setIdUtilisateur(utilisateur);
                versionCalculCollectionVersionCalcul = em.merge(versionCalculCollectionVersionCalcul);
                if (oldIdUtilisateurOfVersionCalculCollectionVersionCalcul != null) {
                    oldIdUtilisateurOfVersionCalculCollectionVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionVersionCalcul);
                    oldIdUtilisateurOfVersionCalculCollectionVersionCalcul = em.merge(oldIdUtilisateurOfVersionCalculCollectionVersionCalcul);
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

    public void edit(Utilisateur utilisateur) throws IllegalOrphanException, NonexistentEntityException, RollbackFailureException, Exception {
        EntityManager em = null;
        try {
            utx.begin();
            em = getEntityManager();
            Utilisateur persistentUtilisateur = em.find(Utilisateur.class, utilisateur.getIdUtilisateur());
            Etablissement idEtablissementOld = persistentUtilisateur.getIdEtablissement();
            Etablissement idEtablissementNew = utilisateur.getIdEtablissement();
            Role idRoleOld = persistentUtilisateur.getIdRole();
            Role idRoleNew = utilisateur.getIdRole();
            Etudiant etudiantOld = persistentUtilisateur.getEtudiant();
            Etudiant etudiantNew = utilisateur.getEtudiant();
            Responsable responsableOld = persistentUtilisateur.getResponsable();
            Responsable responsableNew = utilisateur.getResponsable();
            Enseignant enseignantOld = persistentUtilisateur.getEnseignant();
            Enseignant enseignantNew = utilisateur.getEnseignant();
            Collection<Note> noteCollectionOld = persistentUtilisateur.getNoteCollection();
            Collection<Note> noteCollectionNew = utilisateur.getNoteCollection();
            Collection<VersionCalcul> versionCalculCollectionOld = persistentUtilisateur.getVersionCalculCollection();
            Collection<VersionCalcul> versionCalculCollectionNew = utilisateur.getVersionCalculCollection();
            List<String> illegalOrphanMessages = null;
            if (etudiantOld != null && !etudiantOld.equals(etudiantNew)) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("You must retain Etudiant " + etudiantOld + " since its idUtilisateur field is not nullable.");
            }
            if (responsableOld != null && !responsableOld.equals(responsableNew)) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("You must retain Responsable " + responsableOld + " since its idUtilisateur field is not nullable.");
            }
            if (enseignantOld != null && !enseignantOld.equals(enseignantNew)) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("You must retain Enseignant " + enseignantOld + " since its idUtilisateur field is not nullable.");
            }
            for (Note noteCollectionOldNote : noteCollectionOld) {
                if (!noteCollectionNew.contains(noteCollectionOldNote)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain Note " + noteCollectionOldNote + " since its idSaisiePar field is not nullable.");
                }
            }
            for (VersionCalcul versionCalculCollectionOldVersionCalcul : versionCalculCollectionOld) {
                if (!versionCalculCollectionNew.contains(versionCalculCollectionOldVersionCalcul)) {
                    if (illegalOrphanMessages == null) {
                        illegalOrphanMessages = new ArrayList<String>();
                    }
                    illegalOrphanMessages.add("You must retain VersionCalcul " + versionCalculCollectionOldVersionCalcul + " since its idUtilisateur field is not nullable.");
                }
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            if (idEtablissementNew != null) {
                idEtablissementNew = em.getReference(idEtablissementNew.getClass(), idEtablissementNew.getIdEtablissement());
                utilisateur.setIdEtablissement(idEtablissementNew);
            }
            if (idRoleNew != null) {
                idRoleNew = em.getReference(idRoleNew.getClass(), idRoleNew.getIdRole());
                utilisateur.setIdRole(idRoleNew);
            }
            if (etudiantNew != null) {
                etudiantNew = em.getReference(etudiantNew.getClass(), etudiantNew.getIdEtudiant());
                utilisateur.setEtudiant(etudiantNew);
            }
            if (responsableNew != null) {
                responsableNew = em.getReference(responsableNew.getClass(), responsableNew.getIdResponsable());
                utilisateur.setResponsable(responsableNew);
            }
            if (enseignantNew != null) {
                enseignantNew = em.getReference(enseignantNew.getClass(), enseignantNew.getIdEnseignant());
                utilisateur.setEnseignant(enseignantNew);
            }
            Collection<Note> attachedNoteCollectionNew = new ArrayList<Note>();
            for (Note noteCollectionNewNoteToAttach : noteCollectionNew) {
                noteCollectionNewNoteToAttach = em.getReference(noteCollectionNewNoteToAttach.getClass(), noteCollectionNewNoteToAttach.getIdNote());
                attachedNoteCollectionNew.add(noteCollectionNewNoteToAttach);
            }
            noteCollectionNew = attachedNoteCollectionNew;
            utilisateur.setNoteCollection(noteCollectionNew);
            Collection<VersionCalcul> attachedVersionCalculCollectionNew = new ArrayList<VersionCalcul>();
            for (VersionCalcul versionCalculCollectionNewVersionCalculToAttach : versionCalculCollectionNew) {
                versionCalculCollectionNewVersionCalculToAttach = em.getReference(versionCalculCollectionNewVersionCalculToAttach.getClass(), versionCalculCollectionNewVersionCalculToAttach.getIdVersionCalcul());
                attachedVersionCalculCollectionNew.add(versionCalculCollectionNewVersionCalculToAttach);
            }
            versionCalculCollectionNew = attachedVersionCalculCollectionNew;
            utilisateur.setVersionCalculCollection(versionCalculCollectionNew);
            utilisateur = em.merge(utilisateur);
            if (idEtablissementOld != null && !idEtablissementOld.equals(idEtablissementNew)) {
                idEtablissementOld.getUtilisateurCollection().remove(utilisateur);
                idEtablissementOld = em.merge(idEtablissementOld);
            }
            if (idEtablissementNew != null && !idEtablissementNew.equals(idEtablissementOld)) {
                idEtablissementNew.getUtilisateurCollection().add(utilisateur);
                idEtablissementNew = em.merge(idEtablissementNew);
            }
            if (idRoleOld != null && !idRoleOld.equals(idRoleNew)) {
                idRoleOld.getUtilisateurCollection().remove(utilisateur);
                idRoleOld = em.merge(idRoleOld);
            }
            if (idRoleNew != null && !idRoleNew.equals(idRoleOld)) {
                idRoleNew.getUtilisateurCollection().add(utilisateur);
                idRoleNew = em.merge(idRoleNew);
            }
            if (etudiantNew != null && !etudiantNew.equals(etudiantOld)) {
                Utilisateur oldIdUtilisateurOfEtudiant = etudiantNew.getIdUtilisateur();
                if (oldIdUtilisateurOfEtudiant != null) {
                    oldIdUtilisateurOfEtudiant.setEtudiant(null);
                    oldIdUtilisateurOfEtudiant = em.merge(oldIdUtilisateurOfEtudiant);
                }
                etudiantNew.setIdUtilisateur(utilisateur);
                etudiantNew = em.merge(etudiantNew);
            }
            if (responsableNew != null && !responsableNew.equals(responsableOld)) {
                Utilisateur oldIdUtilisateurOfResponsable = responsableNew.getIdUtilisateur();
                if (oldIdUtilisateurOfResponsable != null) {
                    oldIdUtilisateurOfResponsable.setResponsable(null);
                    oldIdUtilisateurOfResponsable = em.merge(oldIdUtilisateurOfResponsable);
                }
                responsableNew.setIdUtilisateur(utilisateur);
                responsableNew = em.merge(responsableNew);
            }
            if (enseignantNew != null && !enseignantNew.equals(enseignantOld)) {
                Utilisateur oldIdUtilisateurOfEnseignant = enseignantNew.getIdUtilisateur();
                if (oldIdUtilisateurOfEnseignant != null) {
                    oldIdUtilisateurOfEnseignant.setEnseignant(null);
                    oldIdUtilisateurOfEnseignant = em.merge(oldIdUtilisateurOfEnseignant);
                }
                enseignantNew.setIdUtilisateur(utilisateur);
                enseignantNew = em.merge(enseignantNew);
            }
            for (Note noteCollectionNewNote : noteCollectionNew) {
                if (!noteCollectionOld.contains(noteCollectionNewNote)) {
                    Utilisateur oldIdSaisieParOfNoteCollectionNewNote = noteCollectionNewNote.getIdSaisiePar();
                    noteCollectionNewNote.setIdSaisiePar(utilisateur);
                    noteCollectionNewNote = em.merge(noteCollectionNewNote);
                    if (oldIdSaisieParOfNoteCollectionNewNote != null && !oldIdSaisieParOfNoteCollectionNewNote.equals(utilisateur)) {
                        oldIdSaisieParOfNoteCollectionNewNote.getNoteCollection().remove(noteCollectionNewNote);
                        oldIdSaisieParOfNoteCollectionNewNote = em.merge(oldIdSaisieParOfNoteCollectionNewNote);
                    }
                }
            }
            for (VersionCalcul versionCalculCollectionNewVersionCalcul : versionCalculCollectionNew) {
                if (!versionCalculCollectionOld.contains(versionCalculCollectionNewVersionCalcul)) {
                    Utilisateur oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul = versionCalculCollectionNewVersionCalcul.getIdUtilisateur();
                    versionCalculCollectionNewVersionCalcul.setIdUtilisateur(utilisateur);
                    versionCalculCollectionNewVersionCalcul = em.merge(versionCalculCollectionNewVersionCalcul);
                    if (oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul != null && !oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul.equals(utilisateur)) {
                        oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul.getVersionCalculCollection().remove(versionCalculCollectionNewVersionCalcul);
                        oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul = em.merge(oldIdUtilisateurOfVersionCalculCollectionNewVersionCalcul);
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
                Long id = utilisateur.getIdUtilisateur();
                if (findUtilisateur(id) == null) {
                    throw new NonexistentEntityException("The utilisateur with id " + id + " no longer exists.");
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
            Utilisateur utilisateur;
            try {
                utilisateur = em.getReference(Utilisateur.class, id);
                utilisateur.getIdUtilisateur();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The utilisateur with id " + id + " no longer exists.", enfe);
            }
            List<String> illegalOrphanMessages = null;
            Etudiant etudiantOrphanCheck = utilisateur.getEtudiant();
            if (etudiantOrphanCheck != null) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Utilisateur (" + utilisateur + ") cannot be destroyed since the Etudiant " + etudiantOrphanCheck + " in its etudiant field has a non-nullable idUtilisateur field.");
            }
            Responsable responsableOrphanCheck = utilisateur.getResponsable();
            if (responsableOrphanCheck != null) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Utilisateur (" + utilisateur + ") cannot be destroyed since the Responsable " + responsableOrphanCheck + " in its responsable field has a non-nullable idUtilisateur field.");
            }
            Enseignant enseignantOrphanCheck = utilisateur.getEnseignant();
            if (enseignantOrphanCheck != null) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Utilisateur (" + utilisateur + ") cannot be destroyed since the Enseignant " + enseignantOrphanCheck + " in its enseignant field has a non-nullable idUtilisateur field.");
            }
            Collection<Note> noteCollectionOrphanCheck = utilisateur.getNoteCollection();
            for (Note noteCollectionOrphanCheckNote : noteCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Utilisateur (" + utilisateur + ") cannot be destroyed since the Note " + noteCollectionOrphanCheckNote + " in its noteCollection field has a non-nullable idSaisiePar field.");
            }
            Collection<VersionCalcul> versionCalculCollectionOrphanCheck = utilisateur.getVersionCalculCollection();
            for (VersionCalcul versionCalculCollectionOrphanCheckVersionCalcul : versionCalculCollectionOrphanCheck) {
                if (illegalOrphanMessages == null) {
                    illegalOrphanMessages = new ArrayList<String>();
                }
                illegalOrphanMessages.add("This Utilisateur (" + utilisateur + ") cannot be destroyed since the VersionCalcul " + versionCalculCollectionOrphanCheckVersionCalcul + " in its versionCalculCollection field has a non-nullable idUtilisateur field.");
            }
            if (illegalOrphanMessages != null) {
                throw new IllegalOrphanException(illegalOrphanMessages);
            }
            Etablissement idEtablissement = utilisateur.getIdEtablissement();
            if (idEtablissement != null) {
                idEtablissement.getUtilisateurCollection().remove(utilisateur);
                idEtablissement = em.merge(idEtablissement);
            }
            Role idRole = utilisateur.getIdRole();
            if (idRole != null) {
                idRole.getUtilisateurCollection().remove(utilisateur);
                idRole = em.merge(idRole);
            }
            em.remove(utilisateur);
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

    public List<Utilisateur> findUtilisateurEntities() {
        return findUtilisateurEntities(true, -1, -1);
    }

    public List<Utilisateur> findUtilisateurEntities(int maxResults, int firstResult) {
        return findUtilisateurEntities(false, maxResults, firstResult);
    }

    private List<Utilisateur> findUtilisateurEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Utilisateur.class));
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

    public Utilisateur findUtilisateur(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Utilisateur.class, id);
        } finally {
            em.close();
        }
    }

    public int getUtilisateurCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Utilisateur> rt = cq.from(Utilisateur.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
