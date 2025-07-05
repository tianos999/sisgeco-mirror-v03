/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_historico_codigo_catastral")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findAll", query = "SELECT t FROM TbHistoricoCodigoCatastral t"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByNumHistorico", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.numHistorico = :numHistorico"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByIdProvincia", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByIdDistrito", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByIdSectorComercial", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.idSectorComercial = :idSectorComercial"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByIdManzana", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.idManzana = :idManzana"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByLote", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findBySublote", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.sublote = :sublote"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByCodCatastralAnterior", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.codCatastralAnterior = :codCatastralAnterior"),
    @NamedQuery(name = "TbHistoricoCodigoCatastral.findByCodCatastralNuevo", query = "SELECT t FROM TbHistoricoCodigoCatastral t WHERE t.codCatastralNuevo = :codCatastralNuevo")})
public class TbHistoricoCodigoCatastral implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_historico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbHistoricoCodigoCatastral")
    @SequenceGenerator(name="myGeneradorTbHistoricoCodigoCatastral", sequenceName="se_historico_codigo_catastral",allocationSize=1)
    private Integer numHistorico;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_sector_comercial")
    private int idSectorComercial;
    @Basic(optional = false)
    @Column(name = "id_manzana")
    private int idManzana;
    @Basic(optional = false)
    @Column(name = "lote")
    private int lote;
    @Basic(optional = false)
    @Column(name = "sublote")
    private int sublote;
    @Basic(optional = false)
    @Column(name = "cod_catastral_anterior")
    private String codCatastralAnterior;
    @Basic(optional = false)
    @Column(name = "cod_catastral_nuevo")
    private String codCatastralNuevo;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbPredio tbPredio;

    public TbHistoricoCodigoCatastral() {
    }

    public TbHistoricoCodigoCatastral(Integer numHistorico) {
        this.numHistorico = numHistorico;
    }

    public TbHistoricoCodigoCatastral(Integer numHistorico, int idProvincia, int idDistrito, int idSectorComercial, int idManzana, int lote, int sublote, String codCatastralAnterior, String codCatastralNuevo) {
        this.numHistorico = numHistorico;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idSectorComercial = idSectorComercial;
        this.idManzana = idManzana;
        this.lote = lote;
        this.sublote = sublote;
        this.codCatastralAnterior = codCatastralAnterior;
        this.codCatastralNuevo = codCatastralNuevo;
    }

    public Integer getNumHistorico() {
        return numHistorico;
    }

    public void setNumHistorico(Integer numHistorico) {
        this.numHistorico = numHistorico;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(int idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public int getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(int idManzana) {
        this.idManzana = idManzana;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public String getCodCatastralAnterior() {
        return codCatastralAnterior;
    }

    public void setCodCatastralAnterior(String codCatastralAnterior) {
        this.codCatastralAnterior = codCatastralAnterior;
    }

    public String getCodCatastralNuevo() {
        return codCatastralNuevo;
    }

    public void setCodCatastralNuevo(String codCatastralNuevo) {
        this.codCatastralNuevo = codCatastralNuevo;
    }

    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistorico != null ? numHistorico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoCodigoCatastral)) {
            return false;
        }
        TbHistoricoCodigoCatastral other = (TbHistoricoCodigoCatastral) object;
        if ((this.numHistorico == null && other.numHistorico != null) || (this.numHistorico != null && !this.numHistorico.equals(other.numHistorico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbHistoricoCodigoCatastral[ numHistorico=" + numHistorico + " ]";
    }
    
}
