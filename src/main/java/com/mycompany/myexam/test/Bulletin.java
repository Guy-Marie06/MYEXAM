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
@Table(name = "bulletin")
@NamedQueries({
    @NamedQuery(name = "Bulletin.findAll", query = "SELECT b FROM Bulletin b"),
    @NamedQuery(name = "Bulletin.findByIdBulletin", query = "SELECT b FROM Bulletin b WHERE b.idBulletin = :idBulletin"),
    @NamedQuery(name = "Bulletin.findByDateGeneration", query = "SELECT b FROM Bulletin b WHERE b.dateGeneration = :dateGeneration"),
    @NamedQuery(name = "Bulletin.findByCheminFichier", query = "SELECT b FROM Bulletin b WHERE b.cheminFichier = :cheminFichier"),
    @NamedQuery(name = "Bulletin.findByVersion", query = "SELECT b FROM Bulletin b WHERE b.version = :version"),
    @NamedQuery(name = "Bulletin.findByStatut", query = "SELECT b FROM Bulletin b WHERE b.statut = :statut")})
public class Bulletin implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_bulletin")
    private Long idBulletin;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_generation")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateGeneration;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 2147483647)
    @Column(name = "chemin_fichier")
    private String cheminFichier;
    @Basic(optional = false)
    @NotNull
    @Column(name = "version")
    private int version;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "statut")
    private String statut;
    @JoinColumn(name = "id_inscription", referencedColumnName = "id_inscription")
    @ManyToOne(optional = false)
    private Inscription idInscription;
    @JoinColumn(name = "id_semestre", referencedColumnName = "id_semestre")
    @ManyToOne(optional = false)
    private Semestre idSemestre;
    @JoinColumn(name = "id_version_calcul", referencedColumnName = "id_version_calcul")
    @ManyToOne(optional = false)
    private VersionCalcul idVersionCalcul;

    public Bulletin() {
    }

    public Bulletin(Long idBulletin) {
        this.idBulletin = idBulletin;
    }

    public Bulletin(Long idBulletin, Date dateGeneration, String cheminFichier, int version, String statut) {
        this.idBulletin = idBulletin;
        this.dateGeneration = dateGeneration;
        this.cheminFichier = cheminFichier;
        this.version = version;
        this.statut = statut;
    }

    public Long getIdBulletin() {
        return idBulletin;
    }

    public void setIdBulletin(Long idBulletin) {
        this.idBulletin = idBulletin;
    }

    public Date getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(Date dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public String getCheminFichier() {
        return cheminFichier;
    }

    public void setCheminFichier(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Inscription getIdInscription() {
        return idInscription;
    }

    public void setIdInscription(Inscription idInscription) {
        this.idInscription = idInscription;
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
        hash += (idBulletin != null ? idBulletin.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Bulletin)) {
            return false;
        }
        Bulletin other = (Bulletin) object;
        if ((this.idBulletin == null && other.idBulletin != null) || (this.idBulletin != null && !this.idBulletin.equals(other.idBulletin))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Bulletin[ idBulletin=" + idBulletin + " ]";
    }
    
}
