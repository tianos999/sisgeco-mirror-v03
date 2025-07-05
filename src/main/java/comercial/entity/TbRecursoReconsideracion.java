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

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_recurso_reconsideracion")
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracion.findAll", query = "SELECT t FROM TbRecursoReconsideracion t"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByIdCorrRecursoReconsideracion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.idCorrRecursoReconsideracion = :idCorrRecursoReconsideracion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByNumInscripcion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFechaNotificacion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.fechaNotificacion = :fechaNotificacion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFundamento", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.fundamento = :fundamento"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFlagUsuarioSolicitaContrastacion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.flagUsuarioSolicitaContrastacion = :flagUsuarioSolicitaContrastacion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFechaMaximaNotificacionResolucion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.fechaMaximaNotificacionResolucion = :fechaMaximaNotificacionResolucion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByIdProvincia", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByIdDistrito", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByDniUsuario", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFechaRecursoReconsideracion", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.fechaRecursoReconsideracion = :fechaRecursoReconsideracion"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFlagSolicitudDePuroDerecho", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.flagSolicitudDePuroDerecho = :flagSolicitudDePuroDerecho"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByFlagEsExtemporaneo", query = "SELECT t FROM TbRecursoReconsideracion t WHERE t.flagEsExtemporaneo = :flagEsExtemporaneo"),
    @NamedQuery(name = "TbRecursoReconsideracion.findByNumDiasExtemporaneo", query = "SELECT t FROM TbRecursoApelacion t WHERE t.numDiasExtemporaneo = :numDiasExtemporaneo")})
