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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author kelly
 */
@Entity
@Table(name = "tb_ambito_tarifario_tarifa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findAll", query = "SELECT t FROM TbAmbitoTarifarioTarifa t"),
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findByIdCorrAmbitoTarifarioTarifa", query = "SELECT t FROM TbAmbitoTarifarioTarifa t WHERE t.idCorrAmbitoTarifarioTarifa = :idCorrAmbitoTarifarioTarifa"),
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findByIdTipoServicioT", query = "SELECT t FROM TbAmbitoTarifarioTarifa t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findByRangoMin", query = "SELECT t FROM TbAmbitoTarifarioTarifa t WHERE t.rangoMin = :rangoMin"),
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findByRangoMax", query = "SELECT t FROM TbAmbitoTarifarioTarifa t WHERE t.rangoMax = :rangoMax"),
    @NamedQuery(name = "TbAmbitoTarifarioTarifa.findByTarifa", query = "SELECT t FROM TbAmbitoTarifarioTarifa t WHERE t.tarifa = :tarifa")})
public class TbAmbitoTarifarioTarifa implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ambito_tarifario_tarifa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAmbitoTarifarioTarifa")
    @SequenceGenerator(name = "myGeneradorTbAmbitoTarifarioTarifa", sequenceName = "se_corr_ambito_tarifario_tarifa", allocationSize = 1)
    private Long idCorrAmbitoTarifarioTarifa;
    @Basic(optional = false)
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Basic(optional = false)
    @Column(name = "rango_min")
    private int rangoMin;
    @Basic(optional = false)
    @Column(name = "rango_max")
    private int rangoMax;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "tarifa")
    private BigDecimal tarifa;
    @JoinColumn(name = "ambito_tarifario_categoria", referencedColumnName = "id_ambito_tarifario_categoria")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria;

    public TbAmbitoTarifarioTarifa() {
    }

    public TbAmbitoTarifarioTarifa(Long idCorrAmbitoTarifarioTarifa) {
        this.idCorrAmbitoTarifarioTarifa = idCorrAmbitoTarifarioTarifa;
    }

    public TbAmbitoTarifarioTarifa(Long idCorrAmbitoTarifarioTarifa, String idTipoServicioT, int rangoMin, int rangoMax, BigDecimal tarifa) {
        this.idCorrAmbitoTarifarioTarifa = idCorrAmbitoTarifarioTarifa;
        this.idTipoServicioT = idTipoServicioT;
        this.rangoMin = rangoMin;
        this.rangoMax = rangoMax;
        this.tarifa = tarifa;
    }

    public Long getIdCorrAmbitoTarifarioTarifa() {
        return idCorrAmbitoTarifarioTarifa;
    }

    public void setIdCorrAmbitoTarifarioTarifa(Long idCorrAmbitoTarifarioTarifa) {
        this.idCorrAmbitoTarifarioTarifa = idCorrAmbitoTarifarioTarifa;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public int getRangoMin() {
        return rangoMin;
    }

    public void setRangoMin(int rangoMin) {
        this.rangoMin = rangoMin;
    }

    public int getRangoMax() {
        return rangoMax;
    }

    public void setRangoMax(int rangoMax) {
        this.rangoMax = rangoMax;
    }

    public BigDecimal getTarifa() {
        return tarifa;
    }

    public void setTarifa(BigDecimal tarifa) {
        this.tarifa = tarifa;
    }

    public TbAmbitoTarifarioCategoria getTbAmbitoTarifarioCategoria() {
        return tbAmbitoTarifarioCategoria;
    }

    public void setTbAmbitoTarifarioCategoria(TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria) {
        this.tbAmbitoTarifarioCategoria = tbAmbitoTarifarioCategoria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrAmbitoTarifarioTarifa != null ? idCorrAmbitoTarifarioTarifa.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAmbitoTarifarioTarifa)) {
            return false;
        }
        TbAmbitoTarifarioTarifa other = (TbAmbitoTarifarioTarifa) object;
        if ((this.idCorrAmbitoTarifarioTarifa == null && other.idCorrAmbitoTarifarioTarifa != null) || (this.idCorrAmbitoTarifarioTarifa != null && !this.idCorrAmbitoTarifarioTarifa.equals(other.idCorrAmbitoTarifarioTarifa))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAmbitoTarifarioTarifa[ idCorrAmbitoTarifarioTarifa=" + idCorrAmbitoTarifarioTarifa + " ]";
    }
}
