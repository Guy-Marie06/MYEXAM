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
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author ADMIN
 */
@Entity
@Table(name = "programme_ue")
@NamedQueries({
    @NamedQuery(name = "ProgrammeUe.findAll", query = "SELECT p FROM ProgrammeUe p"),
    @NamedQuery(name = "ProgrammeUe.findByIdProgrammeUe", query = "SELECT p FROM ProgrammeUe p WHERE p.idProgrammeUe = :idProgrammeUe")})
public class ProgrammeUe implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_programme_ue")
    private Long idProgrammeUe;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProgrammeUe")
    private Collection<UeMatiere> ueMatiereCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idProgrammeUe")
    private Collection<ResultatUe> resultatUeCollection;
    @JoinColumn(name = "id_programme", referencedColumnName = "id_programme")
    @ManyToOne(optional = false)
    private ProgrammeAcademique idProgramme;
    @JoinColumn(name = "id_semestre", referencedColumnName = "id_semestre")
    @ManyToOne(optional = false)
    private Semestre idSemestre;
    @JoinColumn(name = "id_ue", referencedColumnName = "id_ue")
    @ManyToOne(optional = false)
    private UniteEnseignement idUe;

    public ProgrammeUe() {
    }

    public ProgrammeUe(Long idProgrammeUe) {
        this.idProgrammeUe = idProgrammeUe;
    }

    public Long getIdProgrammeUe() {
        return idProgrammeUe;
    }

    public void setIdProgrammeUe(Long idProgrammeUe) {
        this.idProgrammeUe = idProgrammeUe;
    }

    public Collection<UeMatiere> getUeMatiereCollection() {
        return ueMatiereCollection;
    }

    public void setUeMatiereCollection(Collection<UeMatiere> ueMatiereCollection) {
        this.ueMatiereCollection = ueMatiereCollection;
    }

    public Collection<ResultatUe> getResultatUeCollection() {
        return resultatUeCollection;
    }

    public void setResultatUeCollection(Collection<ResultatUe> resultatUeCollection) {
        this.resultatUeCollection = resultatUeCollection;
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

    public UniteEnseignement getIdUe() {
        return idUe;
    }

    public void setIdUe(UniteEnseignement idUe) {
        this.idUe = idUe;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProgrammeUe != null ? idProgrammeUe.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProgrammeUe)) {
            return false;
        }
        ProgrammeUe other = (ProgrammeUe) object;
        if ((this.idProgrammeUe == null && other.idProgrammeUe != null) || (this.idProgrammeUe != null && !this.idProgrammeUe.equals(other.idProgrammeUe))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.ProgrammeUe[ idProgrammeUe=" + idProgrammeUe + " ]";
    }
    
}
