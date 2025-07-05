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
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 *
 * @author root
 */
@Entity
@Table(name = "tb_bases_en_venta")
@NamedQueries({
    @NamedQuery(name = "TbBasesEnVenta.findAll", query = "SELECT t FROM TbBasesEnVenta t"),
    @NamedQuery(name = "TbBasesEnVenta.findByFlagHabilitado", query = "SELECT t FROM TbBasesEnVenta t WHERE t.flagHabilitado = :flagHabilitado")
})
public class TbBasesEnVenta implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_bases_en_venta")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbBasesEnVenta")
    @SequenceGenerator(name = "myGeneradorTbBasesEnVenta", sequenceName = "tb_bases_en_venta_id_corr_tb_bases_en_venta_seq", allocationSize = 1)
    private Long idCorrTbBasesEnVenta;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "precio_sin_igv")
    private BigDecimal precioSinIgv;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @OneToMany(mappedBy = "tbBasesEnVenta")
    private Collection<TbSolicitudServicio> tbSolicitudServicioCollection;

    public TbBasesEnVenta() {
    }

    public TbBasesEnVenta(Long idCorrTbBasesEnVenta) {
        this.idCorrTbBasesEnVenta = idCorrTbBasesEnVenta;
    }

    public TbBasesEnVenta(Long idCorrTbBasesEnVenta, String descripcion, BigDecimal precioSinIgv, boolean flagHabilitado) {
        this.idCorrTbBasesEnVenta = idCorrTbBasesEnVenta;
        this.descripcion = descripcion;
        this.precioSinIgv = precioSinIgv;
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrTbBasesEnVenta() {
        return idCorrTbBasesEnVenta;
    }

    public void setIdCorrTbBasesEnVenta(Long idCorrTbBasesEnVenta) {
        this.idCorrTbBasesEnVenta = idCorrTbBasesEnVenta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioSinIgv() {
        return precioSinIgv;
    }

    public void setPrecioSinIgv(BigDecimal precioSinIgv) {
        this.precioSinIgv = precioSinIgv;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Collection<TbSolicitudServicio> getTbSolicitudServicioCollection() {
        return tbSolicitudServicioCollection;
    }

    public void setTbSolicitudServicioCollection(Collection<TbSolicitudServicio> tbSolicitudServicioCollection) {
        this.tbSolicitudServicioCollection = tbSolicitudServicioCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbBasesEnVenta != null ? idCorrTbBasesEnVenta.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbBasesEnVenta)) {
            return false;
        }
        TbBasesEnVenta other = (TbBasesEnVenta) object;
        if ((this.idCorrTbBasesEnVenta == null && other.idCorrTbBasesEnVenta != null) || (this.idCorrTbBasesEnVenta != null && !this.idCorrTbBasesEnVenta.equals(other.idCorrTbBasesEnVenta))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbBasesEnVenta[ idCorrTbBasesEnVenta=" + idCorrTbBasesEnVenta + " ]";
    }
    
}
