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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_nota")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNota.findAll", query = "SELECT t FROM TbNota t"),
    @NamedQuery(name = "TbNota.findByIdCorrTbNota", query = "SELECT t FROM TbNota t WHERE t.idCorrTbNota = :idCorrTbNota"),
    @NamedQuery(name = "TbNota.findByNotaSerie", query = "SELECT t FROM TbNota t WHERE t.notaSerie = :notaSerie"),
    @NamedQuery(name = "TbNota.findByNotaCodigo", query = "SELECT t FROM TbNota t WHERE t.notaCodigo = :notaCodigo"),
    @NamedQuery(name = "TbNota.findByNotaVerificacion", query = "SELECT t FROM TbNota t WHERE t.notaVerificacion = :notaVerificacion"),
    @NamedQuery(name = "TbNota.findByIdEstadoNotaT", query = "SELECT t FROM TbNota t WHERE t.idEstadoNotaT = :idEstadoNotaT"),
    @NamedQuery(name = "TbNota.findByFechaEmision", query = "SELECT t FROM TbNota t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbNota.findByFechaVencimiento", query = "SELECT t FROM TbNota t WHERE t.fechaVencimiento = :fechaVencimiento"),
    @NamedQuery(name = "TbNota.findByFechaCancelado", query = "SELECT t FROM TbNota t WHERE t.fechaCancelado = :fechaCancelado"),
    @NamedQuery(name = "TbNota.findByMontoPendiente", query = "SELECT t FROM TbNota t WHERE t.montoPendiente = :montoPendiente"),
    @NamedQuery(name = "TbNota.findByIgvCalculado", query = "SELECT t FROM TbNota t WHERE t.igvCalculado = :igvCalculado"),
    @NamedQuery(name = "TbNota.findByIgvUtilizado", query = "SELECT t FROM TbNota t WHERE t.igvUtilizado = :igvUtilizado"),
    @NamedQuery(name = "TbNota.findByTotalNota", query = "SELECT t FROM TbNota t WHERE t.totalNota = :totalNota"),
    @NamedQuery(name = "TbNota.findByTotalPagoUsuario", query = "SELECT t FROM TbNota t WHERE t.totalPagoUsuario = :totalPagoUsuario"),
    @NamedQuery(name = "TbNota.findByRedondeo", query = "SELECT t FROM TbNota t WHERE t.redondeo = :redondeo"),
    @NamedQuery(name = "TbNota.findByMensajeBasico", query = "SELECT t FROM TbNota t WHERE t.mensajeBasico = :mensajeBasico"),
    @NamedQuery(name = "TbNota.findByMensajeAviso", query = "SELECT t FROM TbNota t WHERE t.mensajeAviso = :mensajeAviso"),
    @NamedQuery(name = "TbNota.findByMensajeEspecial", query = "SELECT t FROM TbNota t WHERE t.mensajeEspecial = :mensajeEspecial"),
    @NamedQuery(name = "TbNota.findByMensajeDirigido", query = "SELECT t FROM TbNota t WHERE t.mensajeDirigido = :mensajeDirigido"),
    @NamedQuery(name = "TbNota.findByIdCliente", query = "SELECT t FROM TbNota t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbNota.findByNombreCompletoCliente", query = "SELECT t FROM TbNota t WHERE t.nombreCompletoCliente = :nombreCompletoCliente"),
    @NamedQuery(name = "TbNota.findByNumMesesAtrasados", query = "SELECT t FROM TbNota t WHERE t.numMesesAtrasados = :numMesesAtrasados"),
    @NamedQuery(name = "TbNota.findByIdProvinciaCancelado", query = "SELECT t FROM TbNota t WHERE t.idProvinciaCancelado = :idProvinciaCancelado"),
    @NamedQuery(name = "TbNota.findByIdDistritoCancelado", query = "SELECT t FROM TbNota t WHERE t.idDistritoCancelado = :idDistritoCancelado"),
    @NamedQuery(name = "TbNota.findByIdTipoDocumentoT", query = "SELECT t FROM TbNota t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbNota.findByIdUsuarioGeneracion", query = "SELECT t FROM TbNota t WHERE t.idUsuarioGeneracion = :idUsuarioGeneracion"),
    @NamedQuery(name = "TbNota.findByIdUsuarioPago", query = "SELECT t FROM TbNota t WHERE t.idUsuarioPago = :idUsuarioPago"),
    @NamedQuery(name = "TbNota.findByNumSolicitud", query = "SELECT t FROM TbNota t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbNota.findByNumInscripcion", query = "SELECT t FROM TbNota t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbNota.findByNumInscripcionNotaPagada", query = "SELECT t FROM TbNota t WHERE t.numInscripcion = :numInscripcion and t.idEstadoNotaT = :idEstadoNotaT "),
    @NamedQuery(name = "TbNota.findByIdTipoNota", query = "SELECT t FROM TbNota t WHERE t.idTipoNota = :idTipoNota"),
    @NamedQuery(name = "TbNota.findByIdProvincia", query = "SELECT t FROM TbNota t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbNota.findByIdDistrito", query = "SELECT t FROM TbNota t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbNota.findByDireccionCompleta", query = "SELECT t FROM TbNota t WHERE t.direccionCompleta = :direccionCompleta"),
    @NamedQuery(name = "TbNota.findByFechaRegistroPago", query = "SELECT t FROM TbNota t WHERE t.fechaRegistroPago = :fechaRegistroPago"),
    @NamedQuery(name = "TbNota.findByIdCiclo", query = "SELECT t FROM TbNota t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbNota.findByFlagJudicial", query = "SELECT t FROM TbNota t WHERE t.flagJudicial = :flagJudicial"),
    @NamedQuery(name = "TbNota.findByFlagSaneado", query = "SELECT t FROM TbNota t WHERE t.flagSaneado = :flagSaneado"),
    @NamedQuery(name = "TbNota.findByFlagEnConvenio", query = "SELECT t FROM TbNota t WHERE t.flagEnConvenio = :flagEnConvenio"),
    @NamedQuery(name = "TbNota.findByIdCorrRecfac", query = "SELECT t FROM TbNota t WHERE t.tbReciboFacturacion.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbNota.findByIdCorrReccol", query = "SELECT t FROM TbNota t WHERE t.tbReciboColateral.idCorrReccol = :idCorrReccol")})
