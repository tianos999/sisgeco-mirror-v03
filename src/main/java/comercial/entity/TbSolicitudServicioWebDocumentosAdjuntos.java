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
 * @author jacos
 */
@Entity
@Table(name = "tb_solicitud_servicio_web_documentos_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findAll", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByNumDocumentoAdjuntoWeb", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.numDocumentoAdjuntoWeb = :numDocumentoAdjuntoWeb"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByIdTipoDocumentoAdjuntoT", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.idTipoDocumentoAdjuntoT = :idTipoDocumentoAdjuntoT"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByDesTipoDocumentoAdjuntoT", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.desTipoDocumentoAdjuntoT = :desTipoDocumentoAdjuntoT"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByUrl", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.url = :url"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByNombreArchivo", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByContentType", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByExtension", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.extension = :extension"),
    @NamedQuery(name = "TbSolicitudServicioWebDocumentosAdjuntos.findByDescripcion", query = "SELECT t FROM TbSolicitudServicioWebDocumentosAdjuntos t WHERE t.descripcion = :descripcion")})
public class TbSolicitudServicioWebDocumentosAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_documento_adjunto_web")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSolicitudServicioWebDocumentosAdjuntos")
    @SequenceGenerator(name="myGeneradorTbSolicitudServicioWebDocumentosAdjuntos", sequenceName="tb_solicitud_servicio_web_documen_num_documento_adjunto_web_seq",allocationSize=1)
    private Long numDocumentoAdjuntoWeb;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_adjunto_t")
    private String idTipoDocumentoAdjuntoT;
    @Basic(optional = false)
    @Column(name = "des_tipo_documento_adjunto_t")
    private String desTipoDocumentoAdjuntoT;
    @Basic(optional = false)
    @Column(name = "url")
    private String url;
    
    // @Type(type="org.hibernate.type.BinaryType") // TODO JAFETH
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
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_solicitud_servicio_web", referencedColumnName = "num_solicitud_servicio_web")
    @ManyToOne(optional = false)
    private TbSolicitudServicioWeb tbSolicitudServicioWeb;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSolicitudServicioWebDocumentosAdjuntos() {
    }

    public TbSolicitudServicioWebDocumentosAdjuntos(Long numDocumentoAdjuntoWeb) {
        this.numDocumentoAdjuntoWeb = numDocumentoAdjuntoWeb;
    }

    public TbSolicitudServicioWebDocumentosAdjuntos(Long numDocumentoAdjuntoWeb, String idTipoDocumentoAdjuntoT, String desTipoDocumentoAdjuntoT, String url, String nombreArchivo, String contentType, String extension) {
        this.numDocumentoAdjuntoWeb = numDocumentoAdjuntoWeb;
        this.idTipoDocumentoAdjuntoT = idTipoDocumentoAdjuntoT;
        this.desTipoDocumentoAdjuntoT = desTipoDocumentoAdjuntoT;
        this.url = url;
        this.nombreArchivo = nombreArchivo;
        this.contentType = contentType;
        this.extension = extension;
    }

    public Long getNumDocumentoAdjuntoWeb() {
        return numDocumentoAdjuntoWeb;
    }

    public void setNumDocumentoAdjuntoWeb(Long numDocumentoAdjuntoWeb) {
        this.numDocumentoAdjuntoWeb = numDocumentoAdjuntoWeb;
    }

    public String getIdTipoDocumentoAdjuntoT() {
        return idTipoDocumentoAdjuntoT;
    }

    public void setIdTipoDocumentoAdjuntoT(String idTipoDocumentoAdjuntoT) {
        this.idTipoDocumentoAdjuntoT = idTipoDocumentoAdjuntoT;
    }

    public String getDesTipoDocumentoAdjuntoT() {
        return desTipoDocumentoAdjuntoT;
    }

    public void setDesTipoDocumentoAdjuntoT(String desTipoDocumentoAdjuntoT) {
        this.desTipoDocumentoAdjuntoT = desTipoDocumentoAdjuntoT;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSolicitudServicioWeb getTbSolicitudServicioWeb() {
        return tbSolicitudServicioWeb;
    }

    public void setTbSolicitudServicioWeb(TbSolicitudServicioWeb tbSolicitudServicioWeb) {
        this.tbSolicitudServicioWeb = tbSolicitudServicioWeb;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numDocumentoAdjuntoWeb != null ? numDocumentoAdjuntoWeb.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioWebDocumentosAdjuntos)) {
            return false;
        }
        TbSolicitudServicioWebDocumentosAdjuntos other = (TbSolicitudServicioWebDocumentosAdjuntos) object;
        if ((this.numDocumentoAdjuntoWeb == null && other.numDocumentoAdjuntoWeb != null) || (this.numDocumentoAdjuntoWeb != null && !this.numDocumentoAdjuntoWeb.equals(other.numDocumentoAdjuntoWeb))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudServicioWebDocumentosAdjuntos[ numDocumentoAdjuntoWeb=" + numDocumentoAdjuntoWeb + " ]";
    }
    
}
