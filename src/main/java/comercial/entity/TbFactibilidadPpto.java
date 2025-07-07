/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_factibilidad_ppto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadPpto.findAll", query = "SELECT t FROM TbFactibilidadPpto t"),
    @NamedQuery(name = "TbFactibilidadPpto.findByIdCorrFactibilidadppto", query = "SELECT t FROM TbFactibilidadPpto t WHERE t.idCorrFactibilidadppto = :idCorrFactibilidadppto"),
    @NamedQuery(name = "TbFactibilidadPpto.findByFechaGeneracion", query = "SELECT t FROM TbFactibilidadPpto t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbFactibilidadPpto.findByMontoIncIgv", query = "SELECT t FROM TbFactibilidadPpto t WHERE t.montoIncIgv = :montoIncIgv"),
    @NamedQuery(name = "TbFactibilidadPpto.findByIgvUtilizado", query = "SELECT t FROM TbFactibilidadPpto t WHERE t.igvUtilizado = :igvUtilizado")})
public class TbFactibilidadPpto implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_factibilidadppto")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbFactibilidadPpto")
    @SequenceGenerator(name="myGeneradorTbFactibilidadPpto", sequenceName="se_corr_tbfact_ppto",allocationSize=1)
    private Long idCorrFactibilidadppto;
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_inc_igv")
    private BigDecimal montoIncIgv;
    @Column(name = "igv_utilizado")
    private BigDecimal igvUtilizado;
    @JoinColumn(name = "num_servicio", referencedColumnName = "num_servicio")
    @ManyToOne
    private TbServicio tbServicio;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadPpto() {
    }

    public TbFactibilidadPpto(Long idCorrFactibilidadppto) {
        this.idCorrFactibilidadppto = idCorrFactibilidadppto;
    }

    public Long getIdCorrFactibilidadppto() {
        return idCorrFactibilidadppto;
    }

    public void setIdCorrFactibilidadppto(Long idCorrFactibilidadppto) {
        this.idCorrFactibilidadppto = idCorrFactibilidadppto;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public BigDecimal getMontoIncIgv() {
        return montoIncIgv;
    }

    public void setMontoIncIgv(BigDecimal montoIncIgv) {
        this.montoIncIgv = montoIncIgv;
    }

    public BigDecimal getIgvUtilizado() {
        return igvUtilizado;
    }

    public void setIgvUtilizado(BigDecimal igvUtilizado) {
        this.igvUtilizado = igvUtilizado;
    }

    public TbServicio getTbServicio() {
        return tbServicio;
    }

    public void setTbServicio(TbServicio tbServicio) {
        this.tbServicio = tbServicio;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFactibilidadppto != null ? idCorrFactibilidadppto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadPpto)) {
            return false;
        }
        TbFactibilidadPpto other = (TbFactibilidadPpto) object;
        if ((this.idCorrFactibilidadppto == null && other.idCorrFactibilidadppto != null) || (this.idCorrFactibilidadppto != null && !this.idCorrFactibilidadppto.equals(other.idCorrFactibilidadppto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFactibilidadPpto[ idCorrFactibilidadppto=" + idCorrFactibilidadppto + " ]";
    }
    
}
