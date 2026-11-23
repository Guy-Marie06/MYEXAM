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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "semestre")
@NamedQueries({
    @NamedQuery(name = "Semestre.findAll", query = "SELECT s FROM Semestre s"),
    @NamedQuery(name = "Semestre.findByIdSemestre", query = "SELECT s FROM Semestre s WHERE s.idSemestre = :idSemestre"),
    @NamedQuery(name = "Semestre.findByNumero", query = "SELECT s FROM Semestre s WHERE s.numero = :numero"),
    @NamedQuery(name = "Semestre.findByLibelle", query = "SELECT s FROM Semestre s WHERE s.libelle = :libelle")})
public class Semestre implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_semestre")
    private Long idSemestre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "numero")
    private short numero;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 30)
    @Column(name = "libelle")
    private String libelle;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idSemestre")
    private Collection<VersionCalcul> versionCalculCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idSemestre")
    private Collection<ProgrammeUe> programmeUeCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idSemestre")
    private Collection<ResultatSemestre> resultatSemestreCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idSemestre")
    private Collection<Bulletin> bulletinCollection;

    public Semestre() {
    }

    public Semestre(Long idSemestre) {
        this.idSemestre = idSemestre;
    }

    public Semestre(Long idSemestre, short numero, String libelle) {
        this.idSemestre = idSemestre;
        this.numero = numero;
        this.libelle = libelle;
    }

    public Long getIdSemestre() {
        return idSemestre;
    }

    public void setIdSemestre(Long idSemestre) {
        this.idSemestre = idSemestre;
    }

    public short getNumero() {
        return numero;
    }

    public void setNumero(short numero) {
        this.numero = numero;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Collection<VersionCalcul> getVersionCalculCollection() {
        return versionCalculCollection;
    }

    public void setVersionCalculCollection(Collection<VersionCalcul> versionCalculCollection) {
        this.versionCalculCollection = versionCalculCollection;
    }

    public Collection<ProgrammeUe> getProgrammeUeCollection() {
        return programmeUeCollection;
    }

    public void setProgrammeUeCollection(Collection<ProgrammeUe> programmeUeCollection) {
        this.programmeUeCollection = programmeUeCollection;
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
        hash += (idSemestre != null ? idSemestre.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Semestre)) {
            return false;
        }
        Semestre other = (Semestre) object;
        if ((this.idSemestre == null && other.idSemestre != null) || (this.idSemestre != null && !this.idSemestre.equals(other.idSemestre))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Semestre[ idSemestre=" + idSemestre + " ]";
    }
    
}
