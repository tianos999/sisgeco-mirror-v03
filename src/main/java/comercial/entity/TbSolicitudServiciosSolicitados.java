/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_solicitud_servicios_solicitados")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServiciosSolicitados.findAll", query = "SELECT t FROM TbSolicitudServiciosSolicitados t"),
    @NamedQuery(name = "TbSolicitudServiciosSolicitados.findByNumSolicitud", query = "SELECT t FROM TbSolicitudServiciosSolicitados t WHERE t.tbSolicitudServiciosSolicitadosPK.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbSolicitudServiciosSolicitados.findByNumServicio", query = "SELECT t FROM TbSolicitudServiciosSolicitados t WHERE t.tbSolicitudServiciosSolicitadosPK.numServicio = :numServicio"),
    @NamedQuery(name = "TbSolicitudServiciosSolicitados.findByNumSolicitudAndNumServicio", query = "SELECT t FROM TbSolicitudServiciosSolicitados t WHERE t.tbSolicitudServiciosSolicitadosPK.numSolicitud = :numSolicitud and t.tbSolicitudServiciosSolicitadosPK.numServicio = :numServicio"),
    @NamedQuery(name = "TbSolicitudServiciosSolicitados.findByPrecio", query = "SELECT t FROM TbSolicitudServiciosSolicitados t WHERE t.precio = :precio")})
public class TbSolicitudServiciosSolicitados implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "precio")
    private BigDecimal precio;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private double cantidad;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_servicio", referencedColumnName = "num_servicio", insertable = false, updatable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbServicio tbServicio;

    public TbSolicitudServiciosSolicitados() {
    }

    public TbSolicitudServiciosSolicitados(TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK) {
        this.tbSolicitudServiciosSolicitadosPK = tbSolicitudServiciosSolicitadosPK;
    }

    public TbSolicitudServiciosSolicitados(TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK, BigDecimal precio) {
        this.tbSolicitudServiciosSolicitadosPK = tbSolicitudServiciosSolicitadosPK;
        this.precio = precio;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public TbSolicitudServiciosSolicitados(long numSolicitud, int numServicio) {
        this.tbSolicitudServiciosSolicitadosPK = new TbSolicitudServiciosSolicitadosPK(numSolicitud, numServicio);
    }

    public TbSolicitudServiciosSolicitadosPK getTbSolicitudServiciosSolicitadosPK() {
        return tbSolicitudServiciosSolicitadosPK;
    }

    public void setTbSolicitudServiciosSolicitadosPK(TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK) {
        this.tbSolicitudServiciosSolicitadosPK = tbSolicitudServiciosSolicitadosPK;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbServicio getTbServicio() {
        return tbServicio;
    }

    public void setTbServicio(TbServicio tbServicio) {
        this.tbServicio = tbServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSolicitudServiciosSolicitadosPK != null ? tbSolicitudServiciosSolicitadosPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServiciosSolicitados)) {
            return false;
        }
        TbSolicitudServiciosSolicitados other = (TbSolicitudServiciosSolicitados) object;
        if ((this.tbSolicitudServiciosSolicitadosPK == null && other.tbSolicitudServiciosSolicitadosPK != null) || (this.tbSolicitudServiciosSolicitadosPK != null && !this.tbSolicitudServiciosSolicitadosPK.equals(other.tbSolicitudServiciosSolicitadosPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudServiciosSolicitados[ tbSolicitudServiciosSolicitadosPK=" + tbSolicitudServiciosSolicitadosPK + " ]";
    }
}