public class TbNota implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_nota")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbNota")
    @SequenceGenerator(name = "myGeneradorTbNota", sequenceName = "se_corr_nota_detalle", allocationSize = 1)
    private Long idCorrTbNota;
    @Basic(optional = false)
    @Column(name = "nota_serie")
    private String notaSerie;
    @Basic(optional = false)
    @Column(name = "nota_codigo")
    private String notaCodigo;
    @Basic(optional = false)
    @Column(name = "nota_verificacion")
    private String notaVerificacion;
    @Basic(optional = false)
    @Column(name = "id_estado_nota_t")
    private short idEstadoNotaT;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimiento;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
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
    @Column(name = "total_nota")
    private BigDecimal totalNota;
    @Basic(optional = false)
    @Column(name = "total_pago_usuario")
    private BigDecimal totalPagoUsuario;
    @Basic(optional = false)
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Basic(optional = false)
    @Column(name = "mensaje_basico")
    private String mensajeBasico;
    @Basic(optional = false)
    @Column(name = "mensaje_aviso")
    private String mensajeAviso;
    @Basic(optional = false)
    @Column(name = "mensaje_especial")
    private String mensajeEspecial;
    @Basic(optional = false)
    @Column(name = "mensaje_dirigido")
    private String mensajeDirigido;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;
    @Column(name = "num_meses_atrasados")
    private Integer numMesesAtrasados;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_usuario_generacion")
    private String idUsuarioGeneracion;
    @Column(name = "id_usuario_pago")
    private String idUsuarioPago;
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_nota")
    private short idTipoNota;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Basic(optional = false)
    @Column(name = "flag_judicial")
    private boolean flagJudicial;
    @Basic(optional = false)
    @Column(name = "flag_saneado")
    private boolean flagSaneado;
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @Basic(optional = false)
    @Column(name = "flag_en_convenio")
    private boolean flagEnConvenio;
    @Basic(optional = false)
    @Column(name = "flag_cancelado_anticipo")
    private boolean flagCanceladoAnticipo;
    @Basic(optional = true)
    @Column(name = "vol_agua_facturado")
    private Integer volAguaFacturado;    
    @Basic(optional = true)
    @Column(name = "vol_agua_periodo")
    private Integer volAguaPeriodo;    
    @Basic(optional = true)
    @Column(name = "vol_desague_facturado")
    private Integer volDesagueFacturado;    
    @Basic(optional = true)
    @Column(name = "vol_desague_periodo")
    private Integer volDesaguePeriodo;
    @Column(name = "id_forma_devolucion_t")
    private Integer idFormaDevolucionT;
    @Transient
    private Long idCorrTbNotaDevolucion;    
    @Transient
    private Long idConceptoDevolucion;
    @Basic(optional = false)
    @Column(name = "flag_responsabilidad_pago")
    private boolean flagResponsabilidadPago;
    @Basic(optional = false)
    @Column(name = "flag_archivo_generado")
    private boolean flagArchivoGenerado;
    @OneToMany(mappedBy = "tbNota")
    private Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection;
    @OneToMany(mappedBy = "tbNota")
    private Collection<TbReciboFacturacion> tbReciboFacturacionCollection;
    @OneToMany(mappedBy = "tbNota")
    private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    @OneToMany(mappedBy = "tbNota")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne
    private TbReciboFacturacion tbReciboFacturacion;
    @JoinColumn(name = "id_corr_reccol", referencedColumnName = "id_corr_reccol")
    @ManyToOne
    private TbReciboColateral tbReciboColateral;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @ManyToOne
    private TbNegociacion tbNegociacion;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne
    private TbTipoPagoRecibo tbTipoPagoRecibo;

    public TbNota() {
    }

    public TbNota(Long idCorrTbNota) {
        this.idCorrTbNota = idCorrTbNota;
    }

    public TbNota(Long idCorrTbNota, String notaSerie, String notaCodigo, String notaVerificacion, short idEstadoNotaT, Date fechaEmision, Date fechaVencimiento, BigDecimal montoPendiente, BigDecimal igvCalculado, String igvUtilizado, BigDecimal totalNota, BigDecimal totalPagoUsuario, BigDecimal redondeo, String mensajeBasico, String mensajeAviso, String mensajeEspecial, String mensajeDirigido, String idCliente, String nombreCompletoCliente, String idTipoDocumentoT, String idUsuarioGeneracion, Long numSolicitud, Long numInscripcion, short idTipoNota, int idProvincia, int idDistrito,
            String direccionCompleta, Date fechaRegistroPago, Integer idCiclo, boolean flagJudicial, boolean flagSaneado) {
        this.idCorrTbNota = idCorrTbNota;
        this.notaSerie = notaSerie;
        this.notaCodigo = notaCodigo;
        this.notaVerificacion = notaVerificacion;
        this.idEstadoNotaT = idEstadoNotaT;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.montoPendiente = montoPendiente;
        this.igvCalculado = igvCalculado;
        this.igvUtilizado = igvUtilizado;
        this.totalNota = totalNota;
        this.totalPagoUsuario = totalPagoUsuario;
        this.redondeo = redondeo;
        this.mensajeBasico = mensajeBasico;
        this.mensajeAviso = mensajeAviso;
        this.mensajeEspecial = mensajeEspecial;
        this.mensajeDirigido = mensajeDirigido;
        this.idCliente = idCliente;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idUsuarioGeneracion = idUsuarioGeneracion;
        this.numSolicitud = numSolicitud;
        this.numInscripcion = numInscripcion;
        this.idTipoNota = idTipoNota;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCiclo = idCiclo;
        this.direccionCompleta = direccionCompleta;
        this.fechaRegistroPago = fechaRegistroPago;
        this.idCiclo = idCiclo;
        this.flagJudicial = flagJudicial;
        this.flagSaneado = flagSaneado;
    }

    public Long getIdCorrTbNota() {
        return idCorrTbNota;
    }

    public void setIdCorrTbNota(Long idCorrTbNota) {
        this.idCorrTbNota = idCorrTbNota;
    }

    public String getNotaSerie() {
        return notaSerie;
    }

    public void setNotaSerie(String notaSerie) {
        this.notaSerie = notaSerie;
    }

    public String getNotaCodigo() {
        return notaCodigo;
    }

    public void setNotaCodigo(String notaCodigo) {
        this.notaCodigo = notaCodigo;
    }

    public String getNotaVerificacion() {
        return notaVerificacion;
    }

    public void setNotaVerificacion(String notaVerificacion) {
        this.notaVerificacion = notaVerificacion;
    }

    public short getIdEstadoNotaT() {
        return idEstadoNotaT;
    }

    public void setIdEstadoNotaT(short idEstadoNotaT) {
        this.idEstadoNotaT = idEstadoNotaT;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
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

    public BigDecimal getTotalNota() {
        return totalNota;
    }

    public void setTotalNota(BigDecimal totalNota) {
        this.totalNota = totalNota;
    }

    public BigDecimal getTotalPagoUsuario() {
        return totalPagoUsuario;
    }

    public void setTotalPagoUsuario(BigDecimal totalPagoUsuario) {
        this.totalPagoUsuario = totalPagoUsuario;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public String getMensajeBasico() {
        return mensajeBasico;
    }

    public void setMensajeBasico(String mensajeBasico) {
        this.mensajeBasico = mensajeBasico;
    }

    public String getMensajeAviso() {
        return mensajeAviso;
    }

    public void setMensajeAviso(String mensajeAviso) {
        this.mensajeAviso = mensajeAviso;
    }

    public String getMensajeEspecial() {
        return mensajeEspecial;
    }

    public void setMensajeEspecial(String mensajeEspecial) {
        this.mensajeEspecial = mensajeEspecial;
    }

    public String getMensajeDirigido() {
        return mensajeDirigido;
    }

    public void setMensajeDirigido(String mensajeDirigido) {
        this.mensajeDirigido = mensajeDirigido;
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

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public Integer getNumMesesAtrasados() {
        return numMesesAtrasados;
    }

    public void setNumMesesAtrasados(Integer numMesesAtrasados) {
        this.numMesesAtrasados = numMesesAtrasados;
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

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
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

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public short getIdTipoNota() {
        return idTipoNota;
    }

    public void setIdTipoNota(short idTipoNota) {
        this.idTipoNota = idTipoNota;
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

    public boolean getFlagEnConvenio() {
        return flagEnConvenio;
    }

    public void setFlagEnConvenio(boolean flagEnConvenio) {
        this.flagEnConvenio = flagEnConvenio;
    }

    public boolean getFlagCanceladoAnticipo() {
        return flagCanceladoAnticipo;
    }

    public void setFlagCanceladoAnticipo(boolean flagCanceladoAnticipo) {
        this.flagCanceladoAnticipo = flagCanceladoAnticipo;
    }

    @XmlTransient
    public Collection<TbNotaDetalleCargos> getTbNotaDetalleCargosCollection() {
        return tbNotaDetalleCargosCollection;
    }

    public void setTbNotaDetalleCargosCollection(Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) {
        this.tbNotaDetalleCargosCollection = tbNotaDetalleCargosCollection;
    }

    @XmlTransient
    public Collection<TbReciboFacturacion> getTbReciboFacturacionCollection() {
        return tbReciboFacturacionCollection;
    }

    public void setTbReciboFacturacionCollection(Collection<TbReciboFacturacion> tbReciboFacturacionCollection) {
        this.tbReciboFacturacionCollection = tbReciboFacturacionCollection;
    }

    @XmlTransient
    public Collection<TbConvenioRecibos> getTbConvenioRecibosCollection() {
        return tbConvenioRecibosCollection;
    }

    public void setTbConvenioRecibosCollection(Collection<TbConvenioRecibos> tbConvenioRecibosCollection) {
        this.tbConvenioRecibosCollection = tbConvenioRecibosCollection;
    }

    @XmlTransient
    public Collection<TbCuentaCorrienteDetalle> getTbCuentaCorrienteDetalleCollection() {
        return tbCuentaCorrienteDetalleCollection;
    }

    public void setTbCuentaCorrienteDetalleCollection(Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection) {
        this.tbCuentaCorrienteDetalleCollection = tbCuentaCorrienteDetalleCollection;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    public TbReciboColateral getTbReciboColateral() {
        return tbReciboColateral;
    }

    public void setTbReciboColateral(TbReciboColateral tbReciboColateral) {
        this.tbReciboColateral = tbReciboColateral;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }

    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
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

    public boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public boolean getFlagSaneado() {
        return flagSaneado;
    }

    public void setFlagSaneado(boolean flagSaneado) {
        this.flagSaneado = flagSaneado;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getVolAguaFacturado() {
        return volAguaFacturado;
    }

    public void setVolAguaFacturado(Integer volAguaFacturado) {
        this.volAguaFacturado = volAguaFacturado;
    }

    public Integer getVolAguaPeriodo() {
        return volAguaPeriodo;
    }

    public void setVolAguaPeriodo(Integer volAguaPeriodo) {
        this.volAguaPeriodo = volAguaPeriodo;
    }

    public Integer getVolDesagueFacturado() {
        return volDesagueFacturado;
    }

    public void setVolDesagueFacturado(Integer volDesagueFacturado) {
        this.volDesagueFacturado = volDesagueFacturado;
    }

    public Integer getVolDesaguePeriodo() {
        return volDesaguePeriodo;
    }

    public void setVolDesaguePeriodo(Integer volDesaguePeriodo) {
        this.volDesaguePeriodo = volDesaguePeriodo;
    }    

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getIdFormaDevolucionT() {
        return idFormaDevolucionT;
    }

    public void setIdFormaDevolucionT(Integer idFormaDevolucionT) {
        this.idFormaDevolucionT = idFormaDevolucionT;
    }

    public Long getIdCorrTbNotaDevolucion() {
        return idCorrTbNotaDevolucion;
    }

    public void setIdCorrTbNotaDevolucion(Long idCorrTbNotaDevolucion) {
        this.idCorrTbNotaDevolucion = idCorrTbNotaDevolucion;
    }

    public Long getIdConceptoDevolucion() {
        return idConceptoDevolucion;
    }

    public void setIdConceptoDevolucion(Long idConceptoDevolucion) {
        this.idConceptoDevolucion = idConceptoDevolucion;
    }
    
    public boolean getFlagResponsabilidadPago() {
        return flagResponsabilidadPago;
    }

    public void setFlagResponsabilidadPago(boolean flagResponsabilidadPago) {
        this.flagResponsabilidadPago = flagResponsabilidadPago;
    }
    
    public boolean getFlagArchivoGenerado() {
        return flagArchivoGenerado;
    }

    public void setFlagArchivoGenerado(boolean flagArchivoGenerado) {
        this.flagArchivoGenerado = flagArchivoGenerado;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbNota != null ? idCorrTbNota.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNota)) {
            return false;
        }
        TbNota other = (TbNota) object;
        if ((this.idCorrTbNota == null && other.idCorrTbNota != null) || (this.idCorrTbNota != null && !this.idCorrTbNota.equals(other.idCorrTbNota))) {
            return false;
        }
        return true;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public String toString() {
        return "TbNota{" + "idCorrTbNota=" + idCorrTbNota + ", notaSerie=" + notaSerie + ", notaCodigo=" + notaCodigo + ", notaVerificacion=" + notaVerificacion + ", idEstadoNotaT=" + idEstadoNotaT + ", fechaEmision=" + fechaEmision + ", fechaVencimiento=" + fechaVencimiento + ", fechaCancelado=" + fechaCancelado + ", montoPendiente=" + montoPendiente + ", igvCalculado=" + igvCalculado + ", igvUtilizado=" + igvUtilizado + ", totalNota=" + totalNota + ", totalPagoUsuario=" + totalPagoUsuario + ", redondeo=" + redondeo + ", mensajeBasico=" + mensajeBasico + ", mensajeAviso=" + mensajeAviso + ", mensajeEspecial=" + mensajeEspecial + ", mensajeDirigido=" + mensajeDirigido + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", numMesesAtrasados=" + numMesesAtrasados + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idUsuarioGeneracion=" + idUsuarioGeneracion + ", idUsuarioPago=" + idUsuarioPago + ", numSolicitud=" + numSolicitud + ", numInscripcion=" + numInscripcion + ", idTipoNota=" + idTipoNota + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", direccionCompleta=" + direccionCompleta + ", fechaRegistroPago=" + fechaRegistroPago + ", idCiclo=" + idCiclo + ", flagJudicial=" + flagJudicial + ", flagSaneado=" + flagSaneado + ", idAreaSiguienteT=" + idAreaSiguienteT + ", flagEnConvenio=" + flagEnConvenio + ", flagCanceladoAnticipo=" + flagCanceladoAnticipo + ", volAguaFacturado=" + volAguaFacturado + ", volAguaPeriodo=" + volAguaPeriodo + ", volDesagueFacturado=" + volDesagueFacturado + ", volDesaguePeriodo=" + volDesaguePeriodo + ", idFormaDevolucionT=" + idFormaDevolucionT + ", tbNotaDetalleCargosCollection=" + tbNotaDetalleCargosCollection + ", tbReciboFacturacionCollection=" + tbReciboFacturacionCollection + ", tbConvenioRecibosCollection=" + tbConvenioRecibosCollection + ", tbCuentaCorrienteDetalleCollection=" + tbCuentaCorrienteDetalleCollection + ", tbReciboFacturacion=" + tbReciboFacturacion + ", tbReciboColateral=" + tbReciboColateral + ", tbNegociacion=" + tbNegociacion + ", tbTipoPagoRecibo=" + tbTipoPagoRecibo + '}';
    }        
}
