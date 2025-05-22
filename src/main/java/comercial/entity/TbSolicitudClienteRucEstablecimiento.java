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
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_solicitud_cliente_ruc_establecimiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudClienteRucEstablecimiento.findAll", query = "SELECT t FROM TbSolicitudClienteRucEstablecimiento t"),
    @NamedQuery(name = "TbSolicitudClienteRucEstablecimiento.findByIdCorrSolicitudClienteRucEstablecimiento", query = "SELECT t FROM TbSolicitudClienteRucEstablecimiento t WHERE t.idCorrSolicitudClienteRucEstablecimiento = :idCorrSolicitudClienteRucEstablecimiento"),
    @NamedQuery(name = "TbSolicitudClienteRucEstablecimiento.findByIdTipoDocumentoT", query = "SELECT t FROM TbSolicitudClienteRucEstablecimiento t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbSolicitudClienteRucEstablecimiento.findByIdCliente", query = "SELECT t FROM TbSolicitudClienteRucEstablecimiento t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbSolicitudClienteRucEstablecimiento.findByRazonSocial", query = "SELECT t FROM TbSolicitudClienteRucEstablecimiento t WHERE t.razonSocial = :razonSocial")})
public class TbSolicitudClienteRucEstablecimiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_solicitud_cliente_ruc_establecimiento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSolicitudClienteRucEstablecimiento")
    @SequenceGenerator(name="myGeneradorTbSolicitudClienteRucEstablecimiento", sequenceName="se_corr_cliente_ruc_establecimiento",allocationSize=1)
    private Long idCorrSolicitudClienteRucEstablecimiento;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @Column(name = "razon_social")
    private String razonSocial;
    @OneToMany(mappedBy = "tbSolicitudClienteRucEstablecimiento")
    private Collection<TbSolicitudServicio> tbSolicitudServicioCollection;

    public TbSolicitudClienteRucEstablecimiento() {
    }

    public TbSolicitudClienteRucEstablecimiento(Long idCorrSolicitudClienteRucEstablecimiento) {
        this.idCorrSolicitudClienteRucEstablecimiento = idCorrSolicitudClienteRucEstablecimiento;
    }

    public TbSolicitudClienteRucEstablecimiento(Long idCorrSolicitudClienteRucEstablecimiento, String idTipoDocumentoT, String idCliente, String razonSocial) {
        this.idCorrSolicitudClienteRucEstablecimiento = idCorrSolicitudClienteRucEstablecimiento;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.razonSocial = razonSocial;
    }

    public Long getIdCorrSolicitudClienteRucEstablecimiento() {
        return idCorrSolicitudClienteRucEstablecimiento;
    }

    public void setIdCorrSolicitudClienteRucEstablecimiento(Long idCorrSolicitudClienteRucEstablecimiento) {
        this.idCorrSolicitudClienteRucEstablecimiento = idCorrSolicitudClienteRucEstablecimiento;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    @XmlTransient
    public Collection<TbSolicitudServicio> getTbSolicitudServicioCollection() {
        return tbSolicitudServicioCollection;
    }

    public void setTbSolicitudServicioCollection(Collection<TbSolicitudServicio> tbSolicitudServicioCollection) {
        this.tbSolicitudServicioCollection = tbSolicitudServicioCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSolicitudClienteRucEstablecimiento != null ? idCorrSolicitudClienteRucEstablecimiento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudClienteRucEstablecimiento)) {
            return false;
        }
        TbSolicitudClienteRucEstablecimiento other = (TbSolicitudClienteRucEstablecimiento) object;
        if ((this.idCorrSolicitudClienteRucEstablecimiento == null && other.idCorrSolicitudClienteRucEstablecimiento != null) || (this.idCorrSolicitudClienteRucEstablecimiento != null && !this.idCorrSolicitudClienteRucEstablecimiento.equals(other.idCorrSolicitudClienteRucEstablecimiento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudClienteRucEstablecimiento[ idCorrSolicitudClienteRucEstablecimiento=" + idCorrSolicitudClienteRucEstablecimiento + " ]";
    }
}
