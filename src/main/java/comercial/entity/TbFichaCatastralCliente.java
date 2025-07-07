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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral_cliente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralCliente.findAll", query = "SELECT t FROM TbFichaCatastralCliente t"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByIdTipoDocumentoT", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByIdCliente", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByApellidoPaterno", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByApellidoMaterno", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByNombreCliente", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByTelefonoCliente", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.telefonoCliente = :telefonoCliente"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByCelularCliente", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.celularCliente = :celularCliente"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByIdTipoResponsableT", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.idTipoResponsableT = :idTipoResponsableT"),
    @NamedQuery(name = "TbFichaCatastralCliente.findByEmailCliente", query = "SELECT t FROM TbFichaCatastralCliente t WHERE t.emailCliente = :emailCliente")})
public class TbFichaCatastralCliente implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Basic(optional = false)
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "telefono_cliente")
    private String telefonoCliente;
    @Column(name = "celular_cliente")
    private String celularCliente;
    @Basic(optional = false)
    @Column(name = "id_tipo_responsable_t")
    private String idTipoResponsableT;
    @Column(name = "email_cliente")
    private String emailCliente;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;
    @Column(name = "flag_nombres_actualizados")
    private Boolean flagNombresActualizados;
    
    public TbFichaCatastralCliente() {
    }

    public TbFichaCatastralCliente(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralCliente(Long idCorrFicha, String idTipoDocumentoT, String idCliente, String apellidoPaterno, String apellidoMaterno, String nombreCliente, String idTipoResponsableT) {
        this.idCorrFicha = idCorrFicha;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idCliente = idCliente;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nombreCliente = nombreCliente;
        this.idTipoResponsableT = idTipoResponsableT;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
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

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getIdTipoResponsableT() {
        return idTipoResponsableT;
    }

    public void setIdTipoResponsableT(String idTipoResponsableT) {
        this.idTipoResponsableT = idTipoResponsableT;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    public Boolean getFlagNombresActualizados() {
        return flagNombresActualizados;
    }

    public void setFlagNombresActualizados(Boolean flagNombresActualizados) {
        this.flagNombresActualizados = flagNombresActualizados;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFicha != null ? idCorrFicha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralCliente)) {
            return false;
        }
        TbFichaCatastralCliente other = (TbFichaCatastralCliente) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastralCliente{" + "idCorrFicha=" + idCorrFicha + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", nombreCliente=" + nombreCliente + ", telefonoCliente=" + telefonoCliente + ", celularCliente=" + celularCliente + ", idTipoResponsableT=" + idTipoResponsableT + ", emailCliente=" + emailCliente + ", tbFichaCatastral=" + tbFichaCatastral + ", flagNombresActualizados=" + flagNombresActualizados + '}';
    }

    
    
}
