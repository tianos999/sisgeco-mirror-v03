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
 * @author jacos
 */
@Entity
@Table(name = "tb_solicitud_servicio_web")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioWeb.findAll", query = "SELECT t FROM TbSolicitudServicioWeb t"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumSolicitudServicioWeb", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numSolicitudServicioWeb = :numSolicitudServicioWeb"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdProvincia", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdDistrito", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFechaRegistro", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFechaConfirmacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.fechaConfirmacion = :fechaConfirmacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFechaAnulacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdUsuarioRegistro", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdUsuarioAnulacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByMotivoAnulacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.motivoAnulacion = :motivoAnulacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdEstadoAtencionT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idEstadoAtencionT = :idEstadoAtencionT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTipoSolicitudFactibilidadT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTipoSolicitudFactibilidadT = :idTipoSolicitudFactibilidadT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTipoDocumentoTitularT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTipoDocumentoTitularT = :idTipoDocumentoTitularT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTitular = :idTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreTitular = :nombreTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoPaternoTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoPaternoTitular = :apellidoPaternoTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoMaternoTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoMaternoTitular = :apellidoMaternoTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreCompletoTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreCompletoTitular = :nombreCompletoTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDireccionTitular", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.direccionTitular = :direccionTitular"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTipoSolicitanteT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTipoSolicitanteT = :idTipoSolicitanteT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTipoDocumentoSolicitanteT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTipoDocumentoSolicitanteT = :idTipoDocumentoSolicitanteT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idSolicitante = :idSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDigitoVerificadorSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.digitoVerificadorSolicitante = :digitoVerificadorSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreSolicitante = :nombreSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoPaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoPaternoSolicitante = :apellidoPaternoSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoMaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoMaternoSolicitante = :apellidoMaternoSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreCompletoSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreCompletoSolicitante = :nombreCompletoSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByTelefonoCelularSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.telefonoCelularSolicitante = :telefonoCelularSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByTelefonoFijoSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.telefonoFijoSolicitante = :telefonoFijoSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByEmailSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.emailSolicitante = :emailSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdProvinciaSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idProvinciaSolicitante = :idProvinciaSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdDistritoSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idDistritoSolicitante = :idDistritoSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumZonaSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numZonaSolicitante = :numZonaSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumViaSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numViaSolicitante = :numViaSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByManzanaSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.manzanaSolicitante = :manzanaSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByLoteSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.loteSolicitante = :loteSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumeroSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numeroSolicitante = :numeroSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByReferenciaSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.referenciaSolicitante = :referenciaSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDireccionSolicitante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.direccionSolicitante = :direccionSolicitante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdTipoDocumentoRepresentanteT", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idTipoDocumentoRepresentanteT = :idTipoDocumentoRepresentanteT"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idRepresentante = :idRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDigitoVerificadorRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.digitoVerificadorRepresentante = :digitoVerificadorRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreRepresentante = :nombreRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoPaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoPaternoRepresentante = :apellidoPaternoRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByApellidoMaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.apellidoMaternoRepresentante = :apellidoMaternoRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNombreCompletoRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.nombreCompletoRepresentante = :nombreCompletoRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByTelefonoCelularRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.telefonoCelularRepresentante = :telefonoCelularRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByTelefonoFijoRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.telefonoFijoRepresentante = :telefonoFijoRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByEmailRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.emailRepresentante = :emailRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdProvinciaRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idProvinciaRepresentante = :idProvinciaRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdDistritoRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idDistritoRepresentante = :idDistritoRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumZonaRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numZonaRepresentante = :numZonaRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumViaRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numViaRepresentante = :numViaRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByManzanaRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.manzanaRepresentante = :manzanaRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByLoteRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.loteRepresentante = :loteRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumeroRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numeroRepresentante = :numeroRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByReferenciaRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.referenciaRepresentante = :referenciaRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDireccionRepresentante", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.direccionRepresentante = :direccionRepresentante"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdProvinciaPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idProvinciaPredio = :idProvinciaPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByIdDistritoPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.idDistritoPredio = :idDistritoPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumZonaPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numZonaPredio = :numZonaPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumViaPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numViaPredio = :numViaPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByManzanaPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.manzanaPredio = :manzanaPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByLotePredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.lotePredio = :lotePredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumeroPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numeroPredio = :numeroPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByReferenciaPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.referenciaPredio = :referenciaPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByDireccionPredio", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByCosto", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.costo = :costo"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumDocumentosAdjuntos", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numDocumentosAdjuntos = :numDocumentosAdjuntos"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByObservacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFlagAceptaNotificadoEmail", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.flagAceptaNotificadoEmail = :flagAceptaNotificadoEmail"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByTokenConfirmacion", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.tokenConfirmacion = :tokenConfirmacion"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFlagConfirmado", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.flagConfirmado = :flagConfirmado"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFlagTitularDiferente", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.flagTitularDiferente = :flagTitularDiferente"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByNumSolicitudGenerado", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.numSolicitudGenerado = :numSolicitudGenerado"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByFechaSolicitudGenerado", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.fechaSolicitudGenerado = :fechaSolicitudGenerado"),
    @NamedQuery(name = "TbSolicitudServicioWeb.findByObservacionAdicional", query = "SELECT t FROM TbSolicitudServicioWeb t WHERE t.observacionAdicional = :observacionAdicional")})
