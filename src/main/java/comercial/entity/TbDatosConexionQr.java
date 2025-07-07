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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_datos_conexion_qr")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDatosConexionQr.findAll", query = "SELECT t FROM TbDatosConexionQr t"),
    @NamedQuery(name = "TbDatosConexionQr.findByIdDatosConexionQr", query = "SELECT t FROM TbDatosConexionQr t WHERE t.idDatosConexionQr = :idDatosConexionQr"),
    @NamedQuery(name = "TbDatosConexionQr.findByMerchant", query = "SELECT t FROM TbDatosConexionQr t WHERE t.merchant = :merchant"),
    @NamedQuery(name = "TbDatosConexionQr.findByOrigin", query = "SELECT t FROM TbDatosConexionQr t WHERE t.origin = :origin"),
    @NamedQuery(name = "TbDatosConexionQr.findByAccessKey", query = "SELECT t FROM TbDatosConexionQr t WHERE t.accessKey = :accessKey"),
    @NamedQuery(name = "TbDatosConexionQr.findBySecretKey", query = "SELECT t FROM TbDatosConexionQr t WHERE t.secretKey = :secretKey"),
    @NamedQuery(name = "TbDatosConexionQr.findByFlagHabilitado", query = "SELECT t FROM TbDatosConexionQr t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbDatosConexionQr implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_datos_conexion_qr")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDatosConexionQr")
    @SequenceGenerator(name = "myGeneradorTbDatosConexionQr", sequenceName = "tb_datos_conexion_qr_id_datos_conexion_qr_seq", allocationSize = 1)
    private Long idDatosConexionQr;
    @Column(name = "merchant")
    private String merchant;
    @Column(name = "origin")
    private Integer origin;
    @Column(name = "access_key")
    private String accessKey;
    @Column(name = "secret_key")
    private String secretKey;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @Column(name = "security_api")
    private String securityApi;
    @Column(name = "requestqr_api")
    private String requestqrApi;
    @Column(name = "responseqr_api")
    private String responseqrApi;

    public TbDatosConexionQr() {
    }

    public TbDatosConexionQr(Long idDatosConexionQr) {
        this.idDatosConexionQr = idDatosConexionQr;
    }

    public Long getIdDatosConexionQr() {
        return idDatosConexionQr;
    }

    public void setIdDatosConexionQr(Long idDatosConexionQr) {
        this.idDatosConexionQr = idDatosConexionQr;
    }

    public String getMerchant() {
        return merchant;
    }

    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }

    public Integer getOrigin() {
        return origin;
    }

    public void setOrigin(Integer origin) {
        this.origin = origin;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public void setAccessKey(String accessKey) {
        this.accessKey = accessKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getSecurityApi() {
        return securityApi;
    }

    public void setSecurityApi(String securityApi) {
        this.securityApi = securityApi;
    }

    public String getRequestqrApi() {
        return requestqrApi;
    }

    public void setRequestqrApi(String requestqrApi) {
        this.requestqrApi = requestqrApi;
    }

    public String getResponseqrApi() {
        return responseqrApi;
    }

    public void setResponseqrApi(String responseqrApi) {
        this.responseqrApi = responseqrApi;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDatosConexionQr != null ? idDatosConexionQr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDatosConexionQr)) {
            return false;
        }
        TbDatosConexionQr other = (TbDatosConexionQr) object;
        if ((this.idDatosConexionQr == null && other.idDatosConexionQr != null) || (this.idDatosConexionQr != null && !this.idDatosConexionQr.equals(other.idDatosConexionQr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbDatosConexionQr[ idDatosConexionQr=" + idDatosConexionQr + " ]";
    }
    
}
