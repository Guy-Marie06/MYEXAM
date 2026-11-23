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
@Table(name = "etablissement")
@NamedQueries({
    @NamedQuery(name = "Etablissement.findAll", query = "SELECT e FROM Etablissement e"),
    @NamedQuery(name = "Etablissement.findByIdEtablissement", query = "SELECT e FROM Etablissement e WHERE e.idEtablissement = :idEtablissement"),
    @NamedQuery(name = "Etablissement.findByNom", query = "SELECT e FROM Etablissement e WHERE e.nom = :nom"),
    @NamedQuery(name = "Etablissement.findBySigle", query = "SELECT e FROM Etablissement e WHERE e.sigle = :sigle"),
    @NamedQuery(name = "Etablissement.findByAdresse", query = "SELECT e FROM Etablissement e WHERE e.adresse = :adresse"),
    @NamedQuery(name = "Etablissement.findByEmail", query = "SELECT e FROM Etablissement e WHERE e.email = :email"),
    @NamedQuery(name = "Etablissement.findByTelephone", query = "SELECT e FROM Etablissement e WHERE e.telephone = :telephone"),
    @NamedQuery(name = "Etablissement.findByStatut", query = "SELECT e FROM Etablissement e WHERE e.statut = :statut")})
public class Etablissement implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_etablissement")
    private Long idEtablissement;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "nom")
    private String nom;
    @Size(max = 30)
    @Column(name = "sigle")
    private String sigle;
    @Size(max = 2147483647)
    @Column(name = "adresse")
    private String adresse;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 150)
    @Column(name = "email")
    private String email;
    @Size(max = 30)
    @Column(name = "telephone")
    private String telephone;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "statut")
    private String statut;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Conseil> conseilCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Matiere> matiereCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<SessionEvaluation> sessionEvaluationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<RegleValidation> regleValidationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Filiere> filiereCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Salle> salleCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Utilisateur> utilisateurCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<UniteEnseignement> uniteEnseignementCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<RegleNotation> regleNotationCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<Niveau> niveauCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idEtablissement")
    private Collection<AnneeAcademique> anneeAcademiqueCollection;

    public Etablissement() {
    }

    public Etablissement(Long idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public Etablissement(Long idEtablissement, String nom, String statut) {
        this.idEtablissement = idEtablissement;
        this.nom = nom;
        this.statut = statut;
    }

    public Long getIdEtablissement() {
        return idEtablissement;
    }

    public void setIdEtablissement(Long idEtablissement) {
        this.idEtablissement = idEtablissement;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSigle() {
        return sigle;
    }

    public void setSigle(String sigle) {
        this.sigle = sigle;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Collection<Conseil> getConseilCollection() {
        return conseilCollection;
    }

    public void setConseilCollection(Collection<Conseil> conseilCollection) {
        this.conseilCollection = conseilCollection;
    }

    public Collection<Matiere> getMatiereCollection() {
        return matiereCollection;
    }

    public void setMatiereCollection(Collection<Matiere> matiereCollection) {
        this.matiereCollection = matiereCollection;
    }

    public Collection<SessionEvaluation> getSessionEvaluationCollection() {
        return sessionEvaluationCollection;
    }

    public void setSessionEvaluationCollection(Collection<SessionEvaluation> sessionEvaluationCollection) {
        this.sessionEvaluationCollection = sessionEvaluationCollection;
    }

    public Collection<RegleValidation> getRegleValidationCollection() {
        return regleValidationCollection;
    }

    public void setRegleValidationCollection(Collection<RegleValidation> regleValidationCollection) {
        this.regleValidationCollection = regleValidationCollection;
    }

    public Collection<Filiere> getFiliereCollection() {
        return filiereCollection;
    }

    public void setFiliereCollection(Collection<Filiere> filiereCollection) {
        this.filiereCollection = filiereCollection;
    }

    public Collection<Salle> getSalleCollection() {
        return salleCollection;
    }

    public void setSalleCollection(Collection<Salle> salleCollection) {
        this.salleCollection = salleCollection;
    }

    public Collection<Utilisateur> getUtilisateurCollection() {
        return utilisateurCollection;
    }

    public void setUtilisateurCollection(Collection<Utilisateur> utilisateurCollection) {
        this.utilisateurCollection = utilisateurCollection;
    }

    public Collection<UniteEnseignement> getUniteEnseignementCollection() {
        return uniteEnseignementCollection;
    }

    public void setUniteEnseignementCollection(Collection<UniteEnseignement> uniteEnseignementCollection) {
        this.uniteEnseignementCollection = uniteEnseignementCollection;
    }

    public Collection<RegleNotation> getRegleNotationCollection() {
        return regleNotationCollection;
    }

    public void setRegleNotationCollection(Collection<RegleNotation> regleNotationCollection) {
        this.regleNotationCollection = regleNotationCollection;
    }

    public Collection<Niveau> getNiveauCollection() {
        return niveauCollection;
    }

    public void setNiveauCollection(Collection<Niveau> niveauCollection) {
        this.niveauCollection = niveauCollection;
    }

    public Collection<AnneeAcademique> getAnneeAcademiqueCollection() {
        return anneeAcademiqueCollection;
    }

    public void setAnneeAcademiqueCollection(Collection<AnneeAcademique> anneeAcademiqueCollection) {
        this.anneeAcademiqueCollection = anneeAcademiqueCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEtablissement != null ? idEtablissement.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Etablissement)) {
            return false;
        }
        Etablissement other = (Etablissement) object;
        if ((this.idEtablissement == null && other.idEtablissement != null) || (this.idEtablissement != null && !this.idEtablissement.equals(other.idEtablissement))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.myexam.test.Etablissement[ idEtablissement=" + idEtablissement + " ]";
    }
    
}
