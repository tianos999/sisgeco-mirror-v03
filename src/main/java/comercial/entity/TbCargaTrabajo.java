/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_carga_trabajo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCargaTrabajo.findAll", query = "SELECT t FROM TbCargaTrabajo t"),
    @NamedQuery(name = "TbCargaTrabajo.findByNumCargaTrabajo", query = "SELECT t FROM TbCargaTrabajo t WHERE t.numCargaTrabajo = :numCargaTrabajo"),
    @NamedQuery(name = "TbCargaTrabajo.findByFechaGeneracion", query = "SELECT t FROM TbCargaTrabajo t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbCargaTrabajo.findByIdPeriodoAnio", query = "SELECT t FROM TbCargaTrabajo t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbCargaTrabajo.findByIdPeriodoMes", query = "SELECT t FROM TbCargaTrabajo t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbCargaTrabajo.findByDniTrabajador", query = "SELECT t FROM TbCargaTrabajo t WHERE t.dniTrabajador = :dniTrabajador"),
    @NamedQuery(name = "TbCargaTrabajo.findByNombreTrabajador", query = "SELECT t FROM TbCargaTrabajo t WHERE t.nombreTrabajador = :nombreTrabajador"),
    @NamedQuery(name = "TbCargaTrabajo.findByCantSuministros", query = "SELECT t FROM TbCargaTrabajo t WHERE t.cantSuministros = :cantSuministros"),
    @NamedQuery(name = "TbCargaTrabajo.findByIdTipoMotivoCargaTrabajo", query = "SELECT t FROM TbCargaTrabajo t WHERE t.idTipoMotivoCargaTrabajo = :idTipoMotivoCargaTrabajo"),
    @NamedQuery(name = "TbCargaTrabajo.findByIdUsuarioRegistro", query = "SELECT t FROM TbCargaTrabajo t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbCargaTrabajo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbCargaTrabajo")
    @SequenceGenerator(name="myGeneradorTbCargaTrabajo", sequenceName="tb_carga_trabajo_num_carga_trabajo_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "num_carga_trabajo")
    private Long numCargaTrabajo;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "dni_trabajador")
    private String dniTrabajador;
    @Basic(optional = false)
    @Column(name = "nombre_trabajador")
    private String nombreTrabajador;
    @Basic(optional = false)
    @Column(name = "cant_suministros")
    private int cantSuministros;
    @Basic(optional = false)
    @Column(name = "id_tipo_motivo_carga_trabajo")
    private String idTipoMotivoCargaTrabajo;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCargaTrabajo")
    private Collection<TbCargaTrabajoDetalle> tbCargaTrabajoDetalleCollection;

    public TbCargaTrabajo() {
    }

    public TbCargaTrabajo(Long numCargaTrabajo) {
        this.numCargaTrabajo = numCargaTrabajo;
    }

    public TbCargaTrabajo(Long numCargaTrabajo, Date fechaGeneracion, int idPeriodoAnio, int idPeriodoMes, String dniTrabajador, String nombreTrabajador, int cantSuministros, String idTipoMotivoCargaTrabajo) {
        this.numCargaTrabajo = numCargaTrabajo;
        this.fechaGeneracion = fechaGeneracion;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.dniTrabajador = dniTrabajador;
        this.nombreTrabajador = nombreTrabajador;
        this.cantSuministros = cantSuministros;
        this.idTipoMotivoCargaTrabajo = idTipoMotivoCargaTrabajo;
    }

    public Long getNumCargaTrabajo() {
        return numCargaTrabajo;
    }

    public void setNumCargaTrabajo(Long numCargaTrabajo) {
        this.numCargaTrabajo = numCargaTrabajo;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public String getDniTrabajador() {
        return dniTrabajador;
    }

    public void setDniTrabajador(String dniTrabajador) {
        this.dniTrabajador = dniTrabajador;
    }

    public String getNombreTrabajador() {
        return nombreTrabajador;
    }

    public void setNombreTrabajador(String nombreTrabajador) {
        this.nombreTrabajador = nombreTrabajador;
    }

    public int getCantSuministros() {
        return cantSuministros;
    }

    public void setCantSuministros(int cantSuministros) {
        this.cantSuministros = cantSuministros;
    }

    public String getIdTipoMotivoCargaTrabajo() {
        return idTipoMotivoCargaTrabajo;
    }

    public void setIdTipoMotivoCargaTrabajo(String idTipoMotivoCargaTrabajo) {
        this.idTipoMotivoCargaTrabajo = idTipoMotivoCargaTrabajo;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    @XmlTransient
    public Collection<TbCargaTrabajoDetalle> getTbCargaTrabajoDetalleCollection() {
        return tbCargaTrabajoDetalleCollection;
    }

    public void setTbCargaTrabajoDetalleCollection(Collection<TbCargaTrabajoDetalle> tbCargaTrabajoDetalleCollection) {
        this.tbCargaTrabajoDetalleCollection = tbCargaTrabajoDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCargaTrabajo != null ? numCargaTrabajo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCargaTrabajo)) {
            return false;
        }
        TbCargaTrabajo other = (TbCargaTrabajo) object;
        if ((this.numCargaTrabajo == null && other.numCargaTrabajo != null) || (this.numCargaTrabajo != null && !this.numCargaTrabajo.equals(other.numCargaTrabajo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbCargaTrabajo[ numCargaTrabajo=" + numCargaTrabajo + " ]";
    }
    
}
