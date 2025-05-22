/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import comercial.entity.TbSuministro;
import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author PK
 */
@Entity
@Table(name = "tb_proyecto_otass_padron_detalle_visita_documentos_adjuntos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findAll", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByIdDocumentoAdjunto", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.idDocumentoAdjunto = :idDocumentoAdjunto"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByIdTipoDocumentoAdjuntoT", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.idTipoDocumentoAdjuntoT = :idTipoDocumentoAdjuntoT"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByDesTipoDocumentoAdjuntoT", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.desTipoDocumentoAdjuntoT = :desTipoDocumentoAdjuntoT"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByUrl", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.url = :url"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByNombreArchivo", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByContentType", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByExtension", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.extension = :extension"),
    @NamedQuery(name = "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.findByDescripcion", query = "SELECT t FROM TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos t WHERE t.descripcion = :descripcion")})
public class TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_documento_adjunto")
    private Long idDocumentoAdjunto;  
    @Column(name = "num_inscripcion")
    private Long numInscripcion;    
//    @Basic(optional = false)
    @Column(name = "id_tipo_documento_adjunto_t")
    private String idTipoDocumentoAdjuntoT;
//    @Basic(optional = false)
    @Column(name = "des_tipo_documento_adjunto_t")
    private String desTipoDocumentoAdjuntoT;
    @Column(name = "descripcion")
    private String descripcion;
//    @Basic(optional = false)
    @Column(name = "url")
    private String url;
//    @Lob
//    @Column(name = "archivo")
//    private byte[] archivo;
//    @Basic(optional = false)
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
//    @Basic(optional = false)
    @Column(name = "content_type")
    private String contentType;
//    @Basic(optional = false)
    @Column(name = "extension")
    private String extension;    
    @JoinColumn(name = "id_padron_detalle_visita", referencedColumnName = "id_padron_detalle_visita")
    @ManyToOne
    private TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita;
//    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
//    @ManyToOne(optional = true)
//    private TbSuministro tbSuministro;

    public TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos() {
    }

    public TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos(Long idDocumentoAdjunto) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
    }

    public TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos(Long idDocumentoAdjunto, String idTipoDocumentoAdjuntoT, String desTipoDocumentoAdjuntoT, String url, String nombreArchivo, String contentType, String extension) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
        this.idTipoDocumentoAdjuntoT = idTipoDocumentoAdjuntoT;
        this.desTipoDocumentoAdjuntoT = desTipoDocumentoAdjuntoT;
        this.url = url;
        this.nombreArchivo = nombreArchivo;
        this.contentType = contentType;
        this.extension = extension;
    }

    public Long getIdDocumentoAdjunto() {
        return idDocumentoAdjunto;
    }

    public void setIdDocumentoAdjunto(Long idDocumentoAdjunto) {
        this.idDocumentoAdjunto = idDocumentoAdjunto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

//    public byte[] getArchivo() {
//        return archivo;
//    }
//
//    public void setArchivo(byte[] archivo) {
//        this.archivo = archivo;
//    }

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

    public TbProyectoOtassPadronDetalleVisita getTbProyectoOtassPadronDetalleVisita() {
        return tbProyectoOtassPadronDetalleVisita;
    }

    public void setTbProyectoOtassPadronDetalleVisita(TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita) {
        this.tbProyectoOtassPadronDetalleVisita = tbProyectoOtassPadronDetalleVisita;
    }
    
//    public TbSuministro getTbSuministro() {
//        return tbSuministro;
//    }
//
//    public void setTbSuministro(TbSuministro tbSuministro) {
//        this.tbSuministro = tbSuministro;
//    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumentoAdjunto != null ? idDocumentoAdjunto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos)) {
            return false;
        }
        TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos other = (TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos) object;
        if ((this.idDocumentoAdjunto == null && other.idDocumentoAdjunto != null) || (this.idDocumentoAdjunto != null && !this.idDocumentoAdjunto.equals(other.idDocumentoAdjunto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos[ idDocumentoAdjunto=" + idDocumentoAdjunto + " ]";
    }
    
}
