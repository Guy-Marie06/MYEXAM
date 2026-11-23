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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "v_affectations_actives")
@NamedQueries({
    @NamedQuery(name = "VAffectationsActives.findAll", query = "SELECT v FROM VAffectationsActives v"),
    @NamedQuery(name = "VAffectationsActives.findByIdAffectation", query = "SELECT v FROM VAffectationsActives v WHERE v.idAffectation = :idAffectation"),
    @NamedQuery(name = "VAffectationsActives.findByIdUeMatiere", query = "SELECT v FROM VAffectationsActives v WHERE v.idUeMatiere = :idUeMatiere"),
    @NamedQuery(name = "VAffectationsActives.findByIdEnseignant", query = "SELECT v FROM VAffectationsActives v WHERE v.idEnseignant = :idEnseignant"),
    @NamedQuery(name = "VAffectationsActives.findByDateDebut", query = "SELECT v FROM VAffectationsActives v WHERE v.dateDebut = :dateDebut"),
    @NamedQuery(name = "VAffectationsActives.findByDateFin", query = "SELECT v FROM VAffectationsActives v WHERE v.dateFin = :dateFin"),
    @NamedQuery(name = "VAffectationsActives.findByMatriculeEnseignant", query = "SELECT v FROM VAffectationsActives v WHERE v.matriculeEnseignant = :matriculeEnseignant"),
    @NamedQuery(name = "VAffectationsActives.findByNom", query = "SELECT v FROM VAffectationsActives v WHERE v.nom = :nom"),
    @NamedQuery(name = "VAffectationsActives.findByPrenom", query = "SELECT v FROM VAffectationsActives v WHERE v.prenom = :prenom"),
    @NamedQuery(name = "VAffectationsActives.findByCodeMatiere", query = "SELECT v FROM VAffectationsActives v WHERE v.codeMatiere = :codeMatiere"),
    @NamedQuery(name = "VAffectationsActives.findByLibelleMatiere", query = "SELECT v FROM VAffectationsActives v WHERE v.libelleMatiere = :libelleMatiere")})
public class VAffectationsActives implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_affectation")
    private BigInteger idAffectation;
    @Column(name = "id_ue_matiere")
    private BigInteger idUeMatiere;
    @Column(name = "id_enseignant")
    private BigInteger idEnseignant;
    @Column(name = "date_debut")
    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    @Column(name = "date_fin")
    @Temporal(TemporalType.DATE)
    private Date dateFin;
    @Size(max = 50)
    @Column(name = "matricule_enseignant")
    private String matriculeEnseignant;
    @Size(max = 100)
    @Column(name = "nom")
    private String nom;
    @Size(max = 100)
    @Column(name = "prenom")
    private String prenom;
    @Size(max = 30)
    @Column(name = "code_matiere")
    private String codeMatiere;
    @Size(max = 150)
    @Column(name = "libelle_matiere")
    private String libelleMatiere;

    public VAffectationsActives() {
    }

    public BigInteger getIdAffectation() {
        return idAffectation;
    }

    public void setIdAffectation(BigInteger idAffectation) {
        this.idAffectation = idAffectation;
    }

    public BigInteger getIdUeMatiere() {
        return idUeMatiere;
    }

    public void setIdUeMatiere(BigInteger idUeMatiere) {
        this.idUeMatiere = idUeMatiere;
    }

    public BigInteger getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdEnseignant(BigInteger idEnseignant) {
        this.idEnseignant = idEnseignant;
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

    public String getMatriculeEnseignant() {
        return matriculeEnseignant;
    }

    public void setMatriculeEnseignant(String matriculeEnseignant) {
        this.matriculeEnseignant = matriculeEnseignant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getCodeMatiere() {
        return codeMatiere;
    }

    public void setCodeMatiere(String codeMatiere) {
        this.codeMatiere = codeMatiere;
    }

    public String getLibelleMatiere() {
        return libelleMatiere;
    }

    public void setLibelleMatiere(String libelleMatiere) {
        this.libelleMatiere = libelleMatiere;
    }
    
}
