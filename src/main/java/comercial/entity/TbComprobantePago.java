/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import comercial.helper.Parametro;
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
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_comprobante_pago")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbComprobantePago.findAll", query = "SELECT t FROM TbComprobantePago t")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdCorrComprobante", query = "SELECT t FROM TbComprobantePago t WHERE t.idCorrComprobante = :idCorrComprobante")
    ,
    @NamedQuery(name = "TbComprobantePago.findByReccolSerie", query = "SELECT t FROM TbComprobantePago t WHERE t.reccolSerie = :reccolSerie")
    ,
    @NamedQuery(name = "TbComprobantePago.findByReccolCodigo", query = "SELECT t FROM TbComprobantePago t WHERE t.reccolCodigo = :reccolCodigo")
    ,
    @NamedQuery(name = "TbComprobantePago.findByReccolVerificacion", query = "SELECT t FROM TbComprobantePago t WHERE t.reccolVerificacion = :reccolVerificacion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdTipoComprobanteT", query = "SELECT t FROM TbComprobantePago t WHERE t.idTipoComprobanteT = :idTipoComprobanteT")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdEstadoReciboT", query = "SELECT t FROM TbComprobantePago t WHERE t.idEstadoReciboT = :idEstadoReciboT")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFechaEmision", query = "SELECT t FROM TbComprobantePago t WHERE t.fechaEmision = :fechaEmision")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFechaCancelado", query = "SELECT t FROM TbComprobantePago t WHERE t.fechaCancelado = :fechaCancelado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByMontoPendiente", query = "SELECT t FROM TbComprobantePago t WHERE t.montoPendiente = :montoPendiente")
    ,
    @NamedQuery(name = "TbComprobantePago.findByMontoPendienteNoImponible", query = "SELECT t FROM TbComprobantePago t WHERE t.montoPendienteNoImponible = :montoPendienteNoImponible")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIgvCalculado", query = "SELECT t FROM TbComprobantePago t WHERE t.igvCalculado = :igvCalculado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIgvUtilizado", query = "SELECT t FROM TbComprobantePago t WHERE t.igvUtilizado = :igvUtilizado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByTotalPendiente", query = "SELECT t FROM TbComprobantePago t WHERE t.totalPendiente = :totalPendiente")
    ,
    @NamedQuery(name = "TbComprobantePago.findByRedondeo", query = "SELECT t FROM TbComprobantePago t WHERE t.redondeo = :redondeo")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdTipoDocumentoT", query = "SELECT t FROM TbComprobantePago t WHERE t.idTipoDocumentoT = :idTipoDocumentoT")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdCliente", query = "SELECT t FROM TbComprobantePago t WHERE t.idCliente = :idCliente")
    ,
    @NamedQuery(name = "TbComprobantePago.findByNombreCompletoCliente", query = "SELECT t FROM TbComprobantePago t WHERE t.nombreCompletoCliente = :nombreCompletoCliente")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdProvinciaCancelado", query = "SELECT t FROM TbComprobantePago t WHERE t.idProvinciaCancelado = :idProvinciaCancelado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdDistritoCancelado", query = "SELECT t FROM TbComprobantePago t WHERE t.idDistritoCancelado = :idDistritoCancelado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFlagAfectadoNota", query = "SELECT t FROM TbComprobantePago t WHERE t.flagAfectadoNota = :flagAfectadoNota")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdCorrComprobanteNota", query = "SELECT t FROM TbComprobantePago t WHERE t.idCorrComprobanteNota = :idCorrComprobanteNota")
    ,
