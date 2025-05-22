/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_medi_cate")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMediCate.findAll", query = "SELECT t FROM TbMediCate t"),
    @NamedQuery(name = "TbMediCate.findByIdMedidor", query = "SELECT t FROM TbMediCate t WHERE t.tbMediCatePK.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbMediCate.findByAmbcod", query = "SELECT t FROM TbMediCate t WHERE t.tbMediCatePK.ambcod = :ambcod"),
    @NamedQuery(name = "TbMediCate.findByCodCategoria", query = "SELECT t FROM TbMediCate t WHERE t.tbMediCatePK.codCategoria = :codCategoria"),
    @NamedQuery(name = "TbMediCate.findByDescCategoria", query = "SELECT t FROM TbMediCate t WHERE t.descCategoria = :descCategoria")})
public class TbMediCate implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbMediCatePK tbMediCatePK;
    @Column(name = "desc_categoria")
    private String descCategoria;
    @JoinColumn(name = "id_medidor", referencedColumnName = "id_medidor", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMedidor tbMedidor;

    public TbMediCate() {
    }

    public TbMediCate(TbMediCatePK tbMediCatePK) {
        this.tbMediCatePK = tbMediCatePK;
    }

    public TbMediCate(String idMedidor, int ambcod, int codCategoria) {
        this.tbMediCatePK = new TbMediCatePK(idMedidor, ambcod, codCategoria);
    }

    public TbMediCatePK getTbMediCatePK() {
        return tbMediCatePK;
    }

    public void setTbMediCatePK(TbMediCatePK tbMediCatePK) {
        this.tbMediCatePK = tbMediCatePK;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public TbMedidor getTbMedidor() {
        return tbMedidor;
    }

    public void setTbMedidor(TbMedidor tbMedidor) {
        this.tbMedidor = tbMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbMediCatePK != null ? tbMediCatePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMediCate)) {
            return false;
        }
        TbMediCate other = (TbMediCate) object;
        if ((this.tbMediCatePK == null && other.tbMediCatePK != null) || (this.tbMediCatePK != null && !this.tbMediCatePK.equals(other.tbMediCatePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMediCate[ tbMediCatePK=" + tbMediCatePK + " ]";
    }
    
}
