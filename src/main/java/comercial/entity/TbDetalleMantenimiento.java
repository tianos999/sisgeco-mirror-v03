/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_detalle_mantenimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDetalleMantenimiento.findAll", query = "SELECT t FROM TbDetalleMantenimiento t"),
    @NamedQuery(name = "TbDetalleMantenimiento.findByIdMantenimiento", query = "SELECT t FROM TbDetalleMantenimiento t WHERE t.tbDetalleMantenimientoPK.idMantenimiento = :idMantenimiento"),
    @NamedQuery(name = "TbDetalleMantenimiento.findByIdMaterial", query = "SELECT t FROM TbDetalleMantenimiento t WHERE t.tbDetalleMantenimientoPK.idMaterial = :idMaterial"),
    @NamedQuery(name = "TbDetalleMantenimiento.findByCantidad", query = "SELECT t FROM TbDetalleMantenimiento t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbDetalleMantenimiento.findByIdUnidadMedida", query = "SELECT t FROM TbDetalleMantenimiento t WHERE t.idUnidadMedida = :idUnidadMedida")})
public class TbDetalleMantenimiento implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbDetalleMantenimientoPK tbDetalleMantenimientoPK;
    @Column(name = "cantidad")
    private Integer cantidad;
    @Column(name = "id_unidad_medida")
    private String idUnidadMedida;
    @JoinColumn(name = "id_mantenimiento", referencedColumnName = "id_mantenimiento", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMantenimiento tbMantenimiento;

    public TbDetalleMantenimiento() {
    }

    public TbDetalleMantenimiento(TbDetalleMantenimientoPK tbDetalleMantenimientoPK) {
        this.tbDetalleMantenimientoPK = tbDetalleMantenimientoPK;
    }

    public TbDetalleMantenimiento(int idMantenimiento, String idMaterial) {
        this.tbDetalleMantenimientoPK = new TbDetalleMantenimientoPK(idMantenimiento, idMaterial);
    }

    public TbDetalleMantenimientoPK getTbDetalleMantenimientoPK() {
        return tbDetalleMantenimientoPK;
    }

    public void setTbDetalleMantenimientoPK(TbDetalleMantenimientoPK tbDetalleMantenimientoPK) {
        this.tbDetalleMantenimientoPK = tbDetalleMantenimientoPK;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(String idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public TbMantenimiento getTbMantenimiento() {
        return tbMantenimiento;
    }

    public void setTbMantenimiento(TbMantenimiento tbMantenimiento) {
        this.tbMantenimiento = tbMantenimiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbDetalleMantenimientoPK != null ? tbDetalleMantenimientoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDetalleMantenimiento)) {
            return false;
        }
        TbDetalleMantenimiento other = (TbDetalleMantenimiento) object;
        if ((this.tbDetalleMantenimientoPK == null && other.tbDetalleMantenimientoPK != null) || (this.tbDetalleMantenimientoPK != null && !this.tbDetalleMantenimientoPK.equals(other.tbDetalleMantenimientoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDetalleMantenimiento[ tbDetalleMantenimientoPK=" + tbDetalleMantenimientoPK + " ]";
    }
    
}
