/*
 * To change this template, choose Tools | Templates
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
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_recurso_apelacion")
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacion.findAll", query = "SELECT t FROM TbRecursoApelacion t"),
    @NamedQuery(name = "TbRecursoApelacion.findByIdCorrRecursoApelacion", query = "SELECT t FROM TbRecursoApelacion t WHERE t.idCorrRecursoApelacion = :idCorrRecursoApelacion"),
    @NamedQuery(name = "TbRecursoApelacion.findByNumInscripcion", query = "SELECT t FROM TbRecursoApelacion t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbRecursoApelacion.findByFechaNotificacion", query = "SELECT t FROM TbRecursoApelacion t WHERE t.fechaNotificacion = :fechaNotificacion"),
    @NamedQuery(name = "TbRecursoApelacion.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbRecursoApelacion t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema"),
    @NamedQuery(name = "TbRecursoApelacion.findByFundamento", query = "SELECT t FROM TbRecursoApelacion t WHERE t.fundamento = :fundamento"),
    @NamedQuery(name = "TbRecursoApelacion.findByFechaMaximaNotificacionResolucion", query = "SELECT t FROM TbRecursoApelacion t WHERE t.fechaMaximaNotificacionResolucion = :fechaMaximaNotificacionResolucion"),
    @NamedQuery(name = "TbRecursoApelacion.findByIdProvincia", query = "SELECT t FROM TbRecursoApelacion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbRecursoApelacion.findByIdDistrito", query = "SELECT t FROM TbRecursoApelacion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbRecursoApelacion.findByDniUsuario", query = "SELECT t FROM TbRecursoApelacion t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbRecursoApelacion.findByFechaRecursoApelacion", query = "SELECT t FROM TbRecursoApelacion t WHERE t.fechaRecursoApelacion = :fechaRecursoApelacion"),
    @NamedQuery(name = "TbRecursoApelacion.findByFlagSolicitudDePuroDerecho", query = "SELECT t FROM TbRecursoApelacion t WHERE t.flagSolicitudDePuroDerecho = :flagSolicitudDePuroDerecho"),
    @NamedQuery(name = "TbRecursoApelacion.findByFlagEsExtemporaneo", query = "SELECT t FROM TbRecursoApelacion t WHERE t.flagEsExtemporaneo = :flagEsExtemporaneo"),
    @NamedQuery(name = "TbRecursoApelacion.findByFlagTieneActaExtrajudicial", query = "SELECT t FROM TbRecursoApelacion t WHERE t.flagTieneActaExtrajudicial = :flagTieneActaExtrajudicial"),        
    @NamedQuery(name = "TbRecursoApelacion.findByNumDiasExtemporaneo", query = "SELECT t FROM TbRecursoApelacion t WHERE t.numDiasExtemporaneo = :numDiasExtemporaneo"),
    @NamedQuery(name = "TbRecursoApelacion.findByIdUsuarioEnvioExpedienteSunass", query = "SELECT t FROM TbRecursoApelacion t WHERE t.idUsuarioEnvioExpedienteSunass = :idUsuarioEnvioExpedienteSunass"),
    @NamedQuery(name = "TbRecursoApelacion.findByNombreUsuarioEnvioExpedienteSunass", query = "SELECT t FROM TbRecursoApelacion t WHERE t.nombreUsuarioEnvioExpedienteSunass = :nombreUsuarioEnvioExpedienteSunass")})
public class TbRecursoApelacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_apelacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecursoApelacion")
    @SequenceGenerator(name = "myGeneradorTbRecursoApelacion", sequenceName = "tb_recurso_apelacion_id_corr_recurso_apelacion_seq", allocationSize = 1)
    private Long idCorrRecursoApelacion;
    @Basic(optional = false)
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNotificacion;
    @Basic(optional = false)
    @Column(name = "fecha_maxima_notificacion_resolucion")
    @Temporal(TemporalType.DATE)
    private Date fechaMaximaNotificacionResolucion;
    @Basic(optional = false)
    @Column(name = "fecha_recurso_apelacion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecursoApelacion;
    @Column(name = "num_seguimiento_ult")
    private Integer numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "hora_recurso_apelacion")
    @Temporal(TemporalType.TIME)
    private Date horaRecursoApelacion;
    @Basic(optional = false)
    @Column(name = "id_estado_apelacion_t")
    private String idEstadoApelacionT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion", fetch = FetchType.LAZY)
    private Collection<TbSeguimientoRecursoApelacion> tbSeguimientoRecursoApelacionCollection;
    @Basic(optional = true)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private long idCorrTipoReclamoProblema;
    @Basic(optional = false)
    @Column(name = "fundamento")
    private String fundamento;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Column(name = "flag_solicitud_de_puro_derecho")
    private Boolean flagSolicitudDePuroDerecho;
    @Column(name = "flag_es_extemporaneo")    
    private Boolean flagEsExtemporaneo;
    @Column(name = "flag_tiene_acta_extrajudicial")    
    private Boolean flagTieneActaExtrajudicial;        
    @Column(name = "num_dias_extemporaneo")
    private Integer numDiasExtemporaneo;    
    @Column(name = "id_usuario_envio_expediente_sunass")
    private String idUsuarioEnvioExpedienteSunass;    
    @Column(name = "nombre_usuario_envio_expediente_sunass")
    private String nombreUsuarioEnvioExpedienteSunass;  
    @Column(name = "fecha_envio_expediente_sunass")
    private Date fechaEnvioExpedienteSunass;  
    
//    @Column(name = "documento_notificado_resolucion_sunass")
//    private String documentoNotificadoResolucionSunass; 
//    @Column(name = "fecha_registro_notificacion_resolucion_sunass")
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date fechaRegistroNotificacionResolucionSunass;
//    @Column(name = "id_usuario_registro_notificacion_resolucion_sunass")
//    private String idUsuarioRegistroNotificacionResolucionSunass;  
//    @Column(name = "nombre_usuario_registro_notificacion_resolucion_sunass")
//    private String nombreUsuarioRegistroNotificacionResolucionSunass;  
//    @Column(name = "url_resolucion_sunass")
//    private String urlResolucionSunass;  
//    @Column(name = "id_tipo_asunto_notificacion_trass_oaj_t")
//    private String idTipoAsuntoNotificacionTrassOajT; 
    
//    @Column(name = "id_corr_notificacion_respuesta_sunass")
//    private String idCorrNotificacionRespuestaSunass;    
    @Column(name = "id_tipo_asunto_notificacion_respuesta_sunass_t")
    private String idTipoAsuntoNotificacionRespuestaSunassT;  
    @Column(name = "num_documento_notificacion_respuesta_sunass")
    private String numDocumentoNotificacionRespuestaSunass;  
    @Column(name = "fecha_registro_notificacion_respuesta_sunass")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroNotificacionRespuestaSunass;
    @Column(name = "url_documento_notificacion_respuesta_sunass")
    private String urlDocumentoNotificacionRespuestaSunass;      
    @Column(name = "observacion_recalificacion")
    private String observacion_recalificacion;  
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
    
    @JoinColumn(name = "id_corr_reclamo_resolucion", referencedColumnName = "id_corr_reclamo_resolucion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamosResoluciones tbReclamosResoluciones;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @OneToOne(fetch = FetchType.EAGER)
    private TbReclamo tbReclamo;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion", fetch = FetchType.LAZY)
    private TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion")
    private Collection<TbSolicitudAplicacion> tbSolicitudAplicacionCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion", fetch = FetchType.LAZY)
    private TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion", fetch = FetchType.LAZY)
    private Collection<TbRecursoApelacionPruebas> tbRecursoApelacionPruebasCollection;    
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacion", fetch = FetchType.EAGER)
    private TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas;
    @JoinColumn(name = "id_corr_notificacion_respuesta_sunass", referencedColumnName = "id_corr_notificacion_respuesta_sunass")
    @ManyToOne
    private TbRecursoApelacionNotificacionRespuestaSunass tbRecursoApelacionNotificacionRespuestaSunass;
    @OneToMany(mappedBy = "tbRecursoApelacion")
    private Collection<TbRecursoApelacionNotificacionRespuestaSunass> tbRecursoApelacionNotificacionRespuestaSunassCollection;
    
    
    public TbRecursoApelacion() {
    }

    public TbRecursoApelacion(Long idCorrRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
    }

    public TbRecursoApelacion(Long idCorrRecursoApelacion, Long numInscripcion, Date fechaNotificacion, long idCorrTipoReclamoProblema, String fundamento, Date fechaMaximaNotificacionResolucion, int idProvincia, int idDistrito, String dniUsuario, Date fechaRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
        this.numInscripcion = numInscripcion;
        this.fechaNotificacion = fechaNotificacion;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.fundamento = fundamento;
        this.fechaMaximaNotificacionResolucion = fechaMaximaNotificacionResolucion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.dniUsuario = dniUsuario;
        this.fechaRecursoApelacion = fechaRecursoApelacion;
    }

    public Long getIdCorrRecursoApelacion() {
        return idCorrRecursoApelacion;
    }

    public void setIdCorrRecursoApelacion(Long idCorrRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdEstadoApelacionT() {
        return idEstadoApelacionT;
    }

    public void setIdEstadoApelacionT(String idEstadoApelacionT) {
        this.idEstadoApelacionT = idEstadoApelacionT;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getFundamento() {
        return fundamento;
    }

    public void setFundamento(String fundamento) {
        this.fundamento = fundamento;
    }

    public Date getFechaMaximaNotificacionResolucion() {
        return fechaMaximaNotificacionResolucion;
    }

    public void setFechaMaximaNotificacionResolucion(Date fechaMaximaNotificacionResolucion) {
        this.fechaMaximaNotificacionResolucion = fechaMaximaNotificacionResolucion;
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

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public Date getFechaRecursoApelacion() {
        return fechaRecursoApelacion;
    }

    public void setFechaRecursoApelacion(Date fechaRecursoApelacion) {
        this.fechaRecursoApelacion = fechaRecursoApelacion;
    }

    public Boolean isFlagSolicitudDePuroDerecho() {
        return flagSolicitudDePuroDerecho;
    }

    public void setFlagSolicitudDePuroDerecho(Boolean flagSolicitudDePuroDerecho) {
        this.flagSolicitudDePuroDerecho = flagSolicitudDePuroDerecho;
    }

    public Boolean getFlagEsExtemporaneo() {
        return flagEsExtemporaneo;
    }

    public void setFlagEsExtemporaneo(Boolean flagEsExtemporaneo) {
        this.flagEsExtemporaneo = flagEsExtemporaneo;
    }

    public Boolean getFlagTieneActaExtrajudicial() {
        return flagTieneActaExtrajudicial;
    }

    public void setFlagTieneActaExtrajudicial(Boolean flagTieneActaExtrajudicial) {
        this.flagTieneActaExtrajudicial = flagTieneActaExtrajudicial;
    }
    
    public Integer getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(Integer numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public String getIdUsuarioEnvioExpedienteSunass() {
        return idUsuarioEnvioExpedienteSunass;
    }

    public void setIdUsuarioEnvioExpedienteSunass(String idUsuarioEnvioExpedienteSunass) {
        this.idUsuarioEnvioExpedienteSunass = idUsuarioEnvioExpedienteSunass;
    }

    public String getNombreUsuarioEnvioExpedienteSunass() {
        return nombreUsuarioEnvioExpedienteSunass;
    }

    public void setNombreUsuarioEnvioExpedienteSunass(String nombreUsuarioEnvioExpedienteSunass) {
        this.nombreUsuarioEnvioExpedienteSunass = nombreUsuarioEnvioExpedienteSunass;
    }

    public Date getFechaEnvioExpedienteSunass() {
        return fechaEnvioExpedienteSunass;
    }

    public void setFechaEnvioExpedienteSunass(Date fechaEnvioExpedienteSunass) {
        this.fechaEnvioExpedienteSunass = fechaEnvioExpedienteSunass;
    }
    
//    public String getDocumentoNotificadoResolucionSunass() {
//        return documentoNotificadoResolucionSunass;
//    }
//
//    public void setDocumentoNotificadoResolucionSunass(String documentoNotificadoResolucionSunass) {
//        this.documentoNotificadoResolucionSunass = documentoNotificadoResolucionSunass;
//    }
//
//    public Date getFechaRegistroNotificacionResolucionSunass() {
//        return fechaRegistroNotificacionResolucionSunass;
//    }
//
//    public void setFechaRegistroNotificacionResolucionSunass(Date fechaRegistroNotificacionResolucionSunass) {
//        this.fechaRegistroNotificacionResolucionSunass = fechaRegistroNotificacionResolucionSunass;
//    }
//
//    public String getIdUsuarioRegistroNotificacionResolucionSunass() {
//        return idUsuarioRegistroNotificacionResolucionSunass;
//    }
//
//    public void setIdUsuarioRegistroNotificacionResolucionSunass(String idUsuarioRegistroNotificacionResolucionSunass) {
//        this.idUsuarioRegistroNotificacionResolucionSunass = idUsuarioRegistroNotificacionResolucionSunass;
//    }
//
//    public String getNombreUsuarioRegistroNotificacionResolucionSunass() {
//        return nombreUsuarioRegistroNotificacionResolucionSunass;
//    }
//
//    public void setNombreUsuarioRegistroNotificacionResolucionSunass(String nombreUsuarioRegistroNotificacionResolucionSunass) {
//        this.nombreUsuarioRegistroNotificacionResolucionSunass = nombreUsuarioRegistroNotificacionResolucionSunass;
//    }
//
//    public String getUrlResolucionSunass() {
//        return urlResolucionSunass;
//    }
//
//    public void setUrlResolucionSunass(String urlResolucionSunass) {
//        this.urlResolucionSunass = urlResolucionSunass;
//    }
//
//    public String getIdTipoAsuntoNotificacionTrassOajT() {
//        return idTipoAsuntoNotificacionTrassOajT;
//    }
    
//    public void setIdTipoAsuntoNotificacionTrassOajT(String idTipoAsuntoNotificacionTrassOajT) {
//        this.idTipoAsuntoNotificacionTrassOajT = idTipoAsuntoNotificacionTrassOajT;
//    }
//    public String getIdCorrNotificacionRespuestaSunass() {
//        return idCorrNotificacionRespuestaSunass;
//    }
//
//    public void setIdCorrNotificacionRespuestaSunass(String idCorrNotificacionRespuestaSunass) {
//        this.idCorrNotificacionRespuestaSunass = idCorrNotificacionRespuestaSunass;
//    }

    public String getIdTipoAsuntoNotificacionRespuestaSunassT() {
        return idTipoAsuntoNotificacionRespuestaSunassT;
    }

    public void setIdTipoAsuntoNotificacionRespuestaSunassT(String idTipoAsuntoNotificacionRespuestaSunassT) {
        this.idTipoAsuntoNotificacionRespuestaSunassT = idTipoAsuntoNotificacionRespuestaSunassT;
    }

    public String getNumDocumentoNotificacionRespuestaSunass() {
        return numDocumentoNotificacionRespuestaSunass;
    }

    public void setNumDocumentoNotificacionRespuestaSunass(String numDocumentoNotificacionRespuestaSunass) {
        this.numDocumentoNotificacionRespuestaSunass = numDocumentoNotificacionRespuestaSunass;
    }

    public Date getFechaRegistroNotificacionRespuestaSunass() {
        return fechaRegistroNotificacionRespuestaSunass;
    }

    public void setFechaRegistroNotificacionRespuestaSunass(Date fechaRegistroNotificacionRespuestaSunass) {
        this.fechaRegistroNotificacionRespuestaSunass = fechaRegistroNotificacionRespuestaSunass;
    }

    public String getUrlDocumentoNotificacionRespuestaSunass() {
        return urlDocumentoNotificacionRespuestaSunass;
    }

    public void setUrlDocumentoNotificacionRespuestaSunass(String urlDocumentoNotificacionRespuestaSunass) {
        this.urlDocumentoNotificacionRespuestaSunass = urlDocumentoNotificacionRespuestaSunass;
    }

    public String getObservacion_recalificacion() {
        return observacion_recalificacion;
    }

    public void setObservacion_recalificacion(String observacion_recalificacion) {
        this.observacion_recalificacion = observacion_recalificacion;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    public TbRecursoApelacionNotificacionRespuestaSunass getTbRecursoApelacionNotificacionRespuestaSunass() {
        return tbRecursoApelacionNotificacionRespuestaSunass;
    }

    public void setTbRecursoApelacionNotificacionRespuestaSunass(TbRecursoApelacionNotificacionRespuestaSunass tbRecursoApelacionNotificacionRespuestaSunass) {
        this.tbRecursoApelacionNotificacionRespuestaSunass = tbRecursoApelacionNotificacionRespuestaSunass;
    }


    
    public TbReclamosResoluciones getTbReclamosResoluciones() {
        return tbReclamosResoluciones;
    }

    public void setTbReclamosResoluciones(TbReclamosResoluciones tbReclamosResoluciones) {
        this.tbReclamosResoluciones = tbReclamosResoluciones;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }

    public TbRecursoApelacionSolicitante getTbRecursoApelacionSolicitante() {
        return tbRecursoApelacionSolicitante;
    }

    public void setTbRecursoApelacionSolicitante(TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante) {
        this.tbRecursoApelacionSolicitante = tbRecursoApelacionSolicitante;
    }

    public Collection<TbRecursoApelacionPruebas> getTbRecursoApelacionPruebasCollection() {
        return tbRecursoApelacionPruebasCollection;
    }

    public void setTbRecursoApelacionPruebasCollection(Collection<TbRecursoApelacionPruebas> tbRecursoApelacionPruebasCollection) {
        this.tbRecursoApelacionPruebasCollection = tbRecursoApelacionPruebasCollection;
    }
    @XmlTransient
    public Collection<TbSolicitudAplicacion> getTbSolicitudAplicacionCollection() {
        return tbSolicitudAplicacionCollection;
    }

    public void setTbSolicitudAplicacionCollection(Collection<TbSolicitudAplicacion> tbSolicitudAplicacionCollection) {
        this.tbSolicitudAplicacionCollection = tbSolicitudAplicacionCollection;
    }

    public TbRecursoApelacionResolucionSunass getTbRecursoApelacionResolucionSunass() {
        return tbRecursoApelacionResolucionSunass;
    }

    public void setTbRecursoApelacionResolucionSunass(TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass) {
        this.tbRecursoApelacionResolucionSunass = tbRecursoApelacionResolucionSunass;
    }
    
    @XmlTransient
    public Collection<TbRecursoApelacionNotificacionRespuestaSunass> getTbRecursoApelacionNotificacionRespuestaSunassCollection() {
        return tbRecursoApelacionNotificacionRespuestaSunassCollection;
    }

    public void setTbRecursoApelacionNotificacionRespuestaSunassCollection(Collection<TbRecursoApelacionNotificacionRespuestaSunass> tbRecursoApelacionNotificacionRespuestaSunassCollection) {
        this.tbRecursoApelacionNotificacionRespuestaSunassCollection = tbRecursoApelacionNotificacionRespuestaSunassCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoApelacion != null ? idCorrRecursoApelacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacion)) {
            return false;
        }
        TbRecursoApelacion other = (TbRecursoApelacion) object;
        if ((this.idCorrRecursoApelacion == null && other.idCorrRecursoApelacion != null) || (this.idCorrRecursoApelacion != null && !this.idCorrRecursoApelacion.equals(other.idCorrRecursoApelacion))) {
            return false;
        }
        return true;
    }

    public Integer getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(Integer numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public Date getHoraRecursoApelacion() {
        return horaRecursoApelacion;
    }

    public void setHoraRecursoApelacion(Date horaRecursoApelacion) {
        this.horaRecursoApelacion = horaRecursoApelacion;
    }

    public Collection<TbSeguimientoRecursoApelacion> getTbSeguimientoRecursoApelacionCollection() {
        return tbSeguimientoRecursoApelacionCollection;
    }

    public void setTbSeguimientoRecursoApelacionCollection(Collection<TbSeguimientoRecursoApelacion> tbSeguimientoRecursoApelacionCollection) {
        this.tbSeguimientoRecursoApelacionCollection = tbSeguimientoRecursoApelacionCollection;
    }

    public TbReclamosResolucionesExtemporaneas getTbReclamosResolucionesExtemporaneas() {
        return tbReclamosResolucionesExtemporaneas;
    }

    public void setTbReclamosResolucionesExtemporaneas(TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas) {
        this.tbReclamosResolucionesExtemporaneas = tbReclamosResolucionesExtemporaneas;
    }   

    @Override
    public String toString() {
        return "TbRecursoApelacion{" + "idCorrRecursoApelacion=" + idCorrRecursoApelacion + ", fechaNotificacion=" + fechaNotificacion + ", fechaMaximaNotificacionResolucion=" + fechaMaximaNotificacionResolucion + ", fechaRecursoApelacion=" + fechaRecursoApelacion + ", numSeguimientoUlt=" + numSeguimientoUlt + ", fechaSeguimientoUlt=" + fechaSeguimientoUlt + ", horaRecursoApelacion=" + horaRecursoApelacion + ", idEstadoApelacionT=" + idEstadoApelacionT + ", numInscripcion=" + numInscripcion + ", idCorrTipoReclamoProblema=" + idCorrTipoReclamoProblema + ", fundamento=" + fundamento + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", dniUsuario=" + dniUsuario + ", flagSolicitudDePuroDerecho=" + flagSolicitudDePuroDerecho + ", flagEsExtemporaneo=" + flagEsExtemporaneo + ", flagTieneActaExtrajudicial=" + flagTieneActaExtrajudicial + ", numDiasExtemporaneo=" + numDiasExtemporaneo + ", idUsuarioEnvioExpedienteSunass=" + idUsuarioEnvioExpedienteSunass + ", nombreUsuarioEnvioExpedienteSunass=" + nombreUsuarioEnvioExpedienteSunass + '}';
    }    
}
