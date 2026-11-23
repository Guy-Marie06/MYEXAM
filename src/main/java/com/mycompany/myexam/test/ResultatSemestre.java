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
@Table(name = "resultat_semestre")
@NamedQueries({
    @NamedQuery(name = "ResultatSemestre.findAll", query = "SELECT r FROM ResultatSemestre r"),
    @NamedQuery(name = "ResultatSemestre.findByIdResultatSemestre", query = "SELECT r FROM ResultatSemestre r WHERE r.idResultatSemestre = :idResultatSemestre"),
    @NamedQuery(name = "ResultatSemestre.findByMoyenne", query = "SELECT r FROM ResultatSemestre r WHERE r.moyenne = :moyenne"),
    @NamedQuery(name = "ResultatSemestre.findByCreditsTotaux", query = "SELECT r FROM ResultatSemestre r WHERE r.creditsTotaux = :creditsTotaux"),
    @NamedQuery(name = "ResultatSemestre.findByCreditsAcquis", query = "SELECT r FROM ResultatSemestre r WHERE r.creditsAcquis = :creditsAcquis"),
    @NamedQuery(name = "ResultatSemestre.findByStatutValidation", query = "SELECT r FROM ResultatSemestre r WHERE r.statutValidation = :statutValidation")})
public class ResultatSemestre implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_resultat_semestre")
    private Long idResultatSemestre;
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
    @JoinColumn(name = "id_semestre", referencedColumnName = "id_semestre")
    @ManyToOne(optional = false)
    private Semestre idSemestre;
    @JoinColumn(name = "id_version_calcul", referencedColumnName = "id_version_calcul")
    @ManyToOne(optional = false)
    private VersionCalcul idVersionCalcul;

    public ResultatSemestre() {
    }

    public ResultatSemestre(Long idResultatSemestre) {
        this.idResultatSemestre = idResultatSemestre;
    }

    public ResultatSemestre(Long idResultatSemestre, BigDecimal moyenne, BigDecimal creditsTotaux, BigDecimal creditsAcquis, String statutValidation) {
        this.idResultatSemestre = idResultatSemestre;
        this.moyenne = moyenne;
        this.creditsTotaux = creditsTotaux;
        this.creditsAcquis = creditsAcquis;
        this.statutValidation = statutValidation;
    }

    public Long getIdResultatSemestre() {
        return idResultatSemestre;
    }

    public void setIdResultatSemestre(Long idResultatSemestre) {
        this.idResultatSemestre = idResultatSemestre;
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

    public Semestre getIdSemestre() {
        return idSemestre;
    }

    public void setIdSemestre(Semestre idSemestre) {
        this.idSemestre = idSemestre;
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
        hash += (idResultatSemestre != null ? idResultatSemestre.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ResultatSemestre)) {
            return false;
        }
        ResultatSemestre other = (ResultatSemestre) object;
        if ((this.idResultatSemestre == null && other.idResultatSemestre != null) || (this.idResultatSemestre != null && !this.idResultatSemestre.equals(other.idResultatSemestre))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.ResultatSemestre[ idResultatSemestre=" + idResultatSemestre + " ]";
    }
    
}
