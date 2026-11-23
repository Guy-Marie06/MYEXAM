/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.Classe;
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.Filiere;
import com.mycompany.myexam.test.Inscription;
import com.mycompany.myexam.test.Niveau;
import com.mycompany.myexam.test.ProgrammeAcademique;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import jakarta.transaction.TransactionSynchronizationRegistry;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

@Named("structureAcademiqueController")
@ViewScoped
public class StructureAcademiqueController implements Serializable {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    @Resource
    private TransactionSynchronizationRegistry transactionRegistry;

    private String filieresJson = "[]";
    private String niveauxJson = "[]";
    private String classesJson = "[]";

    private String structureAction;
    private String structureId;
    private String structureCode;
    private String structureLibelle;
    private String structureOrdre;
    private String structureFiliereId;
    private String structureNiveauId;

    private String operationResult = "";

    @PostConstruct
    public void initialiser() {
        chargerDonnees();
    }

    // ---------------------------------------------------------
    // CHARGEMENT DES DONNÉES
    // ---------------------------------------------------------

    public void chargerDonnees() {
        Long idEtablissement = obtenirIdEtablissement();

        if (idEtablissement == null) {
            filieresJson = "[]";
            niveauxJson = "[]";
            classesJson = "[]";
            operationResult = "ERREUR:Impossible d'identifier votre établissement.";
            return;
        }

        List<Map<String, Object>> filieres = new ArrayList<>();
        List<Filiere> listeFilieres = em.createQuery(
                "SELECT f FROM Filiere f "
                + "WHERE f.idEtablissement.idEtablissement = :etablissement "
                + "ORDER BY f.libelle",
                Filiere.class)
                .setParameter("etablissement", idEtablissement)
                .getResultList();

        for (Filiere f : listeFilieres) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", f.getIdFiliere());
            item.put("code", f.getCode());
            item.put("libelle", f.getLibelle());
            item.put("etablissement", f.getIdEtablissement().getNom());
            filieres.add(item);
        }

        List<Map<String, Object>> niveaux = new ArrayList<>();
        List<Niveau> listeNiveaux = em.createQuery(
                "SELECT n FROM Niveau n "
                + "WHERE n.idEtablissement.idEtablissement = :etablissement "
                + "ORDER BY n.ordre",
                Niveau.class)
                .setParameter("etablissement", idEtablissement)
                .getResultList();

