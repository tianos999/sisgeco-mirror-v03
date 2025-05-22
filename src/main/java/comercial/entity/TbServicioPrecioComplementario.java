/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_servicio_precio_complementario")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbServicioPrecioComplementario.findAll", query = "SELECT t FROM TbServicioPrecioComplementario t"),
    @NamedQuery(name = "TbServicioPrecioComplementario.findByIdCorrSerprecom", query = "SELECT t FROM TbServicioPrecioComplementario t WHERE t.idCorrSerprecom = :idCorrSerprecom"),
    @NamedQuery(name = "TbServicioPrecioComplementario.findByCantidadSerprecom", query = "SELECT t FROM TbServicioPrecioComplementario t WHERE t.cantidadSerprecom = :cantidadSerprecom"),
    @NamedQuery(name = "TbServicioPrecioComplementario.findByPrecioSerprecom", query = "SELECT t FROM TbServicioPrecioComplementario t WHERE t.precioSerprecom = :precioSerprecom")})
public class TbServicioPrecioComplementario implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_serprecom")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbServicioPrecioComplementario")
    @SequenceGenerator(name="myGeneradorTbServicioPrecioComplementario", sequenceName="se_corr_serprecom",allocationSize=1)
    private Long idCorrSerprecom;
    @Column(name = "cantidad_serprecom")
    private Integer cantidadSerprecom;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "precio_serprecom")
    private BigDecimal precioSerprecom;
    @JoinColumn(name = "num_servicio", referencedColumnName = "num_servicio")
    @ManyToOne(optional = false)
    private TbServicio tbServicio;

    public TbServicioPrecioComplementario() {
    }

    public TbServicioPrecioComplementario(Long idCorrSerprecom) {
        this.idCorrSerprecom = idCorrSerprecom;
    }

    public Long getIdCorrSerprecom() {
        return idCorrSerprecom;
    }

    public void setIdCorrSerprecom(Long idCorrSerprecom) {
        this.idCorrSerprecom = idCorrSerprecom;
    }

    public Integer getCantidadSerprecom() {
        return cantidadSerprecom;
    }

    public void setCantidadSerprecom(Integer cantidadSerprecom) {
        this.cantidadSerprecom = cantidadSerprecom;
    }

    public BigDecimal getPrecioSerprecom() {
        return precioSerprecom;
    }

    public void setPrecioSerprecom(BigDecimal precioSerprecom) {
        this.precioSerprecom = precioSerprecom;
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
        hash += (idCorrSerprecom != null ? idCorrSerprecom.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbServicioPrecioComplementario)) {
            return false;
        }
        TbServicioPrecioComplementario other = (TbServicioPrecioComplementario) object;
        if ((this.idCorrSerprecom == null && other.idCorrSerprecom != null) || (this.idCorrSerprecom != null && !this.idCorrSerprecom.equals(other.idCorrSerprecom))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbServicioPrecioComplementario[ idCorrSerprecom=" + idCorrSerprecom + " ]";
    }
    
}
