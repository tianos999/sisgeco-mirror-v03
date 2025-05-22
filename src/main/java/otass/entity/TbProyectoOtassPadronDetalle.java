/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronDetalle.findAll", query = "SELECT t FROM TbProyectoOtassPadronDetalle t"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalle.findByIdPadronDetalle", query = "SELECT t FROM TbProyectoOtassPadronDetalle t WHERE t.idPadronDetalle = :idPadronDetalle"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalle.findByNumInscripcion", query = "SELECT t FROM TbProyectoOtassPadronDetalle t WHERE t.numInscripcion = :numInscripcion")})
public class TbProyectoOtassPadronDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_padron_detalle")
    private Long idPadronDetalle;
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
    @JoinColumn(name = "id_padron", referencedColumnName = "id_padron")
    @ManyToOne(optional = false)
    private TbProyectoOtassPadron tbProyectoOtassPadron;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false)
    private TbProyectoOtass tbProyectoOtass;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPadronDetalle")
    private Collection<TbProyectoOtassPadronDetalleVisita> tbProyectoOtassPadronDetalleVisitaCollection;

    public TbProyectoOtassPadronDetalle() {
    }

    public TbProyectoOtassPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
    }

    public Long getIdPadronDetalle() {
        return idPadronDetalle;
    }

    public void setIdPadronDetalle(Long idPadronDetalle) {
        this.idPadronDetalle = idPadronDetalle;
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

    public TbProyectoOtassPadron getTbProyectoOtassPadron() {
        return tbProyectoOtassPadron;
    }

    public void setTbProyectoOtassPadron(TbProyectoOtassPadron tbProyectoOtassPadron) {
        this.tbProyectoOtassPadron = tbProyectoOtassPadron;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    @XmlTransient
    public Collection<TbProyectoOtassPadronDetalleVisita> getTbProyectoOtassPadronDetalleVisitaCollection() {
        return tbProyectoOtassPadronDetalleVisitaCollection;
    }

    public void setTbProyectoOtassPadronDetalleVisitaCollection(Collection<TbProyectoOtassPadronDetalleVisita> tbProyectoOtassPadronDetalleVisitaCollection) {
        this.tbProyectoOtassPadronDetalleVisitaCollection = tbProyectoOtassPadronDetalleVisitaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadronDetalle != null ? idPadronDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronDetalle)) {
            return false;
        }
        TbProyectoOtassPadronDetalle other = (TbProyectoOtassPadronDetalle) object;
        if ((this.idPadronDetalle == null && other.idPadronDetalle != null) || (this.idPadronDetalle != null && !this.idPadronDetalle.equals(other.idPadronDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPadronDetalle{" + "idPadronDetalle=" + idPadronDetalle + ", numInscripcion=" + numInscripcion + ", idCorrCategoria=" + idCorrCategoria + ", descCategoria=" + descCategoria + ", numMesesDeuda=" + numMesesDeuda + ", montoMesesDeuda=" + montoMesesDeuda + ", saldoCtaCte=" + saldoCtaCte + ", idSituacionConaguaT=" + idSituacionConaguaT + ", desSituacionConaguaT=" + desSituacionConaguaT + '}';
    }
    
}
