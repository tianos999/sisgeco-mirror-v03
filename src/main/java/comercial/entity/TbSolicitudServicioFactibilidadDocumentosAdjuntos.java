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
 * @author Pk
 */
@Entity
@Table(name = "tb_solicitud_servicio_factibilidad_documentos_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findAll", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByNumDocumentoAdjunto", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.numDocumentoAdjunto = :numDocumentoAdjunto")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByIdTipoDocumentoAdjuntoT", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.idTipoDocumentoAdjuntoT = :idTipoDocumentoAdjuntoT")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByUrl", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.url = :url")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByNombreArchivo", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.nombreArchivo = :nombreArchivo")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByContentType", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.contentType = :contentType")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByExtension", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.extension = :extension")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidadDocumentosAdjuntos.findByDescripcion", query = "SELECT t FROM TbSolicitudServicioFactibilidadDocumentosAdjuntos t WHERE t.descripcion = :descripcion")})
public class TbSolicitudServicioFactibilidadDocumentosAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "num_documento_adjunto")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioFactibilidadDocumentosAdjuntos")
//    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioFactibilidadDocumentosAdjuntos", sequenceName = "se_solicitud_servicio_factibilidad_documentos_adjuntos", allocationSize = 1)      
    private Long numDocumentoAdjunto;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_adjunto_t")
    private String idTipoDocumentoAdjuntoT;
    @Basic(optional = false)
    @Column(name = "des_tipo_documento_adjunto_t")
    private String desTipoDocumentoAdjuntoT;
    @Basic(optional = false)
    @Column(name = "url")
    private String url;
    
    //@Type(type="org.hibernate.type.BinaryType") // para que pueda guardar en BD (error oid)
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
    @JoinColumn(name = "num_solicitud_servicio_factibilidad", referencedColumnName = "num_solicitud_servicio_factibilidad")
    @ManyToOne(optional = false)    
    private TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;    
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")    
    @ManyToOne//(optional = false)
    private TbSuministro tbSuministro;

    public TbSolicitudServicioFactibilidadDocumentosAdjuntos() {
    }

    public TbSolicitudServicioFactibilidadDocumentosAdjuntos(Long numDocumentoAdjunto) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
    }

    public TbSolicitudServicioFactibilidadDocumentosAdjuntos(Long numDocumentoAdjunto, String idTipoDocumentoAdjuntoT, String url, String nombreArchivo, String contentType, String extension) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
        this.idTipoDocumentoAdjuntoT = idTipoDocumentoAdjuntoT;
        this.url = url;
        this.nombreArchivo = nombreArchivo;
        this.contentType = contentType;
        this.extension = extension;
    }

    public Long getNumDocumentoAdjunto() {
        return numDocumentoAdjunto;
    }

    public void setNumDocumentoAdjunto(Long numDocumentoAdjunto) {
        this.numDocumentoAdjunto = numDocumentoAdjunto;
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

    public TbSolicitudServicioFactibilidad getTbSolicitudServicioFactibilidad() {
        return tbSolicitudServicioFactibilidad;
    }

    public void setTbSolicitudServicioFactibilidad(TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad) {
        this.tbSolicitudServicioFactibilidad = tbSolicitudServicioFactibilidad;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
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
        if (!(object instanceof TbSolicitudServicioFactibilidadDocumentosAdjuntos)) {
            return false;
        }
        TbSolicitudServicioFactibilidadDocumentosAdjuntos other = (TbSolicitudServicioFactibilidadDocumentosAdjuntos) object;
        if ((this.numDocumentoAdjunto == null && other.numDocumentoAdjunto != null) || (this.numDocumentoAdjunto != null && !this.numDocumentoAdjunto.equals(other.numDocumentoAdjunto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudServicioFactibilidadDocumentosAdjuntos[ numDocumentoAdjunto=" + numDocumentoAdjunto + " ]";
    }
    
}
