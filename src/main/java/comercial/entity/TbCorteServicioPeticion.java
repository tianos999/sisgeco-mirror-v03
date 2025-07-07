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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "tb_corte_servicio_peticion")
@NamedQueries({
    @NamedQuery(name = "TbCorteServicioPeticion.findAll", query = "SELECT t FROM TbCorteServicioPeticion t")})
public class TbCorteServicioPeticion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_corte_servicio_peticion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCorteServicioPeticion")
    @SequenceGenerator(name = "myGeneradorTbCorteServicioPeticion", sequenceName = "tb_corte_servicio_peticion_id_corr_tb_corte_servicio_petici_seq", allocationSize = 1)
    private Integer idCorrTbCorteServicioPeticion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Basic(optional = false)
    @Column(name = "id_estado_atencion")
    private String idEstadoAtencion;
    @Basic(optional = false)
    @Column(name = "id_tipo_servicio")
    private String idTipoServicio;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Column(name = "usuario_anulacion")
    private String usuarioAnulacion;
    @Column(name = "usuario_ejecucion")
    private String usuarioEjecucion;
    @Column(name = "fecha_ejecucion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEjecucion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_programa", referencedColumnName = "num_programa")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbProgramaCorte tbProgramaCorte;

    public TbCorteServicioPeticion() {
    }

    public TbCorteServicioPeticion(Integer idCorrTbCorteServicioPeticion) {
        this.idCorrTbCorteServicioPeticion = idCorrTbCorteServicioPeticion;
    }

    public TbCorteServicioPeticion(Integer idCorrTbCorteServicioPeticion, Date fechaRegistro, String idEstadoAtencion, String idTipoServicio) {
        this.idCorrTbCorteServicioPeticion = idCorrTbCorteServicioPeticion;
        this.fechaRegistro = fechaRegistro;
        this.idEstadoAtencion = idEstadoAtencion;
        this.idTipoServicio = idTipoServicio;
    }

    public Integer getIdCorrTbCorteServicioPeticion() {
        return idCorrTbCorteServicioPeticion;
    }

    public void setIdCorrTbCorteServicioPeticion(Integer idCorrTbCorteServicioPeticion) {
        this.idCorrTbCorteServicioPeticion = idCorrTbCorteServicioPeticion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdEstadoAtencion() {
        return idEstadoAtencion;
    }

    public void setIdEstadoAtencion(String idEstadoAtencion) {
        this.idEstadoAtencion = idEstadoAtencion;
    }

    public String getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(String idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbProgramaCorte getTbProgramaCorte() {
        return tbProgramaCorte;
    }

    public void setTbProgramaCorte(TbProgramaCorte tbProgramaCorte) {
        this.tbProgramaCorte = tbProgramaCorte;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getUsuarioAnulacion() {
        return usuarioAnulacion;
    }

    public void setUsuarioAnulacion(String usuarioAnulacion) {
        this.usuarioAnulacion = usuarioAnulacion;
    }

    public String getUsuarioEjecucion() {
        return usuarioEjecucion;
    }

    public void setUsuarioEjecucion(String usuarioEjecucion) {
        this.usuarioEjecucion = usuarioEjecucion;
    }

    public Date getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(Date fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbCorteServicioPeticion != null ? idCorrTbCorteServicioPeticion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCorteServicioPeticion)) {
            return false;
        }
        TbCorteServicioPeticion other = (TbCorteServicioPeticion) object;
        if ((this.idCorrTbCorteServicioPeticion == null && other.idCorrTbCorteServicioPeticion != null) || (this.idCorrTbCorteServicioPeticion != null && !this.idCorrTbCorteServicioPeticion.equals(other.idCorrTbCorteServicioPeticion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCorteServicioPeticion[ idCorrTbCorteServicioPeticion=" + idCorrTbCorteServicioPeticion + " ]";
    }
}
