/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author jacostap
 */
@Entity
@Table(name = "facturacion_electronica.tb_respuesta_ose_sunat")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRespuestaOseSunat.findAll", query = "SELECT t FROM TbRespuestaOseSunat t"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByTipoDeComprobante", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.tbRespuestaOseSunatPK.tipoDeComprobante = :tipoDeComprobante"),
    @NamedQuery(name = "TbRespuestaOseSunat.findBySerieDocumento", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.tbRespuestaOseSunatPK.serieDocumento = :serieDocumento"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByNumeroDocumento", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.tbRespuestaOseSunatPK.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByEnlace", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.enlace = :enlace"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByAceptadaPorSunat", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.aceptadaPorSunat = :aceptadaPorSunat"),
    @NamedQuery(name = "TbRespuestaOseSunat.findBySunatDescription", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.sunatDescription = :sunatDescription"),
    @NamedQuery(name = "TbRespuestaOseSunat.findBySunatNote", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.sunatNote = :sunatNote"),
    @NamedQuery(name = "TbRespuestaOseSunat.findBySunatResponsecode", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.sunatResponsecode = :sunatResponsecode"),
    @NamedQuery(name = "TbRespuestaOseSunat.findBySunatSoapError", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.sunatSoapError = :sunatSoapError"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByEnlaceDelPdf", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.enlaceDelPdf = :enlaceDelPdf"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByEnlaceDelXml", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.enlaceDelXml = :enlaceDelXml"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByEnlaceDelCdr", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.enlaceDelCdr = :enlaceDelCdr"),
    @NamedQuery(name = "TbRespuestaOseSunat.findByIdCorrComprobante", query = "SELECT t FROM TbRespuestaOseSunat t WHERE t.idCorrComprobante = :idCorrComprobante")})
public class TbRespuestaOseSunat implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbRespuestaOseSunatPK tbRespuestaOseSunatPK;
    @Basic(optional = false)
    @Column(name = "enlace")
    private String enlace;
    @Column(name = "aceptada_por_sunat")
    private Boolean aceptadaPorSunat;
    @Column(name = "sunat_description")
    private String sunatDescription;
    @Column(name = "sunat_note")
    private String sunatNote;
    @Column(name = "sunat_responsecode")
    private Integer sunatResponsecode;
    @Column(name = "sunat_soap_error")
    private String sunatSoapError;
    @Column(name = "enlace_del_pdf")
    private String enlaceDelPdf;
    @Column(name = "enlace_del_xml")
    private String enlaceDelXml;
    @Column(name = "enlace_del_cdr")
    private String enlaceDelCdr;
    @Column(name = "id_corr_comprobante")
    private long idCorrComprobante;

    public TbRespuestaOseSunat() {
    }

    public TbRespuestaOseSunat(TbRespuestaOseSunatPK tbRespuestaOseSunatPK) {
        this.tbRespuestaOseSunatPK = tbRespuestaOseSunatPK;
    }

    public TbRespuestaOseSunat(TbRespuestaOseSunatPK tbRespuestaOseSunatPK, String enlace) {
        this.tbRespuestaOseSunatPK = tbRespuestaOseSunatPK;
        this.enlace = enlace;
    }

    public TbRespuestaOseSunat(int tipoDeComprobante, String serieDocumento, String numeroDocumento) {
        this.tbRespuestaOseSunatPK = new TbRespuestaOseSunatPK(tipoDeComprobante, serieDocumento, numeroDocumento);
    }

    public TbRespuestaOseSunatPK getTbRespuestaOseSunatPK() {
        return tbRespuestaOseSunatPK;
    }

    public void setTbRespuestaOseSunatPK(TbRespuestaOseSunatPK tbRespuestaOseSunatPK) {
        this.tbRespuestaOseSunatPK = tbRespuestaOseSunatPK;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public Boolean getAceptadaPorSunat() {
        return aceptadaPorSunat;
    }

    public void setAceptadaPorSunat(Boolean aceptadaPorSunat) {
        this.aceptadaPorSunat = aceptadaPorSunat;
    }

    public String getSunatDescription() {
        return sunatDescription;
    }

    public void setSunatDescription(String sunatDescription) {
        this.sunatDescription = sunatDescription;
    }

    public String getSunatNote() {
        return sunatNote;
    }

    public void setSunatNote(String sunatNote) {
        this.sunatNote = sunatNote;
    }

    public Integer getSunatResponsecode() {
        return sunatResponsecode;
    }

    public void setSunatResponsecode(Integer sunatResponsecode) {
        this.sunatResponsecode = sunatResponsecode;
    }

    public String getSunatSoapError() {
        return sunatSoapError;
    }

    public void setSunatSoapError(String sunatSoapError) {
        this.sunatSoapError = sunatSoapError;
    }

    public String getEnlaceDelPdf() {
        return enlaceDelPdf;
    }

    public void setEnlaceDelPdf(String enlaceDelPdf) {
        this.enlaceDelPdf = enlaceDelPdf;
    }

    public String getEnlaceDelXml() {
        return enlaceDelXml;
    }

    public void setEnlaceDelXml(String enlaceDelXml) {
        this.enlaceDelXml = enlaceDelXml;
    }

    public String getEnlaceDelCdr() {
        return enlaceDelCdr;
    }

    public void setEnlaceDelCdr(String enlaceDelCdr) {
        this.enlaceDelCdr = enlaceDelCdr;
    }
    
    public long getIdCorrComprobante() {
        return idCorrComprobante;
    }

    public void setIdCorrComprobante(long idCorrComprobante) {
        this.idCorrComprobante = idCorrComprobante;
    }
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbRespuestaOseSunatPK != null ? tbRespuestaOseSunatPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRespuestaOseSunat)) {
            return false;
        }
        TbRespuestaOseSunat other = (TbRespuestaOseSunat) object;
        if ((this.tbRespuestaOseSunatPK == null && other.tbRespuestaOseSunatPK != null) || (this.tbRespuestaOseSunatPK != null && !this.tbRespuestaOseSunatPK.equals(other.tbRespuestaOseSunatPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRespuestaOseSunat[ tbRespuestaOseSunatPK=" + tbRespuestaOseSunatPK + " ]";
    }
    
}
