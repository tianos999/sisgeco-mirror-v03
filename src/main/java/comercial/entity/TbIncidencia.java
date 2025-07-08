/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.sql.Types;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.JdbcTypeCode;

/**
 *
 * @author aandres
 */
//tabla editada para proceso de incidencias
@Entity
@Table(name = "tb_incidencia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbIncidencia.findAll", query = "SELECT t FROM TbIncidencia t")
    , @NamedQuery(name = "TbIncidencia.findByIdCorrIncidencia", query = "SELECT t FROM TbIncidencia t WHERE t.idCorrIncidencia = :idCorrIncidencia")
//    , @NamedQuery(name = "TbIncidencia.findByDesTipoIncidencia", query = "SELECT t FROM TbIncidencia t WHERE t.desTipoIncidencia = :desTipoIncidencia")
    , @NamedQuery(name = "TbIncidencia.findByDescripcionIncidencia", query = "SELECT t FROM TbIncidencia t WHERE t.descripcionIncidencia = :descripcionIncidencia")    
    , @NamedQuery(name = "TbIncidencia.findByFechaIncidencia", query = "SELECT t FROM TbIncidencia t WHERE t.fechaIncidencia = :fechaIncidencia")
    , @NamedQuery(name = "TbIncidencia.findByFechaRegistroIncidencia", query = "SELECT t FROM TbIncidencia t WHERE t.fechaRegistroIncidencia = :fechaRegistroIncidencia")
    , @NamedQuery(name = "TbIncidencia.findByIdUsuarioRegistro", query = "SELECT t FROM TbIncidencia t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    , @NamedQuery(name = "TbIncidencia.findByNombreCompletoUsuarioRegistro", query = "SELECT t FROM TbIncidencia t WHERE t.nombreCompletoUsuarioRegistro = :nombreCompletoUsuarioRegistro")
    , @NamedQuery(name = "TbIncidencia.findByIdEstadoIncidenciaT", query = "SELECT t FROM TbIncidencia t WHERE t.idEstadoIncidenciaT = :idEstadoIncidenciaT")
    , @NamedQuery(name = "TbIncidencia.findByIdIncidenciaPrioridadT", query = "SELECT t FROM TbIncidencia t WHERE t.idIncidenciaPrioridadT = :idIncidenciaPrioridadT")
    , @NamedQuery(name = "TbIncidencia.findByIdTipoPlataformaT", query = "SELECT t FROM TbIncidencia t WHERE t.idTipoPlataformaT = :idTipoPlataformaT")
    , @NamedQuery(name = "TbIncidencia.findByIdTipoSoSmartphoneT", query = "SELECT t FROM TbIncidencia t WHERE t.idTipoSoSmartphoneT = :idTipoSoSmartphoneT")
    , @NamedQuery(name = "TbIncidencia.findByIdSmartphone", query = "SELECT t FROM TbIncidencia t WHERE t.idSmartphone = :idSmartphone")
    , @NamedQuery(name = "TbIncidencia.findByIdProvincia", query = "SELECT t FROM TbIncidencia t WHERE t.numZona = :numZona")
    , @NamedQuery(name = "TbIncidencia.findByIdDistrito", query = "SELECT t FROM TbIncidencia t WHERE t.numZona = :numZona")
    , @NamedQuery(name = "TbIncidencia.findByNumZona", query = "SELECT t FROM TbIncidencia t WHERE t.numZona = :numZona")
    , @NamedQuery(name = "TbIncidencia.findByNumVia", query = "SELECT t FROM TbIncidencia t WHERE t.numVia = :numVia")
    , @NamedQuery(name = "TbIncidencia.findByManzana", query = "SELECT t FROM TbIncidencia t WHERE t.manzana = :manzana")
    , @NamedQuery(name = "TbIncidencia.findByLote", query = "SELECT t FROM TbIncidencia t WHERE t.lote = :lote")
    , @NamedQuery(name = "TbIncidencia.findByNumero", query = "SELECT t FROM TbIncidencia t WHERE t.numero = :numero")
    , @NamedQuery(name = "TbIncidencia.findByDireccionCompleta", query = "SELECT t FROM TbIncidencia t WHERE t.direccionCompleta = :direccionCompleta")
    , @NamedQuery(name = "TbIncidencia.findByReferencia", query = "SELECT t FROM TbIncidencia t WHERE t.referencia = :referencia")
    , @NamedQuery(name = "TbIncidencia.findByUrl", query = "SELECT t FROM TbIncidencia t WHERE t.url = :url")
    , @NamedQuery(name = "TbIncidencia.findByNombreArchivo", query = "SELECT t FROM TbIncidencia t WHERE t.nombreArchivo = :nombreArchivo")
    , @NamedQuery(name = "TbIncidencia.findByContentType", query = "SELECT t FROM TbIncidencia t WHERE t.contentType = :contentType")
    , @NamedQuery(name = "TbIncidencia.findByExtension", query = "SELECT t FROM TbIncidencia t WHERE t.extension = :extension")})
