/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import otass.entity.TbProyectoOtassPadronDetalle;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_detalle_visita")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findAll", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByIdPadronDetalleVisita", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.idPadronDetalleVisita = :idPadronDetalleVisita"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByIdPersona", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.idPersona = :idPersona"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByNombreCompleto", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.nombreCompleto = :nombreCompleto"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByNumInscripcion", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByFechaVisita", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.fechaVisita = :fechaVisita"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByNumVisita", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.numVisita = :numVisita"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByLongitud", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.longitud = :longitud"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisita.findByLatitud", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisita t WHERE t.latitud = :latitud")})
public class TbProyectoOtassPadronDetalleVisita implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron_detalle_visita")
    private Long idPadronDetalleVisita;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_persona")
    private String idPersona;
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "id_persona_gasfitero")
    private String idPersonaGasfitero;    
    @Column(name = "id_estado_visita_t")
    private Integer idEstadoVisitaT;   
    @Column(name = "des_estado_visita_t")
    private String desEstadoVisitaT;   
    @Column(name = "id_accion_sugerida_realizar_t")
    private Integer idAccionSugeridaRealizarT;   
    @Column(name = "des_accion_sugerida_realizar_t")
    private String desAccionSugeridaRealizarT;   
    @Column(name = "id_respuesta_suministro_tiene_agua_t")
    private Integer idRespuestaSuministroTieneAguaT;   
    @Column(name = "des_respuesta_suministro_tiene_agua_t")
    private String desRespuestaSuministroTieneAguaT;   
    @Basic(optional = false)
    @Column(name = "fecha_visita")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaVisita;
//    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "des_actividad")
    private String desActividad;
    @Column(name = "lectura")
    private Integer lectura;
    @Column(name = "num_notificacion")
    private String numNotificacion;
    @Column(name = "num_compromiso_pago")
    private Long numCompromisoPago;
    @Column(name = "num_papeleta")
    private Long numPapeleta;
    @Column(name = "id_tipo_documento_responsable_predio_t")
    private String idTipoDocumentoResponsablePredioT;
    @Column(name = "num_documento_responsable_predio")
    private String numDocumentoResponsablePredio;
    @Column(name = "nombre_completo_responsable_predio")
    private String nombreCompletoResponsablePredio;
    @Column(name = "num_celular_responsable_predio")
    private String numCelularResponsablePredio;
    @Column(name = "email_responsable_predio")
    private String emailResponsablePredio;
    @Column(name = "flag_uso_qr")
    private Boolean flagUsoQr;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = true)
    @Column(name = "num_visita")
    private short numVisita;
    @Column(name = "longitud")
    private String longitud;
    @Column(name = "latitud")
    private String latitud;    
