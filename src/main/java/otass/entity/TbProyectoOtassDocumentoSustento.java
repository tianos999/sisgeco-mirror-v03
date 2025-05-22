/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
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
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_documento_sustento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findAll", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByIdDocumentoSustento", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.idDocumentoSustento = :idDocumentoSustento"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByIdMetaDetalle", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.idMetaDetalle = :idMetaDetalle"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByMonto", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByDescripcion", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByUrl", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.url = :url"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByNombreArchivo", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.nombreArchivo = :nombreArchivo"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByContentType", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.contentType = :contentType"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByExtension", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.extension = :extension"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbProyectoOtassDocumentoSustento.findByIdUsuarioRegistro", query = "SELECT t FROM TbProyectoOtassDocumentoSustento t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbProyectoOtassDocumentoSustento implements Serializable {

    private static final long serialVersionUID = 1L;    
    @Id
    @Basic(optional = false)
    @Column(name = "id_documento_sustento")
    private Long idDocumentoSustento;
    @Column(name = "id_meta_detalle")
    private Long idMetaDetalle;        
    @Column(name = "id_bien_servicio_detalle")
    private Long idBienServicioDetalle;
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "des_provincia")
    private String desProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "des_distrito")
    private String desDistrito;
    @Column(name = "id_tipo_documento_sustento_t")
    private Integer idTipoDocumentoSustentoT;
    @Column(name = "des_tipo_documento_sustento_t")
    private String desTipoDocumentoSustentoT;
    @Column(name = "codigo_documento_sustento")
    private String codigoDocumentoSustento;
    @Column(name = "fecha_documento_sustento")
    private Date fechaDocumentoSustento;
    @Column(name = "id_tipo_documento_origen_t")
    private Integer idTipoDocumentoOrigenT;
    @Column(name = "des_tipo_documento_origen_t")
    private String desTipoDocumentoOrigenT;
    @Column(name = "codigo_documento_origen")
    private String codigoDocumentoOrigen;
    @Column(name = "fecha_documento_origen")
    private Date fechaDocumentoOrigen;
    @Column(name = "id_tipo_documento_identidad_t")
    private Integer idTipoDocumentoIdentidadT;
    @Column(name = "num_documento_identidad")
    private String numDocumentoIdentidad;
    @Column(name = "nombre_razon_social")
    private String nombreRazonSocial;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation    
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "url")
    private String url;
//    @Lob
//    @Column(name = "archivo")
//    private byte[] archivo;
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "content_type")
    private String contentType;
    @Column(name = "extension")
    private String extension;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = true) 
    private TbProyectoOtass tbProyectoOtass;
    @OneToOne(mappedBy = "tbProyectoOtassDocumentoSustento")
    private TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle;
//    @OneToMany(mappedBy = "idDocumentoSustento")
//    private Collection<TbProyectoOtassBienesServiciosDetalle> tbProyectoOtassBienesServiciosDetalleCollection;    

    public TbProyectoOtassDocumentoSustento() {
    }

    public TbProyectoOtassDocumentoSustento(Long idDocumentoSustento) {
        this.idDocumentoSustento = idDocumentoSustento;
    }

    public TbProyectoOtassDocumentoSustento(Long idDocumentoSustento, Date fechaRegistro, String idUsuarioRegistro) {
        this.idDocumentoSustento = idDocumentoSustento;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdDocumentoSustento() {
        return idDocumentoSustento;
    }

    public void setIdDocumentoSustento(Long idDocumentoSustento) {
        this.idDocumentoSustento = idDocumentoSustento;
    }

    public Long getIdMetaDetalle() {
        return idMetaDetalle;
    }

    public void setIdMetaDetalle(Long idMetaDetalle) {
        this.idMetaDetalle = idMetaDetalle;
    }
    
    public Long getIdBienServicioDetalle() {
        return idBienServicioDetalle;
    }

    public void setIdBienServicioDetalle(Long idBienServicioDetalle) {
        this.idBienServicioDetalle = idBienServicioDetalle;
    }
    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }

    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }
    
    public Integer getIdTipoDocumentoSustentoT() {
        return idTipoDocumentoSustentoT;
    }

    public void setIdTipoDocumentoSustentoT(Integer idTipoDocumentoSustentoT) {
        this.idTipoDocumentoSustentoT = idTipoDocumentoSustentoT;
    }

    public String getDesTipoDocumentoSustentoT() {
        return desTipoDocumentoSustentoT;
    }

    public void setDesTipoDocumentoSustentoT(String desTipoDocumentoSustentoT) {
        this.desTipoDocumentoSustentoT = desTipoDocumentoSustentoT;
    }

    public String getCodigoDocumentoSustento() {
        return codigoDocumentoSustento;
    }

    public void setCodigoDocumentoSustento(String codigoDocumentoSustento) {
        this.codigoDocumentoSustento = codigoDocumentoSustento;
    }

    public Date getFechaDocumentoSustento() {
        return fechaDocumentoSustento;
    }

    public void setFechaDocumentoSustento(Date fechaDocumentoSustento) {
        this.fechaDocumentoSustento = fechaDocumentoSustento;
    }
    
    public Integer getIdTipoDocumentoOrigenT() {
        return idTipoDocumentoOrigenT;
    }

    public void setIdTipoDocumentoOrigenT(Integer idTipoDocumentoOrigenT) {
        this.idTipoDocumentoOrigenT = idTipoDocumentoOrigenT;
    }

    public String getDesTipoDocumentoOrigenT() {
        return desTipoDocumentoOrigenT;
    }

    public void setDesTipoDocumentoOrigenT(String desTipoDocumentoOrigenT) {
        this.desTipoDocumentoOrigenT = desTipoDocumentoOrigenT;
    }

    public String getCodigoDocumentoOrigen() {
        return codigoDocumentoOrigen;
    }

    public void setCodigoDocumentoOrigen(String codigoDocumentoOrigen) {
        this.codigoDocumentoOrigen = codigoDocumentoOrigen;
    }

    public Date getFechaDocumentoOrigen() {
        return fechaDocumentoOrigen;
    }

    public void setFechaDocumentoOrigen(Date fechaDocumentoOrigen) {
        this.fechaDocumentoOrigen = fechaDocumentoOrigen;
    }
    
    public Integer getIdTipoDocumentoIdentidadT() {
        return idTipoDocumentoIdentidadT;
    }

    public void setIdTipoDocumentoIdentidadT(Integer idTipoDocumentoIdentidadT) {
        this.idTipoDocumentoIdentidadT = idTipoDocumentoIdentidadT;
    }

    public String getNumDocumentoIdentidad() {
        return numDocumentoIdentidad;
    }

    public void setNumDocumentoIdentidad(String numDocumentoIdentidad) {
        this.numDocumentoIdentidad = numDocumentoIdentidad;
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }
    
    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