public class TbIncidencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_incidencia")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbIncidencia")
    @SequenceGenerator(name = "myGeneradorTbIncidencia", sequenceName = "tb_incidencia_id_corr_incidencia_seq", allocationSize = 1)
    private Long idCorrIncidencia;
//    @Basic(optional = false)
//    @Column(name = "des_tipo_incidencia")
//    private String desTipoIncidencia;
    @Basic(optional = false)
    @Column(name = "descripcion_incidencia")
    private String descripcionIncidencia;
    @Basic(optional = false)
    @Column(name = "fecha_incidencia")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaIncidencia;
    @Basic(optional = false)
    @Column(name = "fecha_registro_incidencia")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroIncidencia;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_completo_usuario_registro")
    private String nombreCompletoUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Basic(optional = false)
    @Column(name = "id_estado_incidencia_t")
    private String idEstadoIncidenciaT;
    @Column(name = "id_incidencia_prioridad_t")
    private String idIncidenciaPrioridadT;
    @Basic(optional = false)
    @Column(name = "id_tipo_plataforma_t")
    private String idTipoPlataformaT;    
    @Column(name = "id_tipo_so_smartphone_t")
    private String idTipoSoSmartphoneT;
    @Column(name = "id_smartphone")
    private String idSmartphone;
    
    @Basic(optional = false)
    @Column(name = "num_seguimiento_ult")
    private int numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    
    @Column(name = "id_tipo_solicitante_incidencia_t")
    private String idTipoSolicitanteIncidenciaT;   
    @Column(name = "id_tipo_documento_solicitante_t")
    private String idTipoDocumentoSolicitanteT;   
    @Column(name = "id_solicitante")
    private String idSolicitante;
    @Column(name = "digito_verificador_solicitante")
    private String digitoVerificadorSolicitante;   
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;   
    @Column(name = "apellido_paterno_solicitante")
    private String apellidoPaternoSolicitante;   
    @Column(name = "apellido_materno_solicitante")
    private String apellidoMaternoSolicitante;   
    @Column(name = "nombre_completo_solicitante")
    private String nombreCompletoSolicitante;   
    @Column(name = "direccion_solicitante")
    private String direccionSolicitante;   
    @Column(name = "telefono_celular_solicitante")
    private String telefonoCelularSolicitante;   
    @Column(name = "telefono_fijo_solicitante")
    private String telefonoFijoSolicitante;   
    @Column(name = "email_solicitante")
    private String emailSolicitante;    
    
    @Column(name = "longitud")
    private Double longitud;    
    @Column(name = "latitud")
    private Double latitud;    
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "numero")
    private String numero;
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "direccion_formateada")
    private String direccionFormateada;
    @Column(name = "referencia")
    private String referencia;
    @Column(name = "enlace_google_maps")
    private String enlaceGoogleMaps;
    @Column(name = "enlace_gis")
    private String enlaceGis;
    @Column(name = "url")
    private String url;
    
    
    //@Type(type="org.hibernate.type.BinaryType") // TODO JAFETH
    @Lob
    @JdbcTypeCode(Types.VARBINARY)
    @Column(name = "archivo")
    private byte[] archivo;
    
    @Column(name = "nombre_archivo")
    private String nombreArchivo;
    @Column(name = "content_type")
    private String contentType;
    @Column(name = "extension")
    private String extension;
    @Transient    
    private Boolean flagIncidenciaRegistradaPorAppGIZ;
    
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_tipo_incidencia", referencedColumnName = "id_corr_tipo_incidencia")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbTipoIncidencia tbTipoIncidencia;    
    @OneToMany(mappedBy = "tbIncidencia")
    private Collection<TbSeguimientoIncidencia> tbSeguimientoIncidenciaCollection;

    public TbIncidencia() {
    }

    public TbIncidencia(Long idCorrIncidencia) {
        this.idCorrIncidencia = idCorrIncidencia;
    }

    public TbIncidencia(Long idCorrIncidencia, String desTipoIncidencia, Date fechaIncidencia, Date fechaRegistroIncidencia, String idUsuarioRegistro, String nombreCompletoUsuarioRegistro, String idEstadoIncidenciaT, String idTipoPlataformaT, String idTipoSoSmartphoneT, String idSmartphone, String url, String nombreArchivo, String contentType, String extension) {
        this.idCorrIncidencia = idCorrIncidencia;
//        this.desTipoIncidencia = desTipoIncidencia;
        this.fechaIncidencia = fechaIncidencia;
        this.fechaRegistroIncidencia = fechaRegistroIncidencia;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.nombreCompletoUsuarioRegistro = nombreCompletoUsuarioRegistro;
        this.idEstadoIncidenciaT = idEstadoIncidenciaT;
        this.idTipoPlataformaT = idTipoPlataformaT;
        this.idTipoSoSmartphoneT = idTipoSoSmartphoneT;
        this.idSmartphone = idSmartphone;
        this.url = url;
        this.nombreArchivo = nombreArchivo;
        this.contentType = contentType;
        this.extension = extension;
    }

    public Long getIdCorrIncidencia() {
        return idCorrIncidencia;
    }

    public void setIdCorrIncidencia(Long idCorrIncidencia) {
        this.idCorrIncidencia = idCorrIncidencia;
    }

