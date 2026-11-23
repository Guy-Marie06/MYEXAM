/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.controller;

/**
 *
 * @author ADMIN
 */
import com.mycompany.myexam.test.*;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.annotation.Resource;
import jakarta.transaction.TransactionSynchronizationRegistry;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

/** Gestion administrative des affectations, sessions, évaluations et archives de bulletins. */
@Named("gestionPlanificationAcademiqueController")
@ViewScoped
public class GestionPlanificationAcademiqueController implements Serializable {
    private static final long serialVersionUID = 1L;
    @PersistenceContext(unitName = "my_persistence_unit") private EntityManager em;
    @Resource private TransactionSynchronizationRegistry transactionRegistry;

    private String affectationsJson="[]", sessionsJson="[]", evaluationsJson="[]", bulletinsJson="[]";
    private String enseignantsOptionsJson="[]", ueMatieresOptionsJson="[]", programmesOptionsJson="[]", sallesOptionsJson="[]", affectationsOptionsJson="[]", sessionsOptionsJson="[]", evaluationsOptionsJson="[]";
    private String action, id, enseignantId, ueMatiereId, dateDebut, dateFin, typeSession, libelle, programmeIds;
    private String sessionId, affectationId, salleId, typeEvaluation, dateEvaluation, heureDebut, duree, evaluationOrigineId;
    private String operationResult="";

    @PostConstruct public void initialiser(){ chargerDonnees(); }

