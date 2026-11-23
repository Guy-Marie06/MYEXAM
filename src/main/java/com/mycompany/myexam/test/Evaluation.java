/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.test;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "evaluation")
@NamedQueries({
    @NamedQuery(name = "Evaluation.findAll", query = "SELECT e FROM Evaluation e"),
    @NamedQuery(name = "Evaluation.findByIdEvaluation", query = "SELECT e FROM Evaluation e WHERE e.idEvaluation = :idEvaluation"),
    @NamedQuery(name = "Evaluation.findByLibelle", query = "SELECT e FROM Evaluation e WHERE e.libelle = :libelle"),
    @NamedQuery(name = "Evaluation.findByTypeEvaluation", query = "SELECT e FROM Evaluation e WHERE e.typeEvaluation = :typeEvaluation"),
    @NamedQuery(name = "Evaluation.findByDateEvaluation", query = "SELECT e FROM Evaluation e WHERE e.dateEvaluation = :dateEvaluation"),
    @NamedQuery(name = "Evaluation.findByHeureDebut", query = "SELECT e FROM Evaluation e WHERE e.heureDebut = :heureDebut"),
    @NamedQuery(name = "Evaluation.findByDuree", query = "SELECT e FROM Evaluation e WHERE e.duree = :duree")})
public class Evaluation implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_evaluation")
    private Long idEvaluation;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "libelle")
    private String libelle;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "type_evaluation")
    private String typeEvaluation;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_evaluation")
    @Temporal(TemporalType.DATE)
    private Date dateEvaluation;
    @Basic(optional = false)
    @NotNull
    @Column(name = "heure_debut")
    @Temporal(TemporalType.TIME)
    private Date heureDebut;
    @Basic(optional = false)
    @NotNull
    @Column(name = "duree")
    private int duree;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEvaluation")
    private Collection<Note> noteCollection;
    @JoinColumn(name = "id_affectation", referencedColumnName = "id_affectation")
    @ManyToOne(optional = false)
    private AffectationEnseignant idAffectation;
    @OneToMany(mappedBy = "idEvaluationOrigine")
    private Collection<Evaluation> evaluationCollection;
    @JoinColumn(name = "id_evaluation_origine", referencedColumnName = "id_evaluation")
    @ManyToOne
    private Evaluation idEvaluationOrigine;
    @JoinColumn(name = "id_salle", referencedColumnName = "id_salle")
    @ManyToOne(optional = false)
    private Salle idSalle;
    @JoinColumn(name = "id_session", referencedColumnName = "id_session")
    @ManyToOne
    private SessionEvaluation idSession;
    @JoinColumn(name = "id_ue_matiere", referencedColumnName = "id_ue_matiere")
    @ManyToOne(optional = false)
    private UeMatiere idUeMatiere;

    public Evaluation() {
    }

    public Evaluation(Long idEvaluation) {
        this.idEvaluation = idEvaluation;
    }

    public Evaluation(Long idEvaluation, String libelle, String typeEvaluation, Date dateEvaluation, Date heureDebut, int duree) {
        this.idEvaluation = idEvaluation;
        this.libelle = libelle;
        this.typeEvaluation = typeEvaluation;
        this.dateEvaluation = dateEvaluation;
        this.heureDebut = heureDebut;
        this.duree = duree;
    }

    public Long getIdEvaluation() {
        return idEvaluation;
    }

    public void setIdEvaluation(Long idEvaluation) {
        this.idEvaluation = idEvaluation;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeEvaluation() {
        return typeEvaluation;
    }

    public void setTypeEvaluation(String typeEvaluation) {
        this.typeEvaluation = typeEvaluation;
    }

    public Date getDateEvaluation() {
        return dateEvaluation;
    }

    public void setDateEvaluation(Date dateEvaluation) {
        this.dateEvaluation = dateEvaluation;
    }

    public Date getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(Date heureDebut) {
        this.heureDebut = heureDebut;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public Collection<Note> getNoteCollection() {
        return noteCollection;
    }

    public void setNoteCollection(Collection<Note> noteCollection) {
        this.noteCollection = noteCollection;
    }

    public AffectationEnseignant getIdAffectation() {
        return idAffectation;
    }

    public void setIdAffectation(AffectationEnseignant idAffectation) {
        this.idAffectation = idAffectation;
    }

    public Collection<Evaluation> getEvaluationCollection() {
        return evaluationCollection;
    }

    public void setEvaluationCollection(Collection<Evaluation> evaluationCollection) {
        this.evaluationCollection = evaluationCollection;
    }

    public Evaluation getIdEvaluationOrigine() {
        return idEvaluationOrigine;
    }

    public void setIdEvaluationOrigine(Evaluation idEvaluationOrigine) {
        this.idEvaluationOrigine = idEvaluationOrigine;
    }

    public Salle getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(Salle idSalle) {
        this.idSalle = idSalle;
    }

    public SessionEvaluation getIdSession() {
        return idSession;
    }

    public void setIdSession(SessionEvaluation idSession) {
        this.idSession = idSession;
    }

    public UeMatiere getIdUeMatiere() {
        return idUeMatiere;
    }

    public void setIdUeMatiere(UeMatiere idUeMatiere) {
        this.idUeMatiere = idUeMatiere;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEvaluation != null ? idEvaluation.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Evaluation)) {
            return false;
        }
        Evaluation other = (Evaluation) object;
        if ((this.idEvaluation == null && other.idEvaluation != null) || (this.idEvaluation != null && !this.idEvaluation.equals(other.idEvaluation))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Evaluation[ idEvaluation=" + idEvaluation + " ]";
    }
    
}
