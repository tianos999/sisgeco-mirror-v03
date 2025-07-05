/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo")
@NamedQueries({
    @NamedQuery(name = "TbReclamo.findAll", query = "SELECT t FROM TbReclamo t"),
    @NamedQuery(name = "TbReclamo.findByIdCorrReclamo", query = "SELECT t FROM TbReclamo t WHERE t.idCorrReclamo = :idCorrReclamo"),
    @NamedQuery(name = "TbReclamo.findByFechaReclamo", query = "SELECT t FROM TbReclamo t WHERE t.fechaReclamo = :fechaReclamo"),
    @NamedQuery(name = "TbReclamo.findByHoraReclamo", query = "SELECT t FROM TbReclamo t WHERE t.horaReclamo = :horaReclamo"),
    @NamedQuery(name = "TbReclamo.findByIdProvincia", query = "SELECT t FROM TbReclamo t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbReclamo.findByIdDistrito", query = "SELECT t FROM TbReclamo t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbReclamo.findByIdUsuario", query = "SELECT t FROM TbReclamo t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbReclamo.findByNombreUsuario", query = "SELECT t FROM TbReclamo t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbReclamo.findByFlagUsuarioSolicitaContrastacion", query = "SELECT t FROM TbReclamo t WHERE t.flagUsuarioSolicitaContrastacion = :flagUsuarioSolicitaContrastacion"),
    @NamedQuery(name = "TbReclamo.findByBreveDescripcion", query = "SELECT t FROM TbReclamo t WHERE t.breveDescripcion = :breveDescripcion"),
    @NamedQuery(name = "TbReclamo.findByFundamentoReclamo", query = "SELECT t FROM TbReclamo t WHERE t.fundamentoReclamo = :fundamentoReclamo"),
    @NamedQuery(name = "TbReclamo.findByFlagEpsEntregaCartilla", query = "SELECT t FROM TbReclamo t WHERE t.flagEpsEntregaCartilla = :flagEpsEntregaCartilla"),
    @NamedQuery(name = "TbReclamo.findByIdCliente", query = "SELECT t FROM TbReclamo t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReclamo.findByIdEstadoReclamoT", query = "SELECT t FROM TbReclamo t WHERE t.idEstadoReclamoT = :idEstadoReclamoT"),
    @NamedQuery(name = "TbReclamo.findByFechaNegociacion", query = "SELECT t FROM TbReclamo t WHERE t.fechaNegociacion = :fechaNegociacion"),
    @NamedQuery(name = "TbReclamo.findByHoraNegociacion", query = "SELECT t FROM TbReclamo t WHERE t.horaNegociacion = :horaNegociacion"),
    @NamedQuery(name = "TbReclamo.findByFechaInspeccion", query = "SELECT t FROM TbReclamo t WHERE t.fechaInspeccion = :fechaInspeccion"),
    @NamedQuery(name = "TbReclamo.findByHoraInspeccion", query = "SELECT t FROM TbReclamo t WHERE t.horaInspeccion = :horaInspeccion"),
    @NamedQuery(name = "TbReclamo.findByNumeroNotificacionInspeccion", query = "SELECT t FROM TbReclamo t WHERE t.numeroNotificacionInspeccion = :numeroNotificacionInspeccion"),
    @NamedQuery(name = "TbReclamo.findByNumeroNotificacionAudiencia", query = "SELECT t FROM TbReclamo t WHERE t.numeroNotificacionAudiencia = :numeroNotificacionAudiencia"),
    @NamedQuery(name = "TbReclamo.findByFechaTerminado", query = "SELECT t FROM TbReclamo t WHERE t.fechaTerminado = :fechaTerminado"),
    @NamedQuery(name = "TbReclamo.findByNumSeguimientoUlt", query = "SELECT t FROM TbReclamo t WHERE t.numSeguimientoUlt = :numSeguimientoUlt"),
    @NamedQuery(name = "TbReclamo.findByFechaSeguimientoUlt", query = "SELECT t FROM TbReclamo t WHERE t.fechaSeguimientoUlt = :fechaSeguimientoUlt"),
    @NamedQuery(name = "TbReclamo.findByFlagTieneActaExtrajudicial", query = "SELECT t FROM TbReclamo t WHERE t.flagTieneActaExtrajudicial = :flagTieneActaExtrajudicial"),
    @NamedQuery(name = "TbReclamo.findByFlagReclamoFinalizado", query = "SELECT t FROM TbReclamo t WHERE t.flagReclamoFinalizado = :flagReclamoFinalizado"),
    @NamedQuery(name = "TbReclamo.findByIdProvinciaSuministro", query = "SELECT t FROM TbReclamo t WHERE t.idProvinciaSuministro = :idProvinciaSuministro"),
    @NamedQuery(name = "TbReclamo.findByIdDistritoSuministro", query = "SELECT t FROM TbReclamo t WHERE t.idDistritoSuministro = :idDistritoSuministro"),
    @NamedQuery(name = "TbReclamo.findByIdCorrProblema", query = "SELECT t FROM TbReclamo t WHERE t.tbProblema.idCorrTbProblemas = :idCorrTbProblemas"),
    @NamedQuery(name = "TbReclamo.findByFlagFinalizadoAutomatico", query = "SELECT t FROM TbReclamo t WHERE t.flagFinalizadoAutomatico = :flagFinalizadoAutomatico"),
    @NamedQuery(name = "TbReclamo.findByIdTipoFinalizacionReclamoT", query = "SELECT t FROM TbReclamo t WHERE t.idTipoFinalizacionReclamoT = :idTipoFinalizacionReclamoT"),
    @NamedQuery(name = "TbReclamo.findByFlagSolicitaInspeccion", query = "SELECT t FROM TbReclamo t WHERE t.flagSolicitaInspeccion = :flagSolicitaInspeccion"),
    @NamedQuery(name = "TbReclamo.findByFlagImprimirFormatosAdicionales", query = "SELECT t FROM TbReclamo t WHERE t.flagImprimirFormatosAdicionales = :flagImprimirFormatosAdicionales"),
    @NamedQuery(name = "TbReclamo.findByNumInscripcionGenerado", query = "SELECT t FROM TbReclamo t WHERE t.numInscripcionGenerado = :numInscripcionGenerado"),
    @NamedQuery(name = "TbReclamo.findByFlagPredioFactibleDeuda", query = "SELECT t FROM TbReclamo t WHERE t.flagPredioFactibleDeuda = :flagPredioFactibleDeuda")
})
public class TbReclamo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbReclamo")
    @SequenceGenerator(name="myGeneradorTbReclamo", sequenceName="tb_reclamo_id_corr_reclamo_seq", allocationSize=1)
    private Long idCorrReclamo;
    @Basic(optional = false)
    @Column(name = "fecha_reclamo")
    @Temporal(TemporalType.DATE)
    private Date fechaReclamo;
    @Basic(optional = false)
    @Column(name = "hora_reclamo")
    @Temporal(TemporalType.TIME)
    private Date horaReclamo;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Basic(optional = false)
    @Column(name = "flag_usuario_solicita_contrastacion")
    private boolean flagUsuarioSolicitaContrastacion;
    @Basic(optional = false)
    @Column(name = "breve_descripcion")
    private String breveDescripcion;
    @Basic(optional = false)
    @Column(name = "fundamento_reclamo")
    private String fundamentoReclamo;
    @Basic(optional = false)
    @Column(name = "flag_eps_entrega_cartilla")
    private boolean flagEpsEntregaCartilla;
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "id_estado_reclamo_t")
    private String idEstadoReclamoT;
    @Column(name = "fecha_negociacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNegociacion;
    @Column(name = "hora_negociacion")
    @Temporal(TemporalType.TIME)
    private Date horaNegociacion;
    @Column(name = "fecha_inspeccion")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccion;
    @Column(name = "hora_inspeccion")
    @Temporal(TemporalType.TIME)
    private Date horaInspeccion;
    @Column(name = "numero_notificacion_inspeccion")
    private BigInteger numeroNotificacionInspeccion;
    @Column(name = "numero_notificacion_audiencia")
    private BigInteger numeroNotificacionAudiencia;
    @Column(name = "fecha_terminado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaTerminado; //CAMPO NO USADO
    @Basic(optional = false)
    @Column(name = "num_seguimiento_ult")
    private int numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Column(name = "id_tipo_frecuencia_servicio_t")
    private String idTipoFrecuenciaServicioT;
    @Column(name = "id_tipo_continuidad_servicio_t")
    private String idTipoContinuidadServicioT;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Column(name = "observacion_fin")
    private String observacionFin;
    @Column(name = "usuario_fin")
    private String usuarioFin;
    @Column(name="flag_tiene_acta_extrajudicial")
    private Boolean flagTieneActaExtrajudicial;
    @Column(name="flag_reclamo_finalizado")
    private Boolean flagReclamoFinalizado;    
    @Column(name = "id_provincia_suministro")
    private Integer idProvinciaSuministro;   
    @Column(name = "id_distrito_suministro")
    private Integer idDistritoSuministro;
    @Column(name = "flag_finalizado_automatico")
    private Boolean flagFinalizadoAutomatico;
    @Column(name = "id_tipo_finalizacion_reclamo_t")
    private Integer idTipoFinalizacionReclamoT;
    @Column(name = "flag_solicita_inspeccion")
    private Boolean flagSolicitaInspeccion;
    @Column(name = "flag_imprimir_formatos_adicionales")
    private Boolean flagImprimirFormatosAdicionales;
    @Column(name = "num_inscripcion_generado")
    private Long numInscripcionGenerado;
    @Column(name = "flag_predio_factible_deuda")
    private Boolean flagPredioFactibleDeuda;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Transient    
    private Boolean flagVieneDeSolicitudReclamo;
    @Transient    
    private String observacionAdicional;
    @Transient    
    private String mensajeResolucionUltima; //PARA SOLICITUD DE IMPUGNACION
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Column(name = "flag_acepta_notificado_email")
    private Boolean flagAceptaNotificadoEmail;
    @Column(name = "flag_tiene_queja")
    private Boolean flagTieneQueja;
    @Column(name = "flag_queja_atendida")
    private Boolean flagQuejaAtendida;
    @Column(name = "id_corr_queja")
    private Long idCorrQueja;
    @Column(name = "id_modalidad_problema_reclamo_t")
    private Integer idModalidadProblemaReclamoT;
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoInspeccionInterna> tbReclamoInspeccionInternaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoInspeccionExterna> tbReclamoInspeccionExternaCollection;    
    @OneToMany(mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoMedidorPc> tbReclamoMedidorPcCollection;
    @OneToOne(mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private TbRecursoApelacion tbRecursoApelacion;
    //@OneToMany(mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    //private Collection<TbRecursoApelacion> tbRecursoApelacionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbSeguimientoReclamos> tbSeguimientoReclamosCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private TbNegociacion tbNegociacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private Collection<TbReclamoPruebas> tbReclamoPruebasCollection;
    @JoinColumn(name = "id_corr_tipo_reclamo_problema", referencedColumnName = "id_corr_tipo_reclamo_problema")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbTipoReclamoProblema tbTipoReclamoProblema;   
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbProblema tbProblema;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private TbReclamoSolicitante tbReclamoSolicitante;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbReclamo", fetch = FetchType.LAZY)
    private TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial;

    public TbReclamo() {
    }

    public TbReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public TbReclamo(Long idCorrReclamo, Date fechaReclamo, Date horaReclamo, int idProvincia, int idDistrito, String idUsuario, String nombreUsuario, boolean flagUsuarioSolicitaContrastacion, String breveDescripcion, String fundamentoReclamo, boolean flagEpsEntregaCartilla, String idEstadoReclamoT, int numSeguimientoUlt, Date fechaSeguimientoUlt) {
        this.idCorrReclamo = idCorrReclamo;
        this.fechaReclamo = fechaReclamo;
        this.horaReclamo = horaReclamo;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
        this.breveDescripcion = breveDescripcion;
        this.fundamentoReclamo = fundamentoReclamo;
        this.flagEpsEntregaCartilla = flagEpsEntregaCartilla;
        this.idEstadoReclamoT = idEstadoReclamoT;
        this.numSeguimientoUlt = numSeguimientoUlt;
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Date getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(Date fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public Date getHoraReclamo() {
        return horaReclamo;
    }

    public void setHoraReclamo(Date horaReclamo) {
        this.horaReclamo = horaReclamo;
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

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public boolean getFlagUsuarioSolicitaContrastacion() {
        return flagUsuarioSolicitaContrastacion;
    }

    public void setFlagUsuarioSolicitaContrastacion(boolean flagUsuarioSolicitaContrastacion) {
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
    }

    public String getBreveDescripcion() {
        return breveDescripcion;
    }

    public void setBreveDescripcion(String breveDescripcion) {
        this.breveDescripcion = breveDescripcion;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public boolean getFlagEpsEntregaCartilla() {
        return flagEpsEntregaCartilla;
    }

    public void setFlagEpsEntregaCartilla(boolean flagEpsEntregaCartilla) {
        this.flagEpsEntregaCartilla = flagEpsEntregaCartilla;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdEstadoReclamoT() {
        return idEstadoReclamoT;
    }

    public void setIdEstadoReclamoT(String idEstadoReclamoT) {
        this.idEstadoReclamoT = idEstadoReclamoT;
    }

    public Date getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(Date fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public Date getHoraNegociacion() {
        return horaNegociacion;
    }

    public void setHoraNegociacion(Date horaNegociacion) {
        this.horaNegociacion = horaNegociacion;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(Date horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public BigInteger getNumeroNotificacionInspeccion() {
        return numeroNotificacionInspeccion;
    }

    public void setNumeroNotificacionInspeccion(BigInteger numeroNotificacionInspeccion) {
        this.numeroNotificacionInspeccion = numeroNotificacionInspeccion;
    }

    public BigInteger getNumeroNotificacionAudiencia() {
        return numeroNotificacionAudiencia;
    }

    public void setNumeroNotificacionAudiencia(BigInteger numeroNotificacionAudiencia) {
        this.numeroNotificacionAudiencia = numeroNotificacionAudiencia;
    }

    public Date getFechaTerminado() {
        return fechaTerminado;
    }

    public void setFechaTerminado(Date fechaTerminado) {
        this.fechaTerminado = fechaTerminado;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public String getIdTipoFrecuenciaServicioT() {
        return idTipoFrecuenciaServicioT;
    }

    public void setIdTipoFrecuenciaServicioT(String idTipoFrecuenciaServicioT) {
        this.idTipoFrecuenciaServicioT = idTipoFrecuenciaServicioT;
    }

    public String getIdTipoContinuidadServicioT() {
        return idTipoContinuidadServicioT;
    }

    public void setIdTipoContinuidadServicioT(String idTipoContinuidadServicioT) {
        this.idTipoContinuidadServicioT = idTipoContinuidadServicioT;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getObservacionFin() {
        return observacionFin;
    }

    public void setObservacionFin(String observacionFin) {
        this.observacionFin = observacionFin;
    }

    public String getUsuarioFin() {
        return usuarioFin;
    }

    public void setUsuarioFin(String usuarioFin) {
        this.usuarioFin = usuarioFin;
    }
    
    public Boolean getFlagTieneActaExtrajudicial() {
        return flagTieneActaExtrajudicial;
    }

    public void setFlagTieneActaExtrajudicial(Boolean flagTieneActaExtrajudicial) {
        this.flagTieneActaExtrajudicial = flagTieneActaExtrajudicial;
    }
    
    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }

    public TbReclamoActaExtrajudicial getTbReclamoActaExtrajudicial() {
        return tbReclamoActaExtrajudicial;
    }

    public void setTbReclamoActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) {
        this.tbReclamoActaExtrajudicial = tbReclamoActaExtrajudicial;
    }
    
    public Boolean getFlagReclamoFinalizado() {
        return flagReclamoFinalizado;
    }

    public void setFlagReclamoFinalizado(Boolean flagReclamoFinalizado) {
        this.flagReclamoFinalizado = flagReclamoFinalizado;
    }

    public Integer getIdProvinciaSuministro() {
        return idProvinciaSuministro;
    }

    public void setIdProvinciaSuministro(Integer idProvinciaSuministro) {
        this.idProvinciaSuministro = idProvinciaSuministro;
    }

    public int getIdDistritoSuministro() {
        return idDistritoSuministro;
    }

    public void setIdDistritoSuministro(int idDistritoSuministro) {
        this.idDistritoSuministro = idDistritoSuministro;
    }

    public Boolean isFlagFinalizadoAutomatico() {
        return flagFinalizadoAutomatico;
    }

    public void setFlagFinalizadoAutomatico(Boolean flagFinalizadoAutomatico) {
        this.flagFinalizadoAutomatico = flagFinalizadoAutomatico;
    }
    
    public Integer getIdTipoFinalizacionReclamoT() {
        return idTipoFinalizacionReclamoT;
    }

    public void setIdTipoFinalizacionReclamoT(Integer idTipoFinalizacionReclamoT) {
        this.idTipoFinalizacionReclamoT = idTipoFinalizacionReclamoT;
    }

    public Boolean getFlagSolicitaInspeccion() {
        return flagSolicitaInspeccion;
    }

    public void setFlagSolicitaInspeccion(Boolean flagSolicitaInspeccion) {
        this.flagSolicitaInspeccion = flagSolicitaInspeccion;
    }

    public Boolean getFlagImprimirFormatosAdicionales() {
        return flagImprimirFormatosAdicionales;
    }

    public void setFlagImprimirFormatosAdicionales(Boolean flagImprimirFormatosAdicionales) {
        this.flagImprimirFormatosAdicionales = flagImprimirFormatosAdicionales;
    }

    public Long getNumInscripcionGenerado() {
        return numInscripcionGenerado;
    }

    public void setNumInscripcionGenerado(Long numInscripcionGenerado) {
        this.numInscripcionGenerado = numInscripcionGenerado;
    }

    public Boolean getFlagPredioFactibleDeuda() {
        return flagPredioFactibleDeuda;
    }

    public void setFlagPredioFactibleDeuda(Boolean flagPredioFactibleDeuda) {
        this.flagPredioFactibleDeuda = flagPredioFactibleDeuda;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }
    
    public Boolean getFlagVieneDeSolicitudReclamo() {
        return flagVieneDeSolicitudReclamo;
    }

    public void setFlagVieneDeSolicitudReclamo(Boolean flagVieneDeSolicitudReclamo) {
        this.flagVieneDeSolicitudReclamo = flagVieneDeSolicitudReclamo;
    }

    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }

    public String getMensajeResolucionUltima() {
        return mensajeResolucionUltima;
    }

    public void setMensajeResolucionUltima(String mensajeResolucionUltima) {
        this.mensajeResolucionUltima = mensajeResolucionUltima;
    }
    
    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }

    public Boolean getFlagTieneQueja() {
        return flagTieneQueja;
    }

    public void setFlagTieneQueja(Boolean flagTieneQueja) {
        this.flagTieneQueja = flagTieneQueja;
    }

    public Boolean getFlagQuejaAtendida() {
        return flagQuejaAtendida;
    }

    public void setFlagQuejaAtendida(Boolean flagQuejaAtendida) {
        this.flagQuejaAtendida = flagQuejaAtendida;
    }

    public Long getIdCorrQueja() {
        return idCorrQueja;
    }

    public void setIdCorrQueja(Long idCorrQueja) {
        this.idCorrQueja = idCorrQueja;
    }
    
    /*
    public Collection<TbRecursoApelacion> getTbRecursoApelacionCollection() {
        return tbRecursoApelacionCollection;
    }

    public void setTbRecursoApelacionCollection(Collection<TbRecursoApelacion> tbRecursoApelacionCollection) {
        this.tbRecursoApelacionCollection = tbRecursoApelacionCollection;
    }
    */
    public Collection<TbReclamoDetalleRecibos> getTbReclamoDetalleRecibosCollection() {
        return tbReclamoDetalleRecibosCollection;
    }

    public void setTbReclamoDetalleRecibosCollection(Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection) {
        this.tbReclamoDetalleRecibosCollection = tbReclamoDetalleRecibosCollection;
    }

    public Collection<TbReclamoInspeccionInterna> getTbReclamoInspeccionInternaCollection() {
        return tbReclamoInspeccionInternaCollection;
    }

    public void setTbReclamoInspeccionInternaCollection(Collection<TbReclamoInspeccionInterna> tbReclamoInspeccionInternaCollection) {
        this.tbReclamoInspeccionInternaCollection = tbReclamoInspeccionInternaCollection;
    }

    public Collection<TbReclamoMesesReclamados> getTbReclamoMesesReclamadosCollection() {
        return tbReclamoMesesReclamadosCollection;
    }

    public void setTbReclamoMesesReclamadosCollection(Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection) {
        this.tbReclamoMesesReclamadosCollection = tbReclamoMesesReclamadosCollection;
    }

    public Collection<TbReclamoMedidorPc> getTbReclamoMedidorPcCollection() {
        return tbReclamoMedidorPcCollection;
    }

    public void setTbReclamoMedidorPcCollection(Collection<TbReclamoMedidorPc> tbReclamoMedidorPcCollection) {
        this.tbReclamoMedidorPcCollection = tbReclamoMedidorPcCollection;
    }   

    public Collection<TbSeguimientoReclamos> getTbSeguimientoReclamosCollection() {
        return tbSeguimientoReclamosCollection;
    }

    public void setTbSeguimientoReclamosCollection(Collection<TbSeguimientoReclamos> tbSeguimientoReclamosCollection) {
        this.tbSeguimientoReclamosCollection = tbSeguimientoReclamosCollection;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }

    public Collection<TbReclamoPruebas> getTbReclamoPruebasCollection() {
        return tbReclamoPruebasCollection;
    }

    public void setTbReclamoPruebasCollection(Collection<TbReclamoPruebas> tbReclamoPruebasCollection) {
        this.tbReclamoPruebasCollection = tbReclamoPruebasCollection;
    }

    public TbTipoReclamoProblema getTbTipoReclamoProblema() {
        return tbTipoReclamoProblema;
    }

    public void setTbTipoReclamoProblema(TbTipoReclamoProblema tbTipoReclamoProblema) {
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }

    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }
    
    public TbReclamoSolicitante getTbReclamoSolicitante() {
        return tbReclamoSolicitante;
    }

    public void setTbReclamoSolicitante(TbReclamoSolicitante tbReclamoSolicitante) {
        this.tbReclamoSolicitante = tbReclamoSolicitante;
    }

    public Collection<TbReclamoInspeccionExterna> getTbReclamoInspeccionExternaCollection() {
        return tbReclamoInspeccionExternaCollection;
    }

    public void setTbReclamoInspeccionExternaCollection(Collection<TbReclamoInspeccionExterna> tbReclamoInspeccionExternaCollection) {
        this.tbReclamoInspeccionExternaCollection = tbReclamoInspeccionExternaCollection;
    }

    public Integer getIdModalidadProblemaReclamoT() {
        return idModalidadProblemaReclamoT;
    }

    public void setIdModalidadProblemaReclamoT(Integer idModalidadProblemaReclamoT) {
        this.idModalidadProblemaReclamoT = idModalidadProblemaReclamoT;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamo != null ? idCorrReclamo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamo)) {
            return false;
        }
        TbReclamo other = (TbReclamo) object;
        if ((this.idCorrReclamo == null && other.idCorrReclamo != null) || (this.idCorrReclamo != null && !this.idCorrReclamo.equals(other.idCorrReclamo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamo{" + "idCorrReclamo=" + idCorrReclamo + "}";
    }    
}
