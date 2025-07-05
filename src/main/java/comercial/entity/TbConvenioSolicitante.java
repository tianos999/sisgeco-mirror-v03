/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_convenio_solicitante")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioSolicitante.findAll", query = "SELECT t FROM TbConvenioSolicitante t"),
    @NamedQuery(name = "TbConvenioSolicitante.findByIdCorrConvenioSuministro", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.idCorrConvenioSuministro = :idCorrConvenioSuministro"),
    @NamedQuery(name = "TbConvenioSolicitante.findByIdTipoDocumentoT", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbConvenioSolicitante.findByIdSolicitante", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.idSolicitante = :idSolicitante"),
    @NamedQuery(name = "TbConvenioSolicitante.findByApellidoPaterno", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbConvenioSolicitante.findByApellidoMaterno", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbConvenioSolicitante.findByNombreCliente", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbConvenioSolicitante.findByEmailCliente", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.emailCliente = :emailCliente"),
    @NamedQuery(name = "TbConvenioSolicitante.findByTelefonoCliente", query = "SELECT t FROM TbConvenioSolicitante t WHERE t.telefonoCliente = :telefonoCliente")})
public class TbConvenioSolicitante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_suministro")
    private Long idCorrConvenioSuministro;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_solicitante")
    private String idSolicitante;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "email_cliente")
    private String emailCliente;
    @Column(name = "telefono_cliente")
    private String telefonoCliente;
    @JoinColumn(name = "id_corr_convenio_suministro", referencedColumnName = "id_corr_convenio_suministro", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbConveniosSuministro tbConveniosSuministro;

    public TbConvenioSolicitante() {
    }

    public TbConvenioSolicitante(Long idCorrConvenioSuministro) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
    }

    public TbConvenioSolicitante(Long idCorrConvenioSuministro, String idTipoDocumentoT, String idSolicitante) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idSolicitante = idSolicitante;
    }

    public Long getIdCorrConvenioSuministro() {
        return idCorrConvenioSuministro;
    }

    public void setIdCorrConvenioSuministro(Long idCorrConvenioSuministro) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(String idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public TbConveniosSuministro getTbConveniosSuministro() {
        return tbConveniosSuministro;
    }

    public void setTbConveniosSuministro(TbConveniosSuministro tbConveniosSuministro) {
        this.tbConveniosSuministro = tbConveniosSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioSuministro != null ? idCorrConvenioSuministro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioSolicitante)) {
            return false;
        }
        TbConvenioSolicitante other = (TbConvenioSolicitante) object;
        if ((this.idCorrConvenioSuministro == null && other.idCorrConvenioSuministro != null) || (this.idCorrConvenioSuministro != null && !this.idCorrConvenioSuministro.equals(other.idCorrConvenioSuministro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConvenioSolicitante[ idCorrConvenioSuministro=" + idCorrConvenioSuministro + " ]";
    }
    
}
