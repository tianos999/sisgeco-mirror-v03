/*
 * To change this template, choose Tools | Templates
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_proceso_judicial_seguimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findAll", query = "SELECT t FROM TbProcesoJudicialSeguimiento t"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findBySeCorrProcesoJudicialSeguimiento", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.seCorrProcesoJudicialSeguimiento = :seCorrProcesoJudicialSeguimiento"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findByIdEstadoProcesoJudicialT", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.idEstadoProcesoJudicialT = :idEstadoProcesoJudicialT"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findByFechaSeguimiento", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.fechaSeguimiento = :fechaSeguimiento"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findByHoraSeguimiento", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.horaSeguimiento = :horaSeguimiento"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findByIdUsuario", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbProcesoJudicialSeguimiento.findByComentario", query = "SELECT t FROM TbProcesoJudicialSeguimiento t WHERE t.comentario = :comentario")})
public class TbProcesoJudicialSeguimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "se_corr_proceso_judicial_seguimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProcesoJudicialSeguimiento")
    @SequenceGenerator(name = "myGeneradorTbProcesoJudicialSeguimiento", sequenceName = "tb_proceso_judicial_seguimien_se_corr_proceso_judicial_segu_seq", allocationSize = 1)
    private Long seCorrProcesoJudicialSeguimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_estado_proceso_judicial_t")
    private String idEstadoProcesoJudicialT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_seguimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaSeguimiento;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_seguimiento")
    @Temporal(TemporalType.TIME)
    private Date horaSeguimiento;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 1024)
    @Column(name = "comentario")
    private String comentario;
    @JoinColumn(name = "se_corr_proceso_judicial", referencedColumnName = "se_corr_proceso_judicial")
    @ManyToOne(optional = false)
    private TbProcesoJudicial tbProcesoJudicial;

    public TbProcesoJudicialSeguimiento() {
    }

    public TbProcesoJudicialSeguimiento(Long seCorrProcesoJudicialSeguimiento) {
        this.seCorrProcesoJudicialSeguimiento = seCorrProcesoJudicialSeguimiento;
    }

    public TbProcesoJudicialSeguimiento(Long seCorrProcesoJudicialSeguimiento, String idEstadoProcesoJudicialT, Date fechaSeguimiento, Date horaSeguimiento, String idUsuario, String comentario) {
        this.seCorrProcesoJudicialSeguimiento = seCorrProcesoJudicialSeguimiento;
        this.idEstadoProcesoJudicialT = idEstadoProcesoJudicialT;
        this.fechaSeguimiento = fechaSeguimiento;
        this.horaSeguimiento = horaSeguimiento;
        this.idUsuario = idUsuario;
        this.comentario = comentario;
    }

    public Long getSeCorrProcesoJudicialSeguimiento() {
        return seCorrProcesoJudicialSeguimiento;
    }

    public void setSeCorrProcesoJudicialSeguimiento(Long seCorrProcesoJudicialSeguimiento) {
        this.seCorrProcesoJudicialSeguimiento = seCorrProcesoJudicialSeguimiento;
    }

    public String getIdEstadoProcesoJudicialT() {
        return idEstadoProcesoJudicialT;
    }

    public void setIdEstadoProcesoJudicialT(String idEstadoProcesoJudicialT) {
        this.idEstadoProcesoJudicialT = idEstadoProcesoJudicialT;
    }

    public Date getFechaSeguimiento() {
        return fechaSeguimiento;
    }

    public void setFechaSeguimiento(Date fechaSeguimiento) {
        this.fechaSeguimiento = fechaSeguimiento;
    }

    public Date getHoraSeguimiento() {
        return horaSeguimiento;
    }

    public void setHoraSeguimiento(Date horaSeguimiento) {
        this.horaSeguimiento = horaSeguimiento;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public TbProcesoJudicial getTbProcesoJudicial() {
        return tbProcesoJudicial;
    }

    public void setTbProcesoJudicial(TbProcesoJudicial tbProcesoJudicial) {
        this.tbProcesoJudicial = tbProcesoJudicial;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (seCorrProcesoJudicialSeguimiento != null ? seCorrProcesoJudicialSeguimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProcesoJudicialSeguimiento)) {
            return false;
        }
        TbProcesoJudicialSeguimiento other = (TbProcesoJudicialSeguimiento) object;
        if ((this.seCorrProcesoJudicialSeguimiento == null && other.seCorrProcesoJudicialSeguimiento != null) || (this.seCorrProcesoJudicialSeguimiento != null && !this.seCorrProcesoJudicialSeguimiento.equals(other.seCorrProcesoJudicialSeguimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "de.TbProcesoJudicialSeguimiento[ seCorrProcesoJudicialSeguimiento=" + seCorrProcesoJudicialSeguimiento + " ]";
    }
}
