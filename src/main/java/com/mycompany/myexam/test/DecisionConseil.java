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
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "decision_conseil")
@NamedQueries({
    @NamedQuery(name = "DecisionConseil.findAll", query = "SELECT d FROM DecisionConseil d"),
    @NamedQuery(name = "DecisionConseil.findByIdDecision", query = "SELECT d FROM DecisionConseil d WHERE d.idDecision = :idDecision"),
    @NamedQuery(name = "DecisionConseil.findByDecision", query = "SELECT d FROM DecisionConseil d WHERE d.decision = :decision"),
    @NamedQuery(name = "DecisionConseil.findByObservation", query = "SELECT d FROM DecisionConseil d WHERE d.observation = :observation"),
    @NamedQuery(name = "DecisionConseil.findByDateDecision", query = "SELECT d FROM DecisionConseil d WHERE d.dateDecision = :dateDecision")})
public class DecisionConseil implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_decision")
    private Long idDecision;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "decision")
    private String decision;
    @Size(max = 2147483647)
    @Column(name = "observation")
    private String observation;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_decision")
    @Temporal(TemporalType.DATE)
    private Date dateDecision;
    @JoinColumn(name = "id_conseil", referencedColumnName = "id_conseil")
    @ManyToOne(optional = false)
    private Conseil idConseil;
    @JoinColumn(name = "id_inscription", referencedColumnName = "id_inscription")
    @ManyToOne(optional = false)
    private Inscription idInscription;

    public DecisionConseil() {
    }

    public DecisionConseil(Long idDecision) {
        this.idDecision = idDecision;
    }

    public DecisionConseil(Long idDecision, String decision, Date dateDecision) {
        this.idDecision = idDecision;
        this.decision = decision;
        this.dateDecision = dateDecision;
    }

    public Long getIdDecision() {
        return idDecision;
    }

    public void setIdDecision(Long idDecision) {
        this.idDecision = idDecision;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Date getDateDecision() {
        return dateDecision;
    }

    public void setDateDecision(Date dateDecision) {
        this.dateDecision = dateDecision;
    }

    public Conseil getIdConseil() {
        return idConseil;
    }

    public void setIdConseil(Conseil idConseil) {
        this.idConseil = idConseil;
    }

    public Inscription getIdInscription() {
        return idInscription;
    }

    public void setIdInscription(Inscription idInscription) {
        this.idInscription = idInscription;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDecision != null ? idDecision.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DecisionConseil)) {
            return false;
        }
        DecisionConseil other = (DecisionConseil) object;
        if ((this.idDecision == null && other.idDecision != null) || (this.idDecision != null && !this.idDecision.equals(other.idDecision))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.DecisionConseil[ idDecision=" + idDecision + " ]";
    }
    
}
