/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_peticion_codigo_qr")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPeticionCodigoQr.findAll", query = "SELECT t FROM TbPeticionCodigoQr t"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByIdCorrPeticionCodigoQr", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.idCorrPeticionCodigoQr = :idCorrPeticionCodigoQr"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByFileEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.fileEnvio = :fileEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByOriginEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.originEnvio = :originEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByMerchantEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.merchantEnvio = :merchantEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByRowsEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.rowsEnvio = :rowsEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByNameFileProcessEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.nameFileProcessEnvio = :nameFileProcessEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByStatusCodeEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.statusCodeEnvio = :statusCodeEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByIdProcessEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.idProcessEnvio = :idProcessEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByDescriptionEnvio", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.descriptionEnvio = :descriptionEnvio"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByStatusCodeRespuesta", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.statusCodeRespuesta = :statusCodeRespuesta"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByDescriptionRespuesta", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.descriptionRespuesta = :descriptionRespuesta"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByStatusRespuesta", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.statusRespuesta = :statusRespuesta"),
    @NamedQuery(name = "TbPeticionCodigoQr.findByFileResponseRespuesta", query = "SELECT t FROM TbPeticionCodigoQr t WHERE t.fileResponseRespuesta = :fileResponseRespuesta")})
public class TbPeticionCodigoQr implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_peticion_codigo_qr")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbPeticionCodigoQr")
    @SequenceGenerator(name = "myGeneradorTbPeticionCodigoQr", sequenceName = "tb_peticion_codigo_qr_id_corr_peticion_codigo_qr_seq", allocationSize = 1)
    private Long idCorrPeticionCodigoQr;
    @Column(name = "file_envio")
    private String fileEnvio;
    @Column(name = "origin_envio")
    private String originEnvio;
    @Column(name = "merchant_envio")
    private String merchantEnvio;
    @Column(name = "rows_envio")
    private Integer rowsEnvio;
    @Column(name = "name_file_process_envio")
    private String nameFileProcessEnvio;
    @Column(name = "status_code_envio")
    private String statusCodeEnvio;
    @Column(name = "id_process_envio")
    private String idProcessEnvio;
    @Column(name = "description_envio")
    private String descriptionEnvio;
    @Column(name = "status_code_respuesta")
    private String statusCodeRespuesta;
    @Column(name = "description_respuesta")
    private String descriptionRespuesta;
    @Column(name = "status_respuesta")
    private String statusRespuesta;
    @Column(name = "file_response_respuesta")
    private String fileResponseRespuesta;
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
    @Column(name = "fecha_respuesta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRespuesta;
    @Column(name = "id_usuario_envio")
    private String idUsuarioEnvio;
    @Column(name = "id_usuario_respuesta")
    private String idUsuarioRespuesta;

    public TbPeticionCodigoQr() {
    }

    public TbPeticionCodigoQr(Long idCorrPeticionCodigoQr) {
        this.idCorrPeticionCodigoQr = idCorrPeticionCodigoQr;
    }

    public Long getIdCorrPeticionCodigoQr() {
        return idCorrPeticionCodigoQr;
    }

    public void setIdCorrPeticionCodigoQr(Long idCorrPeticionCodigoQr) {
        this.idCorrPeticionCodigoQr = idCorrPeticionCodigoQr;
    }

    public String getFileEnvio() {
        return fileEnvio;
    }

    public void setFileEnvio(String fileEnvio) {
        this.fileEnvio = fileEnvio;
    }

    public String getOriginEnvio() {
        return originEnvio;
    }

    public void setOriginEnvio(String originEnvio) {
        this.originEnvio = originEnvio;
    }

    public String getMerchantEnvio() {
        return merchantEnvio;
    }

    public void setMerchantEnvio(String merchantEnvio) {
        this.merchantEnvio = merchantEnvio;
    }

    public Integer getRowsEnvio() {
        return rowsEnvio;
    }

    public void setRowsEnvio(Integer rowsEnvio) {
        this.rowsEnvio = rowsEnvio;
    }

    public String getNameFileProcessEnvio() {
        return nameFileProcessEnvio;
    }

    public void setNameFileProcessEnvio(String nameFileProcessEnvio) {
        this.nameFileProcessEnvio = nameFileProcessEnvio;
    }

    public String getStatusCodeEnvio() {
        return statusCodeEnvio;
    }

    public void setStatusCodeEnvio(String statusCodeEnvio) {
        this.statusCodeEnvio = statusCodeEnvio;
    }

    public String getIdProcessEnvio() {
        return idProcessEnvio;
    }

    public void setIdProcessEnvio(String idProcessEnvio) {
        this.idProcessEnvio = idProcessEnvio;
    }

    public String getDescriptionEnvio() {
        return descriptionEnvio;
    }

    public void setDescriptionEnvio(String descriptionEnvio) {
        this.descriptionEnvio = descriptionEnvio;
    }

    public String getStatusCodeRespuesta() {
        return statusCodeRespuesta;
    }

    public void setStatusCodeRespuesta(String statusCodeRespuesta) {
        this.statusCodeRespuesta = statusCodeRespuesta;
    }

    public String getDescriptionRespuesta() {
        return descriptionRespuesta;
    }

    public void setDescriptionRespuesta(String descriptionRespuesta) {
        this.descriptionRespuesta = descriptionRespuesta;
    }

    public String getStatusRespuesta() {
        return statusRespuesta;
    }

    public void setStatusRespuesta(String statusRespuesta) {
        this.statusRespuesta = statusRespuesta;
    }

    public String getFileResponseRespuesta() {
        return fileResponseRespuesta;
    }

    public void setFileResponseRespuesta(String fileResponseRespuesta) {
        this.fileResponseRespuesta = fileResponseRespuesta;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Date getFechaRespuesta() {
        return fechaRespuesta;
    }

    public void setFechaRespuesta(Date fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }

    public String getIdUsuarioEnvio() {
        return idUsuarioEnvio;
    }

    public void setIdUsuarioEnvio(String idUsuarioEnvio) {
        this.idUsuarioEnvio = idUsuarioEnvio;
    }

    public String getIdUsuarioRespuesta() {
        return idUsuarioRespuesta;
    }

    public void setIdUsuarioRespuesta(String idUsuarioRespuesta) {
        this.idUsuarioRespuesta = idUsuarioRespuesta;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPeticionCodigoQr != null ? idCorrPeticionCodigoQr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPeticionCodigoQr)) {
            return false;
        }
        TbPeticionCodigoQr other = (TbPeticionCodigoQr) object;
        if ((this.idCorrPeticionCodigoQr == null && other.idCorrPeticionCodigoQr != null) || (this.idCorrPeticionCodigoQr != null && !this.idCorrPeticionCodigoQr.equals(other.idCorrPeticionCodigoQr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPeticionCodigoQr[ idCorrPeticionCodigoQr=" + idCorrPeticionCodigoQr + " ]";
    }

}
