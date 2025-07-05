/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author jacos
 */
@Entity
@Table(name = "tb_ficha_ecoeficiencia_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findAll", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByIdCorrFichaEcoeficienciaDetalle", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.idCorrFichaEcoeficienciaDetalle = :idCorrFichaEcoeficienciaDetalle"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByIdIndicador", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.idIndicador = :idIndicador"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByConsumoTotal", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.consumoTotal = :consumoTotal"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByIdFlujoEcoefienciaT", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.idFlujoEcoefienciaT = :idFlujoEcoefienciaT"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByCosto", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.costo = :costo"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByCumplimientoEcoeficiencia", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.cumplimientoEcoeficiencia = :cumplimientoEcoeficiencia"),
    @NamedQuery(name = "TbFichaEcoeficienciaDetalle.findByUrlArchivo", query = "SELECT t FROM TbFichaEcoeficienciaDetalle t WHERE t.urlArchivo = :urlArchivo")})
public class TbFichaEcoeficienciaDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_ecoeficiencia_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbFichaEcoeficienciaDetalle")
    @SequenceGenerator(name="myGeneradorTbFichaEcoeficienciaDetalle", sequenceName="tb_ficha_ecoeficiencia_detalle_id_corr_ficha_ecoeficiencia_d47",allocationSize=1)
    private Long idCorrFichaEcoeficienciaDetalle;
    @Column(name = "id_indicador")
    private String idIndicador;
    @Column(name = "consumo_total")
    private BigDecimal consumoTotal;
    @Column(name = "id_flujo_ecoefiencia_t")
    private String idFlujoEcoefienciaT;
    @Column(name = "costo")
    private BigDecimal costo;
    @Column(name = "cumplimiento_ecoeficiencia")
    private Boolean cumplimientoEcoeficiencia;
    @Column(name = "url_archivo")
    private String urlArchivo;
    
    @JoinColumn(name = "id_corr_ficha_ecoeficiencia", referencedColumnName = "id_corr_ficha_ecoeficiencia")
    @ManyToOne(optional = false)
    private TbFichaEcoeficiencia tbFichaEcoeficiencia;

    public TbFichaEcoeficienciaDetalle() {
    }

    public TbFichaEcoeficienciaDetalle(Long idCorrFichaEcoeficienciaDetalle) {
        this.idCorrFichaEcoeficienciaDetalle = idCorrFichaEcoeficienciaDetalle;
    }
    
    public Long getIdCorrFichaEcoeficienciaDetalle() {
        return idCorrFichaEcoeficienciaDetalle;
    }

    public void setIdCorrFichaEcoeficienciaDetalle(Long idCorrFichaEcoeficienciaDetalle) {
        this.idCorrFichaEcoeficienciaDetalle = idCorrFichaEcoeficienciaDetalle;
    }

    public String getIdIndicador() {
        return idIndicador;
    }

    public void setIdIndicador(String idIndicador) {
        this.idIndicador = idIndicador;
    }
    
    public BigDecimal getConsumoTotal() {
        return consumoTotal;
    }

    public void setConsumoTotal(BigDecimal consumoTotal) {
        this.consumoTotal = consumoTotal;
    }

    public String getIdFlujoEcoefienciaT() {
        return idFlujoEcoefienciaT;
    }

    public void setIdFlujoEcoefienciaT(String idFlujoEcoefienciaT) {
        this.idFlujoEcoefienciaT = idFlujoEcoefienciaT;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public Boolean getCumplimientoEcoeficiencia() {
        return cumplimientoEcoeficiencia;
    }

    public void setCumplimientoEcoeficiencia(Boolean cumplimientoEcoeficiencia) {
        this.cumplimientoEcoeficiencia = cumplimientoEcoeficiencia;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }
    
    public TbFichaEcoeficiencia getTbFichaEcoeficiencia() {
        return tbFichaEcoeficiencia;
    }

    public void setTbFichaEcoeficiencia(TbFichaEcoeficiencia tbFichaEcoeficiencia) {
        this.tbFichaEcoeficiencia = tbFichaEcoeficiencia;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFichaEcoeficienciaDetalle != null ? idCorrFichaEcoeficienciaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaEcoeficienciaDetalle)) {
            return false;
        }
        TbFichaEcoeficienciaDetalle other = (TbFichaEcoeficienciaDetalle) object;
        if ((this.idCorrFichaEcoeficienciaDetalle == null && other.idCorrFichaEcoeficienciaDetalle != null) || (this.idCorrFichaEcoeficienciaDetalle != null && !this.idCorrFichaEcoeficienciaDetalle.equals(other.idCorrFichaEcoeficienciaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFichaEcoeficienciaDetalle[ idCorrFichaEcoeficienciaDetalle=" + idCorrFichaEcoeficienciaDetalle + " ]";
    }
    
}
