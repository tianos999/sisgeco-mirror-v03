/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_base_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronBaseDetalle.findAll", query = "SELECT t FROM TbProyectoOtassPadronBaseDetalle t"),
    @NamedQuery(name = "TbProyectoOtassPadronBaseDetalle.findByIdPadronBaseDetalle", query = "SELECT t FROM TbProyectoOtassPadronBaseDetalle t WHERE t.idPadronBaseDetalle = :idPadronBaseDetalle"),
    @NamedQuery(name = "TbProyectoOtassPadronBaseDetalle.findByNumInscripcion", query = "SELECT t FROM TbProyectoOtassPadronBaseDetalle t WHERE t.numInscripcion = :numInscripcion")})
public class TbProyectoOtassPadronBaseDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron_base_detalle")
    private Long idPadronBaseDetalle;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_corr_categoria")
    private Integer idCorrCategoria;
    @Column(name = "desc_categoria")
    private String descCategoria;
    @Column(name = "num_meses_deuda")
    private Integer numMesesDeuda;
    @Column(name = "monto_meses_deuda")
    private BigDecimal montoMesesDeuda;
    
    @Column(name = "saldo_cta_cte")
    private BigDecimal saldoCtaCte;
    @Column(name = "id_situacion_conagua_t")
    private String idSituacionConaguaT;
    @Column(name = "des_situacion_conagua_t")
    private String desSituacionConaguaT;
    
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_padron_base", referencedColumnName = "id_padron_base")
    @ManyToOne(optional = false)
    private TbProyectoOtassPadronBase tbProyectoOtassPadronBase;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;    

    public TbProyectoOtassPadronBaseDetalle() {
    }

    public TbProyectoOtassPadronBaseDetalle(Long idPadronBaseDetalle) {
        this.idPadronBaseDetalle = idPadronBaseDetalle;
    }

    public Long getIdPadronBaseDetalle() {
        return idPadronBaseDetalle;
    }

    public void setIdPadronBaseDetalle(Long idPadronBaseDetalle) {
        this.idPadronBaseDetalle = idPadronBaseDetalle;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public Integer getNumMesesDeuda() {
        return numMesesDeuda;
    }

    public void setNumMesesDeuda(Integer numMesesDeuda) {
        this.numMesesDeuda = numMesesDeuda;
    }

    public BigDecimal getMontoMesesDeuda() {
        return montoMesesDeuda;
    }

    public void setMontoMesesDeuda(BigDecimal montoMesesDeuda) {
        this.montoMesesDeuda = montoMesesDeuda;
    }

    public BigDecimal getSaldoCtaCte() {
        return saldoCtaCte;
    }

    public void setSaldoCtaCte(BigDecimal saldoCtaCte) {
        this.saldoCtaCte = saldoCtaCte;
    }

    public String getIdSituacionConaguaT() {
        return idSituacionConaguaT;
    }

    public void setIdSituacionConaguaT(String idSituacionConaguaT) {
        this.idSituacionConaguaT = idSituacionConaguaT;
    }

    public String getDesSituacionConaguaT() {
        return desSituacionConaguaT;
    }

    public void setDesSituacionConaguaT(String desSituacionConaguaT) {
        this.desSituacionConaguaT = desSituacionConaguaT;
    }
    
    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }

    public TbProyectoOtassPadronBase getTbProyectoOtassPadronBase() {
        return tbProyectoOtassPadronBase;
    }

    public void setTbProyectoOtassPadronBase(TbProyectoOtassPadronBase tbProyectoOtassPadronBase) {
        this.tbProyectoOtassPadronBase = tbProyectoOtassPadronBase;
    }
        
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronBaseDetalle != null ? idPadronBaseDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronBaseDetalle)) {
            return false;
        }
        TbProyectoOtassPadronBaseDetalle other = (TbProyectoOtassPadronBaseDetalle) object;
        if ((this.idPadronBaseDetalle == null && other.idPadronBaseDetalle != null) || (this.idPadronBaseDetalle != null && !this.idPadronBaseDetalle.equals(other.idPadronBaseDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPadronBaseDetalle{" + "idPadronBaseDetalle=" + idPadronBaseDetalle + ", numInscripcion=" + numInscripcion + ", idCorrCategoria=" + idCorrCategoria + ", descCategoria=" + descCategoria + ", numMesesDeuda=" + numMesesDeuda + ", montoMesesDeuda=" + montoMesesDeuda + ", saldoCtaCte=" + saldoCtaCte + ", idSituacionConaguaT=" + idSituacionConaguaT + ", desSituacionConaguaT=" + desSituacionConaguaT + '}';
    }
    
}
