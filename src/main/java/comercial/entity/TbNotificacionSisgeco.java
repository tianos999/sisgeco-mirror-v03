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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_notificacion_sisgeco")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotificacionSisgeco.findAll", query = "SELECT t FROM TbNotificacionSisgeco t"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByIdNotificacionSisgeco", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.idNotificacionSisgeco = :idNotificacionSisgeco"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByTitulo", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.titulo = :titulo"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByDescripcion", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByFechaRegistro", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByFechaInicio", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByFechaFin", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByIdUsuarioRegistro", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByNombreUsuarioRegistro", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbNotificacionSisgeco.findBySistemas", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.sistemas = :sistemas"),
    @NamedQuery(name = "TbNotificacionSisgeco.findByObservacion", query = "SELECT t FROM TbNotificacionSisgeco t WHERE t.observacion = :observacion")})
public class TbNotificacionSisgeco implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_notificacion_sisgeco")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbNotificacionSisgeco")
    @SequenceGenerator(name = "myGeneradorTbNotificacionSisgeco", sequenceName = "tb_notificacion_sisgeco_id_notificacion_sisgeco_seq", allocationSize = 1)
    private Long idNotificacionSisgeco;
    @Size(max = 40)
    @Column(name = "titulo")
    private String titulo;
    @Size(max = 160)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Size(max = 60)
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Size(max = 50)
    @Column(name = "sistemas")
    private String sistemas;
    @Size(max = 200)
    @Column(name = "observacion")
    private String observacion;

    public TbNotificacionSisgeco() {
    }

    public TbNotificacionSisgeco(Long idNotificacionSisgeco) {
        this.idNotificacionSisgeco = idNotificacionSisgeco;
    }

    public Long getIdNotificacionSisgeco() {
        return idNotificacionSisgeco;
    }

    public void setIdNotificacionSisgeco(Long idNotificacionSisgeco) {
        this.idNotificacionSisgeco = idNotificacionSisgeco;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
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

    public String getSistemas() {
        return sistemas;
    }

    public void setSistemas(String sistemas) {
        this.sistemas = sistemas;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idNotificacionSisgeco != null ? idNotificacionSisgeco.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotificacionSisgeco)) {
            return false;
        }
        TbNotificacionSisgeco other = (TbNotificacionSisgeco) object;
        if ((this.idNotificacionSisgeco == null && other.idNotificacionSisgeco != null) || (this.idNotificacionSisgeco != null && !this.idNotificacionSisgeco.equals(other.idNotificacionSisgeco))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbNotificacionSisgeco{" + "idNotificacionSisgeco=" + idNotificacionSisgeco + ", titulo=" + titulo + ", descripcion=" + descripcion + ", fechaRegistro=" + fechaRegistro + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", idUsuarioRegistro=" + idUsuarioRegistro + ", nombreUsuarioRegistro=" + nombreUsuarioRegistro + ", sistemas=" + sistemas + ", observacion=" + observacion + '}';
    }

}
