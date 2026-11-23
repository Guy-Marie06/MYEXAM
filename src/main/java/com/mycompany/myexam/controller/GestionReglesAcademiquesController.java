/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.Etablissement;
import com.mycompany.myexam.test.ProgrammeAcademique;
import com.mycompany.myexam.test.RegleNotation;
import com.mycompany.myexam.test.RegleValidation;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import jakarta.transaction.Transactional;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Named("gestionReglesAcademiquesController")
@ViewScoped
public class GestionReglesAcademiquesController implements Serializable {
    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    private String action, typeRegle, id, composante, typeEvaluation, ponderation,
            obligatoire, ordre, niveauApplication, moyenneMinimale,
            compensationAutorisee, noteEliminatoire, valeurNoteEliminatoire,
            dateDebut, dateFin, idProgramme;
    private String reglesJson = "[]";
    private String programmesJson = "[]";
    private String operationResult = "";

    @PostConstruct
    public void initialiser() { chargerDonnees(); }

    public void chargerDonnees() {
        try {
            Long etab = obtenirIdEtablissementConnecte();
            List<RegleNotation> notations = em.createQuery(
                    "SELECT r FROM RegleNotation r WHERE r.idEtablissement.idEtablissement = :e ORDER BY r.ordre, r.dateDebut DESC",
                    RegleNotation.class).setParameter("e", etab).getResultList();
            List<RegleValidation> validations = em.createQuery(
                    "SELECT r FROM RegleValidation r WHERE r.idEtablissement.idEtablissement = :e ORDER BY r.niveauApplication, r.dateDebut DESC",
                    RegleValidation.class).setParameter("e", etab).getResultList();
            List<ProgrammeAcademique> programmes = em.createQuery(
                    "SELECT p FROM ProgrammeAcademique p WHERE p.idAnnee.idEtablissement.idEtablissement = :e ORDER BY p.idAnnee.dateDebut DESC, p.idClasse.libelle, p.version DESC",
                    ProgrammeAcademique.class).setParameter("e", etab).getResultList();
            reglesJson = construireJsonRegles(notations, validations);
            programmesJson = construireJsonProgrammes(programmes);
        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            reglesJson = "[]";
            programmesJson = "[]";
            operationResult = "ERROR|Impossible de charger les règles académiques.";
        }
    }

    @Transactional
    public void executerOperation() {
        try {
            Long etabId = obtenirIdEtablissementConnecte();
            if (action == null) throw new IllegalArgumentException("Opération non précisée.");
            Etablissement etab = em.find(Etablissement.class, etabId);
            if (etab == null) throw new IllegalStateException("Établissement connecté introuvable.");
            switch (action) {
                case "creer":
                    if ("NOTATION".equals(typeRegle)) creerNotation(etab);
                    else if ("VALIDATION".equals(typeRegle)) creerValidation(etab);
                    else throw new IllegalArgumentException("Type de règle invalide.");
                    break;
                case "modifier":
                    if ("NOTATION".equals(typeRegle)) modifierNotation(etabId);
                    else if ("VALIDATION".equals(typeRegle)) modifierValidation(etabId);
                    else throw new IllegalArgumentException("Type de règle invalide.");
                    break;
                default: throw new IllegalArgumentException("Opération inconnue.");
            }
            em.flush();
            chargerDonnees();
            if (!operationResult.startsWith("ERROR|")) operationResult = "SUCCESS|La règle a été enregistrée.";
        } catch (IllegalArgumentException ex) {
            operationResult = "ERROR|" + ex.getMessage();
        } catch (PersistenceException ex) {
            ex.printStackTrace(System.err);
            operationResult = "ERROR|Enregistrement impossible : vérifie les valeurs et les contraintes de la base.";
        } catch (Exception ex) {
            ex.printStackTrace(System.err);
            operationResult = "ERROR|Une erreur est survenue pendant l'enregistrement.";
        }
    }

