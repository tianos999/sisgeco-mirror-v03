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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_pruebas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaPruebas.findAll", query = "SELECT t FROM TbQuejaPruebas t"),
    @NamedQuery(name = "TbQuejaPruebas.findByIdCorrQuejaPruebas", query = "SELECT t FROM TbQuejaPruebas t WHERE t.idCorrQuejaPruebas = :idCorrQuejaPruebas"),
    @NamedQuery(name = "TbQuejaPruebas.findByIdTipoDocumentoAdjuntoT", query = "SELECT t FROM TbSolicitudServicioImpugnacionDocumentosAdjuntos t WHERE t.idTipoDocumentoAdjuntoT = :idTipoDocumentoAdjuntoT"),
    @NamedQuery(name = "TbQuejaPruebas.findByUrl", query = "SELECT t FROM TbSolicitudServicioImpugnacionDocumentosAdjuntos t WHERE t.url = :url"),
    @NamedQuery(name = "TbQuejaPruebas.findByNombreArchivo", query = "SELECT t FROM TbSolicitudServicioImpugnacionDocumentosAdjuntos t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbQuejaPruebas.findByContentType", query = "SELECT t FROM TbSolicitudServicioImpugnacionDocumentosAdjuntos t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbQuejaPruebas.findByExtension", query = "SELECT t FROM TbSolicitudServicioImpugnacionDocumentosAdjuntos t WHERE t.extension = :extension"),
    @NamedQuery(name = "TbQuejaPruebas.findByDescripcion", query = "SELECT t FROM TbQuejaPruebas t WHERE t.descripcion = :descripcion")})
public class TbQuejaPruebas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja_pruebas")
    private Long idCorrQuejaPruebas;
    
//    @Basic(optional = false)
    @Column(name = "id_tipo_documento_adjunto_t")
    private String idTipoDocumentoAdjuntoT;
//    @Basic(optional = false)
    @Column(name = "des_tipo_documento_adjunto_t")
    private String desTipoDocumentoAdjuntoT;
//    @Basic(optional = false)
    @Column(name = "url")
    private String url;
    
    @Lob
    //@Type(type="org.hibernate.type.BinaryType") // para que pueda guardar en BD (error oid) - // TODO JAFETH
    @JdbcTypeCode(Types.VARBINARY)
    @Column(name = "archivo")
    private byte[] archivo;
    
//    @Basic(optional = false)
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
//    @Basic(optional = false)
    @Column(name = "content_type")
    private String contentType;
//    @Basic(optional = false)
    @Column(name = "extension")
    private String extension;
    
//    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbQueja tbQueja;

    public TbQuejaPruebas() {
    }

    public TbQuejaPruebas(Long idCorrQuejaPruebas, String descripcion) {
        this.idCorrQuejaPruebas = idCorrQuejaPruebas;
        this.descripcion = descripcion;
    }


    public Long getIdCorrQuejaPruebas() {        
        return idCorrQuejaPruebas;
    }

    public void setIdCorrQuejaPruebas(Long idCorrQuejaPruebas) {        
        this.idCorrQuejaPruebas = idCorrQuejaPruebas;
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

    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }
}
