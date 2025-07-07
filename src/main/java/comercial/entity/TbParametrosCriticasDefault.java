/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_parametros_criticas_default")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbParametrosCriticasDefault.findAll", query = "SELECT t FROM TbParametrosCriticasDefault t"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByIdProvinciaCiclo", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.tbParametrosCriticasDefaultPK.idProvinciaCiclo = :idProvinciaCiclo"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByIdDistritoCiclo", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.tbParametrosCriticasDefaultPK.idDistritoCiclo = :idDistritoCiclo"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByIdCiclo", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.tbParametrosCriticasDefaultPK.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritDomestica", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritDomestica = :porcCritDomestica"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritDomestica2", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritDomestica2 = :porcCritDomestica2"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritComercial", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritComercial = :porcCritComercial"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritIndustrial", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritIndustrial = :porcCritIndustrial"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritSocial", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritSocial = :porcCritSocial"),
    @NamedQuery(name = "TbParametrosCriticasDefault.findByPorcCritEstatal", query = "SELECT t FROM TbParametrosCriticasDefault t WHERE t.porcCritEstatal = :porcCritEstatal")})
public class TbParametrosCriticasDefault implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbParametrosCriticasDefaultPK tbParametrosCriticasDefaultPK;
    @Basic(optional = false)
    @Column(name = "porc_crit_domestica")
    private int porcCritDomestica;
    @Basic(optional = false)
    @Column(name = "porc_crit_domestica2")
    private int porcCritDomestica2;
    @Basic(optional = false)
    @Column(name = "porc_crit_comercial")
    private int porcCritComercial;
    @Basic(optional = false)
    @Column(name = "porc_crit_industrial")
    private int porcCritIndustrial;
    @Basic(optional = false)
    @Column(name = "porc_crit_social")
    private int porcCritSocial;
    @Basic(optional = false)
    @Column(name = "porc_crit_estatal")
    private int porcCritEstatal;

    public TbParametrosCriticasDefault() {
    }

    public TbParametrosCriticasDefault(TbParametrosCriticasDefaultPK tbParametrosCriticasDefaultPK) {
        this.tbParametrosCriticasDefaultPK = tbParametrosCriticasDefaultPK;
    }

    public TbParametrosCriticasDefault(TbParametrosCriticasDefaultPK tbParametrosCriticasDefaultPK, int porcCritDomestica, int porcCritDomestica2, int porcCritComercial, int porcCritIndustrial, int porcCritSocial, int porcCritEstatal) {
        this.tbParametrosCriticasDefaultPK = tbParametrosCriticasDefaultPK;
        this.porcCritDomestica = porcCritDomestica;
        this.porcCritDomestica2 = porcCritDomestica2;
        this.porcCritComercial = porcCritComercial;
        this.porcCritIndustrial = porcCritIndustrial;
        this.porcCritSocial = porcCritSocial;
        this.porcCritEstatal = porcCritEstatal;
    }

    public TbParametrosCriticasDefault(int idProvinciaCiclo, int idDistritoCiclo, int idCiclo) {
        this.tbParametrosCriticasDefaultPK = new TbParametrosCriticasDefaultPK(idProvinciaCiclo, idDistritoCiclo, idCiclo);
    }

    public TbParametrosCriticasDefaultPK getTbParametrosCriticasDefaultPK() {
        return tbParametrosCriticasDefaultPK;
    }

    public void setTbParametrosCriticasDefaultPK(TbParametrosCriticasDefaultPK tbParametrosCriticasDefaultPK) {
        this.tbParametrosCriticasDefaultPK = tbParametrosCriticasDefaultPK;
    }

    public int getPorcCritDomestica() {
        return porcCritDomestica;
    }

    public void setPorcCritDomestica(int porcCritDomestica) {
        this.porcCritDomestica = porcCritDomestica;
    }

    public int getPorcCritDomestica2() {
        return porcCritDomestica2;
    }

    public void setPorcCritDomestica2(int porcCritDomestica2) {
        this.porcCritDomestica2 = porcCritDomestica2;
    }

    public int getPorcCritComercial() {
        return porcCritComercial;
    }

    public void setPorcCritComercial(int porcCritComercial) {
        this.porcCritComercial = porcCritComercial;
    }

    public int getPorcCritIndustrial() {
        return porcCritIndustrial;
    }

    public void setPorcCritIndustrial(int porcCritIndustrial) {
        this.porcCritIndustrial = porcCritIndustrial;
    }

    public int getPorcCritSocial() {
        return porcCritSocial;
    }

    public void setPorcCritSocial(int porcCritSocial) {
        this.porcCritSocial = porcCritSocial;
    }

    public int getPorcCritEstatal() {
        return porcCritEstatal;
    }

    public void setPorcCritEstatal(int porcCritEstatal) {
        this.porcCritEstatal = porcCritEstatal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbParametrosCriticasDefaultPK != null ? tbParametrosCriticasDefaultPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbParametrosCriticasDefault)) {
            return false;
        }
        TbParametrosCriticasDefault other = (TbParametrosCriticasDefault) object;
        if ((this.tbParametrosCriticasDefaultPK == null && other.tbParametrosCriticasDefaultPK != null) || (this.tbParametrosCriticasDefaultPK != null && !this.tbParametrosCriticasDefaultPK.equals(other.tbParametrosCriticasDefaultPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "we.TbParametrosCriticasDefault[ tbParametrosCriticasDefaultPK=" + tbParametrosCriticasDefaultPK + " ]";
    }
    
}
