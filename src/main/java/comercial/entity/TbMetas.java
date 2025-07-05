/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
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
@Table(name = "tb_metas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMetas.findAll", query = "SELECT t FROM TbMetas t"),
    @NamedQuery(name = "TbMetas.findByCodTipoAccion", query = "SELECT t FROM TbMetas t WHERE t.tbMetasPK.codTipoAccion = :codTipoAccion"),
    @NamedQuery(name = "TbMetas.findByAnio", query = "SELECT t FROM TbMetas t WHERE t.tbMetasPK.anio = :anio"),
    @NamedQuery(name = "TbMetas.findByMes", query = "SELECT t FROM TbMetas t WHERE t.tbMetasPK.mes = :mes"),
    @NamedQuery(name = "TbMetas.findByValorMeta", query = "SELECT t FROM TbMetas t WHERE t.valorMeta = :valorMeta")})
public class TbMetas implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbMetasPK tbMetasPK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor_meta")
    private Double valorMeta;
    @JoinColumn(name = "cod_tipo_accion", referencedColumnName = "cod_tipo_accion", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbTipoAccion tbTipoAccion;

    public TbMetas() {
    }

    public TbMetas(TbMetasPK tbMetasPK) {
        this.tbMetasPK = tbMetasPK;
    }

    public TbMetas(int codTipoAccion, String anio, String mes) {
        this.tbMetasPK = new TbMetasPK(codTipoAccion, anio, mes);
    }

    public TbMetasPK getTbMetasPK() {
        return tbMetasPK;
    }

    public void setTbMetasPK(TbMetasPK tbMetasPK) {
        this.tbMetasPK = tbMetasPK;
    }

    public Double getValorMeta() {
        return valorMeta;
    }

    public void setValorMeta(Double valorMeta) {
        this.valorMeta = valorMeta;
    }

    public TbTipoAccion getTbTipoAccion() {
        return tbTipoAccion;
    }

    public void setTbTipoAccion(TbTipoAccion tbTipoAccion) {
        this.tbTipoAccion = tbTipoAccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbMetasPK != null ? tbMetasPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMetas)) {
            return false;
        }
        TbMetas other = (TbMetas) object;
        if ((this.tbMetasPK == null && other.tbMetasPK != null) || (this.tbMetasPK != null && !this.tbMetasPK.equals(other.tbMetasPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMetas[ tbMetasPK=" + tbMetasPK + " ]";
    }
    
}
