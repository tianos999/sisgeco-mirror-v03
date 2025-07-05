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
 * @author jacostap
 */
@Entity
@Table(name = "tb_banco_empresa_cuenta_corriente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbBancoEmpresaCuentaCorriente.findAll", query = "SELECT t FROM TbBancoEmpresaCuentaCorriente t"),
    @NamedQuery(name = "TbBancoEmpresaCuentaCorriente.findByIdCorrBancoEmpresaCuentaCorriente", query = "SELECT t FROM TbBancoEmpresaCuentaCorriente t WHERE t.idCorrBancoEmpresaCuentaCorriente = :idCorrBancoEmpresaCuentaCorriente"),
    @NamedQuery(name = "TbBancoEmpresaCuentaCorriente.findByNumeroCuentaCorriente", query = "SELECT t FROM TbBancoEmpresaCuentaCorriente t WHERE t.numeroCuentaCorriente = :numeroCuentaCorriente"),
    @NamedQuery(name = "TbBancoEmpresaCuentaCorriente.findByCuentaContableBancos", query = "SELECT t FROM TbBancoEmpresaCuentaCorriente t WHERE t.cuentaContableBancos = :cuentaContableBancos")})
public class TbBancoEmpresaCuentaCorriente implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbBancoEmpresaCuentaCorriente")
    @SequenceGenerator(name="myGeneradorTbBancoEmpresaCuentaCorriente", sequenceName="tb_banco_empresa_cuenta_corri_id_corr_banco_empresa_cuenta__seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_banco_empresa_cuenta_corriente")
    private Long idCorrBancoEmpresaCuentaCorriente;
    @Basic(optional = false)
    @Column(name = "numero_cuenta_corriente")
    private String numeroCuentaCorriente;
    @Basic(optional = false)
    @Column(name = "cuenta_contable_bancos")
    private String cuentaContableBancos;
    @JoinColumn(name = "id_corr_banco_empresa", referencedColumnName = "id_corr_banco_empresa")
    @ManyToOne(optional = false)
    private TbBancoEmpresa tbBancoEmpresa;

    public TbBancoEmpresaCuentaCorriente() {
    }

    public TbBancoEmpresaCuentaCorriente(Long idCorrBancoEmpresaCuentaCorriente) {
        this.idCorrBancoEmpresaCuentaCorriente = idCorrBancoEmpresaCuentaCorriente;
    }

    public TbBancoEmpresaCuentaCorriente(Long idCorrBancoEmpresaCuentaCorriente, String numeroCuentaCorriente, String cuentaContableBancos) {
        this.idCorrBancoEmpresaCuentaCorriente = idCorrBancoEmpresaCuentaCorriente;
        this.numeroCuentaCorriente = numeroCuentaCorriente;
        this.cuentaContableBancos = cuentaContableBancos;
    }

    public Long getIdCorrBancoEmpresaCuentaCorriente() {
        return idCorrBancoEmpresaCuentaCorriente;
    }

    public void setIdCorrBancoEmpresaCuentaCorriente(Long idCorrBancoEmpresaCuentaCorriente) {
        this.idCorrBancoEmpresaCuentaCorriente = idCorrBancoEmpresaCuentaCorriente;
    }

    public String getNumeroCuentaCorriente() {
        return numeroCuentaCorriente;
    }

    public void setNumeroCuentaCorriente(String numeroCuentaCorriente) {
        this.numeroCuentaCorriente = numeroCuentaCorriente;
    }

    public String getCuentaContableBancos() {
        return cuentaContableBancos;
    }

    public void setCuentaContableBancos(String cuentaContableBancos) {
        this.cuentaContableBancos = cuentaContableBancos;
    }

    public TbBancoEmpresa getTbBancoEmpresa() {
        return tbBancoEmpresa;
    }

    public void setTbBancoEmpresa(TbBancoEmpresa tbBancoEmpresa) {
        this.tbBancoEmpresa = tbBancoEmpresa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrBancoEmpresaCuentaCorriente != null ? idCorrBancoEmpresaCuentaCorriente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbBancoEmpresaCuentaCorriente)) {
            return false;
        }
        TbBancoEmpresaCuentaCorriente other = (TbBancoEmpresaCuentaCorriente) object;
        if ((this.idCorrBancoEmpresaCuentaCorriente == null && other.idCorrBancoEmpresaCuentaCorriente != null) || (this.idCorrBancoEmpresaCuentaCorriente != null && !this.idCorrBancoEmpresaCuentaCorriente.equals(other.idCorrBancoEmpresaCuentaCorriente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbBancoEmpresaCuentaCorriente[ idCorrBancoEmpresaCuentaCorriente=" + idCorrBancoEmpresaCuentaCorriente + " ]";
    }
    
}
