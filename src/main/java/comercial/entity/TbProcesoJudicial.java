/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_proceso_judicial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProcesoJudicial.findAll", query = "SELECT t FROM TbProcesoJudicial t"),
    @NamedQuery(name = "TbProcesoJudicial.findBySeCorrProcesoJudicial", query = "SELECT t FROM TbProcesoJudicial t WHERE t.seCorrProcesoJudicial = :seCorrProcesoJudicial"),
    @NamedQuery(name = "TbProcesoJudicial.findByFechaRegistro", query = "SELECT t FROM TbProcesoJudicial t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProcesoJudicial.findByHoraRegistro", query = "SELECT t FROM TbProcesoJudicial t WHERE t.horaRegistro = :horaRegistro"),
    @NamedQuery(name = "TbProcesoJudicial.findByIdEstadoProcesoJudicialT", query = "SELECT t FROM TbProcesoJudicial t WHERE t.idEstadoProcesoJudicialT = :idEstadoProcesoJudicialT"),
    @NamedQuery(name = "TbProcesoJudicial.findByIdUsuario", query = "SELECT t FROM TbProcesoJudicial t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbProcesoJudicial.findByComentario", query = "SELECT t FROM TbProcesoJudicial t WHERE t.comentario = :comentario")})
public class TbProcesoJudicial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "se_corr_proceso_judicial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProcesoJudicial")
    @SequenceGenerator(name = "myGeneradorTbProcesoJudicial", sequenceName = "tb_proceso_judicial_se_corr_proceso_judicial_seq", allocationSize = 1)
    private Long seCorrProcesoJudicial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_registro")
    @Temporal(TemporalType.TIME)
    private Date horaRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_estado_proceso_judicial_t")
    private String idEstadoProcesoJudicialT;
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
    @Column(name = "monto", precision = 14, scale = 2)
    private BigDecimal monto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProcesoJudicial")
    private Collection<TbProcesoJudicialRecibos> tbProcesoJudicialRecibosCollection;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_tipo_documento_t", referencedColumnName = "id_tipo_documento_t"),
        @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")})
    @ManyToOne(optional = false)
    private TbCliente tbCliente;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProcesoJudicial")
    private Collection<TbProcesoJudicialSeguimiento> tbProcesoJudicialSeguimientoCollection;

    public TbProcesoJudicial() {
    }

    public TbProcesoJudicial(Long seCorrProcesoJudicial) {
        this.seCorrProcesoJudicial = seCorrProcesoJudicial;
    }

    public TbProcesoJudicial(Long seCorrProcesoJudicial, Date fechaRegistro, Date horaRegistro, String idEstadoProcesoJudicialT, String idUsuario, String comentario) {
        this.seCorrProcesoJudicial = seCorrProcesoJudicial;
        this.fechaRegistro = fechaRegistro;
        this.horaRegistro = horaRegistro;
        this.idEstadoProcesoJudicialT = idEstadoProcesoJudicialT;
        this.idUsuario = idUsuario;
        this.comentario = comentario;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Long getSeCorrProcesoJudicial() {
        return seCorrProcesoJudicial;
    }

    public void setSeCorrProcesoJudicial(Long seCorrProcesoJudicial) {
        this.seCorrProcesoJudicial = seCorrProcesoJudicial;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getHoraRegistro() {
        return horaRegistro;
    }

    public void setHoraRegistro(Date horaRegistro) {
        this.horaRegistro = horaRegistro;
    }

    public String getIdEstadoProcesoJudicialT() {
        return idEstadoProcesoJudicialT;
    }

    public void setIdEstadoProcesoJudicialT(String idEstadoProcesoJudicialT) {
        this.idEstadoProcesoJudicialT = idEstadoProcesoJudicialT;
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

    @XmlTransient
    public Collection<TbProcesoJudicialRecibos> getTbProcesoJudicialRecibosCollection() {
        return tbProcesoJudicialRecibosCollection;
    }

    public void setTbProcesoJudicialRecibosCollection(Collection<TbProcesoJudicialRecibos> tbProcesoJudicialRecibosCollection) {
        this.tbProcesoJudicialRecibosCollection = tbProcesoJudicialRecibosCollection;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbCliente getTbCliente() {
        return tbCliente;
    }

    public void setTbCliente(TbCliente tbCliente) {
        this.tbCliente = tbCliente;
    }

    @XmlTransient
    public Collection<TbProcesoJudicialSeguimiento> getTbProcesoJudicialSeguimientoCollection() {
        return tbProcesoJudicialSeguimientoCollection;
    }

    public void setTbProcesoJudicialSeguimientoCollection(Collection<TbProcesoJudicialSeguimiento> tbProcesoJudicialSeguimientoCollection) {
        this.tbProcesoJudicialSeguimientoCollection = tbProcesoJudicialSeguimientoCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (seCorrProcesoJudicial != null ? seCorrProcesoJudicial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProcesoJudicial)) {
            return false;
        }
        TbProcesoJudicial other = (TbProcesoJudicial) object;
        if ((this.seCorrProcesoJudicial == null && other.seCorrProcesoJudicial != null) || (this.seCorrProcesoJudicial != null && !this.seCorrProcesoJudicial.equals(other.seCorrProcesoJudicial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "de.TbProcesoJudicial[ seCorrProcesoJudicial=" + seCorrProcesoJudicial + " ]";
    }
}
