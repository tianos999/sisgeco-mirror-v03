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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_cartera_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCarteraDetalle.findAll", query = "SELECT t FROM TbCarteraDetalle t"),
    @NamedQuery(name = "TbCarteraDetalle.findByIdCorrCarteraDetalle", query = "SELECT t FROM TbCarteraDetalle t WHERE t.idCorrCarteraDetalle = :idCorrCarteraDetalle"),
    @NamedQuery(name = "TbCarteraDetalle.findByNroRecibosDeuda", query = "SELECT t FROM TbCarteraDetalle t WHERE t.nroRecibosDeuda = :nroRecibosDeuda"),
    @NamedQuery(name = "TbCarteraDetalle.findByCuotaInicialMinima", query = "SELECT t FROM TbCarteraDetalle t WHERE t.cuotaInicialMinima = :cuotaInicialMinima"),
    @NamedQuery(name = "TbCarteraDetalle.findByNumeroCuotasMaximo", query = "SELECT t FROM TbCarteraDetalle t WHERE t.numeroCuotasMaximo = :numeroCuotasMaximo")})
public class TbCarteraDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCarteraDetalle")
    @SequenceGenerator(name = "myGeneradorTbCarteraDetalle", sequenceName = "se_corr_cartera_detalle", allocationSize = 1)    
    @Basic(optional = false)
    @Column(name = "id_corr_cartera_detalle")
    private Long idCorrCarteraDetalle;
    @Basic(optional = false)
    @Column(name = "nro_recibos_deuda")
    private int nroRecibosDeuda;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "cuota_inicial_minima")
    private BigDecimal cuotaInicialMinima;
    @Basic(optional = false)
    @Column(name = "numero_cuotas_maximo")
    private int numeroCuotasMaximo;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria")
    @ManyToOne(optional = false)
    private TbCategoria tbCategoria;
    @JoinColumn(name = "id_corr_cartera", referencedColumnName = "id_corr_cartera")
    @ManyToOne(optional = false)
    private TbCartera tbCartera;

    public TbCarteraDetalle() {
    }

    public TbCarteraDetalle(Long idCorrCarteraDetalle) {
        this.idCorrCarteraDetalle = idCorrCarteraDetalle;
    }

    public TbCarteraDetalle(Long idCorrCarteraDetalle, int nroRecibosDeuda, BigDecimal cuotaInicialMinima, int numeroCuotasMaximo) {
        this.idCorrCarteraDetalle = idCorrCarteraDetalle;
        this.nroRecibosDeuda = nroRecibosDeuda;
        this.cuotaInicialMinima = cuotaInicialMinima;
        this.numeroCuotasMaximo = numeroCuotasMaximo;
    }

    public Long getIdCorrCarteraDetalle() {
        return idCorrCarteraDetalle;
    }

    public void setIdCorrCarteraDetalle(Long idCorrCarteraDetalle) {
        this.idCorrCarteraDetalle = idCorrCarteraDetalle;
    }

    public int getNroRecibosDeuda() {
        return nroRecibosDeuda;
    }

    public void setNroRecibosDeuda(int nroRecibosDeuda) {
        this.nroRecibosDeuda = nroRecibosDeuda;
    }

    public BigDecimal getCuotaInicialMinima() {
        return cuotaInicialMinima;
    }

    public void setCuotaInicialMinima(BigDecimal cuotaInicialMinima) {
        this.cuotaInicialMinima = cuotaInicialMinima;
    }

    public int getNumeroCuotasMaximo() {
        return numeroCuotasMaximo;
    }

    public void setNumeroCuotasMaximo(int numeroCuotasMaximo) {
        this.numeroCuotasMaximo = numeroCuotasMaximo;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }

    public TbCartera getTbCartera() {
        return tbCartera;
    }

    public void setTbCartera(TbCartera tbCartera) {
        this.tbCartera = tbCartera;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCarteraDetalle != null ? idCorrCarteraDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCarteraDetalle)) {
            return false;
        }
        TbCarteraDetalle other = (TbCarteraDetalle) object;
        if ((this.idCorrCarteraDetalle == null && other.idCorrCarteraDetalle != null) || (this.idCorrCarteraDetalle != null && !this.idCorrCarteraDetalle.equals(other.idCorrCarteraDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbCarteraDetalle[ idCorrCarteraDetalle=" + idCorrCarteraDetalle + " ]";
    }
    
}