//    @NamedQuery(name = "TbComprobantePago.findByIdCorrComprobanteAfectado", query = "SELECT t FROM TbComprobantePago t WHERE t.idCorrComprobanteAfectado = :idCorrComprobanteAfectado"),
    @NamedQuery(name = "TbComprobantePago.findByAnioFacturacion", query = "SELECT t FROM TbComprobantePago t WHERE t.anioFacturacion = :anioFacturacion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByMesFacturacion", query = "SELECT t FROM TbComprobantePago t WHERE t.mesFacturacion = :mesFacturacion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdUsuarioGeneracion", query = "SELECT t FROM TbComprobantePago t WHERE t.idUsuarioGeneracion = :idUsuarioGeneracion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdUsuarioPago", query = "SELECT t FROM TbComprobantePago t WHERE t.idUsuarioPago = :idUsuarioPago")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdProvinciaGeneracion", query = "SELECT t FROM TbComprobantePago t WHERE t.idProvinciaGeneracion = :idProvinciaGeneracion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdDistritoGeneracion", query = "SELECT t FROM TbComprobantePago t WHERE t.idDistritoGeneracion = :idDistritoGeneracion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByIdCorrTipoPagoRecibo", query = "SELECT t FROM TbComprobantePago t WHERE t.idCorrTipoPagoRecibo = :idCorrTipoPagoRecibo")
    ,
    @NamedQuery(name = "TbComprobantePago.findByDireccionCompleta", query = "SELECT t FROM TbComprobantePago t WHERE t.direccionCompleta = :direccionCompleta")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFechaRegistroPago", query = "SELECT t FROM TbComprobantePago t WHERE t.fechaRegistroPago = :fechaRegistroPago")
    ,
    @NamedQuery(name = "TbComprobantePago.findByNumInscripcion", query = "SELECT t FROM TbComprobantePago t WHERE t.numInscripcion = :numInscripcion")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFlagValidadoSunat", query = "SELECT t FROM TbComprobantePago t WHERE t.flagValidadoSunat = :flagValidadoSunat")
    ,
    @NamedQuery(name = "TbComprobantePago.findByFlagArchivoGenerado", query = "SELECT t FROM TbComprobantePago t WHERE t.flagArchivoGenerado = :flagArchivoGenerado")
    ,
    @NamedQuery(name = "TbComprobantePago.findNotasComprobantePagoByIdCorrComprobanteAfectado", query = "SELECT t FROM TbComprobantePago t WHERE t.tbComprobantePago.idCorrComprobante = :idCorrComprobanteAfectado")
    ,
    @NamedQuery(name = "TbComprobantePago.findByNumSolicitud", query = "SELECT t FROM TbComprobantePago t WHERE t.numSolicitud = :numSolicitud")
})
public class TbComprobantePago implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbComprobantePago", sequenceName = "facturacion_electronica.tb_comprobante_pago_id_corr_comprobante_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbComprobantePago", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "id_corr_comprobante")
    private Long idCorrComprobante;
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
    @Column(name = "id_tipo_comprobante_t")
    private String idTipoComprobanteT;
    @Basic(optional = false)
    @Column(name = "id_estado_recibo_t")
    private short idEstadoReciboT;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_pendiente")
    private BigDecimal montoPendiente;
    @Basic(optional = false)
    @Column(name = "monto_pendiente_no_imponible")
    private BigDecimal montoPendienteNoImponible;
    @Basic(optional = false)
    @Column(name = "igv_calculado")
    private BigDecimal igvCalculado;
    @Basic(optional = false)
    @Column(name = "igv_utilizado")
    private String igvUtilizado;
    @Basic(optional = false)
    @Column(name = "total_pendiente")
    private BigDecimal totalPendiente;
    @Basic(optional = false)
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Basic(optional = false)
    @Column(name = "flag_afectado_nota")
    private boolean flagAfectadoNota;
    @Column(name = "id_corr_comprobante_nota")
    private Long idCorrComprobanteNota;
