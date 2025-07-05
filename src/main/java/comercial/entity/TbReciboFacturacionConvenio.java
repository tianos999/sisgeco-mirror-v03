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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_recibo_facturacion_convenio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboFacturacionConvenio.findAll", query = "SELECT t FROM TbReciboFacturacionConvenio t"),
    @NamedQuery(name = "TbReciboFacturacionConvenio.findByIdCorrRecfac", query = "SELECT t FROM TbReciboFacturacionConvenio t WHERE t.idCorrRecfac = :idCorrRecfac"),
    @NamedQuery(name = "TbReciboFacturacionConvenio.findByIdConvenio", query = "SELECT t FROM TbReciboFacturacionConvenio t WHERE t.idConvenio = :idConvenio"),
    @NamedQuery(name = "TbReciboFacturacionConvenio.findByNumCuota", query = "SELECT t FROM TbReciboFacturacionConvenio t WHERE t.numCuota = :numCuota"),
    @NamedQuery(name = "TbReciboFacturacionConvenio.findByMontoCuota", query = "SELECT t FROM TbReciboFacturacionConvenio t WHERE t.montoCuota = :montoCuota")})
public class TbReciboFacturacionConvenio implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_recfac")
    private Long idCorrRecfac;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_convenio")
    private long idConvenio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_cuota")
    private int numCuota;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_cuota")
    private BigDecimal montoCuota;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbReciboFacturacionConvenio() {
    }

    public TbReciboFacturacionConvenio(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public TbReciboFacturacionConvenio(Long idCorrRecfac, long idConvenio, int numCuota, BigDecimal montoCuota) {
        this.idCorrRecfac = idCorrRecfac;
        this.idConvenio = idConvenio;
        this.numCuota = numCuota;
        this.montoCuota = montoCuota;
    }

    public Long getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(Long idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public long getIdConvenio() {
        return idConvenio;
    }

    public void setIdConvenio(long idConvenio) {
        this.idConvenio = idConvenio;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    public BigDecimal getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(BigDecimal montoCuota) {
        this.montoCuota = montoCuota;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecfac != null ? idCorrRecfac.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboFacturacionConvenio)) {
            return false;
        }
        TbReciboFacturacionConvenio other = (TbReciboFacturacionConvenio) object;
        if ((this.idCorrRecfac == null && other.idCorrRecfac != null) || (this.idCorrRecfac != null && !this.idCorrRecfac.equals(other.idCorrRecfac))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.TbReciboFacturacionConvenio[ idCorrRecfac=" + idCorrRecfac + " ]";
    }
    
}