public class TbRecursoReconsideracion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_reconsideracion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecursoReconsideracionPruebas")
    @SequenceGenerator(name = "myGeneradorTbRecursoReconsideracionPruebas", sequenceName = "tb_recurso_reconsideracion_id_corr_recurso_reconsideracion_seq", allocationSize = 1)
    private Long idCorrRecursoReconsideracion;
    @Basic(optional = true)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNotificacion;
    @Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private long idCorrTipoReclamoProblema;
    @Basic(optional = false)
    @Column(name = "fundamento")
    private String fundamento;
    @Column(name = "flag_usuario_solicita_contrastacion")
    private Boolean flagUsuarioSolicitaContrastacion;
    @Basic(optional = false)
    @Column(name = "fecha_maxima_notificacion_resolucion")
    @Temporal(TemporalType.DATE)
    private Date fechaMaximaNotificacionResolucion;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_recurso_reconsideracion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecursoReconsideracion;
    @Column(name = "num_seguimiento_ult")
    private Integer numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "id_estado_reconsideracion_t")
    private String idEstadoReconsideracionT;
    @Column(name = "flag_usuario_solicita_inspeccion")
    private Boolean flagUsuarioSolicitaInspeccion;
    @Column(name = "numero_notificacion_inspeccion")
    private BigInteger numeroNotificacionInspeccion;
    @Column(name = "numero_notificacion_audiencia")
    private BigInteger numeroNotificacionAudiencia;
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
    @Basic(optional = false)
    @Column(name = "hora_recurso_reconsideracion")
    @Temporal(TemporalType.TIME)
    private Date horaRecursoReconsideracion;       
    @Column(name = "flag_solicitud_de_puro_derecho")
    private Boolean flagSolicitudDePuroDerecho;  
    @Column(name = "flag_es_extemporaneo")
    private Boolean flagEsExtemporaneo;
    @Column(name = "num_dias_extemporaneo")
    private int numDiasExtemporaneo;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
    @JoinColumn(name = "id_corr_reclamo_resolucion", referencedColumnName = "id_corr_reclamo_resolucion")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamosResoluciones tbReclamosResoluciones;    
    /*
    @JoinColumn(name = "id_corr_tb_reclamos_resoluciones_extemporaneas", referencedColumnName = "id_corr_tb_reclamos_resoluciones_extemporaneas")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas;    
     */
    @OneToMany(mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbReclamoInspeccionInterna> tbReclamoInspeccionInternaCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante;
    @OneToMany(mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbReclamoMedidorPc> tbReclamoMedidorPcCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbRecursoReconsideracionDetalleRecibos> tbRecursoReconsideracionDetalleRecibosCollection;
    @OneToOne(cascade= CascadeType.ALL,mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private TbNegociacion tbNegociacion;    
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @OneToOne(optional = false, fetch = FetchType.EAGER)
    private TbReclamo tbReclamo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbRecursoReconsideracionMesesReclamados> tbRecursoReconsideracionMesesReclamadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbSeguimientoRecursoReconsideracion> tbSeguimientoRecursoRecosideracionCollection;
    @OneToMany(mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbReclamoInspeccionExterna> tbReclamoInspeccionExternaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.LAZY)
    private Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracion", fetch = FetchType.EAGER)
    private TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas;
    //private Collection<TbReclamosResolucionesExtemporaneas> tbReclamosResolucionesExtemporaneasCollection;

    public TbRecursoReconsideracion() {
    }

    public TbRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public TbRecursoReconsideracion(Long idCorrRecursoReconsideracion, Long numInscripcion, Date fechaNotificacion, long idCorrTipoReclamoProblema, String fundamento, Boolean flagUsuarioSolicitaContrastacion, Date fechaMaximaNotificacionResolucion, int idProvincia, int idDistrito, String dniUsuario, Date fechaRecursoReconsideracion, Date fechaSeguimientoUlt, String idEstadoReconsideracionT, Date horaReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
        this.numInscripcion = numInscripcion;
        this.fechaNotificacion = fechaNotificacion;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.fundamento = fundamento;
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
        this.fechaMaximaNotificacionResolucion = fechaMaximaNotificacionResolucion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.dniUsuario = dniUsuario;
        this.fechaRecursoReconsideracion = fechaRecursoReconsideracion;
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
        this.idEstadoReconsideracionT = idEstadoReconsideracionT;
        this.horaRecursoReconsideracion = horaReconsideracion;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public boolean getFlagUsuarioSolicitaContrastacion() {
        return flagUsuarioSolicitaContrastacion;
    }

    public void setFlagUsuarioSolicitaContrastacion(Boolean flagUsuarioSolicitaContrastacion) {
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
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

    public Date getFechaRecursoReconsideracion() {
        return fechaRecursoReconsideracion;
    }

    public void setFechaRecursoReconsideracion(Date fechaRecursoReconsideracion) {
        this.fechaRecursoReconsideracion = fechaRecursoReconsideracion;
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

    public String getIdEstadoReconsideracionT() {
        return idEstadoReconsideracionT;
    }

    public void setIdEstadoReconsideracionT(String idEstadoReconsideracionT) {
        this.idEstadoReconsideracionT = idEstadoReconsideracionT;
    }

    public Boolean getFlagUsuarioSolicitaInspeccion() {
        return flagUsuarioSolicitaInspeccion;
    }

    public void setFlagUsuarioSolicitaInspeccion(Boolean flagUsuarioSolicitaInspeccion) {
        this.flagUsuarioSolicitaInspeccion = flagUsuarioSolicitaInspeccion;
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

    public Date getHoraRecursoReconsideracion() {
        return horaRecursoReconsideracion;
    }

    public Boolean getFlagEsExtemporaneo() {
        return flagEsExtemporaneo;
    }

    public void setFlagEsExtemporaneo(Boolean flagEsExtemporaneo) {
        this.flagEsExtemporaneo = flagEsExtemporaneo;
    }
        
    public TbReclamosResolucionesExtemporaneas getTbReclamosResolucionesExtemporaneas() {
        return tbReclamosResolucionesExtemporaneas;
    }

    public void setTbReclamosResolucionesExtemporaneas(TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas) {
        this.tbReclamosResolucionesExtemporaneas = tbReclamosResolucionesExtemporaneas;
    }
    
    public void setHoraRecursoReconsideracion(Date horaRecursoReconsideracion) {
        this.horaRecursoReconsideracion = horaRecursoReconsideracion;
    }

    public Collection<TbReclamoInspeccionInterna> getTbReclamoInspeccionInternaCollection() {
        return tbReclamoInspeccionInternaCollection;
    }

    public void setTbReclamoInspeccionInternaCollection(Collection<TbReclamoInspeccionInterna> tbReclamoInspeccionInternaCollection) {
        this.tbReclamoInspeccionInternaCollection = tbReclamoInspeccionInternaCollection;
    }

    public TbRecursoReconsideracionSolicitante getTbRecursoReconsideracionSolicitante() {
        return tbRecursoReconsideracionSolicitante;
    }

    public void setTbRecursoReconsideracionSolicitante(TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante) {
        this.tbRecursoReconsideracionSolicitante = tbRecursoReconsideracionSolicitante;
    }

    public Collection<TbReclamoMedidorPc> getTbReclamoMedidorPcCollection() {
        return tbReclamoMedidorPcCollection;
    }

    public void setTbReclamoMedidorPcCollection(Collection<TbReclamoMedidorPc> tbReclamoMedidorPcCollection) {
        this.tbReclamoMedidorPcCollection = tbReclamoMedidorPcCollection;
    }

    public Collection<TbRecursoReconsideracionDetalleRecibos> getTbRecursoReconsideracionDetalleRecibosCollection() {
        return tbRecursoReconsideracionDetalleRecibosCollection;
    }

    public void setTbRecursoReconsideracionDetalleRecibosCollection(Collection<TbRecursoReconsideracionDetalleRecibos> tbRecursoReconsideracionDetalleRecibosCollection) {
        this.tbRecursoReconsideracionDetalleRecibosCollection = tbRecursoReconsideracionDetalleRecibosCollection;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }

    public TbReclamosResoluciones getTbReclamosResoluciones() {
        return tbReclamosResoluciones;
    }

    public void setTbReclamosResoluciones(TbReclamosResoluciones tbReclamosResoluciones) {
        this.tbReclamosResoluciones = tbReclamosResoluciones;
    }

    public Boolean isFlagSolicitudDePuroDerecho() {
        return flagSolicitudDePuroDerecho;
    }

    public void setFlagSolicitudDePuroDerecho(Boolean flagSolicitudDePuroDerecho) {
        this.flagSolicitudDePuroDerecho = flagSolicitudDePuroDerecho;
    }

    public int getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(int numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }
    
    public Collection<TbRecursoReconsideracionMesesReclamados> getTbRecursoReconsideracionMesesReclamadosCollection() {
        return tbRecursoReconsideracionMesesReclamadosCollection;
    }

    public void setTbRecursoReconsideracionMesesReclamadosCollection(Collection<TbRecursoReconsideracionMesesReclamados> tbRecursoReconsideracionMesesReclamadosCollection) {
        this.tbRecursoReconsideracionMesesReclamadosCollection = tbRecursoReconsideracionMesesReclamadosCollection;
    }

    public Collection<TbSeguimientoRecursoReconsideracion> getTbSeguimientoRecursoRecosideracionCollection() {
        return tbSeguimientoRecursoRecosideracionCollection;
    }

    public void setTbSeguimientoRecursoRecosideracionCollection(Collection<TbSeguimientoRecursoReconsideracion> tbSeguimientoRecursoRecosideracionCollection) {
        this.tbSeguimientoRecursoRecosideracionCollection = tbSeguimientoRecursoRecosideracionCollection;
    }

    public Collection<TbReclamoInspeccionExterna> getTbReclamoInspeccionExternaCollection() {
        return tbReclamoInspeccionExternaCollection;
    }

    public void setTbReclamoInspeccionExternaCollection(Collection<TbReclamoInspeccionExterna> tbReclamoInspeccionExternaCollection) {
        this.tbReclamoInspeccionExternaCollection = tbReclamoInspeccionExternaCollection;
    }

    public Collection<TbRecursoReconsideracionPruebas> getTbRecursoReconsideracionPruebasCollection() {
        return tbRecursoReconsideracionPruebasCollection;
    }

    public void setTbRecursoReconsideracionPruebasCollection(Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection) {
        this.tbRecursoReconsideracionPruebasCollection = tbRecursoReconsideracionPruebasCollection;
    }
    /*
    public Collection<TbReclamosResolucionesExtemporaneas> getTbReclamosResolucionesExtemporaneasCollection() {
        return tbReclamosResolucionesExtemporaneasCollection;
    }

    public void setTbReclamosResolucionesExtemporaneasCollection(Collection<TbReclamosResolucionesExtemporaneas> tbReclamosResolucionesExtemporaneasCollection) {
        this.tbReclamosResolucionesExtemporaneasCollection = tbReclamosResolucionesExtemporaneasCollection;
    }
    */

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoReconsideracion != null ? idCorrRecursoReconsideracion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracion)) {
            return false;
        }
        TbRecursoReconsideracion other = (TbRecursoReconsideracion) object;
        if ((this.idCorrRecursoReconsideracion == null && other.idCorrRecursoReconsideracion != null) || (this.idCorrRecursoReconsideracion != null && !this.idCorrRecursoReconsideracion.equals(other.idCorrRecursoReconsideracion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbRecursoReconsideracion{" + "idCorrRecursoReconsideracion=" + idCorrRecursoReconsideracion + "}";
    }
    
}
