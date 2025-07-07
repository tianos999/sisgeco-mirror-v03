/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_recibo_colateral")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboColateral.findAll", query = "SELECT t FROM TbReciboColateral t"),
    @NamedQuery(name = "TbReciboColateral.findByIdCorrReccol", query = "SELECT t FROM TbReciboColateral t WHERE t.idCorrReccol = :idCorrReccol"),
    @NamedQuery(name = "TbReciboColateral.findByReccolSerie", query = "SELECT t FROM TbReciboColateral t WHERE t.reccolSerie = :reccolSerie"),
    @NamedQuery(name = "TbReciboColateral.findByReccolCodigo", query = "SELECT t FROM TbReciboColateral t WHERE t.reccolCodigo = :reccolCodigo"),
    @NamedQuery(name = "TbReciboColateral.findByReccolVerificacion", query = "SELECT t FROM TbReciboColateral t WHERE t.reccolVerificacion = :reccolVerificacion"),
    @NamedQuery(name = "TbReciboColateral.findByIdEstadoReciboT", query = "SELECT t FROM TbReciboColateral t WHERE t.idEstadoReciboT = :idEstadoReciboT"),
    @NamedQuery(name = "TbReciboColateral.findByFechaCancelado", query = "SELECT t FROM TbReciboColateral t WHERE t.fechaCancelado = :fechaCancelado"),
    @NamedQuery(name = "TbReciboColateral.findByFechaEmision", query = "SELECT t FROM TbReciboColateral t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbReciboColateral.findByMontoPendiente", query = "SELECT t FROM TbReciboColateral t WHERE t.montoPendiente = :montoPendiente"),
    @NamedQuery(name = "TbReciboColateral.findByIgvCalculado", query = "SELECT t FROM TbReciboColateral t WHERE t.igvCalculado = :igvCalculado"),
    @NamedQuery(name = "TbReciboColateral.findByIgvUtilizado", query = "SELECT t FROM TbReciboColateral t WHERE t.igvUtilizado = :igvUtilizado"),
    @NamedQuery(name = "TbReciboColateral.findByTotalPendiente", query = "SELECT t FROM TbReciboColateral t WHERE t.totalPendiente = :totalPendiente"),
    @NamedQuery(name = "TbReciboColateral.findByRedondeo", query = "SELECT t FROM TbReciboColateral t WHERE t.redondeo = :redondeo"),
    @NamedQuery(name = "TbReciboColateral.findByIdUsuarioGeneracion", query = "SELECT t FROM TbReciboColateral t WHERE t.idUsuarioGeneracion = :idUsuarioGeneracion"),
    @NamedQuery(name = "TbReciboColateral.findByIdUsuarioPago", query = "SELECT t FROM TbReciboColateral t WHERE t.idUsuarioPago = :idUsuarioPago"),
    @NamedQuery(name = "TbReciboColateral.findByIdProvincia", query = "SELECT t FROM TbReciboColateral t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbReciboColateral.findByIdDistrito", query = "SELECT t FROM TbReciboColateral t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbReciboColateral.findByIdProvinciaCancelado", query = "SELECT t FROM TbReciboColateral t WHERE t.idProvinciaCancelado = :idProvinciaCancelado"),
    @NamedQuery(name = "TbReciboColateral.findByIdDistritoCancelado", query = "SELECT t FROM TbReciboColateral t WHERE t.idDistritoCancelado = :idDistritoCancelado"),
    @NamedQuery(name = "TbReciboColateral.findByIpUsuarioPago", query = "SELECT t FROM TbReciboColateral t WHERE t.ipUsuarioPago = :ipUsuarioPago"),
    @NamedQuery(name = "TbReciboColateral.findByHostUsuarioPago", query = "SELECT t FROM TbReciboColateral t WHERE t.hostUsuarioPago = :hostUsuarioPago"),
    @NamedQuery(name = "TbReciboColateral.findByMacUsuarioPago", query = "SELECT t FROM TbReciboColateral t WHERE t.macUsuarioPago = :macUsuarioPago"),
    @NamedQuery(name = "TbReciboColateral.findByIdTipoDocumentoT", query = "SELECT t FROM TbReciboColateral t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbReciboColateral.findByIdCliente", query = "SELECT t FROM TbReciboColateral t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReciboColateral.findByNombreCompletoCliente", query = "SELECT t FROM TbReciboColateral t WHERE t.nombreCompletoCliente = :nombreCompletoCliente"),
    @NamedQuery(name = "TbReciboColateral.findByNumInscripcion", query = "SELECT t FROM TbReciboColateral t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbReciboColateral.findByIdAreaSiguienteT", query = "SELECT t FROM TbReciboColateral t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbReciboColateral.findByFechaVencimiento", query = "SELECT t FROM TbReciboColateral t WHERE t.fechaVencimiento = :fechaVencimiento")})
