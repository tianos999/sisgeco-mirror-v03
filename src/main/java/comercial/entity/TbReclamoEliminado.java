/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EPS GRAU
 */
@Entity
@Table(name = "tb_reclamo_eliminado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamoEliminado.findAll", query = "SELECT t FROM TbReclamoEliminado t")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdCorrReclamoEliminado", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idCorrReclamoEliminado = :idCorrReclamoEliminado")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdCorrReclamo", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idCorrReclamo = :idCorrReclamo")
    , @NamedQuery(name = "TbReclamoEliminado.findByFechaReclamo", query = "SELECT t FROM TbReclamoEliminado t WHERE t.fechaReclamo = :fechaReclamo")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdEstadoReclamoT", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idEstadoReclamoT = :idEstadoReclamoT")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema")
    , @NamedQuery(name = "TbReclamoEliminado.findByFundamentoReclamo", query = "SELECT t FROM TbReclamoEliminado t WHERE t.fundamentoReclamo = :fundamentoReclamo")
    , @NamedQuery(name = "TbReclamoEliminado.findByCantidadRecibosReclamados", query = "SELECT t FROM TbReclamoEliminado t WHERE t.cantidadRecibosReclamados = :cantidadRecibosReclamados")
    , @NamedQuery(name = "TbReclamoEliminado.findByMesesReclamados", query = "SELECT t FROM TbReclamoEliminado t WHERE t.mesesReclamados = :mesesReclamados")
    , @NamedQuery(name = "TbReclamoEliminado.findByMontoRecibosReclamados", query = "SELECT t FROM TbReclamoEliminado t WHERE t.montoRecibosReclamados = :montoRecibosReclamados")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdAreaActualT", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idAreaActualT = :idAreaActualT")
    , @NamedQuery(name = "TbReclamoEliminado.findByNumInscripcion", query = "SELECT t FROM TbReclamoEliminado t WHERE t.numInscripcion = :numInscripcion")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdTipoDocumentoT", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idTipoDocumentoT = :idTipoDocumentoT")
    , @NamedQuery(name = "TbReclamoEliminado.findByIdCliente", query = "SELECT t FROM TbReclamoEliminado t WHERE t.idCliente = :idCliente")
    , @NamedQuery(name = "TbReclamoEliminado.findByNombreSolicitante", query = "SELECT t FROM TbReclamoEliminado t WHERE t.nombreSolicitante = :nombreSolicitante")
    , @NamedQuery(name = "TbReclamoEliminado.findByMotivoEliminacion", query = "SELECT t FROM TbReclamoEliminado t WHERE t.motivoEliminacion = :motivoEliminacion")
    , @NamedQuery(name = "TbReclamoEliminado.findByDniUsuarioEliminacion", query = "SELECT t FROM TbReclamoEliminado t WHERE t.dniUsuarioEliminacion = :dniUsuarioEliminacion")
    , @NamedQuery(name = "TbReclamoEliminado.findByFechaRegistro", query = "SELECT t FROM TbReclamoEliminado t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbReclamoEliminado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_eliminado")
    private Long idCorrReclamoEliminado;
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    private long idCorrReclamo;
    @Basic(optional = false)
    @Column(name = "fecha_reclamo")
    @Temporal(TemporalType.DATE)
    private Date fechaReclamo;
    @Basic(optional = false)
    @Column(name = "id_estado_reclamo_t")
    private String idEstadoReclamoT;
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private long idCorrTipoReclamoProblema;
    @Basic(optional = false)
    @Column(name = "fundamento_reclamo")
    private String fundamentoReclamo;
    @Basic(optional = false)
    @Column(name = "cantidad_recibos_reclamados")
    private Integer cantidadRecibosReclamados;
    @Basic(optional = false)
    @Column(name = "meses_reclamados")
    private String mesesReclamados;
    @Basic(optional = false)
    @Column(name = "monto_recibos_reclamados")
    private Double montoRecibosReclamados;
    @Column(name = "id_area_actual_t")
    private String idAreaActualT;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Column(name = "motivo_eliminacion")
    private String motivoEliminacion;
    @Column(name = "dni_usuario_eliminacion")
    private String dniUsuarioEliminacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbReclamoEliminado() {
    }

    public TbReclamoEliminado(Long idCorrReclamoEliminado) {
        this.idCorrReclamoEliminado = idCorrReclamoEliminado;
    }

    public TbReclamoEliminado(Long idCorrReclamoEliminado, long idCorrReclamo, Date fechaReclamo, String idEstadoReclamoT, long idCorrTipoReclamoProblema, String fundamentoReclamo, Integer cantidadRecibosReclamados, String mesesReclamados, Double montoRecibosReclamados, long numInscripcion, String idTipoDocumentoT, String idCliente, String nombreSolicitante, Date fechaRegistro) {
        this.idCorrReclamoEliminado = idCorrReclamoEliminado;
        this.idCorrReclamo = idCorrReclamo;
        this.fechaReclamo = fechaReclamo;
        this.idEstadoReclamoT = idEstadoReclamoT;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.fundamentoReclamo = fundamentoReclamo;
        this.cantidadRecibosReclamados = cantidadRecibosReclamados;
        this.mesesReclamados = mesesReclamados;
        this.montoRecibosReclamados = montoRecibosReclamados;
        this.numInscripcion = numInscripcion;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombreSolicitante = nombreSolicitante;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrReclamoEliminado() {
        return idCorrReclamoEliminado;
    }

    public void setIdCorrReclamoEliminado(Long idCorrReclamoEliminado) {
        this.idCorrReclamoEliminado = idCorrReclamoEliminado;
    }

    public long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Date getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(Date fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getIdEstadoReclamoT() {
        return idEstadoReclamoT;
    }

    public void setIdEstadoReclamoT(String idEstadoReclamoT) {
        this.idEstadoReclamoT = idEstadoReclamoT;
    }

    public long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public Integer getCantidadRecibosReclamados() {
        return cantidadRecibosReclamados;
    }

    public void setCantidadRecibosReclamados(Integer cantidadRecibosReclamados) {
        this.cantidadRecibosReclamados = cantidadRecibosReclamados;
    }

    public String getMesesReclamados() {
        return mesesReclamados;
    }

    public void setMesesReclamados(String mesesReclamados) {
        this.mesesReclamados = mesesReclamados;
    }

    public Double getMontoRecibosReclamados() {
        return montoRecibosReclamados;
    }

    public void setMontoRecibosReclamados(Double montoRecibosReclamados) {
        this.montoRecibosReclamados = montoRecibosReclamados;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getMotivoEliminacion() {
        return motivoEliminacion;
    }

    public void setMotivoEliminacion(String motivoEliminacion) {
        this.motivoEliminacion = motivoEliminacion;
    }

    public String getDniUsuarioEliminacion() {
        return dniUsuarioEliminacion;
    }

    public void setDniUsuarioEliminacion(String dniUsuarioEliminacion) {
        this.dniUsuarioEliminacion = dniUsuarioEliminacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoEliminado != null ? idCorrReclamoEliminado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoEliminado)) {
            return false;
        }
        TbReclamoEliminado other = (TbReclamoEliminado) object;
        if ((this.idCorrReclamoEliminado == null && other.idCorrReclamoEliminado != null) || (this.idCorrReclamoEliminado != null && !this.idCorrReclamoEliminado.equals(other.idCorrReclamoEliminado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pruebas.TbReclamoEliminado[ idCorrReclamoEliminado=" + idCorrReclamoEliminado + " ]";
    }
    
}