    public void chargerDonnees(){
        Long etab=etablissementConnecte();
        if(etab==null){ viderJson(); operationResult="ERREUR:Établissement connecté introuvable."; return; }
        try {
            List<Map<String,Object>> aff=new ArrayList<>(), sess=new ArrayList<>(), evals=new ArrayList<>(), bulls=new ArrayList<>();
            List<Map<String,Object>> ensOpt=new ArrayList<>(), umOpt=new ArrayList<>(), progOpt=new ArrayList<>(), salleOpt=new ArrayList<>(), affOpt=new ArrayList<>(), sessOpt=new ArrayList<>(), evalOpt=new ArrayList<>();

            List<Enseignant> enseignants=em.createQuery("SELECT t FROM Enseignant t WHERE t.idUtilisateur.idEtablissement.idEtablissement=:e ORDER BY t.idUtilisateur.nom,t.idUtilisateur.prenom",Enseignant.class).setParameter("e",etab).getResultList();
            for(Enseignant t:enseignants){ Map<String,Object> m=new LinkedHashMap<>(); m.put("id",t.getIdEnseignant()); m.put("label",nomComplet(t.getIdUtilisateur().getNom(),t.getIdUtilisateur().getPrenom())+" — "+t.getMatricule()); ensOpt.add(m); }

            List<ProgrammeAcademique> programmes=em.createQuery("SELECT p FROM ProgrammeAcademique p WHERE p.idClasse.idFiliere.idEtablissement.idEtablissement=:e ORDER BY p.idAnnee.dateDebut DESC,p.idClasse.libelle,p.version DESC",ProgrammeAcademique.class).setParameter("e",etab).getResultList();
            for(ProgrammeAcademique p:programmes){ Map<String,Object> m=new LinkedHashMap<>(); m.put("id",p.getIdProgramme()); m.put("label",p.getIdClasse().getLibelle()+" — "+p.getIdAnnee().getLibelle()+" — v"+p.getVersion()+" ("+p.getStatut()+")"); m.put("className",p.getIdClasse().getLibelle()); m.put("year",p.getIdAnnee().getLibelle()); m.put("status",p.getStatut()); progOpt.add(m); }

            List<UeMatiere> unites=em.createQuery("SELECT um FROM UeMatiere um WHERE um.idProgrammeUe.idProgramme.idClasse.idFiliere.idEtablissement.idEtablissement=:e AND um.idProgrammeUe.idProgramme.statut='ACTIF' ORDER BY um.idProgrammeUe.idProgramme.idClasse.libelle,um.idMatiere.libelle",UeMatiere.class).setParameter("e",etab).getResultList();
            for(UeMatiere um:unites){ Map<String,Object> m=new LinkedHashMap<>(); m.put("id",um.getIdUeMatiere()); m.put("label",um.getIdMatiere().getLibelle()+" — "+um.getIdProgrammeUe().getIdProgramme().getIdClasse().getLibelle()+" / "+um.getIdProgrammeUe().getIdUe().getLibelle()); m.put("className",um.getIdProgrammeUe().getIdProgramme().getIdClasse().getLibelle()); m.put("programmeId",um.getIdProgrammeUe().getIdProgramme().getIdProgramme()); m.put("subject",um.getIdMatiere().getLibelle()); umOpt.add(m); }

            List<Salle> salles=em.createQuery("SELECT s FROM Salle s WHERE s.idEtablissement.idEtablissement=:e ORDER BY s.code",Salle.class).setParameter("e",etab).getResultList();
            for(Salle s:salles){ Map<String,Object> m=new LinkedHashMap<>(); m.put("id",s.getIdSalle()); m.put("label",s.getCode()+" — "+s.getCapacite()+" places"); m.put("capacity",s.getCapacite()); salleOpt.add(m); }

            List<AffectationEnseignant> affectations=em.createQuery("SELECT a FROM AffectationEnseignant a WHERE a.idEnseignant.idUtilisateur.idEtablissement.idEtablissement=:e ORDER BY a.dateDebut DESC,a.idAffectation DESC",AffectationEnseignant.class).setParameter("e",etab).getResultList();
            for(AffectationEnseignant a:affectations){
                String enseignant=nomComplet(a.getIdEnseignant().getIdUtilisateur().getNom(),a.getIdEnseignant().getIdUtilisateur().getPrenom());
                UeMatiere um=a.getIdUeMatiere(); String classe=um.getIdProgrammeUe().getIdProgramme().getIdClasse().getLibelle(); String annee=um.getIdProgrammeUe().getIdProgramme().getIdAnnee().getLibelle();
                Map<String,Object> m=new LinkedHashMap<>(); m.put("id",a.getIdAffectation()); m.put("teacher",enseignant); m.put("subject",um.getIdMatiere().getLibelle()); m.put("className",classe); m.put("academicYear",annee); m.put("startDate",date(a.getDateDebut())); m.put("endDate",date(a.getDateFin())); m.put("status",libelleStatutAffectation(a.getStatut())); m.put("statusCode",a.getStatut()); m.put("teacherId",a.getIdEnseignant().getIdEnseignant()); m.put("ueMatiereId",um.getIdUeMatiere());
                Long nb=em.createQuery("SELECT COUNT(ev) FROM Evaluation ev WHERE ev.idAffectation.idAffectation=:id",Long.class).setParameter("id",a.getIdAffectation()).getSingleResult(); m.put("evaluationCount",nb); aff.add(m);
                if("ACTIVE".equals(a.getStatut())){ Map<String,Object> o=new LinkedHashMap<>(); o.put("id",a.getIdAffectation()); o.put("label",enseignant+" — "+um.getIdMatiere().getLibelle()+" / "+classe); o.put("ueMatiereId",um.getIdUeMatiere()); o.put("teacherId",a.getIdEnseignant().getIdEnseignant()); affOpt.add(o); }
            }

            List<SessionEvaluation> sessions=em.createQuery("SELECT s FROM SessionEvaluation s WHERE s.idEtablissement.idEtablissement=:e ORDER BY s.dateDebut DESC,s.idSession DESC",SessionEvaluation.class).setParameter("e",etab).getResultList();
            for(SessionEvaluation s:sessions){ List<Long> pids=new ArrayList<>(); List<String> pLabels=new ArrayList<>(); if(s.getProgrammeAcademiqueCollection()!=null) for(ProgrammeAcademique p:s.getProgrammeAcademiqueCollection()){pids.add(p.getIdProgramme());pLabels.add(p.getIdClasse().getLibelle()+" v"+p.getVersion());}
                Map<String,Object> m=new LinkedHashMap<>(); m.put("id",s.getIdSession()); m.put("label",s.getLibelle()); m.put("type",s.getTypeSession()); m.put("startDate",date(s.getDateDebut())); m.put("endDate",date(s.getDateFin())); m.put("programmes",String.join(", ",pLabels)); m.put("programmeIds",pids); Long nb=em.createQuery("SELECT COUNT(ev) FROM Evaluation ev WHERE ev.idSession.idSession=:id",Long.class).setParameter("id",s.getIdSession()).getSingleResult(); m.put("evaluationCount",nb); sess.add(m);
                Map<String,Object> o=new LinkedHashMap<>();o.put("id",s.getIdSession());o.put("label",s.getLibelle()+" ("+date(s.getDateDebut())+" au "+date(s.getDateFin())+")");sessOpt.add(o);
            }

            List<Evaluation> evaluations=em.createQuery("SELECT ev FROM Evaluation ev WHERE ev.idUeMatiere.idProgrammeUe.idProgramme.idClasse.idFiliere.idEtablissement.idEtablissement=:e ORDER BY ev.dateEvaluation DESC,ev.heureDebut DESC",Evaluation.class).setParameter("e",etab).getResultList();
            for(Evaluation ev:evaluations){ UeMatiere um=ev.getIdUeMatiere(); AffectationEnseignant a=ev.getIdAffectation(); Map<String,Object> m=new LinkedHashMap<>(); m.put("id",ev.getIdEvaluation());m.put("label",ev.getLibelle());m.put("type",ev.getTypeEvaluation());m.put("subject",um.getIdMatiere().getLibelle());m.put("className",um.getIdProgrammeUe().getIdProgramme().getIdClasse().getLibelle());m.put("date",date(ev.getDateEvaluation()));m.put("startTime",heure(ev.getHeureDebut()));m.put("duration",ev.getDuree()+" min");m.put("durationMinutes",ev.getDuree());m.put("room",ev.getIdSalle().getCode());m.put("status",statutEvaluation(ev.getDateEvaluation()));m.put("assignmentId",a.getIdAffectation());m.put("sessionId",ev.getIdSession()==null?null:ev.getIdSession().getIdSession());m.put("roomId",ev.getIdSalle().getIdSalle());m.put("ueMatiereId",um.getIdUeMatiere());m.put("originId",ev.getIdEvaluationOrigine()==null?null:ev.getIdEvaluationOrigine().getIdEvaluation()); Long notes=em.createQuery("SELECT COUNT(n) FROM Note n WHERE n.idEvaluation.idEvaluation=:id",Long.class).setParameter("id",ev.getIdEvaluation()).getSingleResult();m.put("notesCount",notes);evals.add(m);
                Map<String,Object> o=new LinkedHashMap<>();o.put("id",ev.getIdEvaluation());o.put("label",ev.getLibelle()+" — "+date(ev.getDateEvaluation()));evalOpt.add(o);
            }

            List<Bulletin> bulletins=em.createQuery("SELECT b FROM Bulletin b WHERE b.idInscription.idEtudiant.idUtilisateur.idEtablissement.idEtablissement=:e ORDER BY b.dateGeneration DESC,b.idBulletin DESC",Bulletin.class).setParameter("e",etab).getResultList();
            for(Bulletin b:bulletins){Inscription i=b.getIdInscription();Etudiant st=i.getIdEtudiant();Utilisateur u=st.getIdUtilisateur();Map<String,Object> m=new LinkedHashMap<>();m.put("id",b.getIdBulletin());m.put("student",nomComplet(u.getNom(),u.getPrenom()));m.put("matricule",st.getMatricule());m.put("academicYear",i.getIdAnnee().getLibelle());m.put("semester",b.getIdSemestre().getLibelle());m.put("generatedAt",horodatage(b.getDateGeneration()));m.put("status",b.getStatut());m.put("version",b.getVersion());m.put("inscriptionId",i.getIdInscription());m.put("calculationVersion",b.getIdVersionCalcul().getNumeroVersion());bulls.add(m);}

            affectationsJson=json(aff);sessionsJson=json(sess);evaluationsJson=json(evals);bulletinsJson=json(bulls);
            enseignantsOptionsJson=json(ensOpt);ueMatieresOptionsJson=json(umOpt);programmesOptionsJson=json(progOpt);sallesOptionsJson=json(salleOpt);affectationsOptionsJson=json(affOpt);sessionsOptionsJson=json(sessOpt);evaluationsOptionsJson=json(evalOpt);
        } catch(Exception ex){ viderJson(); operationResult="ERREUR:Impossible de charger la planification : "+erreur(ex); }
    }

