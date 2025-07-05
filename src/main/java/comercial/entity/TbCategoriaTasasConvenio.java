/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_categoria_tasas_convenio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCategoriaTasasConvenio.findAll", query = "SELECT t FROM TbCategoriaTasasConvenio t"),
    @NamedQuery(name = "TbCategoriaTasasConvenio.findByIdCorrCategoria", query = "SELECT t FROM TbCategoriaTasasConvenio t WHERE t.tbCategoriaTasasConvenioPK.idCorrCategoria = :idCorrCategoria"),
    @NamedQuery(name = "TbCategoriaTasasConvenio.findByIdTipoConvenioT", query = "SELECT t FROM TbCategoriaTasasConvenio t WHERE t.tbCategoriaTasasConvenioPK.idTipoConvenioT = :idTipoConvenioT"),
    @NamedQuery(name = "TbCategoriaTasasConvenio.findByTasa", query = "SELECT t FROM TbCategoriaTasasConvenio t WHERE t.tasa = :tasa")})
public class TbCategoriaTasasConvenio implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "tasa")
    private BigDecimal tasa;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbCategoria tbCategoria;

    public TbCategoriaTasasConvenio() {
    }

    public TbCategoriaTasasConvenio(TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK) {
        this.tbCategoriaTasasConvenioPK = tbCategoriaTasasConvenioPK;
    }

    public TbCategoriaTasasConvenio(TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK, BigDecimal tasa) {
        this.tbCategoriaTasasConvenioPK = tbCategoriaTasasConvenioPK;
        this.tasa = tasa;
    }

    public TbCategoriaTasasConvenio(long idCorrCategoria, String idTipoConvenioT) {
        this.tbCategoriaTasasConvenioPK = new TbCategoriaTasasConvenioPK(idCorrCategoria, idTipoConvenioT);
    }

    public TbCategoriaTasasConvenioPK getTbCategoriaTasasConvenioPK() {
        return tbCategoriaTasasConvenioPK;
    }

    public void setTbCategoriaTasasConvenioPK(TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK) {
        this.tbCategoriaTasasConvenioPK = tbCategoriaTasasConvenioPK;
    }

    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbCategoriaTasasConvenioPK != null ? tbCategoriaTasasConvenioPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCategoriaTasasConvenio)) {
            return false;
        }
        TbCategoriaTasasConvenio other = (TbCategoriaTasasConvenio) object;
        if ((this.tbCategoriaTasasConvenioPK == null && other.tbCategoriaTasasConvenioPK != null) || (this.tbCategoriaTasasConvenioPK != null && !this.tbCategoriaTasasConvenioPK.equals(other.tbCategoriaTasasConvenioPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "e.TbCategoriaTasasConvenio[ tbCategoriaTasasConvenioPK=" + tbCategoriaTasasConvenioPK + " ]";
    }
    
}
