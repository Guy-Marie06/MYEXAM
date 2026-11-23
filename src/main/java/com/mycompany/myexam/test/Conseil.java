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
@Table(name = "conseil")
@NamedQueries({
    @NamedQuery(name = "Conseil.findAll", query = "SELECT c FROM Conseil c"),
    @NamedQuery(name = "Conseil.findByIdConseil", query = "SELECT c FROM Conseil c WHERE c.idConseil = :idConseil"),
    @NamedQuery(name = "Conseil.findByDateConseil", query = "SELECT c FROM Conseil c WHERE c.dateConseil = :dateConseil"),
    @NamedQuery(name = "Conseil.findByObservations", query = "SELECT c FROM Conseil c WHERE c.observations = :observations")})
public class Conseil implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_conseil")
    private Long idConseil;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_conseil")
    @Temporal(TemporalType.DATE)
    private Date dateConseil;
    @Size(max = 2147483647)
    @Column(name = "observations")
    private String observations;
    @JoinColumn(name = "id_annee", referencedColumnName = "id_annee")
    @ManyToOne(optional = false)
    private AnneeAcademique idAnnee;
    @JoinColumn(name = "id_etablissement", referencedColumnName = "id_etablissement")
    @ManyToOne(optional = false)
    private Etablissement idEtablissement;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idConseil")
    private Collection<DecisionConseil> decisionConseilCollection;

    public Conseil() {
    }

    public Conseil(Long idConseil) {
        this.idConseil = idConseil;
    }

    public Conseil(Long idConseil, Date dateConseil) {
        this.idConseil = idConseil;
        this.dateConseil = dateConseil;
    }

    public Long getIdConseil() {
        return idConseil;
    }

    public void setIdConseil(Long idConseil) {
        this.idConseil = idConseil;
    }

    public Date getDateConseil() {
        return dateConseil;
    }

    public void setDateConseil(Date dateConseil) {
        this.dateConseil = dateConseil;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public AnneeAcademique getIdAnnee() {
        return idAnnee;
    }

    public void setIdAnnee(AnneeAcademique idAnnee) {
        this.idAnnee = idAnnee;
    }

    public Etablissement getIdEtablissement() {
        return idEtablissement;
    }

    public void setIdEtablissement(Etablissement idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public Collection<DecisionConseil> getDecisionConseilCollection() {
        return decisionConseilCollection;
    }

    public void setDecisionConseilCollection(Collection<DecisionConseil> decisionConseilCollection) {
        this.decisionConseilCollection = decisionConseilCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idConseil != null ? idConseil.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Conseil)) {
            return false;
        }
        Conseil other = (Conseil) object;
        if ((this.idConseil == null && other.idConseil != null) || (this.idConseil != null && !this.idConseil.equals(other.idConseil))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Conseil[ idConseil=" + idConseil + " ]";
    }
    
}
