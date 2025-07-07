/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_informe_consumo_atipico_historico_consumos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findAll", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByIdCorrInformeConsumoAtipicoHistoricoConsumos", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.idCorrInformeConsumoAtipicoHistoricoConsumos = :idCorrInformeConsumoAtipicoHistoricoConsumos"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByIdTipoPeriodoHistoricoT", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.idTipoPeriodoHistoricoT = :idTipoPeriodoHistoricoT"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByIdPeriodoMes", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByIdPeriodoAnio", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByIdOrigenConsumoT", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.idOrigenConsumoT = :idOrigenConsumoT"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByVolumenFacturado", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.volumenFacturado = :volumenFacturado"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByFlagReclamado", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.flagReclamado = :flagReclamado"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByFlagRefacturadoNota", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.flagRefacturadoNota = :flagRefacturadoNota"),
    @NamedQuery(name = "TbInformeConsumoAtipicoHistoricoConsumos.findByFlagRefacturadoPrefacturacion", query = "SELECT t FROM TbInformeConsumoAtipicoHistoricoConsumos t WHERE t.flagRefacturadoPrefacturacion = :flagRefacturadoPrefacturacion")})
public class TbInformeConsumoAtipicoHistoricoConsumos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_informe_consumo_atipico_historico_consumos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbInformeConsumoAtipicoHistoricoConsumos")
    @SequenceGenerator(name = "myGeneradorTbInformeConsumoAtipicoHistoricoConsumos", sequenceName = "tb_informe_consumo_atipico_hi_id_corr_informe_consumo_atipi_seq", allocationSize = 1)
    private Long idCorrInformeConsumoAtipicoHistoricoConsumos;
    @Size(max = 5)
    @Column(name = "id_tipo_periodo_historico_t")
    private String idTipoPeriodoHistoricoT;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "volumen_facturado")
    private int volumenFacturado;
    @Column(name = "flag_reclamado")
    private Boolean flagReclamado;
    @Column(name = "flag_refacturado_nota")
    private Boolean flagRefacturadoNota;
    @Column(name = "flag_refacturado_prefacturacion")
    private Boolean flagRefacturadoPrefacturacion;
    @Column(name = "id_corr_reclamo")
    private Long idCorrReclamo;
    @JoinColumn(name = "id_corr_informe_consumo_atipico_mes", referencedColumnName = "id_corr_informe_consumo_atipico_mes")
    @ManyToOne(optional = false)
    private TbInformeConsumoAtipicoMes idCorrInformeConsumoAtipicoMes;

    public TbInformeConsumoAtipicoHistoricoConsumos() {
    }

    public TbInformeConsumoAtipicoHistoricoConsumos(Long idCorrInformeConsumoAtipicoHistoricoConsumos) {
        this.idCorrInformeConsumoAtipicoHistoricoConsumos = idCorrInformeConsumoAtipicoHistoricoConsumos;
    }

    public TbInformeConsumoAtipicoHistoricoConsumos(Long idCorrInformeConsumoAtipicoHistoricoConsumos, String idOrigenConsumoT, int volumenFacturado) {
        this.idCorrInformeConsumoAtipicoHistoricoConsumos = idCorrInformeConsumoAtipicoHistoricoConsumos;
        this.idOrigenConsumoT = idOrigenConsumoT;
        this.volumenFacturado = volumenFacturado;
    }

    public Long getIdCorrInformeConsumoAtipicoHistoricoConsumos() {
        return idCorrInformeConsumoAtipicoHistoricoConsumos;
    }

    public void setIdCorrInformeConsumoAtipicoHistoricoConsumos(Long idCorrInformeConsumoAtipicoHistoricoConsumos) {
        this.idCorrInformeConsumoAtipicoHistoricoConsumos = idCorrInformeConsumoAtipicoHistoricoConsumos;
    }

    public String getIdTipoPeriodoHistoricoT() {
        return idTipoPeriodoHistoricoT;
    }

    public void setIdTipoPeriodoHistoricoT(String idTipoPeriodoHistoricoT) {
        this.idTipoPeriodoHistoricoT = idTipoPeriodoHistoricoT;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public int getVolumenFacturado() {
        return volumenFacturado;
    }

    public void setVolumenFacturado(int volumenFacturado) {
        this.volumenFacturado = volumenFacturado;
    }

    public Boolean getFlagReclamado() {
        return flagReclamado;
    }

    public void setFlagReclamado(Boolean flagReclamado) {
        this.flagReclamado = flagReclamado;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public Boolean getFlagRefacturadoNota() {
        return flagRefacturadoNota;
    }

    public void setFlagRefacturadoNota(Boolean flagRefacturadoNota) {
        this.flagRefacturadoNota = flagRefacturadoNota;
    }

    public Boolean getFlagRefacturadoPrefacturacion() {
        return flagRefacturadoPrefacturacion;
    }

    public void setFlagRefacturadoPrefacturacion(Boolean flagRefacturadoPrefacturacion) {
        this.flagRefacturadoPrefacturacion = flagRefacturadoPrefacturacion;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public TbInformeConsumoAtipicoMes getIdCorrInformeConsumoAtipicoMes() {
        return idCorrInformeConsumoAtipicoMes;
    }

    public void setIdCorrInformeConsumoAtipicoMes(TbInformeConsumoAtipicoMes idCorrInformeConsumoAtipicoMes) {
        this.idCorrInformeConsumoAtipicoMes = idCorrInformeConsumoAtipicoMes;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrInformeConsumoAtipicoHistoricoConsumos != null ? idCorrInformeConsumoAtipicoHistoricoConsumos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbInformeConsumoAtipicoHistoricoConsumos)) {
            return false;
        }
        TbInformeConsumoAtipicoHistoricoConsumos other = (TbInformeConsumoAtipicoHistoricoConsumos) object;
        if ((this.idCorrInformeConsumoAtipicoHistoricoConsumos == null && other.idCorrInformeConsumoAtipicoHistoricoConsumos != null) || (this.idCorrInformeConsumoAtipicoHistoricoConsumos != null && !this.idCorrInformeConsumoAtipicoHistoricoConsumos.equals(other.idCorrInformeConsumoAtipicoHistoricoConsumos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbInformeConsumoAtipicoHistoricoConsumos[ idCorrInformeConsumoAtipicoHistoricoConsumos=" + idCorrInformeConsumoAtipicoHistoricoConsumos + " ]";
    }
    
}
