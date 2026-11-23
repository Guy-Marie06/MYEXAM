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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "resultat_ue")
@NamedQueries({
    @NamedQuery(name = "ResultatUe.findAll", query = "SELECT r FROM ResultatUe r"),
    @NamedQuery(name = "ResultatUe.findByIdResultatUe", query = "SELECT r FROM ResultatUe r WHERE r.idResultatUe = :idResultatUe"),
    @NamedQuery(name = "ResultatUe.findByMoyenne", query = "SELECT r FROM ResultatUe r WHERE r.moyenne = :moyenne"),
    @NamedQuery(name = "ResultatUe.findByCreditsTotaux", query = "SELECT r FROM ResultatUe r WHERE r.creditsTotaux = :creditsTotaux"),
    @NamedQuery(name = "ResultatUe.findByCreditsAcquis", query = "SELECT r FROM ResultatUe r WHERE r.creditsAcquis = :creditsAcquis"),
    @NamedQuery(name = "ResultatUe.findByStatutValidation", query = "SELECT r FROM ResultatUe r WHERE r.statutValidation = :statutValidation")})
public class ResultatUe implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_resultat_ue")
    private Long idResultatUe;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "moyenne")
    private BigDecimal moyenne;
    @Basic(optional = false)
    @NotNull
    @Column(name = "credits_totaux")
    private BigDecimal creditsTotaux;
    @Basic(optional = false)
    @NotNull
    @Column(name = "credits_acquis")
    private BigDecimal creditsAcquis;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "statut_validation")
    private String statutValidation;
    @JoinColumn(name = "id_programme_ue", referencedColumnName = "id_programme_ue")
    @ManyToOne(optional = false)
    private ProgrammeUe idProgrammeUe;
    @JoinColumn(name = "id_version_calcul", referencedColumnName = "id_version_calcul")
    @ManyToOne(optional = false)
    private VersionCalcul idVersionCalcul;

    public ResultatUe() {
    }

    public ResultatUe(Long idResultatUe) {
        this.idResultatUe = idResultatUe;
    }

    public ResultatUe(Long idResultatUe, BigDecimal moyenne, BigDecimal creditsTotaux, BigDecimal creditsAcquis, String statutValidation) {
        this.idResultatUe = idResultatUe;
        this.moyenne = moyenne;
        this.creditsTotaux = creditsTotaux;
        this.creditsAcquis = creditsAcquis;
        this.statutValidation = statutValidation;
    }

    public Long getIdResultatUe() {
        return idResultatUe;
    }

    public void setIdResultatUe(Long idResultatUe) {
        this.idResultatUe = idResultatUe;
    }

    public BigDecimal getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(BigDecimal moyenne) {
        this.moyenne = moyenne;
    }

    public BigDecimal getCreditsTotaux() {
        return creditsTotaux;
    }

    public void setCreditsTotaux(BigDecimal creditsTotaux) {
        this.creditsTotaux = creditsTotaux;
    }

    public BigDecimal getCreditsAcquis() {
        return creditsAcquis;
    }

    public void setCreditsAcquis(BigDecimal creditsAcquis) {
        this.creditsAcquis = creditsAcquis;
    }

    public String getStatutValidation() {
        return statutValidation;
    }

    public void setStatutValidation(String statutValidation) {
        this.statutValidation = statutValidation;
    }

    public ProgrammeUe getIdProgrammeUe() {
        return idProgrammeUe;
    }

    public void setIdProgrammeUe(ProgrammeUe idProgrammeUe) {
        this.idProgrammeUe = idProgrammeUe;
    }

    public VersionCalcul getIdVersionCalcul() {
        return idVersionCalcul;
    }

    public void setIdVersionCalcul(VersionCalcul idVersionCalcul) {
        this.idVersionCalcul = idVersionCalcul;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idResultatUe != null ? idResultatUe.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ResultatUe)) {
            return false;
        }
        ResultatUe other = (ResultatUe) object;
        if ((this.idResultatUe == null && other.idResultatUe != null) || (this.idResultatUe != null && !this.idResultatUe.equals(other.idResultatUe))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.ResultatUe[ idResultatUe=" + idResultatUe + " ]";
    }
    
}
