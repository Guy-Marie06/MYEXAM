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
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "note")
@NamedQueries({
    @NamedQuery(name = "Note.findAll", query = "SELECT n FROM Note n"),
    @NamedQuery(name = "Note.findByIdNote", query = "SELECT n FROM Note n WHERE n.idNote = :idNote"),
    @NamedQuery(name = "Note.findByValeur", query = "SELECT n FROM Note n WHERE n.valeur = :valeur"),
    @NamedQuery(name = "Note.findByDateSaisie", query = "SELECT n FROM Note n WHERE n.dateSaisie = :dateSaisie")})
public class Note implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_note")
    private Long idNote;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "valeur")
    private BigDecimal valeur;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_saisie")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateSaisie;
    @JoinColumn(name = "id_evaluation", referencedColumnName = "id_evaluation")
    @ManyToOne(optional = false)
    private Evaluation idEvaluation;
    @JoinColumn(name = "id_inscription", referencedColumnName = "id_inscription")
    @ManyToOne(optional = false)
    private Inscription idInscription;
    @JoinColumn(name = "id_saisie_par", referencedColumnName = "id_utilisateur")
    @ManyToOne(optional = false)
    private Utilisateur idSaisiePar;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idNote")
    private Collection<DetailResultatMatiere> detailResultatMatiereCollection;

    public Note() {
    }

    public Note(Long idNote) {
        this.idNote = idNote;
    }

    public Note(Long idNote, BigDecimal valeur, Date dateSaisie) {
        this.idNote = idNote;
        this.valeur = valeur;
        this.dateSaisie = dateSaisie;
    }

    public Long getIdNote() {
        return idNote;
    }

    public void setIdNote(Long idNote) {
        this.idNote = idNote;
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }

    public Date getDateSaisie() {
        return dateSaisie;
    }

    public void setDateSaisie(Date dateSaisie) {
        this.dateSaisie = dateSaisie;
    }

    public Evaluation getIdEvaluation() {
        return idEvaluation;
    }

    public void setIdEvaluation(Evaluation idEvaluation) {
        this.idEvaluation = idEvaluation;
    }

    public Inscription getIdInscription() {
        return idInscription;
    }

    public void setIdInscription(Inscription idInscription) {
        this.idInscription = idInscription;
    }

    public Utilisateur getIdSaisiePar() {
        return idSaisiePar;
    }

    public void setIdSaisiePar(Utilisateur idSaisiePar) {
        this.idSaisiePar = idSaisiePar;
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
        hash += (idNote != null ? idNote.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Note)) {
            return false;
        }
        Note other = (Note) object;
        if ((this.idNote == null && other.idNote != null) || (this.idNote != null && !this.idNote.equals(other.idNote))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Note[ idNote=" + idNote + " ]";
    }
    
}
