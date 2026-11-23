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
@Table(name = "v_versions_calcul_courantes")
@NamedQueries({
    @NamedQuery(name = "VVersionsCalculCourantes.findAll", query = "SELECT v FROM VVersionsCalculCourantes v"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByIdVersionCalcul", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.idVersionCalcul = :idVersionCalcul"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByNumeroVersion", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.numeroVersion = :numeroVersion"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByDateCalcul", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.dateCalcul = :dateCalcul"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByMotif", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.motif = :motif"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByStatut", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.statut = :statut"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByIdInscription", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.idInscription = :idInscription"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByIdProgramme", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.idProgramme = :idProgramme"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByIdSemestre", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.idSemestre = :idSemestre"),
    @NamedQuery(name = "VVersionsCalculCourantes.findByIdUtilisateur", query = "SELECT v FROM VVersionsCalculCourantes v WHERE v.idUtilisateur = :idUtilisateur")})
public class VVersionsCalculCourantes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_version_calcul")
    private BigInteger idVersionCalcul;
    @Column(name = "numero_version")
    private Integer numeroVersion;
    @Column(name = "date_calcul")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCalcul;
    @Size(max = 2147483647)
    @Column(name = "motif")
    private String motif;
    @Size(max = 20)
    @Column(name = "statut")
    private String statut;
    @Column(name = "id_inscription")
    private BigInteger idInscription;
    @Column(name = "id_programme")
    private BigInteger idProgramme;
    @Column(name = "id_semestre")
    private BigInteger idSemestre;
    @Column(name = "id_utilisateur")
    private BigInteger idUtilisateur;

    public VVersionsCalculCourantes() {
    }

    public BigInteger getIdVersionCalcul() {
        return idVersionCalcul;
    }

    public void setIdVersionCalcul(BigInteger idVersionCalcul) {
        this.idVersionCalcul = idVersionCalcul;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }

    public Date getDateCalcul() {
        return dateCalcul;
    }

    public void setDateCalcul(Date dateCalcul) {
        this.dateCalcul = dateCalcul;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public BigInteger getIdInscription() {
        return idInscription;
    }

    public void setIdInscription(BigInteger idInscription) {
        this.idInscription = idInscription;
    }

    public BigInteger getIdProgramme() {
        return idProgramme;
    }

    public void setIdProgramme(BigInteger idProgramme) {
        this.idProgramme = idProgramme;
    }

    public BigInteger getIdSemestre() {
        return idSemestre;
    }

    public void setIdSemestre(BigInteger idSemestre) {
        this.idSemestre = idSemestre;
    }

    public BigInteger getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(BigInteger idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }
    
}
