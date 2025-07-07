/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_pago_programado_ejecucion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPagoProgramadoEjecucion.findAll", query = "SELECT t FROM TbPagoProgramadoEjecucion t"),
    @NamedQuery(name = "TbPagoProgramadoEjecucion.findByIdPagoProgramadoEjecucion", query = "SELECT t FROM TbPagoProgramadoEjecucion t WHERE t.idPagoProgramadoEjecucion = :idPagoProgramadoEjecucion"),
    @NamedQuery(name = "TbPagoProgramadoEjecucion.findByDniUsuario", query = "SELECT t FROM TbPagoProgramadoEjecucion t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbPagoProgramadoEjecucion.findByFecha", query = "SELECT t FROM TbPagoProgramadoEjecucion t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbPagoProgramadoEjecucion.findByObservacion", query = "SELECT t FROM TbPagoProgramadoEjecucion t WHERE t.observacion = :observacion")})
public class TbPagoProgramadoEjecucion implements Serializable {

    private static final long serialVersionUID = 1L;
 
    @Id
    @Basic(optional = false)
    @Column(name = "id_pago_programado_ejecucion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbPagoProgramadoEjecucion")
    @SequenceGenerator(name = "myGeneradorTbPagoProgramadoEjecucion", sequenceName = "tb_pago_programado_ejecucion_id_pago_programado_ejecucion_seq", allocationSize = 1)
    private Long idPagoProgramadoEjecucion;
    @Size(max = 8)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 200)
    @Column(name = "observacion")
    private String observacion;

    public TbPagoProgramadoEjecucion() {
    }

    public TbPagoProgramadoEjecucion(Long idPagoProgramadoEjecucion) {
        this.idPagoProgramadoEjecucion = idPagoProgramadoEjecucion;
    }

    public Long getIdPagoProgramadoEjecucion() {
        return idPagoProgramadoEjecucion;
    }

    public void setIdPagoProgramadoEjecucion(Long idPagoProgramadoEjecucion) {
        this.idPagoProgramadoEjecucion = idPagoProgramadoEjecucion;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPagoProgramadoEjecucion != null ? idPagoProgramadoEjecucion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPagoProgramadoEjecucion)) {
            return false;
        }
        TbPagoProgramadoEjecucion other = (TbPagoProgramadoEjecucion) object;
        if ((this.idPagoProgramadoEjecucion == null && other.idPagoProgramadoEjecucion != null) || (this.idPagoProgramadoEjecucion != null && !this.idPagoProgramadoEjecucion.equals(other.idPagoProgramadoEjecucion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPagoProgramadoEjecucion[ idPagoProgramadoEjecucion=" + idPagoProgramadoEjecucion + " ]";
    }
    
}