//    @Type(type = "geometry")
//    @Column(name = "geom")
//    private Geometry  geom;
    @Column(name = "urls")
    private String urls;         
    @Column(name = "num_documentos_adjuntos")
    private Integer numDocumentosAdjuntos;            
    @Column(name = "id_situacion_conagua_t_momento_visita")
    private String idSituacionConaguaTMomentoVisita;    
    @Column(name = "des_situacion_conagua_t_momento_visita")
    private String desSituacionConaguaTMomentoVisita; 
    @Column(name = "num_meses_deuda_momento_visita")
    private Integer numMesesDeudaMomentoVisita;
    @Column(name = "monto_deuda_momento_visita")
    private BigDecimal montoDeudaMomentoVisita;    
    @Column(name = "saldo_cta_cte_momento_visita")
    private BigDecimal saldoCtaCteMomentoVisita;     
    @Column(name = "flag_anulado")
    private Boolean flagAnulado;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_persona_anulacion")
    private String idPersonaAnulacion;
    @Column(name = "fecha_edicion_ultima")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEdicionUltima;
    @Column(name = "id_persona_edicion_ultima")
    private String idPersonaEdicionUltima;    
    @Column(name = "num_ediciones")
    private Integer numEdiciones;    
    @JoinColumn(name = "id_padron_detalle", referencedColumnName = "id_padron_detalle")
    @ManyToOne(optional = true)  
    private TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle;
    @JoinColumn(name = "id_actividad", referencedColumnName = "id_actividad")
    @ManyToOne(optional = false)    
    private TbProyectoOtassActividad tbProyectoOtassActividad;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)  
    private TbProyectoOtass tbProyectoOtass;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)  
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPadronDetalleVisita")
    private Collection<TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos> tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection;

    public TbProyectoOtassPadronDetalleVisita() {
    }

    public TbProyectoOtassPadronDetalleVisita(Long idPadronDetalleVisita) {
        this.idPadronDetalleVisita = idPadronDetalleVisita;
    }
    
    public Long getIdPadronDetalleVisita() {
        return idPadronDetalleVisita;
    }

    public void setIdPadronDetalleVisita(Long idPadronDetalleVisita) {
        this.idPadronDetalleVisita = idPadronDetalleVisita;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Integer getIdEstadoVisitaT() {
        return idEstadoVisitaT;
    }

    public void setIdEstadoVisitaT(Integer idEstadoVisitaT) {
        this.idEstadoVisitaT = idEstadoVisitaT;
    }

    public String getDesEstadoVisitaT() {
        return desEstadoVisitaT;
    }

    public void setDesEstadoVisitaT(String desEstadoVisitaT) {
        this.desEstadoVisitaT = desEstadoVisitaT;
    }

    public Integer getIdAccionSugeridaRealizarT() {
        return idAccionSugeridaRealizarT;
    }

    public void setIdAccionSugeridaRealizarT(Integer idAccionSugeridaRealizarT) {
        this.idAccionSugeridaRealizarT = idAccionSugeridaRealizarT;
    }

    public String getDesAccionSugeridaRealizarT() {
        return desAccionSugeridaRealizarT;
    }

    public void setDesAccionSugeridaRealizarT(String desAccionSugeridaRealizarT) {
        this.desAccionSugeridaRealizarT = desAccionSugeridaRealizarT;
    }

    public Integer getIdRespuestaSuministroTieneAguaT() {
        return idRespuestaSuministroTieneAguaT;
    }

    public void setIdRespuestaSuministroTieneAguaT(Integer idRespuestaSuministroTieneAguaT) {
        this.idRespuestaSuministroTieneAguaT = idRespuestaSuministroTieneAguaT;
    }

    public String getDesRespuestaSuministroTieneAguaT() {
        return desRespuestaSuministroTieneAguaT;
    }

    public void setDesRespuestaSuministroTieneAguaT(String desRespuestaSuministroTieneAguaT) {
        this.desRespuestaSuministroTieneAguaT = desRespuestaSuministroTieneAguaT;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }
    
    public String getDesActividad() {
        return desActividad;
    }
    public void setDesActividad(String desActividad) {    
        this.desActividad = desActividad;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }

    public String getNumNotificacion() {
        return numNotificacion;
    }

    public void setNumNotificacion(String numNotificacion) {
        this.numNotificacion = numNotificacion;
    }

    public Long getNumCompromisoPago() {
        return numCompromisoPago;
    }

    public void setNumCompromisoPago(Long numCompromisoPago) {
        this.numCompromisoPago = numCompromisoPago;
    }

    public Long getNumPapeleta() {
        return numPapeleta;
    }

    public void setNumPapeleta(Long numPapeleta) {
        this.numPapeleta = numPapeleta;
    }

    public String getIdTipoDocumentoResponsablePredioT() {
        return idTipoDocumentoResponsablePredioT;
    }

    public void setIdTipoDocumentoResponsablePredioT(String idTipoDocumentoResponsablePredioT) {
        this.idTipoDocumentoResponsablePredioT = idTipoDocumentoResponsablePredioT;
    }

    public String getNumDocumentoResponsablePredio() {
        return numDocumentoResponsablePredio;
    }

    public void setNumDocumentoResponsablePredio(String numDocumentoResponsablePredio) {
        this.numDocumentoResponsablePredio = numDocumentoResponsablePredio;
    }
    
    public String getNombreCompletoResponsablePredio() {
        return nombreCompletoResponsablePredio;
    }

    public void setNombreCompletoResponsablePredio(String nombreCompletoResponsablePredio) {
        this.nombreCompletoResponsablePredio = nombreCompletoResponsablePredio;
    }
    
    public String getNumCelularResponsablePredio() {
        return numCelularResponsablePredio;
    }

    public void setNumCelularResponsablePredio(String numCelularResponsablePredio) {
        this.numCelularResponsablePredio = numCelularResponsablePredio;
    }

    public String getEmailResponsablePredio() {
        return emailResponsablePredio;
    }

    public void setEmailResponsablePredio(String emailResponsablePredio) {
        this.emailResponsablePredio = emailResponsablePredio;
    }
    
    
    public Boolean getFlagUsoQr() {
        return flagUsoQr;
    }

    public void setFlagUsoQr(Boolean flagUsoQr) {
        this.flagUsoQr = flagUsoQr;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public Date getFechaVisita() {
        return fechaVisita;
    }

    public void setFechaVisita(Date fechaVisita) {
        this.fechaVisita = fechaVisita;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public short getNumVisita() {
        return numVisita;
    }

    public void setNumVisita(short numVisita) {
        this.numVisita = numVisita;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getUrls() {
        return urls;
    }

    public void setUrls(String urls) {
        this.urls = urls;
    }

    public String getIdSituacionConaguaTMomentoVisita() {
        return idSituacionConaguaTMomentoVisita;
    }

    public void setIdSituacionConaguaTMomentoVisita(String idSituacionConaguaTMomentoVisita) {
        this.idSituacionConaguaTMomentoVisita = idSituacionConaguaTMomentoVisita;
    }

    public String getDesSituacionConaguaTMomentoVisita() {
        return desSituacionConaguaTMomentoVisita;
    }

    public void setDesSituacionConaguaTMomentoVisita(String desSituacionConaguaTMomentoVisita) {
        this.desSituacionConaguaTMomentoVisita = desSituacionConaguaTMomentoVisita;
    }
    
    public Integer getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(Integer numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public Boolean getFlagAnulado() {
        return flagAnulado;
    }

    public void setFlagAnulado(Boolean flagAnulado) {
        this.flagAnulado = flagAnulado;
    }
       
    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdPersonaAnulacion() {
        return idPersonaAnulacion;
    }

    public void setIdPersonaAnulacion(String idPersonaAnulacion) {
        this.idPersonaAnulacion = idPersonaAnulacion;
    }

    public Date getFechaEdicionUltima() {
        return fechaEdicionUltima;
    }

    public void setFechaEdicionUltima(Date fechaEdicionUltima) {
        this.fechaEdicionUltima = fechaEdicionUltima;
    }

    public String getIdPersonaEdicionUltima() {
        return idPersonaEdicionUltima;
    }

    public void setIdPersonaEdicionUltima(String idPersonaEdicionUltima) {
        this.idPersonaEdicionUltima = idPersonaEdicionUltima;
    }

    public Integer getNumEdiciones() {
        return numEdiciones;
    }

    public void setNumEdiciones(Integer numEdiciones) {
        this.numEdiciones = numEdiciones;
    }
    
    public String getIdPersonaGasfitero() {
        return idPersonaGasfitero;
    }

    public void setIdPersonaGasfitero(String idPersonaGasfitero) {
        this.idPersonaGasfitero = idPersonaGasfitero;
    }
    
    public Integer getNumMesesDeudaMomentoVisita() {
        return numMesesDeudaMomentoVisita;
    }

    public void setNumMesesDeudaMomentoVisita(Integer numMesesDeudaMomentoVisita) {
        this.numMesesDeudaMomentoVisita = numMesesDeudaMomentoVisita;
    }

    public BigDecimal getMontoDeudaMomentoVisita() {
        return montoDeudaMomentoVisita;
    }

    public void setMontoDeudaMomentoVisita(BigDecimal montoDeudaMomentoVisita) {
        this.montoDeudaMomentoVisita = montoDeudaMomentoVisita;
    }

    public BigDecimal getSaldoCtaCteMomentoVisita() {
        return saldoCtaCteMomentoVisita;
    }

    public void setSaldoCtaCteMomentoVisita(BigDecimal saldoCtaCteMomentoVisita) {
        this.saldoCtaCteMomentoVisita = saldoCtaCteMomentoVisita;
    }
    
//    public Geometry getGeom() {
//        return geom;
//    }
//
//    public void setGeom(Geometry geom) {
//        this.geom = geom;
//    }
    
    public TbProyectoOtassPadronDetalle getTbProyectoOtassPadronDetalle() {
        return tbProyectoOtassPadronDetalle;
    }

    public void setTbProyectoOtassPadronDetalle(TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle) {
        this.tbProyectoOtassPadronDetalle = tbProyectoOtassPadronDetalle;
    }

    public TbProyectoOtassActividad getTbProyectoOtassActividad() {
        return tbProyectoOtassActividad;
    }

    public void setTbProyectoOtassActividad(TbProyectoOtassActividad tbProyectoOtassActividad) {
        this.tbProyectoOtassActividad = tbProyectoOtassActividad;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    public Collection<TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos> getTbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection() {
        return tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection;
    }

    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }
    
    public void setTbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection(Collection<TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos> tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection) {
        this.tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection = tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection;
    }
        
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronDetalleVisita != null ? idPadronDetalleVisita.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronDetalleVisita)) {
            return false;
        }
        TbProyectoOtassPadronDetalleVisita other = (TbProyectoOtassPadronDetalleVisita) object;
        if ((this.idPadronDetalleVisita == null && other.idPadronDetalleVisita != null) || (this.idPadronDetalleVisita != null && !this.idPadronDetalleVisita.equals(other.idPadronDetalleVisita))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPadronDetalleVisita{" + "idPadronDetalleVisita=" + idPadronDetalleVisita + ", numInscripcion=" + numInscripcion + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + 
                ", idPersona=" + idPersona + ", nombreCompleto=" + nombreCompleto + ", idEstadoVisitaT=" + idEstadoVisitaT + ", desEstadoVisitaT=" + desEstadoVisitaT + ", fechaVisita=" + fechaVisita + ", fechaRegistro=" + 
                fechaRegistro + ", desActividad=" + desActividad + ", lectura=" + lectura + ", numNotificacion=" + numNotificacion + ", numCompromisoPago=" + numCompromisoPago + ", numPapeleta=" + numPapeleta + 
                ", idTipoDocumentoResponsablePredioT=" + idTipoDocumentoResponsablePredioT + ", numDocumentoResponsablePredio=" + numDocumentoResponsablePredio +
                ", nombreCompletoResponsablePredio=" + nombreCompletoResponsablePredio + ", numCelularResponsablePredio=" + numCelularResponsablePredio + ", emailResponsablePredio=" + emailResponsablePredio +
                ", flagUsoQr=" + flagUsoQr + ", observacion=" + observacion + ", numVisita=" + numVisita + ", longitud=" + longitud + ", latitud=" + latitud + ", urls=" + urls + ", numDocumentosAdjuntos=" + 
                numDocumentosAdjuntos + ", idSituacionConaguaTMomentoVisita=" + idSituacionConaguaTMomentoVisita + ", desSituacionConaguaTMomentoVisita=" + desSituacionConaguaTMomentoVisita + 
                ", numMesesDeudaMomentoVisita=" + numMesesDeudaMomentoVisita + ", montoDeudaMomentoVisita=" + montoDeudaMomentoVisita + ", saldoCtaCteMomentoVisita=" + saldoCtaCteMomentoVisita + ", flagAnulado=" + 
                flagAnulado + ", fechaAnulacion=" + fechaAnulacion + ", idPersonaAnulacion=" + idPersonaAnulacion + ", idPersonaGasfitero=" + idPersonaGasfitero + 
                ", fechaEdicionUltima=" + fechaEdicionUltima + ", idPersonaEdicionUltima=" + idPersonaEdicionUltima + ", numEdiciones=" + numEdiciones + "}";
    }
    
}