//    @Column(name = "id_corr_comprobante_afectado")
//    private Long idCorrComprobanteAfectado;
    @Basic(optional = false)
    @Column(name = "anio_facturacion")
    private int anioFacturacion;
    @Basic(optional = false)
    @Column(name = "mes_facturacion")
    private int mesFacturacion;
    @Basic(optional = false)
    @Column(name = "id_usuario_generacion")
    private String idUsuarioGeneracion;
    @Column(name = "id_usuario_pago")
    private String idUsuarioPago;
    @Basic(optional = false)
    @Column(name = "id_provincia_generacion")
    private int idProvinciaGeneracion;
    @Basic(optional = false)
    @Column(name = "id_distrito_generacion")
    private int idDistritoGeneracion;
    @Column(name = "id_corr_tipo_pago_recibo")
    private Long idCorrTipoPagoRecibo;
    @Basic(optional = false)
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_validado_sunat")
    private boolean flagValidadoSunat;
    @Column(name = "id_tipo_operacion_t")
    private String idTipoOperacionT;
    @Column(name = "id_motivo_t")
    private String idMotivoT;
    @Column(name = "descripcion_motivo_nota")
    private String descripcionMotivoNota;
    @Basic(optional = false)
    @Column(name = "flag_archivo_generado")
    private boolean flagArchivoGenerado;
    @Basic(optional = false)
    @Column(name = "flag_aplico_detraccion")
    private boolean flagAplicoDetraccion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbComprobantePago")
    private Collection<TbComprobantePagoDetalle> tbComprobantePagoDetalleCollection;
    @JoinColumn(name = "id_corr_comprobante_afectado", referencedColumnName = "id_corr_comprobante")
    @OneToOne(cascade = CascadeType.ALL)
    private TbComprobantePago tbComprobantePago;
    @JoinColumn(name = "id_ubigeo", referencedColumnName = "id_ubigeo")
    @ManyToOne(optional = false)
    private TbUbigeo tbUbigeo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbComprobantePago")
    private Collection<TbComunicacionBajaComprobantePago> tbComunicacionBajaComprobantePagoCollection;

    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimiento;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbComprobantePago")
    private Collection<TbCuotaPagoCredito> tbCuotaPagoCreditoCollection;

    @Column(name = "flag_sujeto_detraccion")
    private boolean flagSujetoDetraccion;

    @Column(name = "flag_es_pago_credito")
    private boolean flagEsPagoCredito;

    public TbComprobantePago() {
    }

    public TbComprobantePago(Long idCorrComprobante) {
        this.idCorrComprobante = idCorrComprobante;
    }

    public TbComprobantePago(Long idCorrComprobante, String reccolSerie, String reccolCodigo, String reccolVerificacion, String idTipoComprobanteT, short idEstadoReciboT, Date fechaEmision, BigDecimal montoPendiente, BigDecimal montoPendienteNoImponible, BigDecimal igvCalculado, String igvUtilizado, BigDecimal totalPendiente, BigDecimal redondeo, String idTipoDocumentoT, String idCliente, String nombreCompletoCliente, boolean flagAfectadoNota, int anioFacturacion, int mesFacturacion, String idUsuarioGeneracion, int idProvinciaGeneracion, int idDistritoGeneracion, String direccionCompleta, boolean flagValidadoSunat, boolean flagArchivoGenerado, boolean flagAplicoDetraccion) {
        this.idCorrComprobante = idCorrComprobante;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.reccolVerificacion = reccolVerificacion;
        this.idTipoComprobanteT = idTipoComprobanteT;
        this.idEstadoReciboT = idEstadoReciboT;
        this.fechaEmision = fechaEmision;
        this.montoPendiente = montoPendiente;
        this.montoPendienteNoImponible = montoPendienteNoImponible;
        this.igvCalculado = igvCalculado;
        this.igvUtilizado = igvUtilizado;
        this.totalPendiente = totalPendiente;
        this.redondeo = redondeo;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.flagAfectadoNota = flagAfectadoNota;
        this.anioFacturacion = anioFacturacion;
        this.mesFacturacion = mesFacturacion;
        this.idUsuarioGeneracion = idUsuarioGeneracion;
        this.idProvinciaGeneracion = idProvinciaGeneracion;
        this.idDistritoGeneracion = idDistritoGeneracion;
        this.direccionCompleta = direccionCompleta;
        this.flagValidadoSunat = flagValidadoSunat;
        this.flagArchivoGenerado = flagArchivoGenerado;
        this.flagAplicoDetraccion = flagAplicoDetraccion;
    }

    public Long getIdCorrComprobante() {
        return idCorrComprobante;
    }

    public void setIdCorrComprobante(Long idCorrComprobante) {
        this.idCorrComprobante = idCorrComprobante;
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

    public String getIdTipoComprobanteT() {
        return idTipoComprobanteT;
    }

    public void setIdTipoComprobanteT(String idTipoComprobanteT) {
        this.idTipoComprobanteT = idTipoComprobanteT;
    }

    public short getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(short idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(Date fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public BigDecimal getMontoPendienteNoImponible() {
        return montoPendienteNoImponible;
    }

    public void setMontoPendienteNoImponible(BigDecimal montoPendienteNoImponible) {
        this.montoPendienteNoImponible = montoPendienteNoImponible;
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

    public boolean getFlagAfectadoNota() {
        return flagAfectadoNota;
    }

    public void setFlagAfectadoNota(boolean flagAfectadoNota) {
        this.flagAfectadoNota = flagAfectadoNota;
    }

    public Long getIdCorrComprobanteNota() {
        return idCorrComprobanteNota;
    }

    public void setIdCorrComprobanteNota(Long idCorrComprobanteNota) {
        this.idCorrComprobanteNota = idCorrComprobanteNota;
    }

//    public Long getIdCorrComprobanteAfectado() {
//        return idCorrComprobanteAfectado;
//    }
//
//    public void setIdCorrComprobanteAfectado(Long idCorrComprobanteAfectado) {
//        this.idCorrComprobanteAfectado = idCorrComprobanteAfectado;
//    }
    public int getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(int anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public int getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(int mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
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

    public int getIdProvinciaGeneracion() {
        return idProvinciaGeneracion;
    }

    public void setIdProvinciaGeneracion(int idProvinciaGeneracion) {
        this.idProvinciaGeneracion = idProvinciaGeneracion;
    }

    public int getIdDistritoGeneracion() {
        return idDistritoGeneracion;
    }

    public void setIdDistritoGeneracion(int idDistritoGeneracion) {
        this.idDistritoGeneracion = idDistritoGeneracion;
    }

    public Long getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(Long idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public Date getFechaRegistroPago() {
        return fechaRegistroPago;
    }

    public void setFechaRegistroPago(Date fechaRegistroPago) {
        this.fechaRegistroPago = fechaRegistroPago;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean getFlagValidadoSunat() {
        return flagValidadoSunat;
    }

    public void setFlagValidadoSunat(boolean flagValidadoSunat) {
        this.flagValidadoSunat = flagValidadoSunat;
    }

    public String getIdTipoOperacionT() {
        return idTipoOperacionT;
    }

    public void setIdTipoOperacionT(String idTipoOperacionT) {
        this.idTipoOperacionT = idTipoOperacionT;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getDescripcionMotivoNota() {
        return descripcionMotivoNota;
    }

    public void setDescripcionMotivoNota(String descripcionMotivoNota) {
        this.descripcionMotivoNota = descripcionMotivoNota;
    }

    public boolean getFlagArchivoGenerado() {
        return flagArchivoGenerado;
    }

    public void setFlagArchivoGenerado(boolean flagArchivoGenerado) {
        this.flagArchivoGenerado = flagArchivoGenerado;
    }

    public boolean getFlagAplicoDetraccion() {
        return flagAplicoDetraccion;
    }

    public void setFlagAplicoDetraccion(boolean flagAplicoDetraccion) {
        this.flagAplicoDetraccion = flagAplicoDetraccion;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    @XmlTransient
    public Collection<TbComprobantePagoDetalle> getTbComprobantePagoDetalleCollection() {
        return tbComprobantePagoDetalleCollection;
    }

    public void setTbComprobantePagoDetalleCollection(Collection<TbComprobantePagoDetalle> tbComprobantePagoDetalleCollection) {
        this.tbComprobantePagoDetalleCollection = tbComprobantePagoDetalleCollection;
    }

    @XmlTransient
    public Collection<TbComunicacionBajaComprobantePago> getTbComunicacionBajaComprobantePagoCollection() {
        return tbComunicacionBajaComprobantePagoCollection;
    }

    public void setTbComunicacionBajaComprobantePagoCollection(Collection<TbComunicacionBajaComprobantePago> tbComunicacionBajaComprobantePagoCollection) {
        this.tbComunicacionBajaComprobantePagoCollection = tbComunicacionBajaComprobantePagoCollection;
    }

    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }

    public TbUbigeo getTbUbigeo() {
        return tbUbigeo;
    }

    public void setTbUbigeo(TbUbigeo tbUbigeo) {
        this.tbUbigeo = tbUbigeo;
    }

    public Boolean esNotaCredito() {
        return this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal());
    }

    public Boolean esNotaDebito() {
        return this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_NOTA_DEBITO.getVal());
    }

    public Boolean esNota() {
        return this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) || this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_NOTA_DEBITO.getVal());
    }

    public Boolean esBoleta() {
        return this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_BOLETA_VENTA.getVal());
    }

    public Boolean esFactura() {
        return this.idTipoComprobanteT.equalsIgnoreCase(Parametro.idTipoComprobanteFE_FACTURA.getVal());
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrComprobante != null ? idCorrComprobante.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbComprobantePago)) {
            return false;
        }
        TbComprobantePago other = (TbComprobantePago) object;
        if ((this.idCorrComprobante == null && other.idCorrComprobante != null) || (this.idCorrComprobante != null && !this.idCorrComprobante.equals(other.idCorrComprobante))) {
            return false;
        }
        return true;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Collection<TbCuotaPagoCredito> getTbCuotaPagoCreditoCollection() {
        return tbCuotaPagoCreditoCollection;
    }

    public void setTbCuotaPagoCreditoCollection(Collection<TbCuotaPagoCredito> tbCuotaPagoCreditoCollection) {
        this.tbCuotaPagoCreditoCollection = tbCuotaPagoCreditoCollection;
    }

    public boolean isFlagSujetoDetraccion() {
        return flagSujetoDetraccion;
    }

    public void setFlagSujetoDetraccion(boolean flagSujetoDetraccion) {
        this.flagSujetoDetraccion = flagSujetoDetraccion;
    }

    public boolean isFlagEsPagoCredito() {
        return flagEsPagoCredito;
    }

    public void setFlagEsPagoCredito(boolean flagEsPagoCredito) {
        this.flagEsPagoCredito = flagEsPagoCredito;
    }

    @Override
    public String toString() {
        return "TbComprobantePago{" + "idCorrComprobante=" + idCorrComprobante + ", reccolSerie=" + reccolSerie + ", reccolCodigo=" + reccolCodigo + ", reccolVerificacion=" + reccolVerificacion + ", idTipoComprobanteT=" + idTipoComprobanteT + ", idEstadoReciboT=" + idEstadoReciboT + ", fechaEmision=" + fechaEmision + ", fechaCancelado=" + fechaCancelado + ", montoPendiente=" + montoPendiente + ", montoPendienteNoImponible=" + montoPendienteNoImponible + ", igvCalculado=" + igvCalculado + ", igvUtilizado=" + igvUtilizado + ", totalPendiente=" + totalPendiente + ", redondeo=" + redondeo + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", flagAfectadoNota=" + flagAfectadoNota + ", idCorrComprobanteNota=" + idCorrComprobanteNota + ", anioFacturacion=" + anioFacturacion + ", mesFacturacion=" + mesFacturacion + ", idUsuarioGeneracion=" + idUsuarioGeneracion + ", idUsuarioPago=" + idUsuarioPago + ", idProvinciaGeneracion=" + idProvinciaGeneracion + ", idDistritoGeneracion=" + idDistritoGeneracion + ", idCorrTipoPagoRecibo=" + idCorrTipoPagoRecibo + ", direccionCompleta=" + direccionCompleta + ", fechaRegistroPago=" + fechaRegistroPago + ", numInscripcion=" + numInscripcion + ", flagValidadoSunat=" + flagValidadoSunat + ", idTipoOperacionT=" + idTipoOperacionT + ", idMotivoT=" + idMotivoT + ", descripcionMotivoNota=" + descripcionMotivoNota + ", flagArchivoGenerado=" + flagArchivoGenerado + ", flagAplicoDetraccion=" + flagAplicoDetraccion + ", fechaAnulacion=" + fechaAnulacion + ", motivoAnulacion=" + motivoAnulacion + ", idUsuarioAnulacion=" + idUsuarioAnulacion + ", tbComprobantePagoDetalleCollection=" + tbComprobantePagoDetalleCollection + /*", tbComprobantePago=" + tbComprobantePago +*/ ", tbUbigeo=" + tbUbigeo + '}';
        //return "TbComprobantePago{" + "idCorrComprobante=" + idCorrComprobante + ", reccolSerie=" + reccolSerie + ", reccolCodigo=" + reccolCodigo + ", reccolVerificacion=" + reccolVerificacion + ", idTipoComprobanteT=" + idTipoComprobanteT + ", idEstadoReciboT=" + idEstadoReciboT + ", fechaEmision=" + fechaEmision + ", fechaCancelado=" + fechaCancelado + ", montoPendiente=" + montoPendiente + ", montoPendienteNoImponible=" + montoPendienteNoImponible + ", igvCalculado=" + igvCalculado + ", igvUtilizado=" + igvUtilizado + ", totalPendiente=" + totalPendiente + ", redondeo=" + redondeo + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", flagAfectadoNota=" + flagAfectadoNota + ", idCorrComprobanteNota=" + idCorrComprobanteNota + ", anioFacturacion=" + anioFacturacion + ", mesFacturacion=" + mesFacturacion + ", idUsuarioGeneracion=" + idUsuarioGeneracion + ", idUsuarioPago=" + idUsuarioPago + ", idProvinciaGeneracion=" + idProvinciaGeneracion + ", idDistritoGeneracion=" + idDistritoGeneracion + ", idCorrTipoPagoRecibo=" + idCorrTipoPagoRecibo + ", direccionCompleta=" + direccionCompleta + ", fechaRegistroPago=" + fechaRegistroPago + ", numInscripcion=" + numInscripcion + ", flagValidadoSunat=" + flagValidadoSunat + ", idTipoOperacionT=" + idTipoOperacionT + ", idMotivoT=" + idMotivoT + ", descripcionMotivoNota=" + descripcionMotivoNota + ", flagArchivoGenerado=" + flagArchivoGenerado + ", flagAplicoDetraccion=" + flagAplicoDetraccion + ", fechaAnulacion=" + fechaAnulacion + ", motivoAnulacion=" + motivoAnulacion + ", idUsuarioAnulacion=" + idUsuarioAnulacion + ", tbComprobantePagoDetalleCollection=" + tbComprobantePagoDetalleCollection + ", idCorrComprobanteAfectado=" + idCorrComprobanteAfectado + ", tbUbigeo=" + tbUbigeo + '}';
    }
}
