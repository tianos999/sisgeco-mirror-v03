/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "tb_solicitud_servicio_recupero")
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioRecupero.findAll", query = "SELECT t FROM TbSolicitudServicioRecupero t"),
    @NamedQuery(name = "TbSolicitudServicioRecupero.findByNumSolicitud", query = "SELECT t FROM TbSolicitudServicioRecupero t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbSolicitudServicioRecupero.findByIdMotivoRecuperoT", query = "SELECT t FROM TbSolicitudServicioRecupero t WHERE t.idMotivoRecuperoT = :idMotivoRecuperoT"),
    @NamedQuery(name = "TbSolicitudServicioRecupero.findByIdCategoria", query = "SELECT t FROM TbSolicitudServicioRecupero t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbSolicitudServicioRecupero.findByVolumen", query = "SELECT t FROM TbSolicitudServicioRecupero t WHERE t.volumen = :volumen"),
    @NamedQuery(name = "TbSolicitudServicioRecupero.findByImporte", query = "SELECT t FROM TbSolicitudServicioRecupero t WHERE t.importe = :importe")})
public class TbSolicitudServicioRecupero implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Basic(optional = false)
    @Column(name = "id_motivo_recupero_t")
    private String idMotivoRecuperoT;
    @Basic(optional = false)
    @Column(name = "id_categoria")
    private long idCategoria;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "volumen")
    private BigDecimal volumen;
    @Basic(optional = false)
    @Column(name = "importe")
    private BigDecimal importe;
    @Column(name = "id_modalidad_pago_t")
    private String idModalidadPagoT;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud", insertable = false, updatable = false)
    @OneToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;
    @Column(name = "cantidad_meses")
    private Integer cantidadMeses;

    public TbSolicitudServicioRecupero() {
    }

    public TbSolicitudServicioRecupero(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public TbSolicitudServicioRecupero(Long numSolicitud, String idMotivoRecuperoT, long idCategoria, BigDecimal volumen, BigDecimal importe, String idModalidadPagoT) {
        this.numSolicitud = numSolicitud;
        this.idMotivoRecuperoT = idMotivoRecuperoT;
        this.idCategoria = idCategoria;
        this.volumen = volumen;
        this.importe = importe;
        this.idModalidadPagoT = idModalidadPagoT;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdModalidadPagoT() {
        return idModalidadPagoT;
    }

    public void setIdModalidadPagoT(String idModalidadPagoT) {
        this.idModalidadPagoT = idModalidadPagoT;
    }

    public String getIdMotivoRecuperoT() {
        return idMotivoRecuperoT;
    }

    public void setIdMotivoRecuperoT(String idMotivoRecuperoT) {
        this.idMotivoRecuperoT = idMotivoRecuperoT;
    }

    public long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public BigDecimal getVolumen() {
        return volumen;
    }

    public void setVolumen(BigDecimal volumen) {
        this.volumen = volumen;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public Integer getCantidadMeses() {
        return cantidadMeses;
    }

    public void setCantidadMeses(Integer cantidadMeses) {
        this.cantidadMeses = cantidadMeses;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitud != null ? numSolicitud.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioRecupero)) {
            return false;
        }
        TbSolicitudServicioRecupero other = (TbSolicitudServicioRecupero) object;
        if ((this.numSolicitud == null && other.numSolicitud != null) || (this.numSolicitud != null && !this.numSolicitud.equals(other.numSolicitud))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "org.palituxd.ejemplos.mavenproject1.TbSolicitudServicioRecupero[ numSolicitud=" + numSolicitud + " ]";
    }
}
