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
@Table(name = "version_calcul")
@NamedQueries({
    @NamedQuery(name = "VersionCalcul.findAll", query = "SELECT v FROM VersionCalcul v"),
    @NamedQuery(name = "VersionCalcul.findByIdVersionCalcul", query = "SELECT v FROM VersionCalcul v WHERE v.idVersionCalcul = :idVersionCalcul"),
    @NamedQuery(name = "VersionCalcul.findByNumeroVersion", query = "SELECT v FROM VersionCalcul v WHERE v.numeroVersion = :numeroVersion"),
    @NamedQuery(name = "VersionCalcul.findByDateCalcul", query = "SELECT v FROM VersionCalcul v WHERE v.dateCalcul = :dateCalcul"),
    @NamedQuery(name = "VersionCalcul.findByMotif", query = "SELECT v FROM VersionCalcul v WHERE v.motif = :motif"),
    @NamedQuery(name = "VersionCalcul.findByStatut", query = "SELECT v FROM VersionCalcul v WHERE v.statut = :statut")})
public class VersionCalcul implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_version_calcul")
    private Long idVersionCalcul;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero_version")
    private int numeroVersion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "date_calcul")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCalcul;
    @Size(max = 2147483647)
    @Column(name = "motif")
    private String motif;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "statut")
    private String statut;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idVersionCalcul")
    private Collection<ResultatUe> resultatUeCollection;
    @JoinColumn(name = "id_inscription", referencedColumnName = "id_inscription")
    @ManyToOne(optional = false)
    private Inscription idInscription;
    @JoinColumn(name = "id_programme", referencedColumnName = "id_programme")
    @ManyToOne(optional = false)
    private ProgrammeAcademique idProgramme;
    @JoinColumn(name = "id_semestre", referencedColumnName = "id_semestre")
    @ManyToOne(optional = false)
    private Semestre idSemestre;
    @JoinColumn(name = "id_utilisateur", referencedColumnName = "id_utilisateur")
    @ManyToOne(optional = false)
    private Utilisateur idUtilisateur;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idVersionCalcul")
    private Collection<ResultatMatiere> resultatMatiereCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idVersionCalcul")
    private Collection<ResultatSemestre> resultatSemestreCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idVersionCalcul")
    private Collection<Bulletin> bulletinCollection;

    public VersionCalcul() {
    }

    public VersionCalcul(Long idVersionCalcul) {
        this.idVersionCalcul = idVersionCalcul;
    }

    public VersionCalcul(Long idVersionCalcul, int numeroVersion, Date dateCalcul, String statut) {
        this.idVersionCalcul = idVersionCalcul;
        this.numeroVersion = numeroVersion;
        this.dateCalcul = dateCalcul;
        this.statut = statut;
    }

    public Long getIdVersionCalcul() {
        return idVersionCalcul;
    }

    public void setIdVersionCalcul(Long idVersionCalcul) {
        this.idVersionCalcul = idVersionCalcul;
    }

    public int getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(int numeroVersion) {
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

    public Collection<ResultatUe> getResultatUeCollection() {
        return resultatUeCollection;
    }

    public void setResultatUeCollection(Collection<ResultatUe> resultatUeCollection) {
        this.resultatUeCollection = resultatUeCollection;
    }

    public Inscription getIdInscription() {
        return idInscription;
    }

    public void setIdInscription(Inscription idInscription) {
        this.idInscription = idInscription;
    }

    public ProgrammeAcademique getIdProgramme() {
        return idProgramme;
    }

    public void setIdProgramme(ProgrammeAcademique idProgramme) {
        this.idProgramme = idProgramme;
    }

    public Semestre getIdSemestre() {
        return idSemestre;
    }

    public void setIdSemestre(Semestre idSemestre) {
        this.idSemestre = idSemestre;
    }

    public Utilisateur getIdUtilisateur() {
        return idUtilisateur;
    }

    public void setIdUtilisateur(Utilisateur idUtilisateur) {
        this.idUtilisateur = idUtilisateur;
    }

    public Collection<ResultatMatiere> getResultatMatiereCollection() {
        return resultatMatiereCollection;
    }

    public void setResultatMatiereCollection(Collection<ResultatMatiere> resultatMatiereCollection) {
        this.resultatMatiereCollection = resultatMatiereCollection;
    }

    public Collection<ResultatSemestre> getResultatSemestreCollection() {
        return resultatSemestreCollection;
    }

    public void setResultatSemestreCollection(Collection<ResultatSemestre> resultatSemestreCollection) {
        this.resultatSemestreCollection = resultatSemestreCollection;
    }

    public Collection<Bulletin> getBulletinCollection() {
        return bulletinCollection;
    }

    public void setBulletinCollection(Collection<Bulletin> bulletinCollection) {
        this.bulletinCollection = bulletinCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idVersionCalcul != null ? idVersionCalcul.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof VersionCalcul)) {
            return false;
        }
        VersionCalcul other = (VersionCalcul) object;
        if ((this.idVersionCalcul == null && other.idVersionCalcul != null) || (this.idVersionCalcul != null && !this.idVersionCalcul.equals(other.idVersionCalcul))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.VersionCalcul[ idVersionCalcul=" + idVersionCalcul + " ]";
    }
    
}
