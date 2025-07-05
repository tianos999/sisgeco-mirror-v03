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
import jakarta.persistence.Transient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_problema")
@NamedQueries({
    @NamedQuery(name = "TbProblema.findAll", query = "SELECT t FROM TbProblema t"),
    @NamedQuery(name = "TbProblema.findByIdCorrTbProblemas", query = "SELECT t FROM TbProblema t WHERE t.idCorrTbProblemas = :idCorrTbProblemas"),
    @NamedQuery(name = "TbProblema.findByIdModalidadProblemaReclamoT", query = "SELECT t FROM TbProblema t WHERE t.idModalidadProblemaReclamoT = :idModalidadProblemaReclamoT"),
    //@NamedQuery(name = "TbProblema.findByNumInscripcion", query = "SELECT t FROM TbProblema t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbProblema.findByFecha", query = "SELECT t FROM TbProblema t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbProblema.findByHora", query = "SELECT t FROM TbProblema t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbProblema.findByDescripcionProblema", query = "SELECT t FROM TbProblema t WHERE t.descripcionProblema = :descripcionProblema"),
    @NamedQuery(name = "TbProblema.findByPlazoAtencion", query = "SELECT t FROM TbProblema t WHERE t.plazoAtencion = :plazoAtencion"),
    @NamedQuery(name = "TbProblema.findByFlagPendiente", query = "SELECT t FROM TbProblema t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbProblema.findByDniUsuarioRecepcion", query = "SELECT t FROM TbProblema t WHERE t.dniUsuarioRecepcion = :dniUsuarioRecepcion"),
    @NamedQuery(name = "TbProblema.findByIdProblemaPrioridadT", query = "SELECT t FROM TbProblema t WHERE t.idProblemaPrioridadT = :idProblemaPrioridadT"),
    @NamedQuery(name = "TbProblema.findByOrdenTrabajoEntre01", query = "SELECT t FROM TbProblema t WHERE t.ordenTrabajoEntre01 = :ordenTrabajoEntre01"),
    @NamedQuery(name = "TbProblema.findByOrdenTrabajoEntre02", query = "SELECT t FROM TbProblema t WHERE t.ordenTrabajoEntre02 = :ordenTrabajoEntre02"),
    @NamedQuery(name = "TbProblema.findByIdEstadoProblemaT", query = "SELECT t FROM TbProblema t WHERE t.idEstadoProblemaT = idEstadoProblemaT")
})
public class TbProblema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_problemas", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProblema")
    @SequenceGenerator(name = "myGeneradorTbProblema", sequenceName = "tb_problema_id_corr_tb_problemas_seq", allocationSize = 1) // APUNTA A LA SECUENCIA DE RECLAMO, SE LE DARA OTRA SECUENCUA
    private Long idCorrTbProblemas;
    @Basic(optional = false)
    @Column(name = "id_modalidad_problema_reclamo_t")
    private String idModalidadProblemaReclamoT;
    /*@Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;*/
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "hora")
    @Temporal(TemporalType.TIME)
    private Date hora;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "descripcion_problema")
    private String descripcionProblema;
    @Basic(optional = false)
    @Column(name = "plazo_atencion")
    private int plazoAtencion;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Basic(optional = false)
    @Column(name = "dni_usuario_recepcion")
    private String dniUsuarioRecepcion;
    @Basic(optional = false)
    @Column(name = "num_seguimiento_ult")
    private int numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Column(name = "id_problema_prioridad_t")
    private String idProblemaPrioridadT;
    @Column(name = "orden_trabajo_entre01")
    private String ordenTrabajoEntre01;
    @Column(name = "orden_trabajo_entre02")
    private String ordenTrabajoEntre02;
    @Column(name = "id_tipo_conocimiento_problema_t")
    private String idTipoConocimientoProblemaT;
    @Column(name = "tipo_conocimiento_problema_otro")    
    private String tipoConocimientoProblemaOtro;
    @Column(name = "id_estado_problema_t")
    private String idEstadoProblemaT;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Column(name = "flag_debe_notificarse_email")
    private Boolean flagDebeNotificarseEmail;
    @Column(name = "fecha_finalizado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinalizado;
    @Column(name = "flag_finalizado_automatico")
    private Boolean flagFinalizadoAutomatico;
    @Transient
    private String mensajeBusquedaProblema;
    @Transient
    private int codigoAccionAtenderProblema; // 1: se procede a registrar la conformidad (para antiguos) 2: se procede a notificar por correo    
    @Column(name = "flag_tiene_queja")
    private Boolean flagTieneQueja;
    @Column(name = "flag_queja_atendida")
    private Boolean flagQuejaAtendida;
    @Column(name = "id_corr_queja")
    private Long idCorrQueja;
    @Column(name = "dni_responsable")
    private String dniResponsable;
    @Column(name = "nombre_responsable")
    private String nombreResponsable;
    @Column(name = "solicitud_no_atendida")
    private Long solicitudNoAtendida;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbSuministro tbSuministro;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbProblema", fetch = FetchType.LAZY)
    private TbProblemaConformidad tbProblemaConformidad;
    @JoinColumn(name = "id_corr_tipo_reclamo_problema", referencedColumnName = "id_corr_tipo_reclamo_problema")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbTipoReclamoProblema tbTipoReclamoProblema;
    @OneToMany(mappedBy = "tbProblema", fetch = FetchType.LAZY)
    private Collection<TbReclamo> tbReclamoCollection;
    @OneToMany(mappedBy = "tbProblema", fetch = FetchType.LAZY)
    private Collection<TbSeguimientoProblema> tbSeguimientoProblemaCollection;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbProblema", fetch = FetchType.LAZY)
    private TbProblemaSolicitante tbProblemaSolicitante;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProblema")
    private Collection<TbOrdenTrabajo> tbOrdenTrabajoCollection;

    public TbProblema() {
    }

    public TbProblema(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public TbProblema(Long idCorrTbProblemas, String idModalidadProblemaReclamoT, TbSuministro tbSuministro, Date fecha, Date hora, int idProvincia, int idDistrito, String descripcionProblema, int plazoAtencion, boolean flagPendiente, String dniUsuarioRecepcion, int numSeguimientoUlt, Date fechaSeguimientoUlt, String idProblemaPrioridadT, String ordenTrabajoEntre01, String ordenTrabajoEntre02, TbProblemaConformidad tbProblemaConformidad, TbTipoReclamoProblema tbTipoReclamoProblema, Collection<TbReclamo> tbReclamoCollection, Collection<TbSeguimientoProblema> tbSeguimientoProblemaCollection, TbProblemaSolicitante tbProblemaSolicitante, Collection<TbOrdenTrabajo> tbOrdenTrabajoCollection) {
        this.idCorrTbProblemas = idCorrTbProblemas;
        this.idModalidadProblemaReclamoT = idModalidadProblemaReclamoT;
        //this.numInscripcion = numInscripcion;
        this.fecha = fecha;
        this.hora = hora;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcionProblema = descripcionProblema;
        this.plazoAtencion = plazoAtencion;
        this.flagPendiente = flagPendiente;
        this.dniUsuarioRecepcion = dniUsuarioRecepcion;
        this.numSeguimientoUlt = numSeguimientoUlt;
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
        this.idProblemaPrioridadT = idProblemaPrioridadT;
        this.ordenTrabajoEntre01 = ordenTrabajoEntre01;
        this.ordenTrabajoEntre02 = ordenTrabajoEntre02;
        this.tbSuministro = tbSuministro;
        this.tbProblemaConformidad = tbProblemaConformidad;
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
        this.tbReclamoCollection = tbReclamoCollection;
        this.tbSeguimientoProblemaCollection = tbSeguimientoProblemaCollection;
        this.tbProblemaSolicitante = tbProblemaSolicitante;
        this.tbOrdenTrabajoCollection = tbOrdenTrabajoCollection;
    }

    

    public Long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public String getIdModalidadProblemaReclamoT() {
        return idModalidadProblemaReclamoT;
    }

    public void setIdModalidadProblemaReclamoT(String idModalidadProblemaReclamoT) {
        this.idModalidadProblemaReclamoT = idModalidadProblemaReclamoT;
    }
    /*
    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    */

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }
    
    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public int getPlazoAtencion() {
        return plazoAtencion;
    }

    public void setPlazoAtencion(int plazoAtencion) {
        this.plazoAtencion = plazoAtencion;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public String getDniUsuarioRecepcion() {
        return dniUsuarioRecepcion;
    }

    public void setDniUsuarioRecepcion(String dniUsuarioRecepcion) {
        this.dniUsuarioRecepcion = dniUsuarioRecepcion;
    }

    public TbProblemaConformidad getTbProblemaConformidad() {
        return tbProblemaConformidad;
    }

    public void setTbProblemaConformidad(TbProblemaConformidad tbProblemaConformidad) {
        this.tbProblemaConformidad = tbProblemaConformidad;
    }

    public TbTipoReclamoProblema getTbTipoReclamoProblema() {
        return tbTipoReclamoProblema;
    }

    public void setTbTipoReclamoProblema(TbTipoReclamoProblema tbTipoReclamoProblema) {
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
    }

    public Collection<TbReclamo> getTbReclamoCollection() {
        return tbReclamoCollection;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdProblemaPrioridadT() {
        return idProblemaPrioridadT;
    }

    public void setIdProblemaPrioridadT(String idProblemaPrioridadT) {
        this.idProblemaPrioridadT = idProblemaPrioridadT;
    }

    public String getOrdenTrabajoEntre01() {
        return ordenTrabajoEntre01;
    }

    public void setOrdenTrabajoEntre01(String ordenTrabajoEntre01) {
        this.ordenTrabajoEntre01 = ordenTrabajoEntre01;
    }

    public String getOrdenTrabajoEntre02() {
        return ordenTrabajoEntre02;
    }

    public void setOrdenTrabajoEntre02(String ordenTrabajoEntre02) {
        this.ordenTrabajoEntre02 = ordenTrabajoEntre02;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public void setTbReclamoCollection(Collection<TbReclamo> tbReclamoCollection) {
        this.tbReclamoCollection = tbReclamoCollection;
    }

    public Collection<TbSeguimientoProblema> getTbSeguimientoProblemaCollection() {
        return tbSeguimientoProblemaCollection;
    }

    public void setTbSeguimientoProblemaCollection(Collection<TbSeguimientoProblema> tbSeguimientoProblemaCollection) {
        this.tbSeguimientoProblemaCollection = tbSeguimientoProblemaCollection;
    }

    public TbProblemaSolicitante getTbProblemaSolicitante() {
        return tbProblemaSolicitante;
    }

    public void setTbProblemaSolicitante(TbProblemaSolicitante tbProblemaSolicitante) {
        this.tbProblemaSolicitante = tbProblemaSolicitante;
    }

    public Collection<TbOrdenTrabajo> getTbOrdenTrabajoCollection() {
        return tbOrdenTrabajoCollection;
    }

    public void setTbOrdenTrabajoCollection(Collection<TbOrdenTrabajo> tbOrdenTrabajoCollection) {
        this.tbOrdenTrabajoCollection = tbOrdenTrabajoCollection;
    }

    public String getIdTipoConocimientoProblemaT() {
        return idTipoConocimientoProblemaT;
    }

    public void setIdTipoConocimientoProblemaT(String idTipoConocimientoProblemaT) {
        this.idTipoConocimientoProblemaT = idTipoConocimientoProblemaT;
    }

    public String getTipoConocimientoProblemaOtro() {
        return tipoConocimientoProblemaOtro;
    }

    public void setTipoConocimientoProblemaOtro(String tipoConocimientoProblemaOtro) {
        this.tipoConocimientoProblemaOtro = tipoConocimientoProblemaOtro;
    }

    public String getIdEstadoProblemaT() {
        return idEstadoProblemaT;
    }

    public void setIdEstadoProblemaT(String idEstadoProblemaT) {
        this.idEstadoProblemaT = idEstadoProblemaT;
    }

    public int getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(int idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }
    
    public Boolean getFlagDebeNotificarseEmail() {
        return flagDebeNotificarseEmail;
    }

    public void setFlagDebeNotificarseEmail(Boolean flagDebeNotificarseEmail) {
        this.flagDebeNotificarseEmail = flagDebeNotificarseEmail;
    }

    public Date getFechaFinalizado() {
        return fechaFinalizado;
    }

    public void setFechaFinalizado(Date fechaFinalizado) {
        this.fechaFinalizado = fechaFinalizado;
    }

    public Boolean getFlagFinalizadoAutomatico() {
        return flagFinalizadoAutomatico;
    }

    public void setFlagFinalizadoAutomatico(Boolean flagFinalizadoAutomatico) {
        this.flagFinalizadoAutomatico = flagFinalizadoAutomatico;
    }
    
    public String getMensajeBusquedaProblema() {
        return mensajeBusquedaProblema;
    }

    public void setMensajeBusquedaProblema(String mensajeBusquedaProblema) {
        this.mensajeBusquedaProblema = mensajeBusquedaProblema;
    }

    public int getCodigoAccionAtenderProblema() {
        return codigoAccionAtenderProblema;
    }

    public void setCodigoAccionAtenderProblema(int codigoAccionAtenderProblema) {
        this.codigoAccionAtenderProblema = codigoAccionAtenderProblema;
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

    public String getDniResponsable() {
        return dniResponsable;
    }

    public void setDniResponsable(String dniResponsable) {
        this.dniResponsable = dniResponsable;
    }

    public String getNombreResponsable() {
        return nombreResponsable;
    }

    public void setNombreResponsable(String nombreResponsable) {
        this.nombreResponsable = nombreResponsable;
    }

    public Long getSolicitudNoAtendida() {
        return solicitudNoAtendida;
    }

    public void setSolicitudNoAtendida(Long solicitudNoAtendida) {
        this.solicitudNoAtendida = solicitudNoAtendida;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbProblemas != null ? idCorrTbProblemas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblema)) {
            return false;
        }
        TbProblema other = (TbProblema) object;
        if ((this.idCorrTbProblemas == null && other.idCorrTbProblemas != null) || (this.idCorrTbProblemas != null && !this.idCorrTbProblemas.equals(other.idCorrTbProblemas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProblema[ idCorrTbProblemas=" + idCorrTbProblemas + " ]";
    }
}
