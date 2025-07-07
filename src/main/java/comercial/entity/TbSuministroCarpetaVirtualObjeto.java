/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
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
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_suministro_carpeta_virtual_objeto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findAll", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByIdSuministroCarpetaVirtualObjeto", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.idSuministroCarpetaVirtualObjeto = :idSuministroCarpetaVirtualObjeto"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByNumInscripcion", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByIdTipoObjetoCarpetaVirtualT", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.idTipoObjetoCarpetaVirtualT = :idTipoObjetoCarpetaVirtualT"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByDesTipoObjetoCarpetaVirtualT", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.desTipoObjetoCarpetaVirtualT = :desTipoObjetoCarpetaVirtualT"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByIdTipoArchivoT", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.idTipoArchivoT = :idTipoArchivoT"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByDesTipoArchivoT", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.desTipoArchivoT = :desTipoArchivoT"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByDescripcion", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByNombreArchivo", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByContentType", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByExtension", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.extension = :extension"),
    @NamedQuery(name = "TbSuministroCarpetaVirtualObjeto.findByUrl", query = "SELECT t FROM TbSuministroCarpetaVirtualObjeto t WHERE t.url = :url")})
public class TbSuministroCarpetaVirtualObjeto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    // @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_suministro_carpeta_virtual_objeto")
    private Long idSuministroCarpetaVirtualObjeto;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_origen_objeto_carpeta_virtual_t")
    private String idOrigenObjetoCarpetaVirtualT;
    @Column(name = "id_tipo_objeto_carpeta_virtual_t")
    private String idTipoObjetoCarpetaVirtualT;
    @Column(name = "des_tipo_objeto_carpeta_virtual_t")
    private String desTipoObjetoCarpetaVirtualT;
    @Column(name = "id_tipo_archivo_t")
    private String idTipoArchivoT;
    @Column(name = "des_tipo_archivo_t")
    private String desTipoArchivoT;
    @Column(name = "descripcion")
    private String descripcion;
    @Lob
    @Column(name = "archivo")
    private byte[] archivo;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "content_type")
    private String contentType;
    @Column(name = "extension")
    private String extension;
    @Column(name = "url")
    private String url;
    @JoinColumn(name = "id_suministro_carpeta_virtual", referencedColumnName = "id_suministro_carpeta_virtual")
    @ManyToOne
    private TbSuministroCarpetaVirtual tbSuministroCarpetaVirtual;

    public TbSuministroCarpetaVirtualObjeto() {
    }

    public TbSuministroCarpetaVirtualObjeto(Long idSuministroCarpetaVirtualObjeto) {
        this.idSuministroCarpetaVirtualObjeto = idSuministroCarpetaVirtualObjeto;
    }

    public Long getIdSuministroCarpetaVirtualObjeto() {
        return idSuministroCarpetaVirtualObjeto;
    }

    public void setIdSuministroCarpetaVirtualObjeto(Long idSuministroCarpetaVirtualObjeto) {
        this.idSuministroCarpetaVirtualObjeto = idSuministroCarpetaVirtualObjeto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdOrigenObjetoCarpetaVirtualT() {
        return idOrigenObjetoCarpetaVirtualT;
    }

    public void setIdOrigenObjetoCarpetaVirtualT(String idOrigenObjetoCarpetaVirtualT) {
        this.idOrigenObjetoCarpetaVirtualT = idOrigenObjetoCarpetaVirtualT;
    }
    
    public String getIdTipoObjetoCarpetaVirtualT() {
        return idTipoObjetoCarpetaVirtualT;
    }

    public void setIdTipoObjetoCarpetaVirtualT(String idTipoObjetoCarpetaVirtualT) {
        this.idTipoObjetoCarpetaVirtualT = idTipoObjetoCarpetaVirtualT;
    }

    public String getDesTipoObjetoCarpetaVirtualT() {
        return desTipoObjetoCarpetaVirtualT;
    }

    public void setDesTipoObjetoCarpetaVirtualT(String desTipoObjetoCarpetaVirtualT) {
        this.desTipoObjetoCarpetaVirtualT = desTipoObjetoCarpetaVirtualT;
    }

    public String getIdTipoArchivoT() {
        return idTipoArchivoT;
    }

    public void setIdTipoArchivoT(String idTipoArchivoT) {
        this.idTipoArchivoT = idTipoArchivoT;
    }

    public String getDesTipoArchivoT() {
        return desTipoArchivoT;
    }

    public void setDesTipoArchivoT(String desTipoArchivoT) {
        this.desTipoArchivoT = desTipoArchivoT;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public TbSuministroCarpetaVirtual getTbSuministroCarpetaVirtual() {
        return tbSuministroCarpetaVirtual;
    }

    public void setIdSuministroCarpetaVirtual(TbSuministroCarpetaVirtual tbSuministroCarpetaVirtual) {
        this.tbSuministroCarpetaVirtual = tbSuministroCarpetaVirtual;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSuministroCarpetaVirtualObjeto != null ? idSuministroCarpetaVirtualObjeto.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroCarpetaVirtualObjeto)) {
            return false;
        }
        TbSuministroCarpetaVirtualObjeto other = (TbSuministroCarpetaVirtualObjeto) object;
        if ((this.idSuministroCarpetaVirtualObjeto == null && other.idSuministroCarpetaVirtualObjeto != null) || (this.idSuministroCarpetaVirtualObjeto != null && !this.idSuministroCarpetaVirtualObjeto.equals(other.idSuministroCarpetaVirtualObjeto))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSuministroCarpetaVirtualObjeto[ idSuministroCarpetaVirtualObjeto=" + idSuministroCarpetaVirtualObjeto + " ]";
    }
    
}