    private void creerNotation(Etablissement etab) {
        RegleNotation r = new RegleNotation();
        remplirNotation(r, etab);
        em.persist(r);
    }
    private void modifierNotation(Long etabId) {
        RegleNotation r = em.createQuery("SELECT r FROM RegleNotation r WHERE r.idRegleNotation = :id AND r.idEtablissement.idEtablissement = :e", RegleNotation.class)
                .setParameter("id", convertirId(id)).setParameter("e", etabId).getResultStream().findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Règle de notation introuvable."));
        remplirNotation(r, em.find(Etablissement.class, etabId));
    }
    private void remplirNotation(RegleNotation r, Etablissement etab) {
        String comp = obligatoireTexte(composante, "Composante");
        if (comp.length() > 50) throw new IllegalArgumentException("La composante ne doit pas dépasser 50 caractères.");
        String type = obligatoireTexte(typeEvaluation, "Type d'évaluation");
        if (!List.of("INTERROGATION", "DEVOIR", "COMPOSITION", "RATTRAPAGE").contains(type)) throw new IllegalArgumentException("Type d'évaluation invalide.");
        BigDecimal poids = decimal(ponderation, "Pondération");
        if (poids.compareTo(BigDecimal.ZERO) < 0 || poids.compareTo(new BigDecimal("100")) > 0) throw new IllegalArgumentException("La pondération doit être comprise entre 0 et 100.");
        int ordreValide;
        try { ordreValide = Integer.parseInt(ordre.trim()); } catch (Exception ex) { throw new IllegalArgumentException("L'ordre doit être un entier positif."); }
        if (ordreValide < 1) throw new IllegalArgumentException("L'ordre doit être supérieur à zéro.");
        r.setComposante(comp); r.setTypeEvaluation(type); r.setPonderation(poids);
        r.setObligatoire("true".equalsIgnoreCase(obligatoire)); r.setOrdre(ordreValide);
        r.setDateDebut(date(dateDebut, "Date de début")); r.setDateFin(dateOptionnelle(dateFin));
        verifierDates(r.getDateDebut(), r.getDateFin()); r.setIdEtablissement(etab);
        r.setIdProgramme(chargerProgrammeOptionnel(etab.getIdEtablissement()));
    }
    private void creerValidation(Etablissement etab) {
        RegleValidation r = new RegleValidation(); remplirValidation(r, etab); em.persist(r);
    }
    private void modifierValidation(Long etabId) {
        RegleValidation r = em.createQuery("SELECT r FROM RegleValidation r WHERE r.idRegleValidation = :id AND r.idEtablissement.idEtablissement = :e", RegleValidation.class)
                .setParameter("id", convertirId(id)).setParameter("e", etabId).getResultStream().findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Règle de validation introuvable."));
        remplirValidation(r, em.find(Etablissement.class, etabId));
    }
    private void remplirValidation(RegleValidation r, Etablissement etab) {
        String niveau = obligatoireTexte(niveauApplication, "Niveau d'application");
        if (!List.of("MATIERE", "UE", "SEMESTRE").contains(niveau)) throw new IllegalArgumentException("Niveau d'application invalide.");
        BigDecimal seuil = decimal(moyenneMinimale, "Moyenne minimale");
        if (seuil.compareTo(BigDecimal.ZERO) < 0 || seuil.compareTo(new BigDecimal("20")) > 0) throw new IllegalArgumentException("La moyenne minimale doit être comprise entre 0 et 20.");
        boolean eliminatoire = "true".equalsIgnoreCase(noteEliminatoire);
        BigDecimal noteElim = null;
        if (eliminatoire) {
            noteElim = decimal(valeurNoteEliminatoire, "Note éliminatoire");
            if (noteElim.compareTo(BigDecimal.ZERO) < 0 || noteElim.compareTo(new BigDecimal("20")) > 0) throw new IllegalArgumentException("La note éliminatoire doit être comprise entre 0 et 20.");
        }
        r.setNiveauApplication(niveau); r.setMoyenneMinimale(seuil);
        r.setCompensationAutorisee("true".equalsIgnoreCase(compensationAutorisee));
        r.setNoteEliminatoire(eliminatoire); r.setValeurNoteEliminatoire(noteElim);
        r.setDateDebut(date(dateDebut, "Date de début")); r.setDateFin(dateOptionnelle(dateFin));
        verifierDates(r.getDateDebut(), r.getDateFin()); r.setIdEtablissement(etab);
        r.setIdProgramme(chargerProgrammeOptionnel(etab.getIdEtablissement()));
    }
    private ProgrammeAcademique chargerProgrammeOptionnel(Long etabId) {
        if (idProgramme == null || idProgramme.isBlank()) return null;
        return em.createQuery("SELECT p FROM ProgrammeAcademique p WHERE p.idProgramme = :id AND p.idAnnee.idEtablissement.idEtablissement = :e", ProgrammeAcademique.class)
                .setParameter("id", convertirId(idProgramme)).setParameter("e", etabId).getResultStream().findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Le programme choisi n'appartient pas à cet établissement."));
    }
    private static void verifierDates(Date debut, Date fin) {
        if (fin != null && fin.before(debut)) throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début.");
    }
    private static Date date(String s, String label) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(label + " obligatoire.");
        try { return java.sql.Date.valueOf(LocalDate.parse(s.trim())); }
        catch (DateTimeParseException ex) { throw new IllegalArgumentException(label + " invalide."); }
    }
    private static Date dateOptionnelle(String s) { return s == null || s.isBlank() ? null : date(s, "Date de fin"); }
    private static BigDecimal decimal(String s, String label) {
        try { return new BigDecimal(s.trim().replace(',', '.')); }
        catch (Exception ex) { throw new IllegalArgumentException(label + " invalide."); }
    }
    private static String obligatoireTexte(String s, String label) {
        if (s == null || s.isBlank()) throw new IllegalArgumentException(label + " obligatoire.");
        return s.trim();
    }
    private static Long convertirId(String s) {
        try { return Long.valueOf(s.trim()); } catch (Exception ex) { throw new IllegalArgumentException("Identifiant invalide."); }
    }
    private Long obtenirIdEtablissementConnecte() {
        Map<String,Object> session = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();
        Object v = session.get("idEtablissementConnecte");
        if (v instanceof Etablissement) return ((Etablissement)v).getIdEtablissement();
        if (v instanceof Number) return ((Number)v).longValue();
        try { return Long.valueOf(String.valueOf(v)); }
        catch (Exception ex) { throw new IllegalStateException("Aucun établissement valide n'est associé à la session."); }
    }
    private static String j(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r").replace("</", "<\\/");
    }
    private String construireJsonRegles(List<RegleNotation> ns, List<RegleValidation> vs) {
        StringBuilder b = new StringBuilder("["); boolean first = true;
        for (RegleNotation r : ns) {
            if (!first) b.append(','); first = false;
            b.append("{\"id\":").append(r.getIdRegleNotation()).append(",\"type\":\"NOTATION\",\"composante\":\"").append(j(r.getComposante()))
             .append("\",\"typeEvaluation\":\"").append(j(r.getTypeEvaluation())).append("\",\"ponderation\":\"").append(r.getPonderation())
             .append("\",\"obligatoire\":").append(r.getObligatoire()).append(",\"ordre\":").append(r.getOrdre())
             .append(",\"dateDebut\":\"").append(r.getDateDebut()).append("\",\"dateFin\":\"").append(r.getDateFin()==null?"":r.getDateFin())
             .append("\",\"programmeId\":\"").append(r.getIdProgramme()==null?"":r.getIdProgramme().getIdProgramme()).append("\",\"programme\":\"")
             .append(j(r.getIdProgramme()==null?"Générale":"Programme #"+r.getIdProgramme().getIdProgramme())).append("\"}");
        }
        for (RegleValidation r : vs) {
            if (!first) b.append(','); first = false;
            b.append("{\"id\":").append(r.getIdRegleValidation()).append(",\"type\":\"VALIDATION\",\"niveauApplication\":\"").append(j(r.getNiveauApplication()))
             .append("\",\"moyenneMinimale\":\"").append(r.getMoyenneMinimale()).append("\",\"compensationAutorisee\":").append(r.getCompensationAutorisee())
             .append(",\"noteEliminatoire\":").append(r.getNoteEliminatoire()).append(",\"valeurNoteEliminatoire\":\"").append(r.getValeurNoteEliminatoire()==null?"":r.getValeurNoteEliminatoire())
             .append("\",\"dateDebut\":\"").append(r.getDateDebut()).append("\",\"dateFin\":\"").append(r.getDateFin()==null?"":r.getDateFin())
             .append("\",\"programmeId\":\"").append(r.getIdProgramme()==null?"":r.getIdProgramme().getIdProgramme()).append("\",\"programme\":\"")
             .append(j(r.getIdProgramme()==null?"Générale":"Programme #"+r.getIdProgramme().getIdProgramme())).append("\"}");
        }
        return b.append(']').toString();
    }
    private String construireJsonProgrammes(List<ProgrammeAcademique> ps) {
        StringBuilder b = new StringBuilder("["); boolean first = true;
        for (ProgrammeAcademique p : ps) {
            if (!first) b.append(','); first = false;
            b.append("{\"id\":").append(p.getIdProgramme()).append(",\"label\":\"")
             .append(j(p.getIdClasse().getLibelle()+" – "+p.getIdAnnee().getLibelle()+" (V"+p.getVersion()+", "+p.getStatut()+")"))
             .append("\"}");
        }
        return b.append(']').toString();
    }

    public String getAction(){return action;} public void setAction(String v){action=v;}
    public String getTypeRegle(){return typeRegle;} public void setTypeRegle(String v){typeRegle=v;}
    public String getId(){return id;} public void setId(String v){id=v;}
    public String getComposante(){return composante;} public void setComposante(String v){composante=v;}
    public String getTypeEvaluation(){return typeEvaluation;} public void setTypeEvaluation(String v){typeEvaluation=v;}
    public String getPonderation(){return ponderation;} public void setPonderation(String v){ponderation=v;}
    public String getObligatoire(){return obligatoire;} public void setObligatoire(String v){obligatoire=v;}
    public String getOrdre(){return ordre;} public void setOrdre(String v){ordre=v;}
    public String getNiveauApplication(){return niveauApplication;} public void setNiveauApplication(String v){niveauApplication=v;}
    public String getMoyenneMinimale(){return moyenneMinimale;} public void setMoyenneMinimale(String v){moyenneMinimale=v;}
    public String getCompensationAutorisee(){return compensationAutorisee;} public void setCompensationAutorisee(String v){compensationAutorisee=v;}
    public String getNoteEliminatoire(){return noteEliminatoire;} public void setNoteEliminatoire(String v){noteEliminatoire=v;}
    public String getValeurNoteEliminatoire(){return valeurNoteEliminatoire;} public void setValeurNoteEliminatoire(String v){valeurNoteEliminatoire=v;}
    public String getDateDebut(){return dateDebut;} public void setDateDebut(String v){dateDebut=v;}
    public String getDateFin(){return dateFin;} public void setDateFin(String v){dateFin=v;}
    public String getIdProgramme(){return idProgramme;} public void setIdProgramme(String v){idProgramme=v;}
    public String getReglesJson(){return reglesJson;} public void setReglesJson(String v){reglesJson=v;}
    public String getProgrammesJson(){return programmesJson;} public void setProgrammesJson(String v){programmesJson=v;}
    public String getOperationResult(){return operationResult;} public void setOperationResult(String v){operationResult=v;}
}