        for (Niveau n : listeNiveaux) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", n.getIdNiveau());
            item.put("libelle", n.getLibelle());
            item.put("ordre", n.getOrdre());
            niveaux.add(item);
        }

        List<Map<String, Object>> classes = new ArrayList<>();
        List<Classe> listeClasses = em.createQuery(
                "SELECT c FROM Classe c "
                + "JOIN c.idFiliere f "
                + "JOIN c.idNiveau n "
                + "WHERE f.idEtablissement.idEtablissement = :etablissement "
                + "AND n.idEtablissement.idEtablissement = :etablissement "
                + "ORDER BY f.libelle, n.ordre, c.libelle",
                Classe.class)
                .setParameter("etablissement", idEtablissement)
                .getResultList();

        for (Classe c : listeClasses) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", c.getIdClasse());
            item.put("libelle", c.getLibelle());
            item.put("filiereId", c.getIdFiliere().getIdFiliere());
            item.put("filiereCode", c.getIdFiliere().getCode());
            item.put("filiereLibelle", c.getIdFiliere().getLibelle());
            item.put("niveauId", c.getIdNiveau().getIdNiveau());
            item.put("niveauLibelle", c.getIdNiveau().getLibelle());
            item.put("niveauOrdre", c.getIdNiveau().getOrdre());
            classes.add(item);
        }

        try (Jsonb jsonb = JsonbBuilder.create()) {
            filieresJson = jsonb.toJson(filieres);
            niveauxJson = jsonb.toJson(niveaux);
            classesJson = jsonb.toJson(classes);
        } catch (Exception e) {
            operationResult = "ERREUR:Impossible de préparer les données.";
        }
    }

    // ---------------------------------------------------------
    // COMMANDE UNIQUE : CRÉATION, MODIFICATION, SUPPRESSION
    // ---------------------------------------------------------

    @Transactional(rollbackOn = Exception.class)
    public void executerOperation() {

        operationResult = "";

        try {
            Long idEtablissement = obtenirIdEtablissement();

            if (idEtablissement == null) {
                throw new IllegalArgumentException(
                        "Votre établissement n'a pas pu être identifié.");
            }

            if (structureAction == null || structureAction.isBlank()) {
                throw new IllegalArgumentException("Opération non précisée.");
            }

            switch (structureAction) {

                case "creer-filiere" ->
                    creerFiliere(idEtablissement);

                case "modifier-filiere" ->
                    modifierFiliere(idEtablissement);

                case "supprimer-filiere" ->
                    supprimerFiliere(idEtablissement);

                case "creer-niveau" ->
                    creerNiveau(idEtablissement);

                case "modifier-niveau" ->
                    modifierNiveau(idEtablissement);

                case "supprimer-niveau" ->
                    supprimerNiveau(idEtablissement);

                case "creer-classe" ->
                    creerClasse(idEtablissement);

                case "modifier-classe" ->
                    modifierClasse(idEtablissement);

                case "supprimer-classe" ->
                    supprimerClasse(idEtablissement);

                default ->
                    throw new IllegalArgumentException(
                            "Cette opération n'est pas reconnue.");
            }

            em.flush();
            chargerDonnees();
            operationResult = "OK";

            reinitialiserChamps();

        } catch (IllegalArgumentException e) {
            operationResult = "ERREUR:" + e.getMessage();

        } catch (PersistenceException e) {
            marquerRollback();
            operationResult = "ERREUR:Cette opération est impossible. "
                    + "Vérifiez les données liées et les éventuels doublons.";

        } catch (Exception e) {
            marquerRollback();
            operationResult = "ERREUR:Une erreur est survenue lors "
                    + "de l'opération.";
        }
    }

    // ---------------------------------------------------------
    // FILIÈRES
    // ---------------------------------------------------------

    private void creerFiliere(Long idEtablissement) {

        String code = valeurObligatoire(structureCode, "Le code de la filière");
        String libelle = valeurObligatoire(
                structureLibelle, "Le nom de la filière");

        verifierLongueur(code, 30, "Le code");
        verifierLongueur(libelle, 150, "Le nom de la filière");

        Long doublons = em.createQuery(
                "SELECT COUNT(f) FROM Filiere f "
                + "WHERE f.idEtablissement.idEtablissement = :etab "
                + "AND LOWER(f.code) = LOWER(:code)",
                Long.class)
                .setParameter("etab", idEtablissement)
                .setParameter("code", code)
                .getSingleResult();

        if (doublons > 0) {
            throw new IllegalArgumentException(
                    "Ce code de filière existe déjà dans votre établissement.");
        }

        Filiere filiere = new Filiere();
        filiere.setCode(code);
        filiere.setLibelle(libelle);
        filiere.setIdEtablissement(em.getReference(
                Etablissement.class, idEtablissement));

        em.persist(filiere);
    }

    private void modifierFiliere(Long idEtablissement) {

        Long id = obtenirId(structureId);

        Filiere filiere = em.find(Filiere.class, id);

        verifierFiliere(filiere, idEtablissement);

        String code = valeurObligatoire(structureCode, "Le code de la filière");
        String libelle = valeurObligatoire(
                structureLibelle, "Le nom de la filière");

        verifierLongueur(code, 30, "Le code");
        verifierLongueur(libelle, 150, "Le nom de la filière");

        Long doublons = em.createQuery(
                "SELECT COUNT(f) FROM Filiere f "
                + "WHERE f.idEtablissement.idEtablissement = :etab "
                + "AND LOWER(f.code) = LOWER(:code) "
                + "AND f.idFiliere <> :id",
                Long.class)
                .setParameter("etab", idEtablissement)
                .setParameter("code", code)
                .setParameter("id", id)
                .getSingleResult();

        if (doublons > 0) {
            throw new IllegalArgumentException(
                    "Ce code est déjà utilisé par une autre filière.");
        }

        filiere.setCode(code);
        filiere.setLibelle(libelle);
    }

    private void supprimerFiliere(Long idEtablissement) {

        Long id = obtenirId(structureId);
        Filiere filiere = em.find(Filiere.class, id);

        verifierFiliere(filiere, idEtablissement);

        Long classes = em.createQuery(
                "SELECT COUNT(c) FROM Classe c "
                + "WHERE c.idFiliere.idFiliere = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();

        if (classes > 0) {
            throw new IllegalArgumentException(
                    "Cette filière possède des classes. "
                    + "Supprimez ou réaffectez d'abord ces classes.");
        }

        em.remove(filiere);
    }

    // ---------------------------------------------------------
    // NIVEAUX
    // ---------------------------------------------------------

    private void creerNiveau(Long idEtablissement) {

        String libelle = valeurObligatoire(
                structureLibelle, "Le libellé du niveau");
        short ordre = obtenirOrdre();

        verifierLongueur(libelle, 50, "Le libellé du niveau");
        verifierOrdreDisponible(idEtablissement, libelle, ordre, null);

        Niveau niveau = new Niveau();
        niveau.setLibelle(libelle);
        niveau.setOrdre(ordre);
        niveau.setIdEtablissement(em.getReference(
                Etablissement.class, idEtablissement));

        em.persist(niveau);
    }

    private void modifierNiveau(Long idEtablissement) {

        Long id = obtenirId(structureId);
        Niveau niveau = em.find(Niveau.class, id);

        verifierNiveau(niveau, idEtablissement);

        String libelle = valeurObligatoire(
                structureLibelle, "Le libellé du niveau");
        short ordre = obtenirOrdre();

        verifierLongueur(libelle, 50, "Le libellé du niveau");
        verifierOrdreDisponible(idEtablissement, libelle, ordre, id);

        niveau.setLibelle(libelle);
        niveau.setOrdre(ordre);
    }

    private void supprimerNiveau(Long idEtablissement) {

        Long id = obtenirId(structureId);
        Niveau niveau = em.find(Niveau.class, id);

        verifierNiveau(niveau, idEtablissement);

        Long classes = em.createQuery(
                "SELECT COUNT(c) FROM Classe c "
                + "WHERE c.idNiveau.idNiveau = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();

        if (classes > 0) {
            throw new IllegalArgumentException(
                    "Ce niveau possède des classes. "
                    + "Supprimez ou réaffectez d'abord ces classes.");
        }

        em.remove(niveau);
    }

    private void verifierOrdreDisponible(
            Long idEtablissement,
            String libelle,
            short ordre,
            Long idExclu) {

        String jpql = "SELECT COUNT(n) FROM Niveau n "
                + "WHERE n.idEtablissement.idEtablissement = :etab "
                + "AND (LOWER(n.libelle) = LOWER(:libelle) "
                + "OR n.ordre = :ordre)";

        if (idExclu != null) {
            jpql += " AND n.idNiveau <> :id";
        }

        var query = em.createQuery(jpql, Long.class)
                .setParameter("etab", idEtablissement)
                .setParameter("libelle", libelle)
                .setParameter("ordre", ordre);

        if (idExclu != null) {
            query.setParameter("id", idExclu);
        }

        if (query.getSingleResult() > 0) {
            throw new IllegalArgumentException(
                    "Ce libellé ou cet ordre est déjà utilisé "
                    + "par un autre niveau de votre établissement.");
        }
    }

    // ---------------------------------------------------------
    // CLASSES
    // ---------------------------------------------------------

    private void creerClasse(Long idEtablissement) {

        String libelle = valeurObligatoire(
                structureLibelle, "Le nom de la classe");

        verifierLongueur(libelle, 100, "Le nom de la classe");

        Filiere filiere = obtenirFiliere(
                structureFiliereId, idEtablissement);

        Niveau niveau = obtenirNiveau(
                structureNiveauId, idEtablissement);

        verifierClasseUnique(libelle, filiere, niveau, null);

        Classe classe = new Classe();
        classe.setLibelle(libelle);
        classe.setIdFiliere(filiere);
        classe.setIdNiveau(niveau);

        em.persist(classe);
    }

    private void modifierClasse(Long idEtablissement) {

        Long id = obtenirId(structureId);
        Classe classe = em.find(Classe.class, id);

        verifierClasse(classe, idEtablissement);

        String libelle = valeurObligatoire(
                structureLibelle, "Le nom de la classe");

        verifierLongueur(libelle, 100, "Le nom de la classe");

        Filiere filiere = obtenirFiliere(
                structureFiliereId, idEtablissement);

        Niveau niveau = obtenirNiveau(
                structureNiveauId, idEtablissement);

        verifierClasseUnique(libelle, filiere, niveau, id);

        classe.setLibelle(libelle);
        classe.setIdFiliere(filiere);
        classe.setIdNiveau(niveau);
    }

    private void supprimerClasse(Long idEtablissement) {

        Long id = obtenirId(structureId);
        Classe classe = em.find(Classe.class, id);

        verifierClasse(classe, idEtablissement);

        Long inscriptions = em.createQuery(
                "SELECT COUNT(i) FROM Inscription i "
                + "WHERE i.idClasse.idClasse = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();

        Long programmes = em.createQuery(
                "SELECT COUNT(p) FROM ProgrammeAcademique p "
                + "WHERE p.idClasse.idClasse = :id",
                Long.class)
                .setParameter("id", id)
                .getSingleResult();

        if (inscriptions > 0 || programmes > 0) {
            throw new IllegalArgumentException(
                    "Cette classe est déjà utilisée par des inscriptions "
                    + "ou des programmes académiques. "
                    + "Sa suppression est donc bloquée.");
        }

        em.remove(classe);
    }

    private void verifierClasseUnique(
            String libelle,
            Filiere filiere,
            Niveau niveau,
            Long idExclu) {

        String jpql = "SELECT COUNT(c) FROM Classe c "
                + "WHERE c.idFiliere.idFiliere = :filiere "
                + "AND c.idNiveau.idNiveau = :niveau "
                + "AND LOWER(c.libelle) = LOWER(:libelle)";

        if (idExclu != null) {
            jpql += " AND c.idClasse <> :id";
        }

        var query = em.createQuery(jpql, Long.class)
                .setParameter("filiere", filiere.getIdFiliere())
                .setParameter("niveau", niveau.getIdNiveau())
                .setParameter("libelle", libelle);

        if (idExclu != null) {
            query.setParameter("id", idExclu);
        }

        if (query.getSingleResult() > 0) {
            throw new IllegalArgumentException(
                    "Une classe portant ce nom existe déjà "
                    + "pour cette filière et ce niveau.");
        }
    }

    // ---------------------------------------------------------
    // VÉRIFICATION DES RELATIONS ET DE L'ÉTABLISSEMENT
    // ---------------------------------------------------------

    private Filiere obtenirFiliere(String valeur, Long idEtablissement) {

        Long id = obtenirId(valeur);
        Filiere filiere = em.find(Filiere.class, id);

        verifierFiliere(filiere, idEtablissement);
        return filiere;
    }

    private Niveau obtenirNiveau(String valeur, Long idEtablissement) {

        Long id = obtenirId(valeur);
        Niveau niveau = em.find(Niveau.class, id);

        verifierNiveau(niveau, idEtablissement);
        return niveau;
    }

    private void verifierFiliere(Filiere f, Long idEtablissement) {
        if (f == null
                || f.getIdEtablissement() == null
                || !idEtablissement.equals(
                        f.getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "Cette filière n'existe pas dans votre établissement.");
        }
    }

    private void verifierNiveau(Niveau n, Long idEtablissement) {
        if (n == null
                || n.getIdEtablissement() == null
                || !idEtablissement.equals(
                        n.getIdEtablissement().getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "Ce niveau n'existe pas dans votre établissement.");
        }
    }

    private void verifierClasse(Classe c, Long idEtablissement) {
        if (c == null
                || c.getIdFiliere() == null
                || c.getIdNiveau() == null
                || c.getIdFiliere().getIdEtablissement() == null
                || c.getIdNiveau().getIdEtablissement() == null
                || !idEtablissement.equals(
                        c.getIdFiliere().getIdEtablissement()
                                .getIdEtablissement())
                || !idEtablissement.equals(
                        c.getIdNiveau().getIdEtablissement()
                                .getIdEtablissement())) {
            throw new IllegalArgumentException(
                    "Cette classe n'existe pas dans votre établissement.");
        }
    }

    // ---------------------------------------------------------
    // OUTILS
    // ---------------------------------------------------------

    private Long obtenirIdEtablissement() {
        Object valeur = jakarta.faces.context.FacesContext
                .getCurrentInstance()
                .getExternalContext()
                .getSessionMap()
                .get("idEtablissementConnecte");

        if (valeur instanceof Number) {
            return ((Number) valeur).longValue();
        }

        if (valeur != null) {
            try {
                return Long.valueOf(valeur.toString());
            } catch (NumberFormatException ignored) {
                return null;
            }
        }

        return null;
    }

    private Long obtenirId(String valeur) {
        if (valeur == null || valeur.isBlank()) {
            throw new IllegalArgumentException("Identifiant manquant.");
        }

        try {
            Long id = Long.valueOf(valeur.trim());
            if (id <= 0) {
                throw new NumberFormatException();
            }
            return id;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }
    }

    private short obtenirOrdre() {
        try {
            short ordre = Short.parseShort(
                    valeurObligatoire(structureOrdre, "L'ordre du niveau"));

            if (ordre <= 0) {
                throw new IllegalArgumentException(
                        "L'ordre du niveau doit être supérieur à zéro.");
            }

            return ordre;

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "L'ordre du niveau doit être un nombre entier valide.");
        }
    }

    private String valeurObligatoire(String valeur, String champ) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException(champ + " est obligatoire.");
        }
        return valeur.trim();
    }

    private void verifierLongueur(String valeur, int maximum, String champ) {
        if (valeur.length() > maximum) {
            throw new IllegalArgumentException(
                    champ + " ne doit pas dépasser " + maximum + " caractères.");
        }
    }

    private void marquerRollback() {
        if (transactionRegistry != null) {
            try {
                transactionRegistry.setRollbackOnly();
            } catch (Exception ignored) {
                // La transaction peut déjà être terminée.
            }
        }
    }

    private void reinitialiserChamps() {
        structureAction = null;
        structureId = null;
        structureCode = null;
        structureLibelle = null;
        structureOrdre = null;
        structureFiliereId = null;
        structureNiveauId = null;
    }

    // ---------------------------------------------------------
    // GETTERS ET SETTERS
    // ---------------------------------------------------------

    public String getFilieresJson() {
        return filieresJson;
    }

    public String getNiveauxJson() {
        return niveauxJson;
    }

    public String getClassesJson() {
        return classesJson;
    }

    public String getStructureAction() {
        return structureAction;
    }

    public void setStructureAction(String structureAction) {
        this.structureAction = structureAction;
    }

    public String getStructureId() {
        return structureId;
    }

    public void setStructureId(String structureId) {
        this.structureId = structureId;
    }

    public String getStructureCode() {
        return structureCode;
    }

    public void setStructureCode(String structureCode) {
        this.structureCode = structureCode;
    }

    public String getStructureLibelle() {
        return structureLibelle;
    }

    public void setStructureLibelle(String structureLibelle) {
        this.structureLibelle = structureLibelle;
    }

    public String getStructureOrdre() {
        return structureOrdre;
    }

    public void setStructureOrdre(String structureOrdre) {
        this.structureOrdre = structureOrdre;
    }

    public String getStructureFiliereId() {
        return structureFiliereId;
    }

    public void setStructureFiliereId(String structureFiliereId) {
        this.structureFiliereId = structureFiliereId;
    }

    public String getStructureNiveauId() {
        return structureNiveauId;
    }

    public void setStructureNiveauId(String structureNiveauId) {
        this.structureNiveauId = structureNiveauId;
    }

    public String getOperationResult() {
        return operationResult;
    }

    public void setOperationResult(String operationResult) {
        this.operationResult = operationResult;
    }
}
