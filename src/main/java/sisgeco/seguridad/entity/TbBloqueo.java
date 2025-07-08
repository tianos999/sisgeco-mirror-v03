/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.entity;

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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * @author cristina
 */
@Entity
@Table(name = "tb_bloqueo")
@NamedQueries({
    @NamedQuery(name = "TbBloqueo.findAll", query = "SELECT t FROM TbBloqueo t"),
    @NamedQuery(name = "TbBloqueo.findByNumBloqueo", query = "SELECT t FROM TbBloqueo t WHERE t.numBloqueo = :numBloqueo"),
    @NamedQuery(name = "TbBloqueo.findByIdUsuario", query = "SELECT t FROM TbBloqueo t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbBloqueo.findByIdMotivoBloqueo", query = "SELECT t FROM TbBloqueo t WHERE t.idMotivoBloqueo = :idMotivoBloqueo"),
    @NamedQuery(name = "TbBloqueo.findByNumSolicitud", query = "SELECT t FROM TbBloqueo t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbBloqueo.findByFechaBloqueo", query = "SELECT t FROM TbBloqueo t WHERE t.fechaBloqueo = :fechaBloqueo"),
    @NamedQuery(name = "TbBloqueo.findByNumDiasBloqueo", query = "SELECT t FROM TbBloqueo t WHERE t.numDiasBloqueo = :numDiasBloqueo"),
    @NamedQuery(name = "TbBloqueo.findByFechaInicio", query = "SELECT t FROM TbBloqueo t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbBloqueo.findByFechaFin", query = "SELECT t FROM TbBloqueo t WHERE t.fechaFin = :fechaFin")})
public class TbBloqueo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_bloqueo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbBloqueo")
    @SequenceGenerator(name="myGeneradorTbBloqueo", sequenceName="tb_bloqueo_num_bloqueo_seq",allocationSize=1)
    private Long numBloqueo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_motivo_bloqueo")
    private int idMotivoBloqueo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 10)
    @Column(name = "num_solicitud")
    private String numSolicitud;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_bloqueo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBloqueo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_dias_bloqueo")
    private int numDiasBloqueo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;

    public TbBloqueo() {
    }

    public TbBloqueo(Long numBloqueo) {
        this.numBloqueo = numBloqueo;
    }

    public TbBloqueo(Long numBloqueo, String idUsuario, int idMotivoBloqueo, String numSolicitud, Date fechaBloqueo, int numDiasBloqueo, Date fechaInicio, Date fechaFin) {
        this.numBloqueo = numBloqueo;
        this.idUsuario = idUsuario;
        this.idMotivoBloqueo = idMotivoBloqueo;
        this.numSolicitud = numSolicitud;
        this.fechaBloqueo = fechaBloqueo;
        this.numDiasBloqueo = numDiasBloqueo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Long getNumBloqueo() {
        return numBloqueo;
    }

    public void setNumBloqueo(Long numBloqueo) {
        this.numBloqueo = numBloqueo;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdMotivoBloqueo() {
        return idMotivoBloqueo;
    }

    public void setIdMotivoBloqueo(int idMotivoBloqueo) {
        this.idMotivoBloqueo = idMotivoBloqueo;
    }

    public String getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(String numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Date getFechaBloqueo() {
        return fechaBloqueo;
    }

    public void setFechaBloqueo(Date fechaBloqueo) {
        this.fechaBloqueo = fechaBloqueo;
    }

    public int getNumDiasBloqueo() {
        return numDiasBloqueo;
    }

    public void setNumDiasBloqueo(int numDiasBloqueo) {
        this.numDiasBloqueo = numDiasBloqueo;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numBloqueo != null ? numBloqueo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbBloqueo)) {
            return false;
        }
        TbBloqueo other = (TbBloqueo) object;
        if ((this.numBloqueo == null && other.numBloqueo != null) || (this.numBloqueo != null && !this.numBloqueo.equals(other.numBloqueo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "seguridad.entity.TbBloqueo[ numBloqueo=" + numBloqueo + " ]";
    }
    
}
