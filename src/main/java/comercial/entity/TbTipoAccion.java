/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_tipo_accion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoAccion.findAll", query = "SELECT t FROM TbTipoAccion t"),
    @NamedQuery(name = "TbTipoAccion.findByCodTipoAccion", query = "SELECT t FROM TbTipoAccion t WHERE t.codTipoAccion = :codTipoAccion"),
    @NamedQuery(name = "TbTipoAccion.findByDescripcionAccion", query = "SELECT t FROM TbTipoAccion t WHERE t.descripcionAccion = :descripcionAccion"),
    @NamedQuery(name = "TbTipoAccion.findByCostoAccion", query = "SELECT t FROM TbTipoAccion t WHERE t.costoAccion = :costoAccion"),
    @NamedQuery(name = "TbTipoAccion.findByTiempoRptaLimite", query = "SELECT t FROM TbTipoAccion t WHERE t.tiempoRptaLimite = :tiempoRptaLimite"),
    @NamedQuery(name = "TbTipoAccion.findByFlaqReqDetalle", query = "SELECT t FROM TbTipoAccion t WHERE t.flaqReqDetalle = :flaqReqDetalle"),
    @NamedQuery(name = "TbTipoAccion.findByIdCatAccionT", query = "SELECT t FROM TbTipoAccion t WHERE t.idCatAccionT = :idCatAccionT"),
    @NamedQuery(name = "TbTipoAccion.findByFlagRequiereSuministro", query = "SELECT t FROM TbTipoAccion t WHERE t.flagRequiereSuministro = :flagRequiereSuministro")})
public class TbTipoAccion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "cod_tipo_accion")
    private Integer codTipoAccion;
    @Column(name = "descripcion_accion")
    private String descripcionAccion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "costo_accion")
    private BigDecimal costoAccion;
    @Column(name = "tiempo_rpta_limite")
    private Integer tiempoRptaLimite;
    @Column(name = "flaq_req_detalle")
    private Boolean flaqReqDetalle;
    @Column(name = "id_cat_accion_t")
    private String idCatAccionT;
    @Basic(optional = false)
    @Column(name = "flag_requiere_suministro")
    private boolean flagRequiereSuministro;
    @Basic(optional = false)
    @Column(name = "flag_vigente")
    private boolean flagVigente;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoAccion")
    private Collection<TbTipoClasificacionAccionArea> tbTipoClasificacionAccionAreaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbTipoAccion")
    private Collection<TbMetas> tbMetasCollection;

    public TbTipoAccion() {
    }

    public TbTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public Integer getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getDescripcionAccion() {
        return descripcionAccion;
    }

    public void setDescripcionAccion(String descripcionAccion) {
        this.descripcionAccion = descripcionAccion;
    }

    public BigDecimal getCostoAccion() {
        return costoAccion;
    }

    public void setCostoAccion(BigDecimal costoAccion) {
        this.costoAccion = costoAccion;
    }

    public Integer getTiempoRptaLimite() {
        return tiempoRptaLimite;
    }

    public void setTiempoRptaLimite(Integer tiempoRptaLimite) {
        this.tiempoRptaLimite = tiempoRptaLimite;
    }

    public Boolean getFlaqReqDetalle() {
        return flaqReqDetalle;
    }

    public void setFlaqReqDetalle(Boolean flaqReqDetalle) {
        this.flaqReqDetalle = flaqReqDetalle;
    }

    public String getIdCatAccionT() {
        return idCatAccionT;
    }

    public void setIdCatAccionT(String idCatAccionT) {
        this.idCatAccionT = idCatAccionT;
    }
    
    public boolean getFlagRequiereSuministro() {
        return flagRequiereSuministro;
    }

    public void setFlagRequiereSuministro(boolean flagRequiereSuministro) {
        this.flagRequiereSuministro = flagRequiereSuministro;
    }
    
    public boolean getFlagVigente() {
        return flagVigente;
    }

    public void setFlagVigente(boolean flagVigente) {
        this.flagVigente = flagVigente;
    }
    
    @XmlTransient
    public Collection<TbTipoClasificacionAccionArea> getTbTipoClasificacionAccionAreaCollection() {
        return tbTipoClasificacionAccionAreaCollection;
    }

    public void setTbTipoClasificacionAccionAreaCollection(Collection<TbTipoClasificacionAccionArea> tbTipoClasificacionAccionAreaCollection) {
        this.tbTipoClasificacionAccionAreaCollection = tbTipoClasificacionAccionAreaCollection;
    }

    @XmlTransient
    public Collection<TbMetas> getTbMetasCollection() {
        return tbMetasCollection;
    }

    public void setTbMetasCollection(Collection<TbMetas> tbMetasCollection) {
        this.tbMetasCollection = tbMetasCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codTipoAccion != null ? codTipoAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoAccion)) {
            return false;
        }
        TbTipoAccion other = (TbTipoAccion) object;
        if ((this.codTipoAccion == null && other.codTipoAccion != null) || (this.codTipoAccion != null && !this.codTipoAccion.equals(other.codTipoAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTipoAccion[ codTipoAccion=" + codTipoAccion + " ]";
    }
    
}
