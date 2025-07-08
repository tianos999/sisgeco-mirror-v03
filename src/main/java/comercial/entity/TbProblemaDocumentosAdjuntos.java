/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.sql.Types;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_problema_documentos_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findAll", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t"),
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findByNumDocumentoAdjunto", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t WHERE t.numDocumentoAdjunto = :numDocumentoAdjunto"),
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findByUrl", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t WHERE t.url = :url"),
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findByNombreArchivo", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findByContentType", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbProblemaDocumentosAdjuntos.findByExtension", query = "SELECT t FROM TbProblemaDocumentosAdjuntos t WHERE t.extension = :extension")})
public class TbProblemaDocumentosAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbProblemaDocumentosAdjuntos")
    @SequenceGenerator(name = "myGeneradorTbProblemaDocumentosAdjuntos", sequenceName = "se_problema_documentos_adjuntos", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "num_documento_adjunto")
    private Long numDocumentoAdjunto;
//    @Column(name = "id_corr_tb_problemas")
//    private Long idCorrTbProblemas;
    @Basic(optional = false)
    @Column(name = "url")
    private String url;
    
    //@Type(type="org.hibernate.type.BinaryType") // para que pueda guardar en BD (error oid) -- // TODO JAFETH
    @Lob
    @JdbcTypeCode(Types.VARBINARY)
    @Column(name = "archivo")
    private byte[] archivo;
    
    @Basic(optional = false)
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Basic(optional = false)
    @Column(name = "content_type")
    private String contentType;
    @Basic(optional = false)
    @Column(name = "extension")
    private String extension;
    @JoinColumn(name = "id_corr_tb_problemas", referencedColumnName = "id_corr_tb_problemas")
    @ManyToOne
    private TbProblema tbProblema;

    public TbProblemaDocumentosAdjuntos() {
    }

    public TbProblemaDocumentosAdjuntos(Long numDocumentoAdjunto) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
    }

    public TbProblemaDocumentosAdjuntos(Long numDocumentoAdjunto, String url, String nombreArchivo, String contentType, String extension) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
        this.url = url;
        this.nombreArchivo = nombreArchivo;
        this.contentType = contentType;
        this.extension = extension;
    }
    /*
    public Long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }
    */    
    public Long getNumDocumentoAdjunto() {
        return numDocumentoAdjunto;
    }

    public void setNumDocumentoAdjunto(Long numDocumentoAdjunto) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public byte[] getArchivo() {
        return archivo;
    }

    public void setArchivo(byte[] archivo) {
        this.archivo = archivo;
    }
    
    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public TbProblema getTbProblema() {
        return tbProblema;
    }

    public void setTbProblema(TbProblema tbProblema) {
        this.tbProblema = tbProblema;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDocumentoAdjunto != null ? numDocumentoAdjunto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProblemaDocumentosAdjuntos)) {
            return false;
        }
        TbProblemaDocumentosAdjuntos other = (TbProblemaDocumentosAdjuntos) object;
        if ((this.numDocumentoAdjunto == null && other.numDocumentoAdjunto != null) || (this.numDocumentoAdjunto != null && !this.numDocumentoAdjunto.equals(other.numDocumentoAdjunto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProblemaDocumentosAdjuntos[ numDocumentoAdjunto=" + numDocumentoAdjunto + " ]";
    }
    
}
