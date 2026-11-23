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
@Table(name = "affectation_enseignant")
@NamedQueries({
    @NamedQuery(name = "AffectationEnseignant.findAll", query = "SELECT a FROM AffectationEnseignant a"),
    @NamedQuery(name = "AffectationEnseignant.findByIdAffectation", query = "SELECT a FROM AffectationEnseignant a WHERE a.idAffectation = :idAffectation"),
    @NamedQuery(name = "AffectationEnseignant.findByDateDebut", query = "SELECT a FROM AffectationEnseignant a WHERE a.dateDebut = :dateDebut"),
    @NamedQuery(name = "AffectationEnseignant.findByDateFin", query = "SELECT a FROM AffectationEnseignant a WHERE a.dateFin = :dateFin"),
    @NamedQuery(name = "AffectationEnseignant.findByStatut", query = "SELECT a FROM AffectationEnseignant a WHERE a.statut = :statut")})
public class AffectationEnseignant implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_affectation")
    private Long idAffectation;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "statut")
    private String statut;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idAffectation")
    private Collection<Evaluation> evaluationCollection;
    @JoinColumn(name = "id_enseignant", referencedColumnName = "id_enseignant")
    @ManyToOne(optional = false)
    private Enseignant idEnseignant;
    @JoinColumn(name = "id_ue_matiere", referencedColumnName = "id_ue_matiere")
    @ManyToOne(optional = false)
    private UeMatiere idUeMatiere;

    public AffectationEnseignant() {
    }

    public AffectationEnseignant(Long idAffectation) {
        this.idAffectation = idAffectation;
    }

    public AffectationEnseignant(Long idAffectation, Date dateDebut, String statut) {
        this.idAffectation = idAffectation;
        this.dateDebut = dateDebut;
        this.statut = statut;
    }

    public Long getIdAffectation() {
        return idAffectation;
    }

    public void setIdAffectation(Long idAffectation) {
        this.idAffectation = idAffectation;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Collection<Evaluation> getEvaluationCollection() {
        return evaluationCollection;
    }

    public void setEvaluationCollection(Collection<Evaluation> evaluationCollection) {
        this.evaluationCollection = evaluationCollection;
    }

    public Enseignant getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdEnseignant(Enseignant idEnseignant) {
        this.idEnseignant = idEnseignant;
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
        hash += (idAffectation != null ? idAffectation.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof AffectationEnseignant)) {
            return false;
        }
        AffectationEnseignant other = (AffectationEnseignant) object;
        if ((this.idAffectation == null && other.idAffectation != null) || (this.idAffectation != null && !this.idAffectation.equals(other.idAffectation))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.AffectationEnseignant[ idAffectation=" + idAffectation + " ]";
    }
    
}
