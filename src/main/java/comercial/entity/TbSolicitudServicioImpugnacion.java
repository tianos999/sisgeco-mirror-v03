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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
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
@Table(name = "tb_solicitud_servicio_impugnacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioImpugnacion.findAll", query = "SELECT t FROM TbSolicitudServicioImpugnacion t")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNumSolicitudServicioImpugnacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.numSolicitudServicioImpugnacion = :numSolicitudServicioImpugnacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNombreCompletoTitular", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.nombreCompletoTitular = :nombreCompletoTitular")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdProvincia", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idProvincia = :idProvincia")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdDistrito", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idDistrito = :idDistrito")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDireccionPredio", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.direccionPredio = :direccionPredio")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFechaRegistro", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.fechaRegistro = :fechaRegistro")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFechaConfirmacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.fechaConfirmacion = :fechaConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFechaAnulacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.fechaAnulacion = :fechaAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdUsuarioRegistro", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdUsuarioAnulacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByMotivoAnulacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.motivoAnulacion = :motivoAnulacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdEstadoAtencionT", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idEstadoAtencionT = :idEstadoAtencionT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdTipoSolicitanteImpugnacionT", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idTipoSolicitanteImpugnacionT = :idTipoSolicitanteImpugnacionT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdTipoDocumentoSolicitanteT", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idTipoDocumentoSolicitanteT = :idTipoDocumentoSolicitanteT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idSolicitante = :idSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDigitoVerificadorSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.digitoVerificadorSolicitante = :digitoVerificadorSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNombreSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.nombreSolicitante = :nombreSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByApellidoPaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.apellidoPaternoSolicitante = :apellidoPaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByApellidoMaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.apellidoMaternoSolicitante = :apellidoMaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNombreCompletoSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.nombreCompletoSolicitante = :nombreCompletoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDireccionSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.direccionSolicitante = :direccionSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByTelefonoCelularSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.telefonoCelularSolicitante = :telefonoCelularSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByEmailSolicitante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.emailSolicitante = :emailSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdTipoDocumentoRepresentanteT", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idTipoDocumentoRepresentanteT = :idTipoDocumentoRepresentanteT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idRepresentante = :idRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDigitoVerificadorRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.digitoVerificadorRepresentante = :digitoVerificadorRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNombreRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.nombreRepresentante = :nombreRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByApellidoPaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.apellidoPaternoRepresentante = :apellidoPaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByApellidoMaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.apellidoMaternoRepresentante = :apellidoMaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNombreCompletoRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.nombreCompletoRepresentante = :nombreCompletoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDireccionRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.direccionRepresentante = :direccionRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByTelefonoCelularRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.telefonoCelularRepresentante = :telefonoCelularRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByEmailRepresentante", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.emailRepresentante = :emailRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdTipoFiliacionT", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idTipoFiliacionT = :idTipoFiliacionT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFiliacionOtro", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.filiacionOtro = :filiacionOtro")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdCorrCategoria", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idCorrCategoria = :idCorrCategoria")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema")  
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFundamentoImpugnacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.fundamentoImpugnacion = :fundamentoImpugnacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFlagSolicitaInspeccion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.flagSolicitaInspeccion = :flagSolicitaInspeccion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFlagUsuarioSolicitaContrastacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.flagUsuarioSolicitaContrastacion = :flagUsuarioSolicitaContrastacion")    
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByProvincia", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.provincia = :provincia")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDistrito", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.distrito = :distrito")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByManzana", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.manzana = :manzana")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByLote", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.lote = :lote")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNumero", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.numero = :numero")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByProvinciaProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.provinciaProcesal = :provinciaProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDistritoProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.distritoProcesal = :distritoProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByManzanaProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.manzanaProcesal = :manzanaProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByLoteProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.loteProcesal = :loteProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNumeroProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.numeroProcesal = :numeroProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByDireccionProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.direccionProcesal = :direccionProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByTelefonoCelularProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.telefonoCelularProcesal = :telefonoCelularProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByCorreoElectronicoProcesal", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.correoElectronicoProcesal = :correoElectronicoProcesal")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdMedidor", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idMedidor = :idMedidor")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNumRecibos", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.numRecibos = :numRecibos")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByMontoTotalRecibos", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.montoTotalRecibos = :montoTotalRecibos")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByNumDocumentosAdjuntos", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.numDocumentosAdjuntos = :numDocumentosAdjuntos")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByObservacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.observacion = :observacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByFlagConfirmado", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.flagConfirmado = :flagConfirmado")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByTokenConfirmacion", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.tokenConfirmacion = :tokenConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findByIdCorrImpugnacionGenerado", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.idCorrImpugnacionGenerado = :idCorrImpugnacionGenerado")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacion.findBySolicitudServicioImpugnacionConfirmado", query = "SELECT t FROM TbSolicitudServicioImpugnacion t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado and t.tokenConfirmacion = :tokenConfirmacion")
})
public class TbSolicitudServicioImpugnacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud_servicio_impugnacion")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioImpugnacion")
//    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioImpugnacion", sequenceName = "se_solicitud_servicio_impugnacion", allocationSize = 1)    
    private Long numSolicitudServicioImpugnacion;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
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
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;        
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_titular_t")
    private String idTipoDocumentoTitularT;
    @Basic(optional = false)
    @Column(name = "id_titular")
    private String idTitular;
    @Basic(optional = false)
    @Column(name = "nombre_titular")
    private String nombreTitular;
    @Basic(optional = false)
    @Column(name = "apellido_paterno_titular")
    private String apellidoPaternoTitular;
    @Basic(optional = false)
    @Column(name = "apellido_materno_titular")
    private String apellidoMaternoTitular;
    @Basic(optional = false)
    @Column(name = "nombre_completo_titular")
    private String nombreCompletoTitular;
    @Basic(optional = false)
    @Column(name = "titular_suministro")
    private String titularSuministro;        
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante_impugnacion_t")
    private String idTipoSolicitanteImpugnacionT;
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
    @Column(name = "direccion_solicitante")
    private String direccionSolicitante;
    @Basic(optional = false)
    @Column(name = "telefono_celular_solicitante")
    private String telefonoCelularSolicitante;
    //@Basic(optional = false)
    @Column(name = "telefono_fijo_solicitante")
    private String telefonoFijoSolicitante;
    @Basic(optional = false)
    @Column(name = "email_solicitante")
    private String emailSolicitante;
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
    @Column(name = "direccion_representante")
    private String direccionRepresentante;
    @Column(name = "telefono_celular_representante")
    private String telefonoCelularRepresentante;
    @Column(name = "telefono_fijo_representante")
    private String telefonoFijoRepresentante;
    @Column(name = "email_representante")
    private String emailRepresentante;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "filiacion_otro")
    private String filiacionOtro;
    @Column(name = "id_corr_categoria")
    private Integer idCorrCategoria;
    
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo")
    private Long idCorrReclamo;
    @Column(name = "id_corr_recurso_reconsideracion")
    private Long idCorrRecursoReconsideracion;
    
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_negociacion_ultima")
    private String idTipoDocumentoNegociacionUltima;
    @Basic(optional = false)
    @Column(name = "id_corr_negociacion_ultima")
    private Long idCorrNegociacionUltima;
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_resolucion_ultima")
    private Long idCorrReclamoResolucionUltima;
    @Basic(optional = false)
    @Column(name = "fecha_resolucion_ultima")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaResolucionUltima;
    @Basic(optional = false)
    @Column(name = "mensaje_resolucion_ultima")
    private String mensajeResolucionUltima;
    
    //@Basic(optional = false)
    @Column(name = "id_corr_tipo_reclamo_problema")
    private Long idCorrTipoReclamoProblema;    
    @Basic(optional = false)
    @Column(name = "fundamento_impugnacion")
    private String fundamentoImpugnacion;    
    @Column(name = "flag_solicita_inspeccion")
    private Boolean flagSolicitaInspeccion;    
    @Basic(optional = false)
    @Column(name = "flag_usuario_solicita_contrastacion")
    private boolean flagUsuarioSolicitaContrastacion; 
    @Column(name = "flag_solicitud_de_puro_derecho")
    private Boolean flagSolicitudDePuroDerecho;    
    @Column(name = "flag_es_extemporaneo")
    private Boolean flagEsExtemporaneo;    
    @Column(name = "num_dias_extemporaneo")
    private Integer numDiasExtemporaneo;
    
    @Basic(optional = false)
    @Column(name = "provincia")
    private int provincia;
    @Basic(optional = false)
    @Column(name = "distrito")
    private int distrito;
    @Basic(optional = false)
    @Column(name = "num_zona")
    private Integer numZona;
    @Basic(optional = false)
    @Column(name = "zona")
    private String zona;    
    @Basic(optional = false)
    @Column(name = "num_via")
    private Integer numVia;
    @Basic(optional = false)
    @Column(name = "via")
    private String via;    
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "numero")
    private String numero;
    @Column(name = "provincia_procesal")
    private int provinciaProcesal;
    @Column(name = "distrito_procesal")
    private int distritoProcesal;
    @Column(name = "num_zona_procesal")
    private Integer numZonaProcesal;    
    @Column(name = "num_via_procesal")
    private Integer numViaProcesal;    
    @Column(name = "manzana_procesal")
    private String manzanaProcesal;
    @Column(name = "lote_procesal")
    private String loteProcesal;
    @Column(name = "numero_procesal")
    private String numeroProcesal;
    @Column(name = "direccion_procesal")
    private String direccionProcesal;
    @Column(name = "telefono_celular_procesal")
    private String telefonoCelularProcesal;
    @Column(name = "correo_electronico_procesal")
    private String correoElectronicoProcesal;
    //@Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "num_recibos")
    private int numRecibos;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_total_recibos")
    private BigDecimal montoTotalRecibos;
    @Basic(optional = false)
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
    @Column(name = "id_corr_impugnacion_generado")
    private Long idCorrImpugnacionGenerado;
    @Column(name = "fecha_impugnacion_generado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaImpugnacionGenerado;
    @Column(name = "observacion_adicional")        
    private String observacionAdicional;        
    
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicioImpugnacion")
    private Collection<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicioImpugnacion")
    private Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;

    public TbSolicitudServicioImpugnacion() {
    }

    public TbSolicitudServicioImpugnacion(Long numSolicitudServicioImpugnacion) {
        this.numSolicitudServicioImpugnacion = numSolicitudServicioImpugnacion;
    }

    public TbSolicitudServicioImpugnacion(Long numSolicitudServicioImpugnacion, String nombreCompletoTitular, int idProvincia, int idDistrito, String direccionPredio, Date fechaRegistro, String idUsuarioRegistro, String idEstadoAtencionT, String idTipoSolicitanteImpugnacionT, String idTipoDocumentoSolicitanteT, String idSolicitante, String nombreSolicitante, String apellidoPaternoSolicitante, String apellidoMaternoSolicitante, String nombreCompletoSolicitante, String direccionSolicitante, String telefonoCelularSolicitante, String emailSolicitante, long idCorrTipoReclamoProblema, String fundamentoImpugnacion, boolean flagUsuarioSolicitaContrastacion, int provincia, int distrito, int provinciaProcesal, int distritoProcesal, String idMedidor, int numRecibos, BigDecimal montoTotalRecibos, int numDocumentosAdjuntos, String observacion, String tokenConfirmacion) {
        this.numSolicitudServicioImpugnacion = numSolicitudServicioImpugnacion;
        this.nombreCompletoTitular = nombreCompletoTitular;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.direccionPredio = direccionPredio;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.idEstadoAtencionT = idEstadoAtencionT;
        this.idTipoSolicitanteImpugnacionT = idTipoSolicitanteImpugnacionT;
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
        this.idSolicitante = idSolicitante;
        this.nombreSolicitante = nombreSolicitante;
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
        this.direccionSolicitante = direccionSolicitante;
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
        this.emailSolicitante = emailSolicitante;
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;        ;
        this.fundamentoImpugnacion = fundamentoImpugnacion;
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
        this.provincia = provincia;
        this.distrito = distrito;
        this.provinciaProcesal = provinciaProcesal;
        this.distritoProcesal = distritoProcesal;
        this.idMedidor = idMedidor;
        this.numRecibos = numRecibos;
        this.montoTotalRecibos = montoTotalRecibos;
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
        this.observacion = observacion;
        this.tokenConfirmacion = tokenConfirmacion;
    }

    public Long getNumSolicitudServicioImpugnacion() {
        return numSolicitudServicioImpugnacion;
    }   

    public void setNumSolicitudServicioImpugnacion(Long numSolicitudServicioImpugnacion) {
        this.numSolicitudServicioImpugnacion = numSolicitudServicioImpugnacion;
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

    public String getTitularSuministro() {
        return titularSuministro;
    }

    public void setTitularSuministro(String titularSuministro) {
        this.titularSuministro = titularSuministro;
    }
    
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

    public String getIdTipoSolicitanteImpugnacionT() {
        return idTipoSolicitanteImpugnacionT;
    }

    public void setIdTipoSolicitanteImpugnacionT(String idTipoSolicitanteImpugnacionT) {
        this.idTipoSolicitanteImpugnacionT = idTipoSolicitanteImpugnacionT;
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

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliacionOtro() {
        return filiacionOtro;
    }

    public void setFiliacionOtro(String filiacionOtro) {
        this.filiacionOtro = filiacionOtro;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public String getIdTipoDocumentoNegociacionUltima() {
        return idTipoDocumentoNegociacionUltima;
    }

    public void setIdTipoDocumentoNegociacionUltima(String idTipoDocumentoNegociacionUltima) {
        this.idTipoDocumentoNegociacionUltima = idTipoDocumentoNegociacionUltima;
    }

    public Long getIdCorrNegociacionUltima() {
        return idCorrNegociacionUltima;
    }

    public void setIdCorrNegociacionUltima(Long idCorrNegociacionUltima) {
        this.idCorrNegociacionUltima = idCorrNegociacionUltima;
    }

    public Long getIdCorrReclamoResolucionUltima() {
        return idCorrReclamoResolucionUltima;
    }

    public void setIdCorrReclamoResolucionUltima(Long idCorrReclamoResolucionUltima) {
        this.idCorrReclamoResolucionUltima = idCorrReclamoResolucionUltima;
    }

    public Date getFechaResolucionUltima() {
        return fechaResolucionUltima;
    }

    public void setFechaResolucionUltima(Date fechaResolucionUltima) {
        this.fechaResolucionUltima = fechaResolucionUltima;
    }

    public String getMensajeResolucionUltima() {
        return mensajeResolucionUltima;
    }

    public void setMensajeResolucionUltima(String mensajeResolucionUltima) {
        this.mensajeResolucionUltima = mensajeResolucionUltima;
    }
    
    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }   

    public String getFundamentoImpugnacion() {
        return fundamentoImpugnacion;
    }

    public void setFundamentoImpugnacion(String fundamentoImpugnacion) {
        this.fundamentoImpugnacion = fundamentoImpugnacion;
    }
    
    public Boolean getFlagSolicitaInspeccion() {
        return flagSolicitaInspeccion;
    }

    public void setFlagSolicitaInspeccion(Boolean flagSolicitaInspeccion) {
        this.flagSolicitaInspeccion = flagSolicitaInspeccion;
    }

    public boolean getFlagUsuarioSolicitaContrastacion() {
        return flagUsuarioSolicitaContrastacion;
    }

    public void setFlagUsuarioSolicitaContrastacion(boolean flagUsuarioSolicitaContrastacion) {
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
    }   

    public Boolean getFlagSolicitudDePuroDerecho() {
        return flagSolicitudDePuroDerecho;
    }

    public void setFlagSolicitudDePuroDerecho(Boolean flagSolicitudDePuroDerecho) {
        this.flagSolicitudDePuroDerecho = flagSolicitudDePuroDerecho;
    }

    public Boolean getFlagEsExtemporaneo() {
        return flagEsExtemporaneo;
    }

    public void setFlagEsExtemporaneo(Boolean flagEsExtemporaneo) {
        this.flagEsExtemporaneo = flagEsExtemporaneo;
    }

    public Integer getNumDiasExtemporaneo() {
        return numDiasExtemporaneo;
    }

    public void setNumDiasExtemporaneo(Integer numDiasExtemporaneo) {
        this.numDiasExtemporaneo = numDiasExtemporaneo;
    }
    
    public int getProvincia() {
        return provincia;
    }

    public void setProvincia(int provincia) {
        this.provincia = provincia;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        this.distrito = distrito;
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

    public int getProvinciaProcesal() {
        return provinciaProcesal;
    }

    public void setProvinciaProcesal(int provinciaProcesal) {
        this.provinciaProcesal = provinciaProcesal;
    }

    public int getDistritoProcesal() {
        return distritoProcesal;
    }

    public void setDistritoProcesal(int distritoProcesal) {
        this.distritoProcesal = distritoProcesal;
    }   
    
    public String getManzanaProcesal() {
        return manzanaProcesal;
    }

    public void setManzanaProcesal(String manzanaProcesal) {
        this.manzanaProcesal = manzanaProcesal;
    }

    public String getLoteProcesal() {
        return loteProcesal;
    }

    public void setLoteProcesal(String loteProcesal) {
        this.loteProcesal = loteProcesal;
    }

    public String getNumeroProcesal() {
        return numeroProcesal;
    }

    public void setNumeroProcesal(String numeroProcesal) {
        this.numeroProcesal = numeroProcesal;
    }

    public String getDireccionProcesal() {
        return direccionProcesal;
    }

    public void setDireccionProcesal(String direccionProcesal) {
        this.direccionProcesal = direccionProcesal;
    }

    public String getTelefonoCelularProcesal() {
        return telefonoCelularProcesal;
    }

    public void setTelefonoCelularProcesal(String telefonoCelularProcesal) {
        this.telefonoCelularProcesal = telefonoCelularProcesal;
    }

    public String getCorreoElectronicoProcesal() {
        return correoElectronicoProcesal;
    }

    public void setCorreoElectronicoProcesal(String correoElectronicoProcesal) {
        this.correoElectronicoProcesal = correoElectronicoProcesal;
    }
    
    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getNumRecibos() {
        return numRecibos;
    }

    public void setNumRecibos(int numRecibos) {
        this.numRecibos = numRecibos;
    }

    public BigDecimal getMontoTotalRecibos() {
        return montoTotalRecibos;
    }

    public void setMontoTotalRecibos(BigDecimal montoTotalRecibos) {
        this.montoTotalRecibos = montoTotalRecibos;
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
    
    public Long getIdCorrImpugnacionGenerado() {
        return idCorrImpugnacionGenerado;
    }

    public void setIdCorrImpugnacionGenerado(Long idCorrImpugnacionGenerado) {
        this.idCorrImpugnacionGenerado = idCorrImpugnacionGenerado;
    }

    public Date getFechaImpugnacionGenerado() {
        return fechaImpugnacionGenerado;
    }

    public void setFechaImpugnacionGenerado(Date fechaImpugnacionGenerado) {
        this.fechaImpugnacionGenerado = fechaImpugnacionGenerado;
    }    
    
    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }    
    
    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }
    
    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }
    
    public Integer getNumViaProcesal() {
        return numViaProcesal;
    }

    public void setNumViaProcesal(Integer numViaProcesal) {
        this.numViaProcesal = numViaProcesal;
    }

    public Integer getNumZonaProcesal() {
        return numZonaProcesal;
    }

    public void setNumZonaProcesal(Integer numZonaProcesal) {
        this.numZonaProcesal = numZonaProcesal;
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
    public Collection<TbSolicitudServicioImpugnacionRecibos> getTbSolicitudServicioImpugnacionRecibosCollection() {
        return tbSolicitudServicioImpugnacionRecibosCollection;
    }

    public void setTbSolicitudServicioImpugnacionRecibosCollection(Collection<TbSolicitudServicioImpugnacionRecibos> tbSolicitudServicioImpugnacionRecibosCollection) {
        this.tbSolicitudServicioImpugnacionRecibosCollection = tbSolicitudServicioImpugnacionRecibosCollection;
    }
    
    @XmlTransient
    public Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> getTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection() {
        return tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioImpugnacionDocumentosAdjuntosCollection(Collection<TbSolicitudServicioImpugnacionDocumentosAdjuntos> tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection = tbSolicitudServicioImpugnacionDocumentosAdjuntosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitudServicioImpugnacion != null ? numSolicitudServicioImpugnacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioImpugnacion)) {
            return false;
        }
        TbSolicitudServicioImpugnacion other = (TbSolicitudServicioImpugnacion) object;
        if ((this.numSolicitudServicioImpugnacion == null && other.numSolicitudServicioImpugnacion != null) || (this.numSolicitudServicioImpugnacion != null && !this.numSolicitudServicioImpugnacion.equals(other.numSolicitudServicioImpugnacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudServicioImpugnacion[ numSolicitudServicioImpugnacion=" + numSolicitudServicioImpugnacion + " ]";
    }
    
}
