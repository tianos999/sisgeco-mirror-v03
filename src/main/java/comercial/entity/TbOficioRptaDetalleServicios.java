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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_oficio_rpta_detalle_servicios")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOficioRptaDetalleServicios.findAll", query = "SELECT t FROM TbOficioRptaDetalleServicios t"),
    @NamedQuery(name = "TbOficioRptaDetalleServicios.findByIdCorrRptadetser", query = "SELECT t FROM TbOficioRptaDetalleServicios t WHERE t.idCorrRptadetser = :idCorrRptadetser"),
    @NamedQuery(name = "TbOficioRptaDetalleServicios.findByMontoSinIgv", query = "SELECT t FROM TbOficioRptaDetalleServicios t WHERE t.montoSinIgv = :montoSinIgv")})
public class TbOficioRptaDetalleServicios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_rptadetser")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbOficioRptaDetalleServicios")
    @SequenceGenerator(name = "myGeneradorTbOficioRptaDetalleServicios", sequenceName = "se_corr_rptadetser", allocationSize = 1)
    private Long idCorrRptadetser;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_inc_igv")
    private BigDecimal montoSinIgv;
    @JoinColumn(name = "num_servicio", referencedColumnName = "num_servicio")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TbServicio tbServicio;
    @JoinColumns({
        @JoinColumn(name = "oficio_numero", referencedColumnName = "oficio_numero"),
        @JoinColumn(name = "oficio_anio", referencedColumnName = "oficio_anio")})
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TbOficioRpta tbOficioRpta;
    @Column(name = "cantidad")
    Double cantidad;
    @Column(name="id_tipo_servicio_t")
    private String idTipoServicioT;//Indica para que tipo de conexion es el servicio. 2-Con. Agua 3. Con. Desague solo debe aceptar dichos valores
    @Column(name = "volumen_recupero")
    private Integer volumenRecupero;
    
    public TbOficioRptaDetalleServicios() {
    }

    public TbOficioRptaDetalleServicios(Long idCorrRptadetser) {
        this.idCorrRptadetser = idCorrRptadetser;
    }

    public Long getIdCorrRptadetser() {
        return idCorrRptadetser;
    }

    public void setIdCorrRptadetser(Long idCorrRptadetser) {
        this.idCorrRptadetser = idCorrRptadetser;
    }

    public BigDecimal getMontoSinIgv() {
        return montoSinIgv;
    }

    public void setMontoSinIgv(BigDecimal montoSinIgv) {
        this.montoSinIgv = montoSinIgv;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }
    

    public TbServicio getTbServicio() {
        return tbServicio;
    }

    public void setTbServicio(TbServicio tbServicio) {
        this.tbServicio = tbServicio;
    }

    public TbOficioRpta getTbOficioRpta() {
        return tbOficioRpta;
    }

    public void setTbOficioRpta(TbOficioRpta tbOficioRpta) {
        this.tbOficioRpta = tbOficioRpta;
    }

    public Integer getVolumenRecupero() {
        return volumenRecupero;
    }

    public void setVolumenRecupero(Integer volumenRecupero) {
        this.volumenRecupero = volumenRecupero;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRptadetser != null ? idCorrRptadetser.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficioRptaDetalleServicios)) {
            return false;
        }
        TbOficioRptaDetalleServicios other = (TbOficioRptaDetalleServicios) object;
        if ((this.idCorrRptadetser == null && other.idCorrRptadetser != null) || (this.idCorrRptadetser != null && !this.idCorrRptadetser.equals(other.idCorrRptadetser))) {
            return false;
        }
        return true;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    @Override
    public String toString() {
        return "entidades.TbOficioRptaDetalleServicios[ idCorrRptadetser=" + idCorrRptadetser + " ]";
    }
}
