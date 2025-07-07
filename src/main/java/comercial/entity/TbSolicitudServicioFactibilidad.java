/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
/**
 *
 * @author Pk
 */
@Entity
@Table(name = "tb_solicitud_servicio_factibilidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioFactibilidad.findAll", query = "SELECT t FROM TbSolicitudServicioFactibilidad t")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNumSolicitudServicioFactibilidad", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.numSolicitudServicioFactibilidad = :numSolicitudServicioFactibilidad")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNombreCompletoTitular", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.nombreCompletoTitular = :nombreCompletoTitular")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdProvincia", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idProvincia = :idProvincia")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdDistrito", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idDistrito = :idDistrito")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByDireccionPredio", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.direccionPredio = :direccionPredio")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByFechaRegistro", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.fechaRegistro = :fechaRegistro")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByFechaConfirmacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.fechaConfirmacion = :fechaConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByFechaAnulacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.fechaAnulacion = :fechaAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdUsuarioRegistro", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdUsuarioAnulacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByMotivoAnulacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.motivoAnulacion = :motivoAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdEstadoAtencionT", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idEstadoAtencionT = :idEstadoAtencionT")        
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdTipoSolicitanteFactibilidadT", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idTipoSolicitanteFactibilidadT = :idTipoSolicitanteFactibilidadT")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdTipoDocumentoSolicitanteT", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idTipoDocumentoSolicitanteT = :idTipoDocumentoSolicitanteT")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idSolicitante = :idSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByDigitoVerificadorSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.digitoVerificadorSolicitante = :digitoVerificadorSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNombreSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.nombreSolicitante = :nombreSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByApellidoPaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.apellidoPaternoSolicitante = :apellidoPaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByApellidoMaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.apellidoMaternoSolicitante = :apellidoMaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNombreCompletoSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.nombreCompletoSolicitante = :nombreCompletoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByDireccionSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.direccionSolicitante = :direccionSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByTelefonoCelularSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.telefonoCelularSolicitante = :telefonoCelularSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByEmailSolicitante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.emailSolicitante = :emailSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdTipoDocumentoRepresentanteT", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idTipoDocumentoRepresentanteT = :idTipoDocumentoRepresentanteT")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idRepresentante = :idRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByDigitoVerificadorRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.digitoVerificadorRepresentante = :digitoVerificadorRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNombreRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.nombreRepresentante = :nombreRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByApellidoPaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.apellidoPaternoRepresentante = :apellidoPaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByApellidoMaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.apellidoMaternoRepresentante = :apellidoMaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNombreCompletoRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.nombreCompletoRepresentante = :nombreCompletoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByDireccionRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.direccionRepresentante = :direccionRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByTelefonoCelularRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.telefonoCelularRepresentante = :telefonoCelularRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByEmailRepresentante", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.emailRepresentante = :emailRepresentante")    
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByIdCorrCategoria", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.idCorrCategoria = :idCorrCategoria")    
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByNumDocumentosAdjuntos", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.numDocumentosAdjuntos = :numDocumentosAdjuntos")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByObservacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.observacion = :observacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByFlagConfirmado", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.flagConfirmado = :flagConfirmado")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findByTokenConfirmacion", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.tokenConfirmacion = :tokenConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioFactibilidad.findBySolicitudServicioFactibilidadConfirmado", query = "SELECT t FROM TbSolicitudServicioFactibilidad t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado and t.tokenConfirmacion = :tokenConfirmacion")
})
public class TbSolicitudServicioFactibilidad implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud_servicio_factibilidad")
    //SE VAN A GENERAR LOS ID A PARTIR DEL ULTIMO CORRELATIVO + 1 
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioFactibilidad")
//    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioFactibilidad", sequenceName = "se_solicitud_servicio_factibilidad", allocationSize = 1)    
    private Long numSolicitudServicioFactibilidad;
    
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitud_factibilidad_t")
    private String idTipoSolicitudFactibilidadT;    
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_confirmacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaConfirmacion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Basic(optional = false)
    @Column(name = "id_estado_atencion_t")
    private String idEstadoAtencionT;    
    //@Basic(optional = false)
    @Column(name = "id_tipo_documento_titular_t")
    private String idTipoDocumentoTitularT;
    //@Basic(optional = false)
    @Column(name = "id_titular")
    private String idTitular;
    //@Basic(optional = false)
    @Column(name = "nombre_titular")
    private String nombreTitular;
    //@Basic(optional = false)
    @Column(name = "apellido_paterno_titular")
    private String apellidoPaternoTitular;
    //@Basic(optional = false)
    @Column(name = "apellido_materno_titular")
    private String apellidoMaternoTitular;
    //@Basic(optional = false)
    @Column(name = "nombre_completo_titular")
    private String nombreCompletoTitular;
    /*@Basic(optional = false)
    @Column(name = "titular_suministro")
    private String titularSuministro;*/   
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante_factibilidad_t")
    private String idTipoSolicitanteFactibilidadT;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_solicitante_t")
    private String idTipoDocumentoSolicitanteT;
    @Basic(optional = false)
    @Column(name = "id_solicitante")
    private String idSolicitante;
    @Column(name = "digito_verificador_solicitante")
    private String digitoVerificadorSolicitante;
    @Basic(optional = false)
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Basic(optional = false)
    @Column(name = "apellido_paterno_solicitante")
    private String apellidoPaternoSolicitante;
    @Basic(optional = false)
    @Column(name = "apellido_materno_solicitante")
    private String apellidoMaternoSolicitante;
    @Basic(optional = false)
    @Column(name = "nombre_completo_solicitante")
    private String nombreCompletoSolicitante;    
    @Basic(optional = false)
    @Column(name = "telefono_celular_solicitante")
    private String telefonoCelularSolicitante;
    //@Basic(optional = false)
    @Column(name = "telefono_fijo_solicitante")
    private String telefonoFijoSolicitante;
    @Basic(optional = false)
    @Column(name = "email_solicitante")
    private String emailSolicitante;
    //DIRECCION SOLICITANTE
    @Basic(optional = false)
    @Column(name = "id_provincia_solicitante")
    private int idProvinciaSolicitante;
    @Basic(optional = false)
    @Column(name = "id_distrito_solicitante")
    private int idDistritoSolicitante;
    @Basic(optional = false)
    @Column(name = "num_zona_solicitante")
    private Integer numZonaSolicitante;    
    @Basic(optional = false)
    @Column(name = "num_via_solicitante")
    private Integer numViaSolicitante;    
    @Column(name = "manzana_solicitante")
    private String manzanaSolicitante;
    @Column(name = "lote_solicitante")
    private String loteSolicitante;
    @Column(name = "numero_solicitante")
    private String numeroSolicitante;
    @Column(name = "referencia_solicitante")
    private String referenciaSolicitante;
    @Basic(optional = false)
    @Column(name = "direccion_solicitante")
    private String direccionSolicitante;
    
    @Column(name = "id_tipo_documento_representante_t")
    private String idTipoDocumentoRepresentanteT;
    @Column(name = "id_representante")
    private String idRepresentante;
    @Column(name = "digito_verificador_representante")
    private String digitoVerificadorRepresentante;
    @Column(name = "nombre_representante")
    private String nombreRepresentante;
    @Column(name = "apellido_paterno_representante")
    private String apellidoPaternoRepresentante;
    @Column(name = "apellido_materno_representante")
    private String apellidoMaternoRepresentante;
    @Column(name = "nombre_completo_representante")
    private String nombreCompletoRepresentante;    
    @Column(name = "telefono_celular_representante")
    private String telefonoCelularRepresentante;
    @Column(name = "telefono_fijo_representante")
    private String telefonoFijoRepresentante;
    @Column(name = "email_representante")
    private String emailRepresentante;
    //DIRECCION REPRESENTANTE
    //@Basic(optional = false)
    @Column(name = "id_provincia_representante")
    private Integer idProvinciaRepresentante; //TIPO DE DATO INTEGER Y NO int para que no se gaurde 0 en BD
    //@Basic(optional = false)
    @Column(name = "id_distrito_representante")
    private Integer idDistritoRepresentante;
    //@Basic(optional = false)
    @Column(name = "num_zona_representante")
    private Integer numZonaRepresentante;    
    //@Basic(optional = false)
    @Column(name = "num_via_representante")
    private Integer numViaRepresentante;    
    @Column(name = "manzana_representante")
    private String manzanaRepresentante;
    @Column(name = "lote_representante")
    private String loteRepresentante;
    @Column(name = "numero_representante")
    private String numeroRepresentante;
    @Column(name = "referencia_representante")
    private String referenciaRepresentante;
    @Column(name = "direccion_representante")
    private String direccionRepresentante;    
    //DIRECCION PREDIO
    @Basic(optional = false)
    @Column(name = "id_provincia_predio")
    private int idProvinciaPredio;
    @Basic(optional = false)
    @Column(name = "id_distrito_predio")
    private int idDistritoPredio;
    @Basic(optional = false)
    @Column(name = "num_zona_predio")
    private Integer numZonaPredio;    
    @Basic(optional = false)
    @Column(name = "num_via_predio")
    private Integer numViaPredio;    
    @Column(name = "manzana_predio")
    private String manzanaPredio;
    @Column(name = "lote_predio")
    private String lotePredio;
    @Column(name = "numero_predio")
    private String numeroPredio;
    @Column(name = "referencia_predio")
    private String referenciaPredio;    
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
    
    @Column(name = "id_corr_categoria")
    private Integer idCorrCategoria;
    
    @Basic(optional = false)
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Column(name = "id_coagua_diametro_t")
    private String idCoaguaDiametroT;
    @Column(name = "id_codesa_diametro_t")
    private String idCodesaDiametroT;    
    @Column(name = "costo")
    private BigDecimal costo;    
    
    @Column(name = "num_documentos_adjuntos")
    private int numDocumentosAdjuntos;
    @Basic(optional = false)
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "flag_acepta_notificado_email")
    private Boolean flagAceptaNotificadoEmail;    
    @Basic(optional = false)
    @Column(name = "token_confirmacion")
    private String tokenConfirmacion;
    @Column(name = "flag_confirmado")
    private Boolean flagConfirmado;
    
    @Column(name = "flag_titular_diferente")
    private Boolean flagTitularDiferente;
    @Column(name = "num_solicitud_generado")
    private Long numSolicitudGenerado;
    @Column(name = "fecha_solicitud_generado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSolicitudGenerado;
    @Column(name = "observacion_adicional")        
    private String observacionAdicional;
    
    @Column(name = "num_unidad_uso")        
    private Integer numUnidadUso;
    @Column(name = "id_tip_unidad_uso")        
    private String idTipUnidadUso;
    @Column(name = "flag_temporal")        
    private Boolean flagTemporal;
    @Column(name = "temporal_num_meses")        
    private Integer temporalNumMeses;
    @Column(name = "direccion_titular")        
    private String direccionTitular;
    
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne//(optional = false)
    private TbSuministro tbSuministro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicioFactibilidad")
    private Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;

    public TbSolicitudServicioFactibilidad() {
    }

    public TbSolicitudServicioFactibilidad(Long numSolicitudServicioFactibilidad) {
        this.numSolicitudServicioFactibilidad = numSolicitudServicioFactibilidad;
    }

    public TbSolicitudServicioFactibilidad(Long numSolicitudServicioFactibilidad, String nombreCompletoTitular, int idProvincia, int idDistrito, String direccionPredio, Date fechaRegistro, String idUsuarioRegistro, String idEstadoAtencionT, String idTipoSolicitanteFactibilidadT, String idTipoDocumentoSolicitanteT, String idSolicitante, String nombreSolicitante, String apellidoPaternoSolicitante, String apellidoMaternoSolicitante, String nombreCompletoSolicitante, String direccionSolicitante, String telefonoCelularSolicitante, String emailSolicitante, int numDocumentosAdjuntos, String observacion, String tokenConfirmacion) {
        this.numSolicitudServicioFactibilidad = numSolicitudServicioFactibilidad;
        this.nombreCompletoTitular = nombreCompletoTitular;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.direccionPredio = direccionPredio;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.idEstadoAtencionT = idEstadoAtencionT;
        this.idTipoSolicitanteFactibilidadT = idTipoSolicitanteFactibilidadT;
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
        this.idSolicitante = idSolicitante;
        this.nombreSolicitante = nombreSolicitante;
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
        this.direccionSolicitante = direccionSolicitante;
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
        this.emailSolicitante = emailSolicitante;        
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
        this.observacion = observacion;
        this.tokenConfirmacion = tokenConfirmacion;
    }

    public Long getNumSolicitudServicioFactibilidad() {
        return numSolicitudServicioFactibilidad;
    }

    public void setNumSolicitudServicioFactibilidad(Long numSolicitudServicioFactibilidad) {
        this.numSolicitudServicioFactibilidad = numSolicitudServicioFactibilidad;
    }

    public String getIdTipoSolicitudFactibilidadT() {
        return idTipoSolicitudFactibilidadT;
    }

    public void setIdTipoSolicitudFactibilidadT(String idTipoSolicitudFactibilidadT) {
        this.idTipoSolicitudFactibilidadT = idTipoSolicitudFactibilidadT;
    }
    
    public String getIdTipoDocumentoTitularT() {
        return idTipoDocumentoTitularT;
    }

    public void setIdTipoDocumentoTitularT(String idTipoDocumentoTitularT) {
        this.idTipoDocumentoTitularT = idTipoDocumentoTitularT;
    }

    public String getIdTitular() {
        return idTitular;
    }

    public void setIdTitular(String idTitular) {
        this.idTitular = idTitular;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getApellidoPaternoTitular() {
        return apellidoPaternoTitular;
    }

    public void setApellidoPaternoTitular(String apellidoPaternoTitular) {
        this.apellidoPaternoTitular = apellidoPaternoTitular;
    }

    public String getApellidoMaternoTitular() {
        return apellidoMaternoTitular;
    }

    public void setApellidoMaternoTitular(String apellidoMaternoTitular) {
        this.apellidoMaternoTitular = apellidoMaternoTitular;
    }
    
    public String getNombreCompletoTitular() {
        return nombreCompletoTitular;
    }

    public void setNombreCompletoTitular(String nombreCompletoTitular) {
        this.nombreCompletoTitular = nombreCompletoTitular;
    }
    /*
    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }
    */
    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getFechaConfirmacion() {
        return fechaConfirmacion;
    }

    public void setFechaConfirmacion(Date fechaConfirmacion) {
        this.fechaConfirmacion = fechaConfirmacion;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getIdEstadoAtencionT() {
        return idEstadoAtencionT;
    }

    public void setIdEstadoAtencionT(String idEstadoAtencionT) {
        this.idEstadoAtencionT = idEstadoAtencionT;
    }

    public String getIdTipoSolicitanteFactibilidadT() {
        return idTipoSolicitanteFactibilidadT;
    }

    public void setIdTipoSolicitanteFactibilidadT(String idTipoSolicitanteFactibilidadT) {
        this.idTipoSolicitanteFactibilidadT = idTipoSolicitanteFactibilidadT;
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

    public int getIdProvinciaSolicitante() {
        return idProvinciaSolicitante;
    }

    public void setIdProvinciaSolicitante(int idProvinciaSolicitante) {
        this.idProvinciaSolicitante = idProvinciaSolicitante;
    }

    public int getIdDistritoSolicitante() {
        return idDistritoSolicitante;
    }

    public void setIdDistritoSolicitante(int idDistritoSolicitante) {
        this.idDistritoSolicitante = idDistritoSolicitante;
    }

    public Integer getNumZonaSolicitante() {
        return numZonaSolicitante;
    }

    public void setNumZonaSolicitante(Integer numZonaSolicitante) {
        this.numZonaSolicitante = numZonaSolicitante;
    }

    public Integer getNumViaSolicitante() {
        return numViaSolicitante;
    }

    public void setNumViaSolicitante(Integer numViaSolicitante) {
        this.numViaSolicitante = numViaSolicitante;
    }

    public String getManzanaSolicitante() {
        return manzanaSolicitante;
    }

    public void setManzanaSolicitante(String manzanaSolicitante) {
        this.manzanaSolicitante = manzanaSolicitante;
    }

    public String getLoteSolicitante() {
        return loteSolicitante;
    }

    public void setLoteSolicitante(String loteSolicitante) {
        this.loteSolicitante = loteSolicitante;
    }

    public String getNumeroSolicitante() {
        return numeroSolicitante;
    }

    public void setNumeroSolicitante(String numeroSolicitante) {
        this.numeroSolicitante = numeroSolicitante;
    }

    public String getReferenciaSolicitante() {
        return referenciaSolicitante;
    }

    public void setReferenciaSolicitante(String referenciaSolicitante) {
        this.referenciaSolicitante = referenciaSolicitante;
    }
    
    public String getIdTipoDocumentoRepresentanteT() {
        return idTipoDocumentoRepresentanteT;
    }

    public void setIdTipoDocumentoRepresentanteT(String idTipoDocumentoRepresentanteT) {
        this.idTipoDocumentoRepresentanteT = idTipoDocumentoRepresentanteT;
    }

    public String getIdRepresentante() {
        return idRepresentante;
    }

    public void setIdRepresentante(String idRepresentante) {
        this.idRepresentante = idRepresentante;
    }

    public String getDigitoVerificadorRepresentante() {
        return digitoVerificadorRepresentante;
    }

    public void setDigitoVerificadorRepresentante(String digitoVerificadorRepresentante) {
        this.digitoVerificadorRepresentante = digitoVerificadorRepresentante;
    }

    public String getNombreRepresentante() {
        return nombreRepresentante;
    }

    public void setNombreRepresentante(String nombreRepresentante) {
        this.nombreRepresentante = nombreRepresentante;
    }

    public String getApellidoPaternoRepresentante() {
        return apellidoPaternoRepresentante;
    }

    public void setApellidoPaternoRepresentante(String apellidoPaternoRepresentante) {
        this.apellidoPaternoRepresentante = apellidoPaternoRepresentante;
    }

    public String getApellidoMaternoRepresentante() {
        return apellidoMaternoRepresentante;
    }

    public void setApellidoMaternoRepresentante(String apellidoMaternoRepresentante) {
        this.apellidoMaternoRepresentante = apellidoMaternoRepresentante;
    }

    public String getNombreCompletoRepresentante() {
        return nombreCompletoRepresentante;
    }

    public void setNombreCompletoRepresentante(String nombreCompletoRepresentante) {
        this.nombreCompletoRepresentante = nombreCompletoRepresentante;
    }

    public String getDireccionRepresentante() {
        return direccionRepresentante;
    }

    public void setDireccionRepresentante(String direccionRepresentante) {
        this.direccionRepresentante = direccionRepresentante;
    }

    public int getIdProvinciaPredio() {
        return idProvinciaPredio;
    }

    public void setIdProvinciaPredio(int idProvinciaPredio) {
        this.idProvinciaPredio = idProvinciaPredio;
    }

    public int getIdDistritoPredio() {
        return idDistritoPredio;
    }

    public void setIdDistritoPredio(int idDistritoPredio) {
        this.idDistritoPredio = idDistritoPredio;
    }

    public Integer getNumZonaPredio() {
        return numZonaPredio;
    }

    public void setNumZonaPredio(Integer numZonaPredio) {
        this.numZonaPredio = numZonaPredio;
    }

    public Integer getNumViaPredio() {
        return numViaPredio;
    }

    public void setNumViaPredio(Integer numViaPredio) {
        this.numViaPredio = numViaPredio;
    }

    public String getManzanaPredio() {
        return manzanaPredio;
    }

    public void setManzanaPredio(String manzanaPredio) {
        this.manzanaPredio = manzanaPredio;
    }

    public String getLotePredio() {
        return lotePredio;
    }

    public void setLotePredio(String lotePredio) {
        this.lotePredio = lotePredio;
    }

    public String getNumeroPredio() {
        return numeroPredio;
    }

    public void setNumeroPredio(String numeroPredio) {
        this.numeroPredio = numeroPredio;
    }

    public String getReferenciaPredio() {
        return referenciaPredio;
    }

    public void setReferenciaPredio(String referenciaPredio) {
        this.referenciaPredio = referenciaPredio;
    }
    
    public String getTelefonoCelularRepresentante() {
        return telefonoCelularRepresentante;
    }

    public void setTelefonoCelularRepresentante(String telefonoCelularRepresentante) {
        this.telefonoCelularRepresentante = telefonoCelularRepresentante;
    }

    public String getTelefonoFijoRepresentante() {
        return telefonoFijoRepresentante;
    }

    public void setTelefonoFijoRepresentante(String telefonoFijoRepresentante) {
        this.telefonoFijoRepresentante = telefonoFijoRepresentante;
    }
    
    public String getEmailRepresentante() {
        return emailRepresentante;
    }

    public void setEmailRepresentante(String emailRepresentante) {
        this.emailRepresentante = emailRepresentante;
    }

    public Integer getIdProvinciaRepresentante() {
        return idProvinciaRepresentante;
    }

    public void setIdProvinciaRepresentante(Integer dProvinciaRepresentante) {
        this.idProvinciaRepresentante = idProvinciaRepresentante;
    }

    public int getIdDistritoRepresentante() {
        return idDistritoRepresentante;
    }

    public void setIdDistritoRepresentante(int idDistritoRepresentante) {
        this.idDistritoRepresentante = idDistritoRepresentante;
    }

    public Integer getNumZonaRepresentante() {
        return numZonaRepresentante;
    }

    public void setNumZonaRepresentante(Integer numZonaRepresentante) {
        this.numZonaRepresentante = numZonaRepresentante;
    }

    public Integer getNumViaRepresentante() {
        return numViaRepresentante;
    }

    public void setNumViaRepresentante(Integer numViaRepresentante) {
        this.numViaRepresentante = numViaRepresentante;
    }

    public String getManzanaRepresentante() {
        return manzanaRepresentante;
    }

    public void setManzanaRepresentante(String manzanaRepresentante) {
        this.manzanaRepresentante = manzanaRepresentante;
    }

    public String getLoteRepresentante() {
        return loteRepresentante;
    }

    public void setLoteRepresentante(String loteRepresentante) {
        this.loteRepresentante = loteRepresentante;
    }

    public String getNumeroRepresentante() {
        return numeroRepresentante;
    }

    public void setNumeroRepresentante(String numeroRepresentante) {
        this.numeroRepresentante = numeroRepresentante;
    }

    public String getReferenciaRepresentante() {
        return referenciaRepresentante;
    }

    public void setReferenciaRepresentante(String referenciaRepresentante) {
        this.referenciaRepresentante = referenciaRepresentante;
    }
    
    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }   

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getIdCoaguaDiametroT() {
        return idCoaguaDiametroT;
    }

    public void setIdCoaguaDiametroT(String idCoaguaDiametroT) {
        this.idCoaguaDiametroT = idCoaguaDiametroT;
    }

    public String getIdCodesaDiametroT() {
        return idCodesaDiametroT;
    }

    public void setIdCodesaDiametroT(String idCodesaDiametroT) {
        this.idCodesaDiametroT = idCodesaDiametroT;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }
    
    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getFlagConfirmado() {
        return flagConfirmado;
    }

    public void setFlagConfirmado(Boolean flagConfirmado) {
        this.flagConfirmado = flagConfirmado;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }
    
    public String getTokenConfirmacion() {
        return tokenConfirmacion;
    }

    public void setTokenConfirmacion(String tokenConfirmacion) {
        this.tokenConfirmacion = tokenConfirmacion;
    }

    public Boolean getFlagTitularDiferente() {
        return flagTitularDiferente;
    }

    public void setFlagTitularDiferente(Boolean flagTitularDiferente) {
        this.flagTitularDiferente = flagTitularDiferente;
    }

    public Long getNumSolicitudGenerado() {
        return numSolicitudGenerado;
    }

    public void setNumSolicitudGenerado(Long numSolicitudGenerado) {
        this.numSolicitudGenerado = numSolicitudGenerado;
    }

    public Date getFechaSolicitudGenerado() {
        return fechaSolicitudGenerado;
    }

    public void setFechaSolicitudGenerado(Date fechaSolicitudGenerado) {
        this.fechaSolicitudGenerado = fechaSolicitudGenerado;
    }
    
    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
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
    
    @XmlTransient
    public Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> getTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection() {
        return tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioFactibilidadDocumentosAdjuntosCollection(Collection<TbSolicitudServicioFactibilidadDocumentosAdjuntos> tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection = tbSolicitudServicioFactibilidadDocumentosAdjuntosCollection;
    }


    public String getIdTipUnidadUso() {
        return idTipUnidadUso;
    }

    public void setIdTipUnidadUso(String idTipUnidadUso) {
        this.idTipUnidadUso = idTipUnidadUso;
    }

    public Boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(Boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }

    public Integer getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Integer numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public Integer getTemporalNumMeses() {
        return temporalNumMeses;
    }

    public void setTemporalNumMeses(Integer temporalNumMeses) {
        this.temporalNumMeses = temporalNumMeses;
    }

    public String getDireccionTitular() {
        return direccionTitular;
    }

    public void setDireccionTitular(String direccionTitular) {
        this.direccionTitular = direccionTitular;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitudServicioFactibilidad != null ? numSolicitudServicioFactibilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioFactibilidad)) {
            return false;
        }
        TbSolicitudServicioFactibilidad other = (TbSolicitudServicioFactibilidad) object;
        if ((this.numSolicitudServicioFactibilidad == null && other.numSolicitudServicioFactibilidad != null) || (this.numSolicitudServicioFactibilidad != null && !this.numSolicitudServicioFactibilidad.equals(other.numSolicitudServicioFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudServicioFactibilidad[ numSolicitudServicioFactibilidad=" + numSolicitudServicioFactibilidad + " ]";
    }
    
}
