/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gbatallas.encuesta.control.model;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;

/**
 *
 * @author gfbat
 */
@Entity
@Table(name = "formulario", schema = "control")
@NamedQueries({
    @NamedQuery(name = "Formulario.findAll", query = "SELECT f FROM Formulario f"),
    @NamedQuery(name = "Formulario.findById", query = "SELECT f FROM Formulario f WHERE f.id = :id"),
    @NamedQuery(name = "Formulario.findByFechaencuesta", query = "SELECT f FROM Formulario f WHERE f.fechaencuesta = :fechaencuesta"),
    @NamedQuery(name = "Formulario.findByObservacion", query = "SELECT f FROM Formulario f WHERE f.observacion = :observacion"),
    @NamedQuery(name = "Formulario.findByIddestadoformulario", query = "SELECT f FROM Formulario f WHERE f.iddestadoformulario = :iddestadoformulario")})
public class Formulario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Long id;
    @Basic(optional = false)
    @Column(name = "fechaencuesta")
    @Temporal(TemporalType.DATE)
    private Date fechaencuesta;
    @Basic(optional = false)
    @Column(name = "imagen")
    private String imagen;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "iddestadoformulario")
    private long iddestadoformulario;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idformulario", fetch = FetchType.EAGER)
    private Collection<Persona> personaCollection;

    public Formulario() {
    }

    public Formulario(Long id) {
        this.id = id;
    }

    public Formulario(Long id, Date fechaencuesta, long iddestadoformulario) {
        this.id = id;
        this.fechaencuesta = fechaencuesta;
        this.iddestadoformulario = iddestadoformulario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getFechaencuesta() {
        return fechaencuesta;
    }

    public void setFechaencuesta(Date fechaencuesta) {
        this.fechaencuesta = fechaencuesta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public long getIddestadoformulario() {
        return iddestadoformulario;
    }

    public void setIddestadoformulario(long iddestadoformulario) {
        this.iddestadoformulario = iddestadoformulario;
    }

    public Collection<Persona> getPersonaCollection() {
        return personaCollection;
    }

    public void setPersonaCollection(Collection<Persona> personaCollection) {
        this.personaCollection = personaCollection;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Formulario)) {
            return false;
        }
        Formulario other = (Formulario) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.gbatallas.encuesta.control.model.Formulario[ id=" + id + " ]";
    }

    /**
     * @return the imagen
     */
    public String getImagen() {
        return imagen;
    }

    /**
     * @param imagen the imagen to set
     */
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    
}
