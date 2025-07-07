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
@Table(name = "tb_recibo_facturacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboFacturacion.findAll", query = "SELECT t FROM TbReciboFacturacion t"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdCorrRecfac", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbReciboFacturacion.findByReccolSerie", query = "SELECT t FROM TbReciboFacturacion t WHERE t.reccolSerie = :reccolSerie"),
    @NamedQuery(name = "TbReciboFacturacion.findByReccolCodigo", query = "SELECT t FROM TbReciboFacturacion t WHERE t.reccolCodigo = :reccolCodigo"),
    @NamedQuery(name = "TbReciboFacturacion.findByReccolVerificacion", query = "SELECT t FROM TbReciboFacturacion t WHERE t.reccolVerificacion = :reccolVerificacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdEstadoReciboT", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idEstadoReciboT = :idEstadoReciboT"),
    @NamedQuery(name = "TbReciboFacturacion.findByFechaEmision", query = "SELECT t FROM TbReciboFacturacion t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbReciboFacturacion.findByFechaVencimiento", query = "SELECT t FROM TbReciboFacturacion t WHERE t.fechaVencimiento = :fechaVencimiento"),
    @NamedQuery(name = "TbReciboFacturacion.findByFechaCancelado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.fechaCancelado = :fechaCancelado"),
    @NamedQuery(name = "TbReciboFacturacion.findByMontoPendiente", query = "SELECT t FROM TbReciboFacturacion t WHERE t.montoPendiente = :montoPendiente"),
    @NamedQuery(name = "TbReciboFacturacion.findByMontoPendienteNoImponible", query = "SELECT t FROM TbReciboFacturacion t WHERE t.montoPendienteNoImponible = :montoPendienteNoImponible"),
    @NamedQuery(name = "TbReciboFacturacion.findByIgvCalculado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.igvCalculado = :igvCalculado"),
    @NamedQuery(name = "TbReciboFacturacion.findByIgvUtilizado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.igvUtilizado = :igvUtilizado"),
    @NamedQuery(name = "TbReciboFacturacion.findByTotalPendiente", query = "SELECT t FROM TbReciboFacturacion t WHERE t.totalPendiente = :totalPendiente"),
    @NamedQuery(name = "TbReciboFacturacion.findByRedondeo", query = "SELECT t FROM TbReciboFacturacion t WHERE t.redondeo = :redondeo"),
    @NamedQuery(name = "TbReciboFacturacion.findByMensajeBasico", query = "SELECT t FROM TbReciboFacturacion t WHERE t.mensajeBasico = :mensajeBasico"),
    @NamedQuery(name = "TbReciboFacturacion.findByMensajeAviso", query = "SELECT t FROM TbReciboFacturacion t WHERE t.mensajeAviso = :mensajeAviso"),
    @NamedQuery(name = "TbReciboFacturacion.findByMensajeEspecial", query = "SELECT t FROM TbReciboFacturacion t WHERE t.mensajeEspecial = :mensajeEspecial"),
    @NamedQuery(name = "TbReciboFacturacion.findByMensajeDirigido", query = "SELECT t FROM TbReciboFacturacion t WHERE t.mensajeDirigido = :mensajeDirigido"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdTipoDocumentoT", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdCliente", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReciboFacturacion.findByNombreCompletoCliente", query = "SELECT t FROM TbReciboFacturacion t WHERE t.nombreCompletoCliente = :nombreCompletoCliente"),
    @NamedQuery(name = "TbReciboFacturacion.findByNumMesesAtrasados", query = "SELECT t FROM TbReciboFacturacion t WHERE t.numMesesAtrasados = :numMesesAtrasados"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdProvinciaCancelado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idProvinciaCancelado = :idProvinciaCancelado"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdDistritoCancelado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idDistritoCancelado = :idDistritoCancelado"),
    @NamedQuery(name = "TbReciboFacturacion.findByFlagAfectadoNota", query = "SELECT t FROM TbReciboFacturacion t WHERE t.flagAfectadoNota = :flagAfectadoNota"),
    @NamedQuery(name = "TbReciboFacturacion.findByFlagEnConvenio", query = "SELECT t FROM TbReciboFacturacion t WHERE t.flagEnConvenio = :flagEnConvenio"),
    @NamedQuery(name = "TbReciboFacturacion.findByAnioFacturacion", query = "SELECT t FROM TbReciboFacturacion t WHERE t.anioFacturacion = :anioFacturacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByMesFacturacion", query = "SELECT t FROM TbReciboFacturacion t WHERE t.mesFacturacion = :mesFacturacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdUsuarioFacturacion", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idUsuarioFacturacion = :idUsuarioFacturacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdUsuarioPago", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idUsuarioPago = :idUsuarioPago"),
    @NamedQuery(name = "TbReciboFacturacion.findByVolumenAgua", query = "SELECT t FROM TbReciboFacturacion t WHERE t.volumenAgua = :volumenAgua"),
    @NamedQuery(name = "TbReciboFacturacion.findByVolumenDesague", query = "SELECT t FROM TbReciboFacturacion t WHERE t.volumenDesague = :volumenDesague"),
    @NamedQuery(name = "TbReciboFacturacion.findByReciboAnterior", query = "SELECT t FROM TbReciboFacturacion t WHERE t.reciboAnterior = :reciboAnterior"),
    @NamedQuery(name = "TbReciboFacturacion.findBySaldoRecibosAnteriores", query = "SELECT t FROM TbReciboFacturacion t WHERE t.saldoRecibosAnteriores = :saldoRecibosAnteriores"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdProvincia", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdDistrito", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbReciboFacturacion.findByDireccionCompleta", query = "SELECT t FROM TbReciboFacturacion t WHERE t.direccionCompleta = :direccionCompleta"),
    @NamedQuery(name = "TbReciboFacturacion.findByFechaRegistroPago", query = "SELECT t FROM TbReciboFacturacion t WHERE t.fechaRegistroPago = :fechaRegistroPago"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdCiclo", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbReciboFacturacion.findByNumInscripcionPeriodo", query = "SELECT t FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.anioFacturacion = :anioFacturacion and t.mesFacturacion = :mesFacturacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByNumInscripcion", query= "SELECT t FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion ORDER BY t.fechaEmision desc"),    
    @NamedQuery(name = "TbReciboFacturacion.findByFlagJudicial", query = "SELECT t FROM TbReciboFacturacion t WHERE t.flagJudicial = :flagJudicial"),
    @NamedQuery(name = "TbReciboFacturacion.findByFlagSaneado", query = "SELECT t FROM TbReciboFacturacion t WHERE t.flagSaneado = :flagSaneado"),
    @NamedQuery(name = "TbReciboFacturacion.findBySerieCodigoVerificacion", query = "SELECT t FROM TbReciboFacturacion t WHERE t.reccolSerie = :reccolSerie and t.reccolCodigo = :reccolCodigo and t.reccolVerificacion = :reccolVerificacion"),
    @NamedQuery(name = "TbReciboFacturacion.findByIdEstadoReciboReclamoT", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idEstadoReciboReclamoT = :IdEstadoReciboReclamoT"),
    @NamedQuery(name = "TbReciboFacturacion.getRecibosProcEntFinancieras", query = "SELECT t FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion AND t.idEstadoReciboT = :idEstadoReciboT "
            + " AND t.flagAfectadoNota = false and t.flagEnConvenio = false and t.flagJudicial = false and t.flagSaneado = false and t.flagCanceladoAnticipo = false and t.tbNota = null ORDER BY t.fechaEmision"),
    @NamedQuery(name = "TbReciboFacturacion.getUltRecibosXEstSumin", query= "SELECT t FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion AND t.idEstadoReciboT = :idEstadoReciboT ORDER BY t.fechaEmision desc"),
    @NamedQuery(name = "TbReciboFacturacion.getUltimoReciboIdProvinciaDistritoCiclo", query = "SELECT t FROM TbReciboFacturacion t WHERE t.idProvincia = :idProvincia AND t.idDistrito = :idDistrito AND t.idCiclo = :idCiclo ORDER BY t.idCorrRecfac DESC"),
    @NamedQuery(name = "TbReciboFacturacion.getRecibosConNotas", query = "SELECT t FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion AND t.idEstadoReciboT = :idEstadoReciboT AND t.tbNota = null AND t.idEstadoReciboReclamoT = :idEstadoReciboReclamoT"),

})
public class TbReciboFacturacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recfac")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReciboFacturacion")
    @SequenceGenerator(name = "myGeneradorTbReciboFacturacion", sequenceName = "se_corr_recfac", allocationSize = 1)
    private Long idCorrRecfac;
    @Basic(optional = false)
    @Column(name = "reccol_serie", nullable = false, length = 4)
    private String reccolSerie;
    @Basic(optional = false)
    @Column(name = "reccol_codigo", nullable = false, length = 8)
    private String reccolCodigo;
    @Basic(optional = false)
    @Column(name = "reccol_verificacion", nullable = false, length = 2)
    private String reccolVerificacion;
    @Basic(optional = false)
    @Column(name = "id_estado_recibo_t", nullable = false)
    private short idEstadoReciboT;
    @Basic(optional = false)
    @Column(name = "fecha_emision", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Basic(optional = false)
    @Column(name = "fecha_vencimiento", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fechaVencimiento;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_pendiente", nullable = false, precision = 14, scale = 2)
    private BigDecimal montoPendiente;
    @Basic(optional = false)
    @Column(name = "monto_pendiente_no_imponible", nullable = false, precision = 14, scale = 2)
    private BigDecimal montoPendienteNoImponible;
    @Basic(optional = false)
    @Column(name = "igv_calculado", nullable = false, precision = 14, scale = 2)
    private BigDecimal igvCalculado;
    @Basic(optional = false)
    @Column(name = "igv_utilizado", nullable = false, length = 5)
    private String igvUtilizado;
    @Basic(optional = false)
    @Column(name = "total_pendiente", nullable = false, precision = 14, scale = 2)
    private BigDecimal totalPendiente;
    @Basic(optional = false)
    @Column(name = "redondeo", nullable = false, precision = 14, scale = 2)
    private BigDecimal redondeo;
    @Basic(optional = false)
    @Column(name = "mensaje_basico", nullable = false, length = 100)
    private String mensajeBasico;
    @Basic(optional = false)
    @Column(name = "mensaje_aviso", nullable = false, length = 100)
    private String mensajeAviso;
    @Basic(optional = false)
    @Column(name = "mensaje_especial", nullable = false, length = 100)
    private String mensajeEspecial;
    @Basic(optional = false)
    @Column(name = "mensaje_dirigido", nullable = false, length = 100)
    private String mensajeDirigido;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t", nullable = false, length = 5)
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente", nullable = false, length = 15)
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "nombre_completo_cliente", nullable = false, length = 90)
    private String nombreCompletoCliente;
    @Column(name = "num_meses_atrasados")
    private Integer numMesesAtrasados;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Basic(optional = false)
    @Column(name = "flag_afectado_nota", nullable = false)
    private boolean flagAfectadoNota;
    @Basic(optional = false)
    @Column(name = "flag_en_convenio", nullable = false)
    private boolean flagEnConvenio;    
    @Basic(optional = false)
    @Column(name = "anio_facturacion", nullable = false)
    private int anioFacturacion;
    @Basic(optional = false)
    @Column(name = "mes_facturacion", nullable = false)
    private int mesFacturacion;
    @Basic(optional = false)
    @Column(name = "id_usuario_facturacion", nullable = false, length = 8)
    private String idUsuarioFacturacion;
    @Column(name = "id_usuario_pago", length = 8)
    private String idUsuarioPago;
    @Basic(optional = false)
    @Column(name = "volumen_agua", nullable = false)
    private int volumenAgua;
    @Basic(optional = false)
    @Column(name = "volumen_desague", nullable = false)
    private int volumenDesague;
    @Column(name = "recibo_anterior", length = 15)
    private String reciboAnterior;
    @Column(name = "saldo_recibos_anteriores", precision = 14, scale = 2)
    private BigDecimal saldoRecibosAnteriores;
    @Basic(optional = false)
    @Column(name = "id_provincia", nullable = false)
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito", nullable = false)
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "direccion_completa", nullable = false, length = 200)
    private String direccionCompleta;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    //@Column(name = "num_inscripcion")
    //private BigInteger numInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_judicial", nullable = false)
    private boolean flagJudicial;
    @Basic(optional = false)
    @Column(name = "flag_saneado", nullable = false)
    private boolean flagSaneado;
    @Column(name = "flag_cancelado_anticipo")
    private boolean flagCanceladoAnticipo;
    @Column(name = "id_estado_recibo_reclamo_t")
    private Integer idEstadoReciboReclamoT;
    @Column(name = "monto_recibo_sin_cuota")
    private BigDecimal montoReciboSinCuota;
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "lectura_actual")
    private Long lecturaActual;
    @Column(name = "lectura_anterior")
    private Long lecturaAnterior;
    @Column(name = "id_tipo_lectura_actual")
    private String idTipoLecturaActual;
    @Column(name = "id_tipo_lectura_anterior")
    private String idTipoLecturaAnterior;
    @Column(name = "fecha_lectura")
    @Temporal(TemporalType.DATE)
    private Date fechaLectura;
    @Column(name = "fecha_lectura_anterior")
    @Temporal(TemporalType.DATE)
    private Date fechaLecturaAnterior;
    @Basic(optional = false)
    @Column(name = "flag_responsabilidad_pago")
    private boolean flagResponsabilidadPago;
    @Basic(optional = false)
    @Column(name = "flag_archivo_generado")
    private boolean flagArchivoGenerado;
    @Column(name = "id_tipo_cartera_contable_t")
    private String idTipoCarteraContableT;
    @Column(name = "id_periodo_anio_cambio_cartera_contable")
    private Integer idPeriodoAnioCambioCarteraContable;
    @Column(name = "id_periodo_mes_cambio_cartera_contable")
    private Integer idPeriodoMesCambioCarteraContable;
    @Column(name = "flag_en_queja")
    private Boolean flagEnQueja;
