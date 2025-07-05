/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_banco_empresa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbBancoEmpresa.findAll", query = "SELECT t FROM TbBancoEmpresa t"),
    @NamedQuery(name = "TbBancoEmpresa.findByIdCorrBancoEmpresa", query = "SELECT t FROM TbBancoEmpresa t WHERE t.idCorrBancoEmpresa = :idCorrBancoEmpresa"),
    @NamedQuery(name = "TbBancoEmpresa.findByDescripcion", query = "SELECT t FROM TbBancoEmpresa t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbBancoEmpresa.findByAbreviatura", query = "SELECT t FROM TbBancoEmpresa t WHERE t.abreviatura = :abreviatura")})
public class TbBancoEmpresa implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbBancoEmpresa")
    @SequenceGenerator(name="myGeneradorTbBancoEmpresa", sequenceName="tb_banco_empresa_id_corr_banco_empresa_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_banco_empresa")
    private Long idCorrBancoEmpresa;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "abreviatura")
    private String abreviatura;
    @Basic(optional = false)
    @Column(name = "flag_empresa_cta_cte")
    private boolean flagEmpresaCtaCte;
    @Column(name = "mask_num_operacion")
    private String maskNumOperacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbBancoEmpresa")
    private Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbBancoEmpresa")
    private Collection<TbBancoEmpresaCuentaCorriente> tbBancoEmpresaCuentaCorrienteCollection;
    @OneToMany(mappedBy = "tbBancoEmpresa")
    private Collection<TbCheque> tbChequeCollection;
    
    public TbBancoEmpresa() {
    }

    public TbBancoEmpresa(Long idCorrBancoEmpresa) {
        this.idCorrBancoEmpresa = idCorrBancoEmpresa;
    }

    public TbBancoEmpresa(Long idCorrBancoEmpresa, String descripcion, String abreviatura) {
        this.idCorrBancoEmpresa = idCorrBancoEmpresa;
        this.descripcion = descripcion;
        this.abreviatura = abreviatura;
    }

    public Long getIdCorrBancoEmpresa() {
        return idCorrBancoEmpresa;
    }

    public void setIdCorrBancoEmpresa(Long idCorrBancoEmpresa) {
        this.idCorrBancoEmpresa = idCorrBancoEmpresa;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }
    public boolean getFlagEmpresaCtaCte() {
        return flagEmpresaCtaCte;
    }

    public void setFlagEmpresaCtaCte(boolean flagEmpresaCtaCte) {
        this.flagEmpresaCtaCte = flagEmpresaCtaCte;
    }

    public String getMaskNumOperacion() {
        return maskNumOperacion;
    }

    public void setMaskNumOperacion(String maskNumOperacion) {
        this.maskNumOperacion = maskNumOperacion;
    }
    
    @XmlTransient
    public Collection<TbCheque> getTbChequeCollection() {
        return tbChequeCollection;
    }

    public void setTbChequeCollection(Collection<TbCheque> tbChequeCollection) {
        this.tbChequeCollection = tbChequeCollection;
    }
    
    @XmlTransient
    public Collection<TbDepositosComercialesVouchersBancarios> getTbDepositosComercialesVouchersBancariosCollection() {
        return tbDepositosComercialesVouchersBancariosCollection;
    }

    public void setTbDepositosComercialesVouchersBancariosCollection(Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection) {
        this.tbDepositosComercialesVouchersBancariosCollection = tbDepositosComercialesVouchersBancariosCollection;
    }

    @XmlTransient
    public Collection<TbBancoEmpresaCuentaCorriente> getTbBancoEmpresaCuentaCorrienteCollection() {
        return tbBancoEmpresaCuentaCorrienteCollection;
    }

    public void setTbBancoEmpresaCuentaCorrienteCollection(Collection<TbBancoEmpresaCuentaCorriente> tbBancoEmpresaCuentaCorrienteCollection) {
        this.tbBancoEmpresaCuentaCorrienteCollection = tbBancoEmpresaCuentaCorrienteCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrBancoEmpresa != null ? idCorrBancoEmpresa.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbBancoEmpresa)) {
            return false;
        }
        TbBancoEmpresa other = (TbBancoEmpresa) object;
        if ((this.idCorrBancoEmpresa == null && other.idCorrBancoEmpresa != null) || (this.idCorrBancoEmpresa != null && !this.idCorrBancoEmpresa.equals(other.idCorrBancoEmpresa))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbBancoEmpresa[ idCorrBancoEmpresa=" + idCorrBancoEmpresa + " ]";
    }
    
}
