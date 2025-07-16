/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;
import java.io.Serializable;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_reclamos_resoluciones_notificacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findAll", query = "SELECT t FROM TbReclamosResolucionesNotificacion t"),    
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdCorrReclamosResolucionesNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idCorrReclamosResolucionesNotificacion = :idCorrReclamosResolucionesNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdCorrReclamosResolucionesNotificacionRegistro", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idCorrReclamosResolucionesNotificacionRegistro = :idCorrReclamosResolucionesNotificacionRegistro"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByFechaRegistro", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdUsuarioRegistro", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByNombreUsuarioRegistro", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByNumeroVisitaNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.numeroVisitaNotificacion = :numeroVisitaNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByFechaNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.fechaNotificacion = :fechaNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdUsuarioNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idUsuarioNotificacion = :idUsuarioNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByNombreUsuarioNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.nombreUsuarioNotificacion = :nombreUsuarioNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdTipoEntregaNotificacionT", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idTipoEntregaNotificacionT = :idTipoEntregaNotificacionT"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByIdClienteRecepcionNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.idClienteRecepcionNotificacion = :idClienteRecepcionNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByNombreClienteRecepcionNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.nombreClienteRecepcionNotificacion = :nombreClienteRecepcionNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByNumeroCedulaNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.numeroCedulaNotificacion = :numeroCedulaNotificacion"),
    @NamedQuery(name = "TbReclamosResolucionesNotificacion.findByObservacionNotificacion", query = "SELECT t FROM TbReclamosResolucionesNotificacion t WHERE t.observacionNotificacion = :observacionNotificacion")})
