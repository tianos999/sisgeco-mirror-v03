/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_resultados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbResultados.findAll", query = "SELECT t FROM TbResultados t"),
    @NamedQuery(name = "TbResultados.findByIdAccion", query = "SELECT t FROM TbResultados t WHERE t.idAccion = :idAccion"),
    @NamedQuery(name = "TbResultados.findByFechaRegistro", query = "SELECT t FROM TbResultados t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbResultados.findByFlagEjecutada", query = "SELECT t FROM TbResultados t WHERE t.flagEjecutada = :flagEjecutada"),
    @NamedQuery(name = "TbResultados.findByFechaEjecucion", query = "SELECT t FROM TbResultados t WHERE t.fechaEjecucion = :fechaEjecucion"),
    @NamedQuery(name = "TbResultados.findByObservacion", query = "SELECT t FROM TbResultados t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbResultados.findByDniOpe1", query = "SELECT t FROM TbResultados t WHERE t.dniOpe1 = :dniOpe1"),
    @NamedQuery(name = "TbResultados.findByDniOpe2", query = "SELECT t FROM TbResultados t WHERE t.dniOpe2 = :dniOpe2"),
    @NamedQuery(name = "TbResultados.findByDniSupervisor", query = "SELECT t FROM TbResultados t WHERE t.dniSupervisor = :dniSupervisor"),
    @NamedQuery(name = "TbResultados.findByNroPapeleta", query = "SELECT t FROM TbResultados t WHERE t.nroPapeleta = :nroPapeleta"),
    @NamedQuery(name = "TbResultados.findByIdUsuario", query = "SELECT t FROM TbResultados t WHERE t.idUsuario = :idUsuario")})
public class TbResultados implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_accion")
    private Long idAccion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "flag_ejecutada")
    private boolean flagEjecutada;
    @Column(name = "fecha_ejecucion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEjecucion;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "dni_ope1")
    private String dniOpe1;
    @Column(name = "dni_ope2")
    private String dniOpe2;
    @Column(name = "dni_supervisor")
    private String dniSupervisor;
    @Column(name = "nro_papeleta")
    private String nroPapeleta;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "direccion_escaneo")
    private String direccionEscaneo;
    @Column(name = "dni_uploader_imagen")
    private String dniUploaderImagen;
    @JoinColumn(name = "cod_tipo_observacion", referencedColumnName = "cod_tipo_observacion")
    @ManyToOne
    private TbTipoObservacion tbTipoObservacion;
    @JoinColumn(name = "id_accion", referencedColumnName = "id_accion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbAccion tbAccion;

    public TbResultados() {
    }

    public TbResultados(Long idAccion) {
        this.idAccion = idAccion;
    }

    public TbResultados(Long idAccion, Date fechaRegistro, boolean flagEjecutada, String idUsuario) {
        this.idAccion = idAccion;
        this.fechaRegistro = fechaRegistro;
        this.flagEjecutada = flagEjecutada;
        this.idUsuario = idUsuario;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean getFlagEjecutada() {
        return flagEjecutada;
    }

    public void setFlagEjecutada(boolean flagEjecutada) {
        this.flagEjecutada = flagEjecutada;
    }

    public Date getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(Date fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getDniOpe1() {
        return dniOpe1;
    }

    public void setDniOpe1(String dniOpe1) {
        this.dniOpe1 = dniOpe1;
    }

    public String getDniOpe2() {
        return dniOpe2;
    }

    public void setDniOpe2(String dniOpe2) {
        this.dniOpe2 = dniOpe2;
    }

    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public String getNroPapeleta() {
        return nroPapeleta;
    }

    public void setNroPapeleta(String nroPapeleta) {
        this.nroPapeleta = nroPapeleta;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getDireccionEscaneo() {
        return direccionEscaneo;
    }

    public void setDireccionEscaneo(String direccionEscaneo) {
        this.direccionEscaneo = direccionEscaneo;
    }
    
    public String getDniUploaderImagen() {
        return dniUploaderImagen;
    }

    public void setDniUploaderImagen(String dniUploaderImagen) {
        this.dniUploaderImagen = dniUploaderImagen;
    }
    
    public TbTipoObservacion getTbTipoObservacion() {
        return tbTipoObservacion;
    }

    public void setTbTipoObservacion(TbTipoObservacion tbTipoObservacion) {
        this.tbTipoObservacion = tbTipoObservacion;
    }

    public TbAccion getTbAccion() {
        return tbAccion;
    }

    public void setTbAccion(TbAccion tbAccion) {
        this.tbAccion = tbAccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAccion != null ? idAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbResultados)) {
            return false;
        }
        TbResultados other = (TbResultados) object;
        if ((this.idAccion == null && other.idAccion != null) || (this.idAccion != null && !this.idAccion.equals(other.idAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbResultados[ idAccion=" + idAccion + " ]";
    }
    
}
