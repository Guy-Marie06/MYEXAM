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
@Table(name = "detail_resultat_matiere")
@NamedQueries({
    @NamedQuery(name = "DetailResultatMatiere.findAll", query = "SELECT d FROM DetailResultatMatiere d"),
    @NamedQuery(name = "DetailResultatMatiere.findByIdDetail", query = "SELECT d FROM DetailResultatMatiere d WHERE d.idDetail = :idDetail"),
    @NamedQuery(name = "DetailResultatMatiere.findByComposante", query = "SELECT d FROM DetailResultatMatiere d WHERE d.composante = :composante"),
    @NamedQuery(name = "DetailResultatMatiere.findByPonderationAppliquee", query = "SELECT d FROM DetailResultatMatiere d WHERE d.ponderationAppliquee = :ponderationAppliquee"),
    @NamedQuery(name = "DetailResultatMatiere.findByContribution", query = "SELECT d FROM DetailResultatMatiere d WHERE d.contribution = :contribution")})
public class DetailResultatMatiere implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_detail")
    private Long idDetail;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "composante")
    private String composante;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "ponderation_appliquee")
    private BigDecimal ponderationAppliquee;
    @Basic(optional = false)
    @NotNull
    @Column(name = "contribution")
    private BigDecimal contribution;
    @JoinColumn(name = "id_note", referencedColumnName = "id_note")
    @ManyToOne(optional = false)
    private Note idNote;
    @JoinColumn(name = "id_resultat_matiere", referencedColumnName = "id_resultat_matiere")
    @ManyToOne(optional = false)
    private ResultatMatiere idResultatMatiere;

    public DetailResultatMatiere() {
    }

    public DetailResultatMatiere(Long idDetail) {
        this.idDetail = idDetail;
    }

    public DetailResultatMatiere(Long idDetail, String composante, BigDecimal ponderationAppliquee, BigDecimal contribution) {
        this.idDetail = idDetail;
        this.composante = composante;
        this.ponderationAppliquee = ponderationAppliquee;
        this.contribution = contribution;
    }

    public Long getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(Long idDetail) {
        this.idDetail = idDetail;
    }

    public String getComposante() {
        return composante;
    }

    public void setComposante(String composante) {
        this.composante = composante;
    }

    public BigDecimal getPonderationAppliquee() {
        return ponderationAppliquee;
    }

    public void setPonderationAppliquee(BigDecimal ponderationAppliquee) {
        this.ponderationAppliquee = ponderationAppliquee;
    }

    public BigDecimal getContribution() {
        return contribution;
    }

    public void setContribution(BigDecimal contribution) {
        this.contribution = contribution;
    }

    public Note getIdNote() {
        return idNote;
    }

    public void setIdNote(Note idNote) {
        this.idNote = idNote;
    }

    public ResultatMatiere getIdResultatMatiere() {
        return idResultatMatiere;
    }

    public void setIdResultatMatiere(ResultatMatiere idResultatMatiere) {
        this.idResultatMatiere = idResultatMatiere;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDetail != null ? idDetail.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DetailResultatMatiere)) {
            return false;
        }
        DetailResultatMatiere other = (DetailResultatMatiere) object;
        if ((this.idDetail == null && other.idDetail != null) || (this.idDetail != null && !this.idDetail.equals(other.idDetail))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.DetailResultatMatiere[ idDetail=" + idDetail + " ]";
    }
    
}