public class TbReciboColateral implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReciboColateral")
    @SequenceGenerator(name = "myGeneradorTbReciboColateral", sequenceName = "se_corr_reccol", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_reccol")
    private Long idCorrReccol;
    @Basic(optional = false)
    @Column(name = "reccol_serie")
    private String reccolSerie;
    @Basic(optional = false)
    @Column(name = "reccol_codigo")
    private String reccolCodigo;
    @Basic(optional = false)
    @Column(name = "reccol_verificacion")
    private String reccolVerificacion;
    @Basic(optional = false)
    @Column(name = "id_estado_recibo_t")
    private long idEstadoReciboT;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_pendiente")
    private BigDecimal montoPendiente;
    @Basic(optional = false)
    @Column(name = "igv_calculado")
    private BigDecimal igvCalculado;
    @Basic(optional = false)
    @Column(name = "igv_utilizado")
    private String igvUtilizado;
    @Basic(optional = false)
    @Column(name = "total_pendiente")
    private BigDecimal totalPendiente;
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Basic(optional = false)
    @Column(name = "id_usuario_generacion")
    private String idUsuarioGeneracion;
    @Column(name = "id_usuario_pago")
    private String idUsuarioPago;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Column(name = "ip_usuario_pago")
    private String ipUsuarioPago;
    @Column(name = "host_usuario_pago")
    private String hostUsuarioPago;
    @Column(name = "mac_usuario_pago")
    private String macUsuarioPago;
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimiento;
    @Basic(optional = false)
    @Column(name = "flag_afectado_nota")
    private boolean flagAfectadoNota;
    @Basic(optional = false)
    @Column(name = "flag_cancelado_anticipo")
    private boolean flagCanceladoAnticipo;
    @Basic(optional = false)
    @Column(name = "flag_en_convenio")
    private boolean flagEnConvenio;
    @Column(name = "direccion_completa", nullable = false, length = 200)
    private String direccionCompleta;
    @Basic(optional = false)
    @Column(name = "flag_archivo_generado")
    private boolean flagArchivoGenerado;
    @Basic(optional = false)
    @Column(name = "flag_responsabilidad_pago")
    private boolean flagResponsabilidadPago;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne
    private TbTipoPagoRecibo tbTipoPagoRecibo;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;
    @OneToMany(mappedBy = "tbReciboColateral")
    private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    /*@OneToMany(mappedBy = "tbReciboColateral")
    private Collection<TbNota> tbNotaCollection;*/
    @JoinColumn(name = "id_corr_tb_nota", referencedColumnName = "id_corr_tb_nota")
    @ManyToOne//(mappedBy = "tbReciboColateral")
    private TbNota tbNota;
    @OneToMany(mappedBy = "tbReciboColateral")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @OneToMany(mappedBy = "tbReciboColateral")
    private Collection<TbCargosSuministro> tbCargosSuministroCollection;

    public TbReciboColateral() {
    }

    public TbReciboColateral(Long idCorrReccol) {
        this.idCorrReccol = idCorrReccol;
    }

    public TbReciboColateral(Long idCorrReccol, String reccolSerie, String reccolCodigo, String reccolVerificacion, long idEstadoReciboT, Date fechaEmision, BigDecimal montoPendiente, BigDecimal igvCalculado, String igvUtilizado, BigDecimal totalPendiente, String idUsuarioGeneracion, int idProvincia, int idDistrito, String idAreaSiguienteT, Date fechaVencimiento) {
        this.idCorrReccol = idCorrReccol;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.reccolVerificacion = reccolVerificacion;
        this.idEstadoReciboT = idEstadoReciboT;
        this.fechaEmision = fechaEmision;
        this.montoPendiente = montoPendiente;
        this.igvCalculado = igvCalculado;
        this.igvUtilizado = igvUtilizado;
        this.totalPendiente = totalPendiente;
        this.idUsuarioGeneracion = idUsuarioGeneracion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.fechaVencimiento = fechaVencimiento;
    }

    public Long getIdCorrReccol() {
        return idCorrReccol;
    }

    public void setIdCorrReccol(Long idCorrReccol) {
        this.idCorrReccol = idCorrReccol;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public long getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(long idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public Date getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(Date fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public BigDecimal getIgvCalculado() {
        return igvCalculado;
    }

    public void setIgvCalculado(BigDecimal igvCalculado) {
        this.igvCalculado = igvCalculado;
    }

    public String getIgvUtilizado() {
        return igvUtilizado;
    }

    public void setIgvUtilizado(String igvUtilizado) {
        this.igvUtilizado = igvUtilizado;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public String getIdUsuarioGeneracion() {
        return idUsuarioGeneracion;
    }

    public void setIdUsuarioGeneracion(String idUsuarioGeneracion) {
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public String getIdUsuarioPago() {
        return idUsuarioPago;
    }

    public void setIdUsuarioPago(String idUsuarioPago) {
        this.idUsuarioPago = idUsuarioPago;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvinciaCancelado() {
        return idProvinciaCancelado;
    }

    public void setIdProvinciaCancelado(Integer idProvinciaCancelado) {
        this.idProvinciaCancelado = idProvinciaCancelado;
    }

    public Integer getIdDistritoCancelado() {
        return idDistritoCancelado;
    }

    public void setIdDistritoCancelado(Integer idDistritoCancelado) {
        this.idDistritoCancelado = idDistritoCancelado;
    }

    public String getIpUsuarioPago() {
        return ipUsuarioPago;
    }

    public void setIpUsuarioPago(String ipUsuarioPago) {
        this.ipUsuarioPago = ipUsuarioPago;
    }

    public String getHostUsuarioPago() {
        return hostUsuarioPago;
    }

    public void setHostUsuarioPago(String hostUsuarioPago) {
        this.hostUsuarioPago = hostUsuarioPago;
    }

    public String getMacUsuarioPago() {
        return macUsuarioPago;
    }

    public void setMacUsuarioPago(String macUsuarioPago) {
        this.macUsuarioPago = macUsuarioPago;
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

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean getFlagAfectadoNota() {
        return flagAfectadoNota;
    }

    public void setFlagAfectadoNota(boolean flagAfectadoNota) {
        this.flagAfectadoNota = flagAfectadoNota;
    }

    public boolean getFlagEnConvenio() {
        return flagEnConvenio;
    }

    public void setFlagEnConvenio(boolean flagEnConvenio) {
        this.flagEnConvenio = flagEnConvenio;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public boolean getFlagCanceladoAnticipo() {
        return flagCanceladoAnticipo;
    }

    public void setFlagCanceladoAnticipo(boolean flagCanceladoAnticipo) {
        this.flagCanceladoAnticipo = flagCanceladoAnticipo;
    }
    
    public boolean getFlagArchivoGenerado() {
        return flagArchivoGenerado;
    }
    
    public boolean getFlagResponsabilidadPago() {
        return flagResponsabilidadPago;
    }

    public void setFlagResponsabilidadPago(boolean flagResponsabilidadPago) {
        this.flagResponsabilidadPago = flagResponsabilidadPago;
    }
    
    public void setFlagArchivoGenerado(boolean flagArchivoGenerado) {
        this.flagArchivoGenerado = flagArchivoGenerado;
    }
    
    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    @XmlTransient
    public Collection<TbConvenioRecibos> getTbConvenioRecibosCollection() {
        return tbConvenioRecibosCollection;
    }

    public void setTbConvenioRecibosCollection(Collection<TbConvenioRecibos> tbConvenioRecibosCollection) {
        this.tbConvenioRecibosCollection = tbConvenioRecibosCollection;
    }
    /*
    @XmlTransient
    public Collection<TbNota> getTbNotaCollection() {
        return tbNotaCollection;
    }

    public void setTbNotaCollection(Collection<TbNota> tbNotaCollection) {
        this.tbNotaCollection = tbNotaCollection;
    }*/

    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }
    
    @XmlTransient
    public Collection<TbCuentaCorrienteDetalle> getTbCuentaCorrienteDetalleCollection() {
        return tbCuentaCorrienteDetalleCollection;
    }

    public void setTbCuentaCorrienteDetalleCollection(Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection) {
        this.tbCuentaCorrienteDetalleCollection = tbCuentaCorrienteDetalleCollection;
    }

    @XmlTransient
    public Collection<TbCargosSuministro> getTbCargosSuministroCollection() {
        return tbCargosSuministroCollection;
    }

    public void setTbCargosSuministroCollection(Collection<TbCargosSuministro> tbCargosSuministroCollection) {
        this.tbCargosSuministroCollection = tbCargosSuministroCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReccol != null ? idCorrReccol.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboColateral)) {
            return false;
        }
        TbReciboColateral other = (TbReciboColateral) object;
        if ((this.idCorrReccol == null && other.idCorrReccol != null) || (this.idCorrReccol != null && !this.idCorrReccol.equals(other.idCorrReccol))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReciboColateral[ idCorrReccol=" + idCorrReccol + " ]";
    }
}
