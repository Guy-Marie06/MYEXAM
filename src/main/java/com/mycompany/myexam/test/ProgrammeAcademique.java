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
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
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
@Table(name = "programme_academique")
@NamedQueries({
    @NamedQuery(name = "ProgrammeAcademique.findAll", query = "SELECT p FROM ProgrammeAcademique p"),
    @NamedQuery(name = "ProgrammeAcademique.findByIdProgramme", query = "SELECT p FROM ProgrammeAcademique p WHERE p.idProgramme = :idProgramme"),
    @NamedQuery(name = "ProgrammeAcademique.findByVersion", query = "SELECT p FROM ProgrammeAcademique p WHERE p.version = :version"),
    @NamedQuery(name = "ProgrammeAcademique.findByDateCreation", query = "SELECT p FROM ProgrammeAcademique p WHERE p.dateCreation = :dateCreation"),
    @NamedQuery(name = "ProgrammeAcademique.findByStatut", query = "SELECT p FROM ProgrammeAcademique p WHERE p.statut = :statut")})
public class ProgrammeAcademique implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_programme")
    private Long idProgramme;
    @Basic(optional = false)
    @NotNull
    @Column(name = "version")
    private int version;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_creation")
    @Temporal(TemporalType.DATE)
    private Date dateCreation;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "statut")
    private String statut;
    @JoinTable(name = "session_programme", joinColumns = {
        @JoinColumn(name = "id_programme", referencedColumnName = "id_programme")}, inverseJoinColumns = {
        @JoinColumn(name = "id_session", referencedColumnName = "id_session")})
    @ManyToMany
    private Collection<SessionEvaluation> sessionEvaluationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProgramme")
    private Collection<VersionCalcul> versionCalculCollection;
    @JoinColumn(name = "id_annee", referencedColumnName = "id_annee")
    @ManyToOne(optional = false)
    private AnneeAcademique idAnnee;
    @JoinColumn(name = "id_classe", referencedColumnName = "id_classe")
    @ManyToOne(optional = false)
    private Classe idClasse;
    @OneToMany(mappedBy = "idProgramme")
    private Collection<RegleValidation> regleValidationCollection;
    @OneToMany(mappedBy = "idProgramme")
    private Collection<RegleNotation> regleNotationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProgramme")
    private Collection<ProgrammeUe> programmeUeCollection;

    public ProgrammeAcademique() {
    }

    public ProgrammeAcademique(Long idProgramme) {
        this.idProgramme = idProgramme;
    }

    public ProgrammeAcademique(Long idProgramme, int version, Date dateCreation, String statut) {
        this.idProgramme = idProgramme;
        this.version = version;
        this.dateCreation = dateCreation;
        this.statut = statut;
    }

    public Long getIdProgramme() {
        return idProgramme;
    }

    public void setIdProgramme(Long idProgramme) {
        this.idProgramme = idProgramme;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Collection<SessionEvaluation> getSessionEvaluationCollection() {
        return sessionEvaluationCollection;
    }

    public void setSessionEvaluationCollection(Collection<SessionEvaluation> sessionEvaluationCollection) {
        this.sessionEvaluationCollection = sessionEvaluationCollection;
    }

    public Collection<VersionCalcul> getVersionCalculCollection() {
        return versionCalculCollection;
    }

    public void setVersionCalculCollection(Collection<VersionCalcul> versionCalculCollection) {
        this.versionCalculCollection = versionCalculCollection;
    }

    public AnneeAcademique getIdAnnee() {
        return idAnnee;
    }

    public void setIdAnnee(AnneeAcademique idAnnee) {
        this.idAnnee = idAnnee;
    }

    public Classe getIdClasse() {
        return idClasse;
    }

    public void setIdClasse(Classe idClasse) {
        this.idClasse = idClasse;
    }

    public Collection<RegleValidation> getRegleValidationCollection() {
        return regleValidationCollection;
    }

    public void setRegleValidationCollection(Collection<RegleValidation> regleValidationCollection) {
        this.regleValidationCollection = regleValidationCollection;
    }

    public Collection<RegleNotation> getRegleNotationCollection() {
        return regleNotationCollection;
    }

    public void setRegleNotationCollection(Collection<RegleNotation> regleNotationCollection) {
        this.regleNotationCollection = regleNotationCollection;
    }

    public Collection<ProgrammeUe> getProgrammeUeCollection() {
        return programmeUeCollection;
    }

    public void setProgrammeUeCollection(Collection<ProgrammeUe> programmeUeCollection) {
        this.programmeUeCollection = programmeUeCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProgramme != null ? idProgramme.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProgrammeAcademique)) {
            return false;
        }
        ProgrammeAcademique other = (ProgrammeAcademique) object;
        if ((this.idProgramme == null && other.idProgramme != null) || (this.idProgramme != null && !this.idProgramme.equals(other.idProgramme))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.ProgrammeAcademique[ idProgramme=" + idProgramme + " ]";
    }
    
}
