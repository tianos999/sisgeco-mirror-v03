/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_recurso_apelacion_notificacion_respuesta_sunass")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findAll", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByIdCorrNotificacionRespuestaSunass", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.idCorrNotificacionRespuestaSunass = :idCorrNotificacionRespuestaSunass"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByNumNotificacionRespuestaSunass", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.numNotificacionRespuestaSunass = :numNotificacionRespuestaSunass"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByIdTipoAsuntoNotificacionRespuestaSunassT", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.idTipoAsuntoNotificacionRespuestaSunassT = :idTipoAsuntoNotificacionRespuestaSunassT"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByDesTipoAsuntoNotificacionRespuestaSunassT", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.desTipoAsuntoNotificacionRespuestaSunassT = :desTipoAsuntoNotificacionRespuestaSunassT"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByNumDocumentoNotificacionRespuestaSunass", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.numDocumentoNotificacionRespuestaSunass = :numDocumentoNotificacionRespuestaSunass"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByFechaRegistroNotificacionRespuestaSunass", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.fechaRegistroNotificacionRespuestaSunass = :fechaRegistroNotificacionRespuestaSunass"),
    @NamedQuery(name = "TbRecursoApelacionNotificacionRespuestaSunass.findByUrlDocumentoNotificacionRespuestaSunass", query = "SELECT t FROM TbRecursoApelacionNotificacionRespuestaSunass t WHERE t.urlDocumentoNotificacionRespuestaSunass = :urlDocumentoNotificacionRespuestaSunass")})
public class TbRecursoApelacionNotificacionRespuestaSunass implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_notificacion_respuesta_sunass")
    private Long idCorrNotificacionRespuestaSunass;
    @Column(name = "num_notificacion_respuesta_sunass")
    private Integer numNotificacionRespuestaSunass;
    @Column(name = "id_tipo_asunto_notificacion_respuesta_sunass_t")
    private String idTipoAsuntoNotificacionRespuestaSunassT;
    @Column(name = "des_tipo_asunto_notificacion_respuesta_sunass_t")
    private String desTipoAsuntoNotificacionRespuestaSunassT;
    @Column(name = "num_documento_notificacion_respuesta_sunass")
    private String numDocumentoNotificacionRespuestaSunass;
    @Column(name = "fecha_registro_notificacion_respuesta_sunass")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroNotificacionRespuestaSunass;
    @Column(name = "id_usuario_registro_notificacion_respuesta_sunass")
    private String idUsuarioRegistroNotificacionRespuestaSunass;
    @Column(name = "nombre_usuario_registro_notificacion_respuesta_sunass")
    private String nombreUsuarioRegistroNotificacionRespuestaSunass;
    @Column(name = "url_documento_notificacion_respuesta_sunass")
    private String urlDocumentoNotificacionRespuestaSunass;
    @OneToMany(mappedBy = "tbRecursoApelacionNotificacionRespuestaSunass")
    private Collection<TbRecursoApelacion> tbRecursoApelacionCollection;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @ManyToOne
    private TbRecursoApelacion tbRecursoApelacion;

    public TbRecursoApelacionNotificacionRespuestaSunass() {
    }

    public TbRecursoApelacionNotificacionRespuestaSunass(Long idCorrNotificacionRespuestaSunass) {
        this.idCorrNotificacionRespuestaSunass = idCorrNotificacionRespuestaSunass;
    }

    public Long getIdCorrNotificacionRespuestaSunass() {
        return idCorrNotificacionRespuestaSunass;
    }

    public void setIdCorrNotificacionRespuestaSunass(Long idCorrNotificacionRespuestaSunass) {
        this.idCorrNotificacionRespuestaSunass = idCorrNotificacionRespuestaSunass;
    }

    public Integer getNumNotificacionRespuestaSunass() {
        return numNotificacionRespuestaSunass;
    }

    public void setNumNotificacionRespuestaSunass(Integer numNotificacionRespuestaSunass) {
        this.numNotificacionRespuestaSunass = numNotificacionRespuestaSunass;
    }

    public String getIdTipoAsuntoNotificacionRespuestaSunassT() {
        return idTipoAsuntoNotificacionRespuestaSunassT;
    }

    public void setIdTipoAsuntoNotificacionRespuestaSunassT(String idTipoAsuntoNotificacionRespuestaSunassT) {
        this.idTipoAsuntoNotificacionRespuestaSunassT = idTipoAsuntoNotificacionRespuestaSunassT;
    }

    public String getDesTipoAsuntoNotificacionRespuestaSunassT() {
        return desTipoAsuntoNotificacionRespuestaSunassT;
    }

    public void setDesTipoAsuntoNotificacionRespuestaSunassT(String desTipoAsuntoNotificacionRespuestaSunassT) {
        this.desTipoAsuntoNotificacionRespuestaSunassT = desTipoAsuntoNotificacionRespuestaSunassT;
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

    public String getIdUsuarioRegistroNotificacionRespuestaSunass() {
        return idUsuarioRegistroNotificacionRespuestaSunass;
    }

    public void setIdUsuarioRegistroNotificacionRespuestaSunass(String idUsuarioRegistroNotificacionRespuestaSunass) {
        this.idUsuarioRegistroNotificacionRespuestaSunass = idUsuarioRegistroNotificacionRespuestaSunass;
    }

    public String getNombreUsuarioRegistroNotificacionRespuestaSunass() {
        return nombreUsuarioRegistroNotificacionRespuestaSunass;
    }

    public void setNombreUsuarioRegistroNotificacionRespuestaSunass(String nombreUsuarioRegistroNotificacionRespuestaSunass) {
        this.nombreUsuarioRegistroNotificacionRespuestaSunass = nombreUsuarioRegistroNotificacionRespuestaSunass;
    }

    public String getUrlDocumentoNotificacionRespuestaSunass() {
        return urlDocumentoNotificacionRespuestaSunass;
    }

    public void setUrlDocumentoNotificacionRespuestaSunass(String urlDocumentoNotificacionRespuestaSunass) {
        this.urlDocumentoNotificacionRespuestaSunass = urlDocumentoNotificacionRespuestaSunass;
    }

    @XmlTransient
    public Collection<TbRecursoApelacion> getTbRecursoApelacionCollection() {
        return tbRecursoApelacionCollection;
    }

    public void setTbRecursoApelacionCollection(Collection<TbRecursoApelacion> tbRecursoApelacionCollection) {
        this.tbRecursoApelacionCollection = tbRecursoApelacionCollection;
    }

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNotificacionRespuestaSunass != null ? idCorrNotificacionRespuestaSunass.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacionNotificacionRespuestaSunass)) {
            return false;
        }
        TbRecursoApelacionNotificacionRespuestaSunass other = (TbRecursoApelacionNotificacionRespuestaSunass) object;
        if ((this.idCorrNotificacionRespuestaSunass == null && other.idCorrNotificacionRespuestaSunass != null) || (this.idCorrNotificacionRespuestaSunass != null && !this.idCorrNotificacionRespuestaSunass.equals(other.idCorrNotificacionRespuestaSunass))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecursoApelacionNotificacionRespuestaSunass[ idCorrNotificacionRespuestaSunass=" + idCorrNotificacionRespuestaSunass + " ]";
    }

}