//    public String getDesTipoIncidencia() {
//        return desTipoIncidencia;
//    }
//
//    public void setDesTipoIncidencia(String desTipoIncidencia) {
//        this.desTipoIncidencia = desTipoIncidencia;
//    }
    
    public String getDescripcionIncidencia() {
        return descripcionIncidencia;
    }

    public void setDescripcionIncidencia(String descripcionIncidencia) {
        this.descripcionIncidencia = descripcionIncidencia;
    }
    
    public Date getFechaIncidencia() {
        return fechaIncidencia;
    }

    public void setFechaIncidencia(Date fechaIncidencia) {
        this.fechaIncidencia = fechaIncidencia;
    }

    public Date getFechaRegistroIncidencia() {
        return fechaRegistroIncidencia;
    }

    public void setFechaRegistroIncidencia(Date fechaRegistroIncidencia) {
        this.fechaRegistroIncidencia = fechaRegistroIncidencia;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreCompletoUsuarioRegistro() {
        return nombreCompletoUsuarioRegistro;
    }

    public void setNombreCompletoUsuarioRegistro(String nombreCompletoUsuarioRegistro) {
        this.nombreCompletoUsuarioRegistro = nombreCompletoUsuarioRegistro;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }
    
    public String getIdEstadoIncidenciaT() {
        return idEstadoIncidenciaT;
    }

    public void setIdEstadoIncidenciaT(String idEstadoIncidenciaT) {
        this.idEstadoIncidenciaT = idEstadoIncidenciaT;
    }

    public String getIdIncidenciaPrioridadT() {
        return idIncidenciaPrioridadT;
    }

    public void setIdIncidenciaPrioridadT(String idIncidenciaPrioridadT) {
        this.idIncidenciaPrioridadT = idIncidenciaPrioridadT;
    }

    public String getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(String idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }

    public String getIdTipoSoSmartphoneT() {
        return idTipoSoSmartphoneT;
    }

    public void setIdTipoSoSmartphoneT(String idTipoSoSmartphoneT) {
        this.idTipoSoSmartphoneT = idTipoSoSmartphoneT;
    }

    public String getIdSmartphone() {
        return idSmartphone;
    }

    public void setIdSmartphone(String idSmartphone) {
        this.idSmartphone = idSmartphone;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }
    
    public String getIdTipoSolicitanteIncidenciaT() {
        return idTipoSolicitanteIncidenciaT;
    }

    public void setIdTipoSolicitanteIncidenciaT(String idTipoSolicitanteIncidenciaT) {
        this.idTipoSolicitanteIncidenciaT = idTipoSolicitanteIncidenciaT;
    }

    public String getIdTipoDocumentoSolicitanteT() {
        return idTipoDocumentoSolicitanteT;
    }

    public void setIdTipoDocumentoSolicitanteT(String idTipoDocumentoSolicitanteT) {
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
    }

    public String getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(String idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getDigitoVerificadorSolicitante() {
        return digitoVerificadorSolicitante;
    }

    public void setDigitoVerificadorSolicitante(String digitoVerificadorSolicitante) {
        this.digitoVerificadorSolicitante = digitoVerificadorSolicitante;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getApellidoPaternoSolicitante() {
        return apellidoPaternoSolicitante;
    }

    public void setApellidoPaternoSolicitante(String apellidoPaternoSolicitante) {
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
    }

    public String getApellidoMaternoSolicitante() {
        return apellidoMaternoSolicitante;
    }

    public void setApellidoMaternoSolicitante(String apellidoMaternoSolicitante) {
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
    }

    public String getNombreCompletoSolicitante() {
        return nombreCompletoSolicitante;
    }

    public void setNombreCompletoSolicitante(String nombreCompletoSolicitante) {
        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public String getTelefonoCelularSolicitante() {
        return telefonoCelularSolicitante;
    }

    public void setTelefonoCelularSolicitante(String telefonoCelularSolicitante) {
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
    }

    public String getTelefonoFijoSolicitante() {
        return telefonoFijoSolicitante;
    }

    public void setTelefonoFijoSolicitante(String telefonoFijoSolicitante) {
        this.telefonoFijoSolicitante = telefonoFijoSolicitante;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }
    
    public Double getLatitud() {
        return latitud;
    }

    public void setLatitud(Double latitud) {
        this.latitud = latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

    public void setLongitud(Double longitud) {
        this.longitud = longitud;
    }
    
    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }
    
    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public String getDireccionFormateada() {
        return direccionFormateada;
    }

    public void setDireccionFormateada(String direccionFormateada) {
        this.direccionFormateada = direccionFormateada;
    }
    
    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getEnlaceGoogleMaps() {
        return enlaceGoogleMaps;
    }

    public void setEnlaceGoogleMaps(String enlaceGoogleMaps) {
        this.enlaceGoogleMaps = enlaceGoogleMaps;
    }

    public String getEnlaceGis() {
        return enlaceGis;
    }

    public void setEnlaceGis(String enlaceGis) {
        this.enlaceGis = enlaceGis;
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

    public Boolean getFlagIncidenciaRegistradaPorAppGIZ() {
        return flagIncidenciaRegistradaPorAppGIZ;
    }

    public void setFlagIncidenciaRegistradaPorAppGIZ(Boolean flagIncidenciaRegistradaPorAppGIZ) {
        this.flagIncidenciaRegistradaPorAppGIZ = flagIncidenciaRegistradaPorAppGIZ;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbTipoIncidencia getTbTipoIncidencia() {
        return tbTipoIncidencia;
    }

    public void setTbTipoIncidencia(TbTipoIncidencia tbTipoIncidencia) {
        this.tbTipoIncidencia = tbTipoIncidencia;
    }
    
    @XmlTransient
    public Collection<TbSeguimientoIncidencia> getTbSeguimientoIncidenciaCollection() {
        return tbSeguimientoIncidenciaCollection;
    }

    public void setTbSeguimientoIncidenciaCollection(Collection<TbSeguimientoIncidencia> tbSeguimientoIncidenciaCollection) {
        this.tbSeguimientoIncidenciaCollection = tbSeguimientoIncidenciaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrIncidencia != null ? idCorrIncidencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbIncidencia)) {
            return false;
        }
        TbIncidencia other = (TbIncidencia) object;
        if ((this.idCorrIncidencia == null && other.idCorrIncidencia != null) || (this.idCorrIncidencia != null && !this.idCorrIncidencia.equals(other.idCorrIncidencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades2.TbIncidencia[ idCorrIncidencia=" + idCorrIncidencia + " ]";
    }
    
}