public class TbSolicitudServicioWeb implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud_servicio_web")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSolicitudServicioWeb")
    @SequenceGenerator(name="myGeneradorTbSolicitudServicioWeb", sequenceName="tb_solicitud_servicio_web_num_solicitud_servicio_web_seq",allocationSize=1)
    private Long numSolicitudServicioWeb;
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
    @Column(name = "id_tipo_solicitud_factibilidad_t")
    private String idTipoSolicitudFactibilidadT;
    @Column(name = "id_tipo_documento_titular_t")
    private String idTipoDocumentoTitularT;
    @Column(name = "id_titular")
    private String idTitular;
    @Column(name = "nombre_titular")
    private String nombreTitular;
    @Column(name = "apellido_paterno_titular")
    private String apellidoPaternoTitular;
    @Column(name = "apellido_materno_titular")
    private String apellidoMaternoTitular;
    @Column(name = "nombre_completo_titular")
    private String nombreCompletoTitular;
    @Column(name = "direccion_titular")
    private String direccionTitular;
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante_t")
    private String idTipoSolicitanteT;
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
    @Column(name = "telefono_fijo_solicitante")
    private String telefonoFijoSolicitante;
    @Basic(optional = false)
    @Column(name = "email_solicitante")
    private String emailSolicitante;
    @Column(name = "id_provincia_solicitante")
    private Integer idProvinciaSolicitante;
    @Column(name = "id_distrito_solicitante")
    private Integer idDistritoSolicitante;
    @Column(name = "num_zona_solicitante")
    private Integer numZonaSolicitante;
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
    @Column(name = "id_provincia_representante")
    private Integer idProvinciaRepresentante;
    @Column(name = "id_distrito_representante")
    private Integer idDistritoRepresentante;
    @Column(name = "num_zona_representante")
    private Integer numZonaRepresentante;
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
    @Column(name = "id_provincia_predio")
    private Integer idProvinciaPredio;
    @Column(name = "id_distrito_predio")
    private Integer idDistritoPredio;
    @Column(name = "num_zona_predio")
    private Integer numZonaPredio;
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
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "costo")
    private BigDecimal costo;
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
    @Column(name = "num_solicitud_generado")
    private Long numSolicitudGenerado;
    @Column(name = "fecha_solicitud_generado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSolicitudGenerado;
    @Column(name = "observacion_adicional")
    private String observacionAdicional;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicioWeb")
    private Collection<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;

    public TbSolicitudServicioWeb() {
    }

    public TbSolicitudServicioWeb(Long numSolicitudServicioWeb) {
        this.numSolicitudServicioWeb = numSolicitudServicioWeb;
    }

    public TbSolicitudServicioWeb(Long numSolicitudServicioWeb, int idProvincia, int idDistrito, Date fechaRegistro, String idUsuarioRegistro, String idEstadoAtencionT, String idTipoSolicitudFactibilidadT, String idTipoSolicitanteT, String idTipoDocumentoSolicitanteT, String idSolicitante, String nombreSolicitante, String apellidoPaternoSolicitante, String apellidoMaternoSolicitante, String nombreCompletoSolicitante, String telefonoCelularSolicitante, String emailSolicitante, String direccionSolicitante, String direccionPredio, int numDocumentosAdjuntos, String observacion, String tokenConfirmacion) {
        this.numSolicitudServicioWeb = numSolicitudServicioWeb;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.idEstadoAtencionT = idEstadoAtencionT;
        this.idTipoSolicitudFactibilidadT = idTipoSolicitudFactibilidadT;
        this.idTipoSolicitanteT = idTipoSolicitanteT;
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
        this.idSolicitante = idSolicitante;
        this.nombreSolicitante = nombreSolicitante;
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
        this.emailSolicitante = emailSolicitante;
        this.direccionSolicitante = direccionSolicitante;
        this.direccionPredio = direccionPredio;
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
        this.observacion = observacion;
        this.tokenConfirmacion = tokenConfirmacion;
    }

    public Long getNumSolicitudServicioWeb() {
        return numSolicitudServicioWeb;
    }

    public void setNumSolicitudServicioWeb(Long numSolicitudServicioWeb) {
        this.numSolicitudServicioWeb = numSolicitudServicioWeb;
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

    public String getDireccionTitular() {
        return direccionTitular;
    }

    public void setDireccionTitular(String direccionTitular) {
        this.direccionTitular = direccionTitular;
    }

    public String getIdTipoSolicitanteT() {
        return idTipoSolicitanteT;
    }

    public void setIdTipoSolicitanteT(String idTipoSolicitanteT) {
        this.idTipoSolicitanteT = idTipoSolicitanteT;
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

    public Integer getIdProvinciaSolicitante() {
        return idProvinciaSolicitante;
    }

    public void setIdProvinciaSolicitante(Integer idProvinciaSolicitante) {
        this.idProvinciaSolicitante = idProvinciaSolicitante;
    }

    public Integer getIdDistritoSolicitante() {
        return idDistritoSolicitante;
    }

    public void setIdDistritoSolicitante(Integer idDistritoSolicitante) {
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

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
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

    public void setIdProvinciaRepresentante(Integer idProvinciaRepresentante) {
        this.idProvinciaRepresentante = idProvinciaRepresentante;
    }

    public Integer getIdDistritoRepresentante() {
        return idDistritoRepresentante;
    }

    public void setIdDistritoRepresentante(Integer idDistritoRepresentante) {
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

    public String getDireccionRepresentante() {
        return direccionRepresentante;
    }

    public void setDireccionRepresentante(String direccionRepresentante) {
        this.direccionRepresentante = direccionRepresentante;
    }

    public Integer getIdProvinciaPredio() {
        return idProvinciaPredio;
    }

    public void setIdProvinciaPredio(Integer idProvinciaPredio) {
        this.idProvinciaPredio = idProvinciaPredio;
    }

    public Integer getIdDistritoPredio() {
        return idDistritoPredio;
    }

    public void setIdDistritoPredio(Integer idDistritoPredio) {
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

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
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

    public Boolean getFlagConfirmado() {
        return flagConfirmado;
    }

    public void setFlagConfirmado(Boolean flagConfirmado) {
        this.flagConfirmado = flagConfirmado;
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

    @XmlTransient
    public Collection<TbSolicitudServicioWebDocumentosAdjuntos> getTbSolicitudServicioWebDocumentosAdjuntosCollection() {
        return tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioWebDocumentosAdjuntosCollection(Collection<TbSolicitudServicioWebDocumentosAdjuntos> tbSolicitudServicioWebDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioWebDocumentosAdjuntosCollection = tbSolicitudServicioWebDocumentosAdjuntosCollection;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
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
        hash += (numSolicitudServicioWeb != null ? numSolicitudServicioWeb.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioWeb)) {
            return false;
        }
        TbSolicitudServicioWeb other = (TbSolicitudServicioWeb) object;
        if ((this.numSolicitudServicioWeb == null && other.numSolicitudServicioWeb != null) || (this.numSolicitudServicioWeb != null && !this.numSolicitudServicioWeb.equals(other.numSolicitudServicioWeb))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSolicitudServicioWeb[ numSolicitudServicioWeb=" + numSolicitudServicioWeb + " ]";
    }
    
}
