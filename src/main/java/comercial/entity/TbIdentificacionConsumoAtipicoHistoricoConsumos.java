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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_identificacion_consumo_atipico_historico_consumos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findAll", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByIdCorrIdentificacionConsumoAtipicoHistoricoConsumos", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.idCorrIdentificacionConsumoAtipicoHistoricoConsumos = :idCorrIdentificacionConsumoAtipicoHistoricoConsumos"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByIdTipoPeriodoHistoricoT", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.idTipoPeriodoHistoricoT = :idTipoPeriodoHistoricoT"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByIdPeriodoMes", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByIdPeriodoAnio", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByIdOrigenConsumoT", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.idOrigenConsumoT = :idOrigenConsumoT"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByVolumenFacturado", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.volumenFacturado = :volumenFacturado"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByFlagReclamado", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.flagReclamado = :flagReclamado"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByFlagRefacturadoNota", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.flagRefacturadoNota = :flagRefacturadoNota"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipicoHistoricoConsumos.findByFlagRefacturadoPrefacturacion", query = "SELECT t FROM TbIdentificacionConsumoAtipicoHistoricoConsumos t WHERE t.flagRefacturadoPrefacturacion = :flagRefacturadoPrefacturacion")})
public class TbIdentificacionConsumoAtipicoHistoricoConsumos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_identificacion_consumo_atipico_historico_consumos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbIdentificacionConsumoAtipicoHistoricoConsumos")
    @SequenceGenerator(name = "myGeneradorTbIdentificacionConsumoAtipicoHistoricoConsumos", sequenceName = "tb_identificacion_consumo_ati_id_corr_identificacion_consu_seq1", allocationSize = 1)
    private Long idCorrIdentificacionConsumoAtipicoHistoricoConsumos;
    @Column(name = "id_tipo_periodo_historico_t")
    private String idTipoPeriodoHistoricoT;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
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
    @JoinColumn(name = "id_corr_identificacion_consumo_atipico", referencedColumnName = "id_corr_identificacion_consumo_atipico")
    @ManyToOne(optional = false)
    private TbIdentificacionConsumoAtipico idCorrIdentificacionConsumoAtipico;

    public TbIdentificacionConsumoAtipicoHistoricoConsumos() {
    }

    public TbIdentificacionConsumoAtipicoHistoricoConsumos(Long idCorrIdentificacionConsumoAtipicoHistoricoConsumos) {
        this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos = idCorrIdentificacionConsumoAtipicoHistoricoConsumos;
    }

    public TbIdentificacionConsumoAtipicoHistoricoConsumos(Long idCorrIdentificacionConsumoAtipicoHistoricoConsumos, String idOrigenConsumoT, int volumenFacturado) {
        this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos = idCorrIdentificacionConsumoAtipicoHistoricoConsumos;
        this.idOrigenConsumoT = idOrigenConsumoT;
        this.volumenFacturado = volumenFacturado;
    }

    public Long getIdCorrIdentificacionConsumoAtipicoHistoricoConsumos() {
        return idCorrIdentificacionConsumoAtipicoHistoricoConsumos;
    }

    public void setIdCorrIdentificacionConsumoAtipicoHistoricoConsumos(Long idCorrIdentificacionConsumoAtipicoHistoricoConsumos) {
        this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos = idCorrIdentificacionConsumoAtipicoHistoricoConsumos;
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

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public TbIdentificacionConsumoAtipico getIdCorrIdentificacionConsumoAtipico() {
        return idCorrIdentificacionConsumoAtipico;
    }

    public void setIdCorrIdentificacionConsumoAtipico(TbIdentificacionConsumoAtipico idCorrIdentificacionConsumoAtipico) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrIdentificacionConsumoAtipicoHistoricoConsumos != null ? idCorrIdentificacionConsumoAtipicoHistoricoConsumos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbIdentificacionConsumoAtipicoHistoricoConsumos)) {
            return false;
        }
        TbIdentificacionConsumoAtipicoHistoricoConsumos other = (TbIdentificacionConsumoAtipicoHistoricoConsumos) object;
        if ((this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos == null && other.idCorrIdentificacionConsumoAtipicoHistoricoConsumos != null) || (this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos != null && !this.idCorrIdentificacionConsumoAtipicoHistoricoConsumos.equals(other.idCorrIdentificacionConsumoAtipicoHistoricoConsumos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbIdentificacionConsumoAtipicoHistoricoConsumos[ idCorrIdentificacionConsumoAtipicoHistoricoConsumos=" + idCorrIdentificacionConsumoAtipicoHistoricoConsumos + " ]";
    }
    
}
