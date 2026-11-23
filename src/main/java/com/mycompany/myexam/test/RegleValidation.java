/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myexam.test;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "regle_validation")
@NamedQueries({
    @NamedQuery(name = "RegleValidation.findAll", query = "SELECT r FROM RegleValidation r"),
    @NamedQuery(name = "RegleValidation.findByIdRegleValidation", query = "SELECT r FROM RegleValidation r WHERE r.idRegleValidation = :idRegleValidation"),
    @NamedQuery(name = "RegleValidation.findByNiveauApplication", query = "SELECT r FROM RegleValidation r WHERE r.niveauApplication = :niveauApplication"),
    @NamedQuery(name = "RegleValidation.findByMoyenneMinimale", query = "SELECT r FROM RegleValidation r WHERE r.moyenneMinimale = :moyenneMinimale"),
    @NamedQuery(name = "RegleValidation.findByCompensationAutorisee", query = "SELECT r FROM RegleValidation r WHERE r.compensationAutorisee = :compensationAutorisee"),
    @NamedQuery(name = "RegleValidation.findByNoteEliminatoire", query = "SELECT r FROM RegleValidation r WHERE r.noteEliminatoire = :noteEliminatoire"),
    @NamedQuery(name = "RegleValidation.findByValeurNoteEliminatoire", query = "SELECT r FROM RegleValidation r WHERE r.valeurNoteEliminatoire = :valeurNoteEliminatoire"),
    @NamedQuery(name = "RegleValidation.findByDateDebut", query = "SELECT r FROM RegleValidation r WHERE r.dateDebut = :dateDebut"),
    @NamedQuery(name = "RegleValidation.findByDateFin", query = "SELECT r FROM RegleValidation r WHERE r.dateFin = :dateFin")})
public class RegleValidation implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_regle_validation")
    private Long idRegleValidation;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "niveau_application")
    private String niveauApplication;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "moyenne_minimale")
    private BigDecimal moyenneMinimale;
    @Basic(optional = false)
    @NotNull
    @Column(name = "compensation_autorisee")
    private boolean compensationAutorisee;
    @Basic(optional = false)
    @NotNull
    @Column(name = "note_eliminatoire")
    private boolean noteEliminatoire;
    @Column(name = "valeur_note_eliminatoire")
    private BigDecimal valeurNoteEliminatoire;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    @JoinColumn(name = "id_etablissement", referencedColumnName = "id_etablissement")
    @ManyToOne(optional = false)
    private Etablissement idEtablissement;
    @JoinColumn(name = "id_programme", referencedColumnName = "id_programme")
    @ManyToOne
    private ProgrammeAcademique idProgramme;

    public RegleValidation() {
    }

    public RegleValidation(Long idRegleValidation) {
        this.idRegleValidation = idRegleValidation;
    }

    public RegleValidation(Long idRegleValidation, String niveauApplication, BigDecimal moyenneMinimale, boolean compensationAutorisee, boolean noteEliminatoire, Date dateDebut) {
        this.idRegleValidation = idRegleValidation;
        this.niveauApplication = niveauApplication;
        this.moyenneMinimale = moyenneMinimale;
        this.compensationAutorisee = compensationAutorisee;
        this.noteEliminatoire = noteEliminatoire;
        this.dateDebut = dateDebut;
    }

    public Long getIdRegleValidation() {
        return idRegleValidation;
    }

    public void setIdRegleValidation(Long idRegleValidation) {
        this.idRegleValidation = idRegleValidation;
    }

    public String getNiveauApplication() {
        return niveauApplication;
    }

    public void setNiveauApplication(String niveauApplication) {
        this.niveauApplication = niveauApplication;
    }

    public BigDecimal getMoyenneMinimale() {
        return moyenneMinimale;
    }

    public void setMoyenneMinimale(BigDecimal moyenneMinimale) {
        this.moyenneMinimale = moyenneMinimale;
    }

    public boolean getCompensationAutorisee() {
        return compensationAutorisee;
    }

    public void setCompensationAutorisee(boolean compensationAutorisee) {
        this.compensationAutorisee = compensationAutorisee;
    }

    public boolean getNoteEliminatoire() {
        return noteEliminatoire;
    }

    public void setNoteEliminatoire(boolean noteEliminatoire) {
        this.noteEliminatoire = noteEliminatoire;
    }

    public BigDecimal getValeurNoteEliminatoire() {
        return valeurNoteEliminatoire;
    }

    public void setValeurNoteEliminatoire(BigDecimal valeurNoteEliminatoire) {
        this.valeurNoteEliminatoire = valeurNoteEliminatoire;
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

    public Etablissement getIdEtablissement() {
        return idEtablissement;
    }

    public void setIdEtablissement(Etablissement idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public ProgrammeAcademique getIdProgramme() {
        return idProgramme;
    }

    public void setIdProgramme(ProgrammeAcademique idProgramme) {
        this.idProgramme = idProgramme;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idRegleValidation != null ? idRegleValidation.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RegleValidation)) {
            return false;
        }
        RegleValidation other = (RegleValidation) object;
        if ((this.idRegleValidation == null && other.idRegleValidation != null) || (this.idRegleValidation != null && !this.idRegleValidation.equals(other.idRegleValidation))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.RegleValidation[ idRegleValidation=" + idRegleValidation + " ]";
    }
    
}
