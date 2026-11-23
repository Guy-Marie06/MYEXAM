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
@Table(name = "regle_notation")
@NamedQueries({
    @NamedQuery(name = "RegleNotation.findAll", query = "SELECT r FROM RegleNotation r"),
    @NamedQuery(name = "RegleNotation.findByIdRegleNotation", query = "SELECT r FROM RegleNotation r WHERE r.idRegleNotation = :idRegleNotation"),
    @NamedQuery(name = "RegleNotation.findByComposante", query = "SELECT r FROM RegleNotation r WHERE r.composante = :composante"),
    @NamedQuery(name = "RegleNotation.findByTypeEvaluation", query = "SELECT r FROM RegleNotation r WHERE r.typeEvaluation = :typeEvaluation"),
    @NamedQuery(name = "RegleNotation.findByPonderation", query = "SELECT r FROM RegleNotation r WHERE r.ponderation = :ponderation"),
    @NamedQuery(name = "RegleNotation.findByObligatoire", query = "SELECT r FROM RegleNotation r WHERE r.obligatoire = :obligatoire"),
    @NamedQuery(name = "RegleNotation.findByOrdre", query = "SELECT r FROM RegleNotation r WHERE r.ordre = :ordre"),
    @NamedQuery(name = "RegleNotation.findByDateDebut", query = "SELECT r FROM RegleNotation r WHERE r.dateDebut = :dateDebut"),
    @NamedQuery(name = "RegleNotation.findByDateFin", query = "SELECT r FROM RegleNotation r WHERE r.dateFin = :dateFin")})
public class RegleNotation implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_regle_notation")
    private Long idRegleNotation;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "composante")
    private String composante;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "type_evaluation")
    private String typeEvaluation;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "ponderation")
    private BigDecimal ponderation;
    @Basic(optional = false)
    @NotNull
    @Column(name = "obligatoire")
    private boolean obligatoire;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ordre")
    private int ordre;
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

    public RegleNotation() {
    }

    public RegleNotation(Long idRegleNotation) {
        this.idRegleNotation = idRegleNotation;
    }

    public RegleNotation(Long idRegleNotation, String composante, String typeEvaluation, BigDecimal ponderation, boolean obligatoire, int ordre, Date dateDebut) {
        this.idRegleNotation = idRegleNotation;
        this.composante = composante;
        this.typeEvaluation = typeEvaluation;
        this.ponderation = ponderation;
        this.obligatoire = obligatoire;
        this.ordre = ordre;
        this.dateDebut = dateDebut;
    }

    public Long getIdRegleNotation() {
        return idRegleNotation;
    }

    public void setIdRegleNotation(Long idRegleNotation) {
        this.idRegleNotation = idRegleNotation;
    }

    public String getComposante() {
        return composante;
    }

    public void setComposante(String composante) {
        this.composante = composante;
    }

    public String getTypeEvaluation() {
        return typeEvaluation;
    }

    public void setTypeEvaluation(String typeEvaluation) {
        this.typeEvaluation = typeEvaluation;
    }

    public BigDecimal getPonderation() {
        return ponderation;
    }

    public void setPonderation(BigDecimal ponderation) {
        this.ponderation = ponderation;
    }

    public boolean getObligatoire() {
        return obligatoire;
    }

    public void setObligatoire(boolean obligatoire) {
        this.obligatoire = obligatoire;
    }

    public int getOrdre() {
        return ordre;
    }

    public void setOrdre(int ordre) {
        this.ordre = ordre;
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
        hash += (idRegleNotation != null ? idRegleNotation.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RegleNotation)) {
            return false;
        }
        RegleNotation other = (RegleNotation) object;
        if ((this.idRegleNotation == null && other.idRegleNotation != null) || (this.idRegleNotation != null && !this.idRegleNotation.equals(other.idRegleNotation))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.RegleNotation[ idRegleNotation=" + idRegleNotation + " ]";
    }
    
}
