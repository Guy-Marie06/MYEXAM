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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "resultat_matiere")
@NamedQueries({
    @NamedQuery(name = "ResultatMatiere.findAll", query = "SELECT r FROM ResultatMatiere r"),
    @NamedQuery(name = "ResultatMatiere.findByIdResultatMatiere", query = "SELECT r FROM ResultatMatiere r WHERE r.idResultatMatiere = :idResultatMatiere"),
    @NamedQuery(name = "ResultatMatiere.findByMoyenneFinale", query = "SELECT r FROM ResultatMatiere r WHERE r.moyenneFinale = :moyenneFinale"),
    @NamedQuery(name = "ResultatMatiere.findByStatutValidation", query = "SELECT r FROM ResultatMatiere r WHERE r.statutValidation = :statutValidation")})
public class ResultatMatiere implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_resultat_matiere")
    private Long idResultatMatiere;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "moyenne_finale")
    private BigDecimal moyenneFinale;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "statut_validation")
    private String statutValidation;
    @JoinColumn(name = "id_ue_matiere", referencedColumnName = "id_ue_matiere")
    @ManyToOne(optional = false)
    private UeMatiere idUeMatiere;
    @JoinColumn(name = "id_version_calcul", referencedColumnName = "id_version_calcul")
    @ManyToOne(optional = false)
    private VersionCalcul idVersionCalcul;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idResultatMatiere")
    private Collection<DetailResultatMatiere> detailResultatMatiereCollection;

    public ResultatMatiere() {
    }

    public ResultatMatiere(Long idResultatMatiere) {
        this.idResultatMatiere = idResultatMatiere;
    }

    public ResultatMatiere(Long idResultatMatiere, BigDecimal moyenneFinale, String statutValidation) {
        this.idResultatMatiere = idResultatMatiere;
        this.moyenneFinale = moyenneFinale;
        this.statutValidation = statutValidation;
    }

    public Long getIdResultatMatiere() {
        return idResultatMatiere;
    }

    public void setIdResultatMatiere(Long idResultatMatiere) {
        this.idResultatMatiere = idResultatMatiere;
    }

    public BigDecimal getMoyenneFinale() {
        return moyenneFinale;
    }

    public void setMoyenneFinale(BigDecimal moyenneFinale) {
        this.moyenneFinale = moyenneFinale;
    }

    public String getStatutValidation() {
        return statutValidation;
    }

    public void setStatutValidation(String statutValidation) {
        this.statutValidation = statutValidation;
    }

    public UeMatiere getIdUeMatiere() {
        return idUeMatiere;
    }

    public void setIdUeMatiere(UeMatiere idUeMatiere) {
        this.idUeMatiere = idUeMatiere;
    }

    public VersionCalcul getIdVersionCalcul() {
        return idVersionCalcul;
    }

    public void setIdVersionCalcul(VersionCalcul idVersionCalcul) {
        this.idVersionCalcul = idVersionCalcul;
    }

    public Collection<DetailResultatMatiere> getDetailResultatMatiereCollection() {
        return detailResultatMatiereCollection;
    }

    public void setDetailResultatMatiereCollection(Collection<DetailResultatMatiere> detailResultatMatiereCollection) {
        this.detailResultatMatiereCollection = detailResultatMatiereCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idResultatMatiere != null ? idResultatMatiere.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ResultatMatiere)) {
            return false;
        }
        ResultatMatiere other = (ResultatMatiere) object;
        if ((this.idResultatMatiere == null && other.idResultatMatiere != null) || (this.idResultatMatiere != null && !this.idResultatMatiere.equals(other.idResultatMatiere))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.ResultatMatiere[ idResultatMatiere=" + idResultatMatiere + " ]";
    }
    
}
