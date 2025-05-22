/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_cliente_ruc_establecimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbClienteRucEstablecimiento.findAll", query = "SELECT t FROM TbClienteRucEstablecimiento t"),
    @NamedQuery(name = "TbClienteRucEstablecimiento.findByIdCorrClienteRucEstablecimiento", query = "SELECT t FROM TbClienteRucEstablecimiento t WHERE t.idCorrClienteRucEstablecimiento = :idCorrClienteRucEstablecimiento"),
    @NamedQuery(name = "TbClienteRucEstablecimiento.findByRazonSocial", query = "SELECT t FROM TbClienteRucEstablecimiento t WHERE t.razonSocial = :razonSocial")})
public class TbClienteRucEstablecimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_cliente_ruc_establecimiento")    
    private Long idCorrClienteRucEstablecimiento;
    @Basic(optional = false)
    @Column(name = "razon_social")
    private String razonSocial;
    @JoinColumns({
        @JoinColumn(name = "id_tipo_documento_t", referencedColumnName = "id_tipo_documento_t"),
        @JoinColumn(name = "id_cliente", referencedColumnName = "id_cliente")})
    @ManyToOne(optional = false)
    private TbCliente tbCliente;
    @OneToMany(mappedBy = "tbClienteRucEstablecimiento")
    private Collection<TbSuministro> tbSuministroCollection;

    public TbClienteRucEstablecimiento() {
    }

    public TbClienteRucEstablecimiento(Long idCorrClienteRucEstablecimiento) {
        this.idCorrClienteRucEstablecimiento = idCorrClienteRucEstablecimiento;
    }

    public TbClienteRucEstablecimiento(Long idCorrClienteRucEstablecimiento, String razonSocial) {
        this.idCorrClienteRucEstablecimiento = idCorrClienteRucEstablecimiento;
        this.razonSocial = razonSocial;
    }

    public Long getIdCorrClienteRucEstablecimiento() {
        return idCorrClienteRucEstablecimiento;
    }

    public void setIdCorrClienteRucEstablecimiento(Long idCorrClienteRucEstablecimiento) {
        this.idCorrClienteRucEstablecimiento = idCorrClienteRucEstablecimiento;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public TbCliente getTbCliente() {
        return tbCliente;
    }

    public void setTbCliente(TbCliente tbCliente) {
        this.tbCliente = tbCliente;
    }

    public Collection<TbSuministro> getTbSuministroCollection() {
        return tbSuministroCollection;
    }

    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
        this.tbSuministroCollection = tbSuministroCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrClienteRucEstablecimiento != null ? idCorrClienteRucEstablecimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteRucEstablecimiento)) {
            return false;
        }
        TbClienteRucEstablecimiento other = (TbClienteRucEstablecimiento) object;
        if ((this.idCorrClienteRucEstablecimiento == null && other.idCorrClienteRucEstablecimiento != null) || (this.idCorrClienteRucEstablecimiento != null && !this.idCorrClienteRucEstablecimiento.equals(other.idCorrClienteRucEstablecimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbClienteRucEstablecimiento[ idCorrClienteRucEstablecimiento=" + idCorrClienteRucEstablecimiento + " ]";
    }
}
