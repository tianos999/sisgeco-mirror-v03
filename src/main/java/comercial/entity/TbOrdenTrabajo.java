/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author PabloJesus
 */
@Entity
@Table(name = "tb_orden_trabajo")
@NamedQueries({
    @NamedQuery(name = "TbOrdenTrabajo.findAll", query = "SELECT t FROM TbOrdenTrabajo t"),
    @NamedQuery(name = "TbOrdenTrabajo.findByIdCorrOrdenTrabajo", query = "SELECT t FROM TbOrdenTrabajo t WHERE t.idCorrOrdenTrabajo = :idCorrOrdenTrabajo"),
    @NamedQuery(name = "TbOrdenTrabajo.findByDescripcionResultado", query = "SELECT t FROM TbOrdenTrabajo t WHERE t.descripcionResultado = :descripcionResultado"),
    @NamedQuery(name = "TbOrdenTrabajo.findByFechaResultado", query = "SELECT t FROM TbOrdenTrabajo t WHERE t.fechaResultado = :fechaResultado"),
    @NamedQuery(name = "TbOrdenTrabajo.findByIdUsuarioResultado", query = "SELECT t FROM TbOrdenTrabajo t WHERE t.idUsuarioResultado = :idUsuarioResultado")})
public class TbOrdenTrabajo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_orden_trabajo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbOrdenTrabajo")
    @SequenceGenerator(name = "myGeneradorTbOrdenTrabajo", sequenceName = "tb_orden_trabajo_id_corr_orden_trabajo_seq", allocationSize = 1)
    private Long idCorrOrdenTrabajo;
    @Column(name = "descripcion_resultado")
    private String descripcionResultado;
    @Column(name = "fecha_resultado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaResultado;    
    @Column(name = "id_usuario_resultado")
    private String idUsuarioResultado;
    @Column(name = "id_estado")
    private String idEstado;
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @ManyToOne(optional = false)
    private TbProblema tbProblema;

    public TbOrdenTrabajo() {
    }

    public TbOrdenTrabajo(Long idCorrOrdenTrabajo) {
        this.idCorrOrdenTrabajo = idCorrOrdenTrabajo;
    }

    public Long getIdCorrOrdenTrabajo() {
        return idCorrOrdenTrabajo;
    }

    public void setIdCorrOrdenTrabajo(Long idCorrOrdenTrabajo) {
        this.idCorrOrdenTrabajo = idCorrOrdenTrabajo;
    }

    public String getDescripcionResultado() {
        return descripcionResultado;
    }

    public void setDescripcionResultado(String descripcionResultado) {
        this.descripcionResultado = descripcionResultado;
    }

    public Date getFechaResultado() {
        return fechaResultado;
    }

    public void setFechaResultado(Date fechaResultado) {
        this.fechaResultado = fechaResultado;
    }

    public String getIdUsuarioResultado() {
        return idUsuarioResultado;
    }

    public void setIdUsuarioResultado(String idUsuarioResultado) {
        this.idUsuarioResultado = idUsuarioResultado;
    }

    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }

    public String getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrOrdenTrabajo != null ? idCorrOrdenTrabajo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOrdenTrabajo)) {
            return false;
        }
        TbOrdenTrabajo other = (TbOrdenTrabajo) object;
        if ((this.idCorrOrdenTrabajo == null && other.idCorrOrdenTrabajo != null) || (this.idCorrOrdenTrabajo != null && !this.idCorrOrdenTrabajo.equals(other.idCorrOrdenTrabajo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbOrdenTrabajo[ idCorrOrdenTrabajo=" + idCorrOrdenTrabajo + " ]";
    }
}