//    @Transient
    @Column(name = "flagTieneCuotaFraccionamiento")
    private Boolean flagTieneCuotaFraccionamiento;
    //@Column(name = "flagcuofra")    
    //private Boolean flagcuofra;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacion")
    private Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection;
    @OneToMany(mappedBy = "tbReciboFacturacion")
    private Collection<TbHistoricoFacturacion> tbHistoricoFacturacionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacion")
    private Collection<TbImpresionDuplicadosRecibos> tbImpresionDuplicadosRecibosCollection;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne
    private TbTipoPagoRecibo tbTipoPagoRecibo;
    @JoinColumn(name = "id_corr_tb_nota", referencedColumnName = "id_corr_tb_nota")
    @ManyToOne
    private TbNota tbNota;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @OneToMany(mappedBy = "tbReciboFacturacion")
    private Collection<TbConvenioRecibos> tbConvenioRecibosCollection;
    @OneToMany(mappedBy = "tbReciboFacturacion")
    private Collection<TbCuentaCorrienteDetalle> tbCuentaCorrienteDetalleCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReciboFacturacion")
    private Collection<TbReciboFacturacionCargos> tbReciboFacturacionCargosCollection;
    @OneToMany(mappedBy = "tbReciboFacturacion")
    private Collection<TbNota> tbNotaCollection;

    public TbReciboFacturacion() {
    }

    public TbReciboFacturacion(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public TbReciboFacturacion(Long idCorrRecfac, String reccolSerie, String reccolCodigo, String reccolVerificacion, short idEstadoReciboT, Date fechaEmision, Date fechaVencimiento, BigDecimal montoPendiente, BigDecimal montoPendienteNoImponible, BigDecimal igvCalculado, String igvUtilizado, BigDecimal totalPendiente, BigDecimal redondeo, String mensajeBasico, String mensajeAviso, String mensajeEspecial, String mensajeDirigido, String idTipoDocumentoT, String idCliente, String nombreCompletoCliente, boolean flagAfectadoNota, boolean flagEnConvenio, int anioFacturacion, int mesFacturacion, String idUsuarioFacturacion, int volumenAgua, int volumenDesague, int idProvincia, int idDistrito, String direccionCompleta, boolean flagJudicial, boolean flagSaneado) {
        this.idCorrRecfac = idCorrRecfac;
        this.reccolSerie = reccolSerie;
        this.reccolCodigo = reccolCodigo;
        this.reccolVerificacion = reccolVerificacion;
        this.idEstadoReciboT = idEstadoReciboT;
        this.fechaEmision = fechaEmision;
        this.fechaVencimiento = fechaVencimiento;
        this.montoPendiente = montoPendiente;
        this.montoPendienteNoImponible = montoPendienteNoImponible;
        this.igvCalculado = igvCalculado;
        this.igvUtilizado = igvUtilizado;
        this.totalPendiente = totalPendiente;
        this.redondeo = redondeo;
        this.mensajeBasico = mensajeBasico;
        this.mensajeAviso = mensajeAviso;
        this.mensajeEspecial = mensajeEspecial;
        this.mensajeDirigido = mensajeDirigido;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.flagAfectadoNota = flagAfectadoNota;
        this.flagEnConvenio = flagEnConvenio;
        this.anioFacturacion = anioFacturacion;
        this.mesFacturacion = mesFacturacion;
        this.idUsuarioFacturacion = idUsuarioFacturacion;
        this.volumenAgua = volumenAgua;
        this.volumenDesague = volumenDesague;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.direccionCompleta = direccionCompleta;
        this.flagJudicial = flagJudicial;
        this.flagSaneado = flagSaneado;
    }

   public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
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

    public String getIdUsuarioFacturacion() {
        return idUsuarioFacturacion;
    }

    public void setIdUsuarioFacturacion(String idUsuarioFacturacion) {
        this.idUsuarioFacturacion = idUsuarioFacturacion;
    }

    public String getIdUsuarioPago() {
        return idUsuarioPago;
    }

    public void setIdUsuarioPago(String idUsuarioPago) {
        this.idUsuarioPago = idUsuarioPago;
    }

    public int getVolumenAgua() {
        return volumenAgua;
    }

    public void setVolumenAgua(int volumenAgua) {
        this.volumenAgua = volumenAgua;
    }

    public int getVolumenDesague() {
        return volumenDesague;
    }

    public void setVolumenDesague(int volumenDesague) {
        this.volumenDesague = volumenDesague;
    }

    public String getReciboAnterior() {
        return reciboAnterior;
    }

    public void setReciboAnterior(String reciboAnterior) {
        this.reciboAnterior = reciboAnterior;
    }

    public BigDecimal getSaldoRecibosAnteriores() {
        return saldoRecibosAnteriores;
    }

    public void setSaldoRecibosAnteriores(BigDecimal saldoRecibosAnteriores) {
        this.saldoRecibosAnteriores = saldoRecibosAnteriores;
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

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

//    public BigInteger getNumInscripcion() {
//        return numInscripcion;
//    }
//
//    public void setNumInscripcion(BigInteger numInscripcion) {
//        this.numInscripcion = numInscripcion;
//    }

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
    
    public boolean getFlagCanceladoAnticipo() {
        return flagCanceladoAnticipo;
    }

    public void setFlagCanceladoAnticipo(boolean flagCanceladoAnticipo) {
        this.flagCanceladoAnticipo = flagCanceladoAnticipo;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Long getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Long lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public Long getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Long lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public String getIdTipoLecturaActual() {
        return idTipoLecturaActual;
    }

    public void setIdTipoLecturaActual(String idTipoLecturaActual) {
        this.idTipoLecturaActual = idTipoLecturaActual;
    }

    public String getIdTipoLecturaAnterior() {
        return idTipoLecturaAnterior;
    }

    public void setIdTipoLecturaAnterior(String idTipoLecturaAnterior) {
        this.idTipoLecturaAnterior = idTipoLecturaAnterior;
    }

    public BigDecimal getMontoReciboSinCuota() {
        return montoReciboSinCuota;
    }

    public void setMontoReciboSinCuota(BigDecimal montoReciboSinCuota) {
        this.montoReciboSinCuota = montoReciboSinCuota;
    }
    
    public Date getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public Date getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(Date fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }
    
    public boolean getFlagResponsabilidadPago() {
        return flagResponsabilidadPago;
    }

    public void setFlagResponsabilidadPago(boolean flagResponsabilidadPago) {
        this.flagResponsabilidadPago = flagResponsabilidadPago;
    }
    
    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
    } 
    
    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }
    
    public Integer getIdEstadoReciboReclamoT() {
        return idEstadoReciboReclamoT;
    }

    public void setIdEstadoReciboReclamoT(Integer idEstadoReciboReclamoT) {
        this.idEstadoReciboReclamoT = idEstadoReciboReclamoT;
    }
    
    public Boolean getFlagArchivoGenerado() {
        return flagArchivoGenerado;
    }

    public void setFlagArchivoGenerado(Boolean flagArchivoGenerado) {
        this.flagArchivoGenerado = flagArchivoGenerado;
    }
    public String getIdTipoCarteraContableT() {
        return idTipoCarteraContableT;
    }

    public void setIdTipoCarteraContableT(String idTipoCarteraContableT) {
        this.idTipoCarteraContableT = idTipoCarteraContableT;
    }

    public Integer getIdPeriodoAnioCambioCarteraContable() {
        return idPeriodoAnioCambioCarteraContable;
    }

    public void setIdPeriodoAnioCambioCarteraContable(Integer idPeriodoAnioCambioCarteraContable) {
        this.idPeriodoAnioCambioCarteraContable = idPeriodoAnioCambioCarteraContable;
    }

    public Integer getIdPeriodoMesCambioCarteraContable() {
        return idPeriodoMesCambioCarteraContable;
    }

    public void setIdPeriodoMesCambioCarteraContable(Integer idPeriodoMesCambioCarteraContable) {
        this.idPeriodoMesCambioCarteraContable = idPeriodoMesCambioCarteraContable;
    }

    public Boolean getFlagEnQueja() {
        return flagEnQueja;
    }

    public void setFlagEnQueja(Boolean flagEnQueja) {
        this.flagEnQueja = flagEnQueja;
    }
    
    public Boolean getFlagTieneCuotaFraccionamiento() {
        return flagTieneCuotaFraccionamiento;
    }

    public void setFlagTieneCuotaFraccionamiento(Boolean flagTieneCuotaFraccionamiento) {
        this.flagTieneCuotaFraccionamiento = flagTieneCuotaFraccionamiento;
    }

//    public Boolean getFlagcuofra() {
//        return flagcuofra;
//    }
//
//    public void setFlagcuofra(Boolean flagcuofra) {
//        this.flagcuofra = flagcuofra;
//    }
//    
//        
    @XmlTransient
    public Collection<TbReclamoDetalleRecibos> getTbReclamoDetalleRecibosCollection() {
        return tbReclamoDetalleRecibosCollection;
    }

    public void setTbReclamoDetalleRecibosCollection(Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection) {
        this.tbReclamoDetalleRecibosCollection = tbReclamoDetalleRecibosCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoFacturacion> getTbHistoricoFacturacionCollection() {
        return tbHistoricoFacturacionCollection;
    }

    public void setTbHistoricoFacturacionCollection(Collection<TbHistoricoFacturacion> tbHistoricoFacturacionCollection) {
        this.tbHistoricoFacturacionCollection = tbHistoricoFacturacionCollection;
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

    @XmlTransient
    public Collection<TbReciboFacturacionCargos> getTbReciboFacturacionCargosCollection() {
        return tbReciboFacturacionCargosCollection;
    }

    public void setTbReciboFacturacionCargosCollection(Collection<TbReciboFacturacionCargos> tbReciboFacturacionCargosCollection) {
        this.tbReciboFacturacionCargosCollection = tbReciboFacturacionCargosCollection;
    }

    @XmlTransient
    public Collection<TbNota> getTbNotaCollection() {
        return tbNotaCollection;
    }

    public void setTbNotaCollection(Collection<TbNota> tbNotaCollection) {
        this.tbNotaCollection = tbNotaCollection;
    }
    
    @XmlTransient
    public Collection<TbImpresionDuplicadosRecibos> getTbImpresionDuplicadosRecibosCollection() {
        return tbImpresionDuplicadosRecibosCollection;
    }

    public void setTbImpresionDuplicadosRecibosCollection(Collection<TbImpresionDuplicadosRecibos> tbImpresionDuplicadosRecibosCollection) {
        this.tbImpresionDuplicadosRecibosCollection = tbImpresionDuplicadosRecibosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecfac != null ? idCorrRecfac.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboFacturacion)) {
            return false;
        }
        TbReciboFacturacion other = (TbReciboFacturacion) object;
        if ((this.idCorrRecfac == null && other.idCorrRecfac != null) || (this.idCorrRecfac != null && !this.idCorrRecfac.equals(other.idCorrRecfac))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReciboFacturacion{" + "idCorrRecfac=" + idCorrRecfac + ", reccolSerie=" + reccolSerie + ", reccolCodigo=" + reccolCodigo + ", reccolVerificacion=" + reccolVerificacion + ", idEstadoReciboT=" + idEstadoReciboT + ", fechaEmision=" + fechaEmision + ", fechaVencimiento=" + fechaVencimiento + ", fechaCancelado=" + fechaCancelado + ", montoPendiente=" + montoPendiente + ", montoPendienteNoImponible=" + montoPendienteNoImponible + ", igvCalculado=" + igvCalculado + ", igvUtilizado=" + igvUtilizado + ", totalPendiente=" + totalPendiente + ", redondeo=" + redondeo + ", mensajeBasico=" + mensajeBasico + ", mensajeAviso=" + mensajeAviso + ", mensajeEspecial=" + mensajeEspecial + ", mensajeDirigido=" + mensajeDirigido + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", nombreCompletoCliente=" + nombreCompletoCliente + ", numMesesAtrasados=" + numMesesAtrasados + ", idProvinciaCancelado=" + idProvinciaCancelado + ", idDistritoCancelado=" + idDistritoCancelado + ", flagAfectadoNota=" + flagAfectadoNota + ", flagEnConvenio=" + flagEnConvenio + ", anioFacturacion=" + anioFacturacion + ", mesFacturacion=" + mesFacturacion + ", idUsuarioFacturacion=" + idUsuarioFacturacion + ", idUsuarioPago=" + idUsuarioPago + ", volumenAgua=" + volumenAgua + ", volumenDesague=" + volumenDesague + ", reciboAnterior=" + reciboAnterior + ", saldoRecibosAnteriores=" + saldoRecibosAnteriores + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", direccionCompleta=" + direccionCompleta + ", fechaRegistroPago=" + fechaRegistroPago + ", idCiclo=" + idCiclo + ", flagJudicial=" + flagJudicial + ", flagSaneado=" + flagSaneado + ", flagCanceladoAnticipo=" + flagCanceladoAnticipo + ", idEstadoReciboReclamoT=" + idEstadoReciboReclamoT + ", tbTipoPagoRecibo=" + tbTipoPagoRecibo + ", tbSuministro=" + tbSuministro +'}';
    }    
    
}