//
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

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }

    public TbProyectoOtassPersonalMetaDetalle getTbProyectoOtassPersonalMetaDetalle() {
        return tbProyectoOtassPersonalMetaDetalle;
    }

    public void setTbProyectoOtassPersonalMetaDetalle(TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle) {
        this.tbProyectoOtassPersonalMetaDetalle = tbProyectoOtassPersonalMetaDetalle;
    }
    
//    @XmlTransient
//    public Collection<TbProyectoOtassPersonalMetaDetalle> getTbProyectoOtassPersonalMetaDetalleCollection() {
//        return tbProyectoOtassPersonalMetaDetalleCollection;
//    }
//
//    public void setTbProyectoOtassPersonalMetaDetalleCollection(Collection<TbProyectoOtassPersonalMetaDetalle> tbProyectoOtassPersonalMetaDetalleCollection) {
//        this.tbProyectoOtassPersonalMetaDetalleCollection = tbProyectoOtassPersonalMetaDetalleCollection;
//    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDocumentoSustento != null ? idDocumentoSustento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassDocumentoSustento)) {
            return false;
        }
        TbProyectoOtassDocumentoSustento other = (TbProyectoOtassDocumentoSustento) object;
        if ((this.idDocumentoSustento == null && other.idDocumentoSustento != null) || (this.idDocumentoSustento != null && !this.idDocumentoSustento.equals(other.idDocumentoSustento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassDocumentoSustento{" + "idDocumentoSustento=" + idDocumentoSustento + ", idMetaDetalle=" + idMetaDetalle + ", idBienServicioDetalle=" + idBienServicioDetalle + ", nombreProyectoOtass=" + nombreProyectoOtass + ", idProvincia=" + idProvincia + ", desProvincia=" + desProvincia + ", idDistrito=" + idDistrito + ", desDistrito=" + desDistrito + ", idTipoDocumentoSustentoT=" + idTipoDocumentoSustentoT + ", desTipoDocumentoSustentoT=" + desTipoDocumentoSustentoT + ", codigoDocumentoSustento=" + codigoDocumentoSustento + ", fechaDocumentoSustento=" + fechaDocumentoSustento + ", idTipoDocumentoOrigenT=" + idTipoDocumentoOrigenT + ", desTipoDocumentoOrigenT=" + desTipoDocumentoOrigenT + ", codigoDocumentoOrigen=" + codigoDocumentoOrigen + ", fechaDocumentoOrigen=" + fechaDocumentoOrigen + ", idTipoDocumentoIdentidadT=" + idTipoDocumentoIdentidadT + ", numDocumentoIdentidad=" + numDocumentoIdentidad + ", nombreRazonSocial=" + nombreRazonSocial + ", monto=" + monto + ", descripcion=" + descripcion + ", url=" + url + ", nombreArchivo=" + nombreArchivo + ", contentType=" + contentType + ", extension=" + extension + ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }
      
}
