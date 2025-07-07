package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_usuario_potencial_asignacion_plazos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findAll", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByIdCorrUsuarioPotencialAsignacionPlazos", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.idCorrUsuarioPotencialAsignacionPlazos = :idCorrUsuarioPotencialAsignacionPlazos")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByIdCorrUsuarioPotencialUnd", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.idCorrUsuarioPotencialUnd = :idCorrUsuarioPotencialUnd")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByIdTipoControlT", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.idTipoControlT = :idTipoControlT")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByNumCarta", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.numCarta = :numCarta")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByArchivoCarta", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.archivoCarta = :archivoCarta")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByFechaNotificacion", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.fechaNotificacion = :fechaNotificacion")
    ,
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByFechaPlazoMaximoNotificacion", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.fechaPlazoMaximoNotificacion = :fechaPlazoMaximoNotificacion")
   ,@NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByFlagEntregoDocumentos", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.flagEntregoDocumentos = :flagEntregoDocumentos"),
    @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByIdEstadoSituacionalT", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.idEstadoSituacionalT = :idEstadoSituacionalT"),
     @NamedQuery(name = "TbUsuarioPotencialAsignacionPlazos.findByIdUndTipoControl", query = "SELECT t FROM TbUsuarioPotencialAsignacionPlazos t WHERE t.idCorrUsuarioPotencialUnd = :idCorrUsuarioPotencialUnd and t.idTipoControlT = :idTipoControlT order by t.idCorrUsuarioPotencialAsignacionPlazos desc")
})

public class TbUsuarioPotencialAsignacionPlazos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_usuario_potencial_asignacion_plazos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbUsuarioPotencialAsignacionPlazos")
    @SequenceGenerator(name = "myGeneradorTbUsuarioPotencialAsignacionPlazos", sequenceName = "tb_usuario_potencial_ampliacion_plazos_id_corr_usuario_potencia", allocationSize = 1)
    private long idCorrUsuarioPotencialAsignacionPlazos;
    @Column(name = "id_corr_usuario_potencial_und")
    private long idCorrUsuarioPotencialUnd;
    @Basic(optional = false)
    @Column(name = "id_tipo_control_t")
    private String idTipoControlT;
    @Column(name = "num_carta")
    private String numCarta;
    @Column(name = "archivo_carta")
    private String archivoCarta;
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNotificacion;
    @Column(name = "fecha_plazo_maximo_notificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaPlazoMaximoNotificacion;
    @Column(name = "flag_entrego_documentos")
    private Boolean flagEntregoDocumentos;
    @Column(name = "id_estado_situacional_t")
    private String idEstadoSituacionalT;
    @Column(name = "documento_adjunto")
    private String documentoAdjunto;
    @Column(name = "acta_documento_adjunto")
    private String actaDocumentoAdjunto;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    //ampliacion
    @Column(name = "flag_ampliacion_plazo")
    private Boolean flagAmpliacionPlazo;
    @Column(name = "fecha_ampliacion")
    @Temporal(TemporalType.DATE)
    private Date fechaAmpliacion;
    @Column(name = "observacion_ampliacion")
    private String observacionAmpliacion;
    @Column(name = "fecha_registro_ampliacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroAmpliacion;
    @Column(name = "id_usuario_registro_ampliacion")
    private String idUsuarioRegistroAmpliacion;

    public TbUsuarioPotencialAsignacionPlazos() {
    }

    public long getIdCorrUsuarioPotencialAsignacionPlazos() {
        return idCorrUsuarioPotencialAsignacionPlazos;
    }

    public void setIdCorrUsuarioPotencialAsignacionPlazos(long idCorrUsuarioPotencialAsignacionPlazos) {
        this.idCorrUsuarioPotencialAsignacionPlazos = idCorrUsuarioPotencialAsignacionPlazos;
    }

    public String getIdTipoControlT() {
        return idTipoControlT;
    }

    public void setIdTipoControlT(String idTipoControlT) {
        this.idTipoControlT = idTipoControlT;
    }

    public String getNumCarta() {
        return numCarta;
    }

    public void setNumCarta(String numCarta) {
        this.numCarta = numCarta;
    }

    public String getArchivoCarta() {
        return archivoCarta;
    }

    public void setArchivoCarta(String archivoCarta) {
        this.archivoCarta = archivoCarta;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public Date getFechaPlazoMaximoNotificacion() {
        return fechaPlazoMaximoNotificacion;
    }

    public void setFechaPlazoMaximoNotificacion(Date fechaPlazoMaximoNotificacion) {
        this.fechaPlazoMaximoNotificacion = fechaPlazoMaximoNotificacion;
    }

    public Boolean getFlagEntregoDocumentos() {
        return flagEntregoDocumentos;
    }

    public void setFlagEntregoDocumentos(Boolean flagEntregoDocumentos) {
        this.flagEntregoDocumentos = flagEntregoDocumentos;
    }

    public String getIdEstadoSituacionalT() {
        return idEstadoSituacionalT;
    }

    public void setIdEstadoSituacionalT(String idEstadoSituacionalT) {
        this.idEstadoSituacionalT = idEstadoSituacionalT;
    }

    public long getIdCorrUsuarioPotencialUnd() {
        return idCorrUsuarioPotencialUnd;
    }

    public void setIdCorrUsuarioPotencialUnd(long idCorrUsuarioPotencialUnd) {
        this.idCorrUsuarioPotencialUnd = idCorrUsuarioPotencialUnd;
    }

    public String getDocumentoAdjunto() {
        return documentoAdjunto;
    }

    public void setDocumentoAdjunto(String documentoAdjunto) {
        this.documentoAdjunto = documentoAdjunto;
    }

    public String getActaDocumentoAdjunto() {
        return actaDocumentoAdjunto;
    }

    public void setActaDocumentoAdjunto(String actaDocumentoAdjunto) {
        this.actaDocumentoAdjunto = actaDocumentoAdjunto;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Boolean getFlagAmpliacionPlazo() {
        return flagAmpliacionPlazo;
    }

    public void setFlagAmpliacionPlazo(Boolean flagAmpliacionPlazo) {
        this.flagAmpliacionPlazo = flagAmpliacionPlazo;
    }

    public Date getFechaAmpliacion() {
        return fechaAmpliacion;
    }

    public void setFechaAmpliacion(Date fechaAmpliacion) {
        this.fechaAmpliacion = fechaAmpliacion;
    }

    public String getObservacionAmpliacion() {
        return observacionAmpliacion;
    }

    public void setObservacionAmpliacion(String observacionAmpliacion) {
        this.observacionAmpliacion = observacionAmpliacion;
    }

    public Date getFechaRegistroAmpliacion() {
        return fechaRegistroAmpliacion;
    }

    public void setFechaRegistroAmpliacion(Date fechaRegistroAmpliacion) {
        this.fechaRegistroAmpliacion = fechaRegistroAmpliacion;
    }

    public String getIdUsuarioRegistroAmpliacion() {
        return idUsuarioRegistroAmpliacion;
    }

    public void setIdUsuarioRegistroAmpliacion(String idUsuarioRegistroAmpliacion) {
        this.idUsuarioRegistroAmpliacion = idUsuarioRegistroAmpliacion;
    }

}
