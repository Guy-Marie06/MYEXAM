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
@Table(name = "session_evaluation")
@NamedQueries({
    @NamedQuery(name = "SessionEvaluation.findAll", query = "SELECT s FROM SessionEvaluation s"),
    @NamedQuery(name = "SessionEvaluation.findByIdSession", query = "SELECT s FROM SessionEvaluation s WHERE s.idSession = :idSession"),
    @NamedQuery(name = "SessionEvaluation.findByTypeSession", query = "SELECT s FROM SessionEvaluation s WHERE s.typeSession = :typeSession"),
    @NamedQuery(name = "SessionEvaluation.findByLibelle", query = "SELECT s FROM SessionEvaluation s WHERE s.libelle = :libelle"),
    @NamedQuery(name = "SessionEvaluation.findByDateDebut", query = "SELECT s FROM SessionEvaluation s WHERE s.dateDebut = :dateDebut"),
    @NamedQuery(name = "SessionEvaluation.findByDateFin", query = "SELECT s FROM SessionEvaluation s WHERE s.dateFin = :dateFin")})
public class SessionEvaluation implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_session")
    private Long idSession;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "type_session")
    private String typeSession;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "libelle")
    private String libelle;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    @ManyToMany(mappedBy = "sessionEvaluationCollection")
    private Collection<ProgrammeAcademique> programmeAcademiqueCollection;
    @JoinColumn(name = "id_etablissement", referencedColumnName = "id_etablissement")
    @ManyToOne(optional = false)
    private Etablissement idEtablissement;
    @OneToMany(mappedBy = "idSession")
    private Collection<Evaluation> evaluationCollection;

    public SessionEvaluation() {
    }

    public SessionEvaluation(Long idSession) {
        this.idSession = idSession;
    }

    public SessionEvaluation(Long idSession, String typeSession, String libelle, Date dateDebut, Date dateFin) {
        this.idSession = idSession;
        this.typeSession = typeSession;
        this.libelle = libelle;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public Long getIdSession() {
        return idSession;
    }

    public void setIdSession(Long idSession) {
        this.idSession = idSession;
    }

    public String getTypeSession() {
        return typeSession;
    }

    public void setTypeSession(String typeSession) {
        this.typeSession = typeSession;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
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

    public Collection<ProgrammeAcademique> getProgrammeAcademiqueCollection() {
        return programmeAcademiqueCollection;
    }

    public void setProgrammeAcademiqueCollection(Collection<ProgrammeAcademique> programmeAcademiqueCollection) {
        this.programmeAcademiqueCollection = programmeAcademiqueCollection;
    }

    public Etablissement getIdEtablissement() {
        return idEtablissement;
    }

    public void setIdEtablissement(Etablissement idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public Collection<Evaluation> getEvaluationCollection() {
        return evaluationCollection;
    }

    public void setEvaluationCollection(Collection<Evaluation> evaluationCollection) {
        this.evaluationCollection = evaluationCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSession != null ? idSession.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof SessionEvaluation)) {
            return false;
        }
        SessionEvaluation other = (SessionEvaluation) object;
        if ((this.idSession == null && other.idSession != null) || (this.idSession != null && !this.idSession.equals(other.idSession))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.SessionEvaluation[ idSession=" + idSession + " ]";
    }
    
}
