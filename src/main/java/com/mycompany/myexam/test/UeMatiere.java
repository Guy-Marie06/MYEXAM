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
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "ue_matiere")
@NamedQueries({
    @NamedQuery(name = "UeMatiere.findAll", query = "SELECT u FROM UeMatiere u"),
    @NamedQuery(name = "UeMatiere.findByIdUeMatiere", query = "SELECT u FROM UeMatiere u WHERE u.idUeMatiere = :idUeMatiere"),
    @NamedQuery(name = "UeMatiere.findByCredits", query = "SELECT u FROM UeMatiere u WHERE u.credits = :credits")})
public class UeMatiere implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_ue_matiere")
    private Long idUeMatiere;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "credits")
    private BigDecimal credits;
    @JoinColumn(name = "id_matiere", referencedColumnName = "id_matiere")
    @ManyToOne(optional = false)
    private Matiere idMatiere;
    @JoinColumn(name = "id_programme_ue", referencedColumnName = "id_programme_ue")
    @ManyToOne(optional = false)
    private ProgrammeUe idProgrammeUe;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUeMatiere")
    private Collection<Evaluation> evaluationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUeMatiere")
    private Collection<ResultatMatiere> resultatMatiereCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idUeMatiere")
    private Collection<AffectationEnseignant> affectationEnseignantCollection;

    public UeMatiere() {
    }

    public UeMatiere(Long idUeMatiere) {
        this.idUeMatiere = idUeMatiere;
    }

    public UeMatiere(Long idUeMatiere, BigDecimal credits) {
        this.idUeMatiere = idUeMatiere;
        this.credits = credits;
    }

    public Long getIdUeMatiere() {
        return idUeMatiere;
    }

    public void setIdUeMatiere(Long idUeMatiere) {
        this.idUeMatiere = idUeMatiere;
    }

    public BigDecimal getCredits() {
        return credits;
    }

    public void setCredits(BigDecimal credits) {
        this.credits = credits;
    }

    public Matiere getIdMatiere() {
        return idMatiere;
    }

    public void setIdMatiere(Matiere idMatiere) {
        this.idMatiere = idMatiere;
    }

    public ProgrammeUe getIdProgrammeUe() {
        return idProgrammeUe;
    }

    public void setIdProgrammeUe(ProgrammeUe idProgrammeUe) {
        this.idProgrammeUe = idProgrammeUe;
    }

    public Collection<Evaluation> getEvaluationCollection() {
        return evaluationCollection;
    }

    public void setEvaluationCollection(Collection<Evaluation> evaluationCollection) {
        this.evaluationCollection = evaluationCollection;
    }

    public Collection<ResultatMatiere> getResultatMatiereCollection() {
        return resultatMatiereCollection;
    }

    public void setResultatMatiereCollection(Collection<ResultatMatiere> resultatMatiereCollection) {
        this.resultatMatiereCollection = resultatMatiereCollection;
    }

    public Collection<AffectationEnseignant> getAffectationEnseignantCollection() {
        return affectationEnseignantCollection;
    }

    public void setAffectationEnseignantCollection(Collection<AffectationEnseignant> affectationEnseignantCollection) {
        this.affectationEnseignantCollection = affectationEnseignantCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idUeMatiere != null ? idUeMatiere.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UeMatiere)) {
            return false;
        }
        UeMatiere other = (UeMatiere) object;
        if ((this.idUeMatiere == null && other.idUeMatiere != null) || (this.idUeMatiere != null && !this.idUeMatiere.equals(other.idUeMatiere))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.UeMatiere[ idUeMatiere=" + idUeMatiere + " ]";
    }
    
}
