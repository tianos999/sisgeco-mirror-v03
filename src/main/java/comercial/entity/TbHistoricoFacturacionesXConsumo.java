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
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_historico_facturaciones_x_consumo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoFacturacionesXConsumo.findAll", query = "SELECT t FROM TbHistoricoFacturacionesXConsumo t"),
    @NamedQuery(name = "TbHistoricoFacturacionesXConsumo.findByNumCorrFacturacion", query = "SELECT t FROM TbHistoricoFacturacionesXConsumo t WHERE t.numCorrFacturacion = :numCorrFacturacion"),
    @NamedQuery(name = "TbHistoricoFacturacionesXConsumo.findByMontoFacturado", query = "SELECT t FROM TbHistoricoFacturacionesXConsumo t WHERE t.montoFacturado = :montoFacturado")})
public class TbHistoricoFacturacionesXConsumo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_corr_facturacion")
    private Long numCorrFacturacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_facturado")
    private BigDecimal montoFacturado;
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne
    private TbUnidadUso tbUnidadUso;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;

    public TbHistoricoFacturacionesXConsumo() {
    }

    public TbHistoricoFacturacionesXConsumo(Long numCorrFacturacion) {
        this.numCorrFacturacion = numCorrFacturacion;
    }

    public TbHistoricoFacturacionesXConsumo(Long numCorrFacturacion, BigDecimal montoFacturado) {
        this.numCorrFacturacion = numCorrFacturacion;
        this.montoFacturado = montoFacturado;
    }

    public Long getNumCorrFacturacion() {
        return numCorrFacturacion;
    }

    public void setNumCorrFacturacion(Long numCorrFacturacion) {
        this.numCorrFacturacion = numCorrFacturacion;
    }

    public BigDecimal getMontoFacturado() {
        return montoFacturado;
    }

    public void setMontoFacturado(BigDecimal montoFacturado) {
        this.montoFacturado = montoFacturado;
    }

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numCorrFacturacion != null ? numCorrFacturacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoFacturacionesXConsumo)) {
            return false;
        }
        TbHistoricoFacturacionesXConsumo other = (TbHistoricoFacturacionesXConsumo) object;
        if ((this.numCorrFacturacion == null && other.numCorrFacturacion != null) || (this.numCorrFacturacion != null && !this.numCorrFacturacion.equals(other.numCorrFacturacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbHistoricoFacturacionesXConsumo[ numCorrFacturacion=" + numCorrFacturacion + " ]";
    }
    
}