    @Transactional(rollbackOn=Exception.class)
    public void executerOperation(){
        try {
            Long etab=etablissementConnecte(); if(etab==null) throw new IllegalArgumentException("Établissement connecté introuvable.");
            switch(txt(action).toUpperCase(Locale.ROOT)){
                case "AFFECTATION_CREER" -> creerAffectation(etab);
                case "AFFECTATION_TERMINER" -> terminerAffectation(etab);
                case "SESSION_CREER" -> creerSession(etab);
                case "SESSION_MODIFIER" -> modifierSession(etab);
                case "EVALUATION_CREER" -> enregistrerEvaluation(etab,false);
                case "EVALUATION_MODIFIER" -> enregistrerEvaluation(etab,true);
                default -> throw new IllegalArgumentException("Opération non reconnue.");
            }
            em.flush(); chargerDonnees(); operationResult="SUCCESS|"+message(txt(action).toUpperCase(Locale.ROOT));
        } catch(Exception ex){ try{if(transactionRegistry!=null)transactionRegistry.setRollbackOnly();}catch(Exception ignored){} operationResult="ERROR|"+erreur(ex); }
    }

    private void creerAffectation(Long etab){
        Enseignant t=em.find(Enseignant.class,id(enseignantId)); UeMatiere um=em.find(UeMatiere.class,id(ueMatiereId));
        if(t==null||!etab.equals(t.getIdUtilisateur().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Enseignant invalide pour cet établissement.");
        verifierUeMatiereEtablissement(um,etab);
        if(!"ACTIF".equals(um.getIdProgrammeUe().getIdProgramme().getStatut()))throw new IllegalArgumentException("L'affectation doit porter sur un programme actif.");
        Date debut=parseDate(dateDebut,"Date de début"); Date fin=vide(dateFin)?null:parseDate(dateFin,"Date de fin"); if(fin!=null&&fin.before(debut))throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début."); AnneeAcademique annee=um.getIdProgrammeUe().getIdProgramme().getIdAnnee(); if(debut.before(annee.getDateDebut())||debut.after(annee.getDateFin())||(fin!=null&&fin.after(annee.getDateFin())))throw new IllegalArgumentException("Les dates de l'affectation doivent rester dans l'année académique du programme.");
        Long doublon=em.createQuery("SELECT COUNT(a) FROM AffectationEnseignant a WHERE a.idEnseignant.idEnseignant=:t AND a.idUeMatiere.idUeMatiere=:u AND a.statut='ACTIVE'",Long.class).setParameter("t",t.getIdEnseignant()).setParameter("u",um.getIdUeMatiere()).getSingleResult(); if(doublon>0)throw new IllegalArgumentException("Une affectation active existe déjà pour cet enseignant et cette matière dans ce programme.");
        AffectationEnseignant a=new AffectationEnseignant();a.setIdEnseignant(t);a.setIdUeMatiere(um);a.setDateDebut(debut);a.setDateFin(fin);a.setStatut(fin==null?"ACTIVE":"TERMINEE");em.persist(a);
    }
    private void terminerAffectation(Long etab){
        AffectationEnseignant a=em.find(AffectationEnseignant.class,id(id)); if(a==null||!etab.equals(a.getIdEnseignant().getIdUtilisateur().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Affectation introuvable.");
        if(!"ACTIVE".equals(a.getStatut()))throw new IllegalArgumentException("Cette affectation n'est plus active.");
        Long futur=em.createQuery("SELECT COUNT(ev) FROM Evaluation ev WHERE ev.idAffectation.idAffectation=:a AND ev.dateEvaluation>CURRENT_DATE",Long.class).setParameter("a",a.getIdAffectation()).getSingleResult(); if(futur>0)throw new IllegalArgumentException("Des évaluations futures sont encore rattachées à cette affectation. Réaffectez-les avant de clôturer.");
        if(a.getDateDebut().after(new Date()))throw new IllegalArgumentException("Cette affectation n'a pas encore commencé.");a.setDateFin(new Date());a.setStatut("TERMINEE");
    }
    private void creerSession(Long etab){
        String l=obligatoire(libelle,"Le libellé est obligatoire.");String type=obligatoire(typeSession,"Le type est obligatoire").toUpperCase(Locale.ROOT);if(!Set.of("DEVOIR","COMPOSITION","RATTRAPAGE","AUTRE").contains(type))throw new IllegalArgumentException("Type de session invalide.");
        Date debut=parseDate(dateDebut,"Date de début"),fin=parseDate(dateFin,"Date de fin");if(fin.before(debut))throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début.");
        List<Long> ids=parseIds(programmeIds);if(ids.isEmpty())throw new IllegalArgumentException("Sélectionnez au moins un programme.");
        SessionEvaluation s=new SessionEvaluation();s.setLibelle(l);s.setTypeSession(type);s.setDateDebut(debut);s.setDateFin(fin);s.setIdEtablissement(em.getReference(Etablissement.class,etab));em.persist(s);
        for(Long pid:ids){ProgrammeAcademique p=em.find(ProgrammeAcademique.class,pid);if(p==null||!etab.equals(p.getIdClasse().getIdFiliere().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Un des programmes sélectionnés n'appartient pas à cet établissement.");if(!"ACTIF".equals(p.getStatut()))throw new IllegalArgumentException("Une session ne peut être associée qu'à des programmes actifs.");if(debut.before(p.getIdAnnee().getDateDebut())||fin.after(p.getIdAnnee().getDateFin()))throw new IllegalArgumentException("Les dates de la session doivent être comprises dans l'année académique de chacun des programmes sélectionnés.");if(p.getSessionEvaluationCollection()==null)p.setSessionEvaluationCollection(new ArrayList<>());p.getSessionEvaluationCollection().add(s);}
    }
    private void modifierSession(Long etab){
        SessionEvaluation s=em.find(SessionEvaluation.class,id(id));if(s==null||!etab.equals(s.getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Session introuvable.");
        Long n=em.createQuery("SELECT COUNT(ev) FROM Evaluation ev WHERE ev.idSession.idSession=:s",Long.class).setParameter("s",s.getIdSession()).getSingleResult();
        Date debut=parseDate(dateDebut,"Date de début"),fin=parseDate(dateFin,"Date de fin");if(fin.before(debut))throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début.");
        if(n>0){Long hors=em.createQuery("SELECT COUNT(ev) FROM Evaluation ev WHERE ev.idSession.idSession=:s AND (ev.dateEvaluation<:d OR ev.dateEvaluation>:f)",Long.class).setParameter("s",s.getIdSession()).setParameter("d",debut).setParameter("f",fin).getSingleResult();if(hors>0)throw new IllegalArgumentException("Les nouvelles dates excluraient des évaluations déjà programmées.");}
        s.setLibelle(obligatoire(libelle,"Le libellé est obligatoire."));String type=txt(typeSession).toUpperCase(Locale.ROOT);if(!Set.of("DEVOIR","COMPOSITION","RATTRAPAGE","AUTRE").contains(type))throw new IllegalArgumentException("Type de session invalide.");s.setTypeSession(type);s.setDateDebut(debut);s.setDateFin(fin);
    }
    private void enregistrerEvaluation(Long etab,boolean modification){
        Evaluation ev; if(modification){ev=em.find(Evaluation.class,id(id));if(ev==null||!etab.equals(ev.getIdUeMatiere().getIdProgrammeUe().getIdProgramme().getIdClasse().getIdFiliere().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Évaluation introuvable.");Long notes=em.createQuery("SELECT COUNT(n) FROM Note n WHERE n.idEvaluation.idEvaluation=:id",Long.class).setParameter("id",ev.getIdEvaluation()).getSingleResult();if(notes>0)throw new IllegalArgumentException("Cette évaluation possède déjà des notes. Ses informations ne peuvent plus être modifiées.");}else ev=new Evaluation();
        AffectationEnseignant a=em.find(AffectationEnseignant.class,id(affectationId));Salle salle=em.find(Salle.class,id(salleId));SessionEvaluation session=vide(sessionId)?null:em.find(SessionEvaluation.class,id(sessionId));
        if(a==null||!etab.equals(a.getIdEnseignant().getIdUtilisateur().getIdEtablissement().getIdEtablissement())||!"ACTIVE".equals(a.getStatut()))throw new IllegalArgumentException("Sélectionnez une affectation active de votre établissement.");
        if(salle==null||!etab.equals(salle.getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Salle invalide.");
        if(!vide(sessionId)&&(session==null||!etab.equals(session.getIdEtablissement().getIdEtablissement())))throw new IllegalArgumentException("Session invalide.");
        String type=obligatoire(typeEvaluation,"Le type d'évaluation est obligatoire.").toUpperCase(Locale.ROOT);if(!Set.of("INTERROGATION","DEVOIR","COMPOSITION","RATTRAPAGE").contains(type))throw new IllegalArgumentException("Type d'évaluation invalide.");
        Date jour=parseDate(dateEvaluation,"Date de l'évaluation");if(jour.before(a.getDateDebut())||(a.getDateFin()!=null&&jour.after(a.getDateFin())))throw new IllegalArgumentException("La date de l'évaluation doit être comprise dans la période de l'affectation.");LocalTime heure;try{heure=LocalTime.parse(obligatoire(heureDebut,"Heure de début obligatoire."));}catch(Exception ex){throw new IllegalArgumentException("Heure invalide.");}int minutes;try{minutes=Integer.parseInt(duree);}catch(Exception ex){throw new IllegalArgumentException("La durée doit être exprimée en minutes.");}if(minutes<=0||minutes>600)throw new IllegalArgumentException("La durée doit être comprise entre 1 et 600 minutes.");
        if(!a.getIdUeMatiere().getIdUeMatiere().equals(ev.getIdUeMatiere()==null?a.getIdUeMatiere().getIdUeMatiere():ev.getIdUeMatiere().getIdUeMatiere()) && modification)throw new IllegalArgumentException("L'affectation ne correspond pas à la matière de cette évaluation.");
        if(session!=null){if(jour.before(session.getDateDebut())||jour.after(session.getDateFin()))throw new IllegalArgumentException("La date de l'évaluation doit être comprise dans les dates de la session.");boolean programmeLie=session.getProgrammeAcademiqueCollection()!=null&&session.getProgrammeAcademiqueCollection().stream().anyMatch(p->p.getIdProgramme().equals(a.getIdUeMatiere().getIdProgrammeUe().getIdProgramme().getIdProgramme()));if(!programmeLie)throw new IllegalArgumentException("La session sélectionnée n'est pas associée au programme de cette affectation.");if(!"AUTRE".equals(session.getTypeSession())&&!session.getTypeSession().equals(type))throw new IllegalArgumentException("Le type de l'évaluation ne correspond pas au type de la session.");}
        if("RATTRAPAGE".equals(type)){Evaluation origine=em.find(Evaluation.class,id(evaluationOrigineId));if(origine==null||!etab.equals(origine.getIdUeMatiere().getIdProgrammeUe().getIdProgramme().getIdClasse().getIdFiliere().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Évaluation d'origine invalide.");if(!origine.getIdUeMatiere().getIdUeMatiere().equals(a.getIdUeMatiere().getIdUeMatiere()))throw new IllegalArgumentException("Le rattrapage doit concerner la même matière.");if(!jour.after(origine.getDateEvaluation()))throw new IllegalArgumentException("Le rattrapage doit être programmé après l'évaluation d'origine.");ev.setIdEvaluationOrigine(origine);}else{if(!vide(evaluationOrigineId))throw new IllegalArgumentException("Une évaluation d'origine ne s'applique qu'au rattrapage.");ev.setIdEvaluationOrigine(null);}
        verifierConflitSalle(salle,jour,heure,minutes,modification?ev.getIdEvaluation():null);
        List<Evaluation> memeEnseignant=em.createQuery("SELECT x FROM Evaluation x WHERE x.idAffectation.idEnseignant.idEnseignant=:t AND x.dateEvaluation=:d",Evaluation.class).setParameter("t",a.getIdEnseignant().getIdEnseignant()).setParameter("d",jour).getResultList();
        for(Evaluation x:memeEnseignant){if(modification&&x.getIdEvaluation().equals(ev.getIdEvaluation()))continue;LocalTime debutX=x.getHeureDebut() instanceof java.sql.Time st?st.toLocalTime():x.getHeureDebut().toInstant().atZone(ZoneId.systemDefault()).toLocalTime();if(heure.isBefore(debutX.plusMinutes(x.getDuree()))&&debutX.isBefore(heure.plusMinutes(minutes)))throw new IllegalArgumentException("Cet enseignant possède déjà une autre évaluation sur ce créneau.");}
        Long inscrits=em.createQuery("SELECT COUNT(i) FROM Inscription i WHERE i.idClasse.idClasse=:c AND i.idAnnee.idAnnee=:a AND i.statut='ACTIVE'",Long.class).setParameter("c",a.getIdUeMatiere().getIdProgrammeUe().getIdProgramme().getIdClasse().getIdClasse()).setParameter("a",a.getIdUeMatiere().getIdProgrammeUe().getIdProgramme().getIdAnnee().getIdAnnee()).getSingleResult();
        if(inscrits>salle.getCapacite())throw new IllegalArgumentException("La capacité de la salle est insuffisante pour les étudiants inscrits dans cette classe.");
        if(modification&&ev.getIdAffectation()!=null&&!ev.getIdAffectation().getIdUeMatiere().getIdUeMatiere().equals(a.getIdUeMatiere().getIdUeMatiere()))throw new IllegalArgumentException("La matière de l'évaluation ne peut pas être changée.");
        ev.setLibelle(obligatoire(libelle,"L'intitulé est obligatoire."));ev.setTypeEvaluation(type);ev.setDateEvaluation(jour);ev.setHeureDebut(java.sql.Time.valueOf(heure));ev.setDuree(minutes);ev.setIdAffectation(a);ev.setIdUeMatiere(a.getIdUeMatiere());ev.setIdSalle(salle);ev.setIdSession(session);
        if(!modification)em.persist(ev);
    }
    private void verifierConflitSalle(Salle salle,Date jour,LocalTime heure,int duree,Long exclude){
        List<Evaluation> same=em.createQuery("SELECT ev FROM Evaluation ev WHERE ev.idSalle.idSalle=:s AND ev.dateEvaluation=:d",Evaluation.class).setParameter("s",salle.getIdSalle()).setParameter("d",jour).getResultList();LocalTime fin=heure.plusMinutes(duree);
        for(Evaluation e:same){if(exclude!=null&&exclude.equals(e.getIdEvaluation()))continue;LocalTime debut=e.getHeureDebut() instanceof java.sql.Time st?st.toLocalTime():e.getHeureDebut().toInstant().atZone(ZoneId.systemDefault()).toLocalTime();LocalTime autreFin=debut.plusMinutes(e.getDuree());if(heure.isBefore(autreFin)&&debut.isBefore(fin))throw new IllegalArgumentException("La salle est déjà réservée sur ce créneau par une autre évaluation.");}
    }
    private void verifierUeMatiereEtablissement(UeMatiere um,Long etab){if(um==null||!etab.equals(um.getIdProgrammeUe().getIdProgramme().getIdClasse().getIdFiliere().getIdEtablissement().getIdEtablissement()))throw new IllegalArgumentException("Matière/programme invalide pour cet établissement.");}

    private Long etablissementConnecte(){Object v=FacesContext.getCurrentInstance().getExternalContext().getSessionMap().get("idEtablissementConnecte");if(v instanceof Number n)return n.longValue();try{return v==null?null:Long.valueOf(v.toString());}catch(Exception e){return null;}}
    private Long id(String s){try{long n=Long.parseLong(s);if(n<=0)throw new Exception();return n;}catch(Exception e){throw new IllegalArgumentException("Identifiant invalide.");}}
    private Date parseDate(String s,String label){try{return java.sql.Date.valueOf(LocalDate.parse(obligatoire(s,label+" obligatoire.")));}catch(Exception e){throw new IllegalArgumentException(label+" invalide (AAAA-MM-JJ). ");}}
    private List<Long> parseIds(String s){List<Long> out=new ArrayList<>();if(!vide(s))for(String x:s.split(","))out.add(id(x.trim()));return out;}
    private String obligatoire(String s,String m){if(vide(s))throw new IllegalArgumentException(m);return s.trim();}private boolean vide(String s){return s==null||s.isBlank();}private String txt(String s){return s==null?"":s.trim();}
    private String nomComplet(String n,String p){return ((p==null?"":p)+" "+(n==null?"":n)).trim();}
    private String date(Date d){if(d==null)return ""; if(d instanceof java.sql.Date sd)return sd.toLocalDate().toString(); return d.toInstant().atZone(ZoneId.systemDefault()).toLocalDate().toString();}
    private String heure(Date d){if(d==null)return ""; if(d instanceof java.sql.Time st)return st.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm")); return d.toInstant().atZone(ZoneId.systemDefault()).toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm"));}
    private String horodatage(Date d){return d==null?"":new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(d);}
    private String libelleStatutAffectation(String s){return switch(s){case "ACTIVE"->"Active";case "TERMINEE"->"Terminée";default->"Annulée";};}
    private String statutEvaluation(Date d){LocalDate x=LocalDate.parse(date(d));return x.isBefore(LocalDate.now())?"Terminée":x.equals(LocalDate.now())?"Aujourd'hui":"À venir";}
    private String json(Object o){try(Jsonb j=JsonbBuilder.create()){return j.toJson(o);}catch(Exception e){return "[]";}}
    private String erreur(Throwable e){Throwable t=e;while(t.getCause()!=null)t=t.getCause();String m=t.getMessage();return m==null||m.isBlank()?"Opération impossible. Vérifiez les données et les contraintes.":m;}
    private String message(String a){return switch(a){case "AFFECTATION_CREER"->"Affectation créée.";case "AFFECTATION_TERMINER"->"Affectation clôturée.";case "SESSION_CREER"->"Session créée.";case "SESSION_MODIFIER"->"Session mise à jour.";case "EVALUATION_CREER"->"Évaluation programmée.";default->"Évaluation mise à jour.";};}
    private void viderJson(){affectationsJson=sessionsJson=evaluationsJson=bulletinsJson=enseignantsOptionsJson=ueMatieresOptionsJson=programmesOptionsJson=sallesOptionsJson=affectationsOptionsJson=sessionsOptionsJson=evaluationsOptionsJson="[]";}

    public String getAffectationsJson(){return affectationsJson;} public String getSessionsJson(){return sessionsJson;} public String getEvaluationsJson(){return evaluationsJson;} public String getBulletinsJson(){return bulletinsJson;}
    public String getEnseignantsOptionsJson(){return enseignantsOptionsJson;} public String getUeMatieresOptionsJson(){return ueMatieresOptionsJson;} public String getProgrammesOptionsJson(){return programmesOptionsJson;} public String getSallesOptionsJson(){return sallesOptionsJson;} public String getAffectationsOptionsJson(){return affectationsOptionsJson;} public String getSessionsOptionsJson(){return sessionsOptionsJson;} public String getEvaluationsOptionsJson(){return evaluationsOptionsJson;}
    public String getAction(){return action;} public void setAction(String v){action=v;} public String getId(){return id;} public void setId(String v){id=v;} public String getEnseignantId(){return enseignantId;} public void setEnseignantId(String v){enseignantId=v;} public String getUeMatiereId(){return ueMatiereId;} public void setUeMatiereId(String v){ueMatiereId=v;} public String getDateDebut(){return dateDebut;} public void setDateDebut(String v){dateDebut=v;} public String getDateFin(){return dateFin;} public void setDateFin(String v){dateFin=v;} public String getTypeSession(){return typeSession;} public void setTypeSession(String v){typeSession=v;} public String getLibelle(){return libelle;} public void setLibelle(String v){libelle=v;} public String getProgrammeIds(){return programmeIds;} public void setProgrammeIds(String v){programmeIds=v;} public String getSessionId(){return sessionId;} public void setSessionId(String v){sessionId=v;} public String getAffectationId(){return affectationId;} public void setAffectationId(String v){affectationId=v;} public String getSalleId(){return salleId;} public void setSalleId(String v){salleId=v;} public String getTypeEvaluation(){return typeEvaluation;} public void setTypeEvaluation(String v){typeEvaluation=v;} public String getDateEvaluation(){return dateEvaluation;} public void setDateEvaluation(String v){dateEvaluation=v;} public String getHeureDebut(){return heureDebut;} public void setHeureDebut(String v){heureDebut=v;} public String getDuree(){return duree;} public void setDuree(String v){duree=v;} public String getEvaluationOrigineId(){return evaluationOrigineId;} public void setEvaluationOrigineId(String v){evaluationOrigineId=v;} public String getOperationResult(){return operationResult;} public void setOperationResult(String v){operationResult=v;}
}