public class TbReclamosResolucionesNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamos_resoluciones_notificacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamosResolucionesNotificacion")
    @SequenceGenerator(name="myGeneradorTbReclamosResolucionesNotificacion", sequenceName="se_reclamos_resoluciones_notificacion",allocationSize=1)
    private Long idCorrReclamosResolucionesNotificacion;

    @Basic(optional = false)
    @Column(name = "id_corr_reclamos_resoluciones_notificacion_registro")
    //@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorAuxiliarTbReclamosResolucionesNotificacion")
    //@SequenceGenerator(name="myGeneradorAuxiliarTbReclamosResolucionesNotificacion", sequenceName="se_reclamos_resoluciones_notificacion_registro",allocationSize=1)
    private Long idCorrReclamosResolucionesNotificacionRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "numero_visita_notificacion")
    private int numeroVisitaNotificacion;
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaNotificacion;
    @Column(name = "id_usuario_notificacion")
    private String idUsuarioNotificacion;
    @Column(name = "nombre_usuario_notificacion")
    private String nombreUsuarioNotificacion;
    @Column(name = "id_tipo_entrega_notificacion_t")
    private String idTipoEntregaNotificacionT;
    @Column(name = "id_cliente_recepcion_notificacion")
    private String idClienteRecepcionNotificacion;
    @Column(name = "nombre_cliente_recepcion_notificacion")
    private String nombreClienteRecepcionNotificacion;
    @Column(name = "numero_cedula_notificacion")
    private String numeroCedulaNotificacion;
    @Column(name = "observacion_notificacion")
    private String observacionNotificacion;
    @JoinColumn(name = "id_corr_reclamo_resolucion", referencedColumnName = "id_corr_reclamo_resolucion")
    @ManyToOne(optional = false)
    private TbReclamosResoluciones tbReclamosResoluciones;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @ManyToOne(optional = false)
    private TbNegociacion tbNegociacion;

    public TbReclamosResolucionesNotificacion() {
    }

    public TbReclamosResolucionesNotificacion(Long idCorrReclamosResolucionesNotificacion) {
        this.idCorrReclamosResolucionesNotificacion = idCorrReclamosResolucionesNotificacion;
    }
    
    public Long getIdCorrReclamosResolucionesNotificacion() {
        return idCorrReclamosResolucionesNotificacion;
    }

    public void setIdCorrReclamosResolucionesNotificacion(Long idCorrReclamosResolucionesNotificacion) {
        this.idCorrReclamosResolucionesNotificacion = idCorrReclamosResolucionesNotificacion;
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

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public int getNumeroVisitaNotificacion() {
        return numeroVisitaNotificacion;
    }

    public void setNumeroVisitaNotificacion(int numeroVisitaNotificacion) {
        this.numeroVisitaNotificacion = numeroVisitaNotificacion;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getIdUsuarioNotificacion() {
        return idUsuarioNotificacion;
    }

    public void setIdUsuarioNotificacion(String idUsuarioNotificacion) {
        this.idUsuarioNotificacion = idUsuarioNotificacion;
    }

    public String getNombreUsuarioNotificacion() {
        return nombreUsuarioNotificacion;
    }

    public void setNombreUsuarioNotificacion(String nombreUsuarioNotificacion) {
        this.nombreUsuarioNotificacion = nombreUsuarioNotificacion;
    }

    public String getIdTipoEntregaNotificacionT() {
        return idTipoEntregaNotificacionT;
    }

    public void setIdTipoEntregaNotificacionT(String idTipoEntregaNotificacionT) {
        this.idTipoEntregaNotificacionT = idTipoEntregaNotificacionT;
    }

    public String getIdClienteRecepcionNotificacion() {
        return idClienteRecepcionNotificacion;
    }

    public void setIdClienteRecepcionNotificacion(String idClienteRecepcionNotificacion) {
        this.idClienteRecepcionNotificacion = idClienteRecepcionNotificacion;
    }

    public String getNombreClienteRecepcionNotificacion() {
        return nombreClienteRecepcionNotificacion;
    }

    public void setNombreClienteRecepcionNotificacion(String nombreClienteRecepcionNotificacion) {
        this.nombreClienteRecepcionNotificacion = nombreClienteRecepcionNotificacion;
    }

    public String getNumeroCedulaNotificacion() {
        return numeroCedulaNotificacion;
    }

    public void setNumeroCedulaNotificacion(String numeroCedulaNotificacion) {
        this.numeroCedulaNotificacion = numeroCedulaNotificacion;
    }

    public String getObservacionNotificacion() {
        return observacionNotificacion;
    }

    public void setObservacionNotificacion(String observacionNotificacion) {
        this.observacionNotificacion = observacionNotificacion;
    }

    public TbReclamosResoluciones getTbReclamosResoluciones() {
        return tbReclamosResoluciones;
    }

    public void setTbReclamosResoluciones(TbReclamosResoluciones tbReclamosResoluciones) {
        this.tbReclamosResoluciones = tbReclamosResoluciones;
    }

    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }   

    public Long getIdCorrReclamosResolucionesNotificacionRegistro() {
        return idCorrReclamosResolucionesNotificacionRegistro;
    }

    public void setIdCorrReclamosResolucionesNotificacionRegistro(Long idCorrReclamosResolucionesNotificacionRegistro) {
        this.idCorrReclamosResolucionesNotificacionRegistro = idCorrReclamosResolucionesNotificacionRegistro;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamosResolucionesNotificacion != null ? idCorrReclamosResolucionesNotificacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamosResolucionesNotificacion)) {
            return false;
        }
        TbReclamosResolucionesNotificacion other = (TbReclamosResolucionesNotificacion) object;
        if ((this.idCorrReclamosResolucionesNotificacion == null && other.idCorrReclamosResolucionesNotificacion != null) || (this.idCorrReclamosResolucionesNotificacion != null && !this.idCorrReclamosResolucionesNotificacion.equals(other.idCorrReclamosResolucionesNotificacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades4.TbReclamosResolucionesNotificacion[ idCorrReclamosResolucionesNotificacion=" + idCorrReclamosResolucionesNotificacion + " ]";
    }
    
}
