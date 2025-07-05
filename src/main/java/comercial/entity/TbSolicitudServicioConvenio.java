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
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "tb_solicitud_servicio_convenio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioConvenio.findAll", query = "SELECT t FROM TbSolicitudServicioConvenio t")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNumSolicitudServicioConvenio", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.numSolicitudServicioConvenio = :numSolicitudServicioConvenio")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNombreCompletoTitular", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.nombreCompletoTitular = :nombreCompletoTitular")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdProvincia", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idProvincia = :idProvincia")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdDistrito", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idDistrito = :idDistrito")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByDireccionPredio", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.direccionPredio = :direccionPredio")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByFechaRegistro", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.fechaRegistro = :fechaRegistro")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByFechaConfirmacion", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.fechaConfirmacion = :fechaConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdEstadoAtencionT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idEstadoAtencionT = :idEstadoAtencionT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdUsuarioRegistro", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdTipoSolicitanteConvenioT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idTipoSolicitanteConvenioT = :idTipoSolicitanteConvenioT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdTipoDocumentoSolicitanteT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idTipoDocumentoSolicitanteT = :idTipoDocumentoSolicitanteT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idSolicitante = :idSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNombreSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.nombreSolicitante = :nombreSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByApellidoPaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.apellidoPaternoSolicitante = :apellidoPaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByApellidoMaternoSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.apellidoMaternoSolicitante = :apellidoMaternoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNombreCompletoSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.nombreCompletoSolicitante = :nombreCompletoSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByDireccionSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.direccionSolicitante = :direccionSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByTelefonoCelularSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.telefonoCelularSolicitante = :telefonoCelularSolicitante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByEmailSolicitante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.emailSolicitante = :emailSolicitante")    
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdTipoDocumentoRepresentanteT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idTipoDocumentoRepresentanteT = :idTipoDocumentoRepresentanteT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idRepresentante = :idRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNombreRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.nombreRepresentante = :nombreRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByApellidoPaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.apellidoPaternoRepresentante = :apellidoPaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByApellidoMaternoRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.apellidoMaternoRepresentante = :apellidoMaternoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNombreCompletoRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.nombreCompletoRepresentante = :nombreCompletoRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByDireccionRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.direccionRepresentante = :direccionRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByTelefonoCelularRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.telefonoCelularRepresentante = :telefonoCelularRepresentante")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByEmailRepresentante", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.emailRepresentante = :emailRepresentante")    
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdTipoConvenioT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idTipoConvenioT = :idTipoConvenioT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdTipoFiliacionT", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idTipoFiliacionT = :idTipoFiliacionT")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByFiliacionOtro", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.filiacionOtro = :filiacionOtro")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdCorrCategoria", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idCorrCategoria = :idCorrCategoria")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByTasa", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.tasa = :tasa")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByIdCorrConvenioAnterior", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.idCorrConvenioAnterior = :idCorrConvenioAnterior")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoConvenioAnterior", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoConvenioAnterior = :montoConvenioAnterior")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNumRecibos", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.numRecibos = :numRecibos")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoTotalRecibos", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoTotalRecibos = :montoTotalRecibos")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMinCuotaInicial", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.minCuotaInicial = :minCuotaInicial")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMaxNumCuotas", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.maxNumCuotas = :maxNumCuotas")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoCuotaInicial", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoCuotaInicial = :montoCuotaInicial")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoSaldo", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoSaldo = :montoSaldo")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNumCuotas", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.numCuotas = :numCuotas")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoCuota", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoCuota = :montoCuota")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByMontoCuotaFija", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.montoCuotaFija = :montoCuotaFija")    
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByNumDocumentosAdjuntos", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.numDocumentosAdjuntos = :numDocumentosAdjuntos")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByFlagSuministroTieneDescuadreCc", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.flagSuministroTieneDescuadreCc = :flagSuministroTieneDescuadreCc")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByObservacion", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.observacion = :observacion")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByTokenConfirmacion", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.tokenConfirmacion = :tokenConfirmacion")
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findByFlagConfirmado", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.flagConfirmado = :flagConfirmado")    
    , @NamedQuery(name = "TbSolicitudServicioConvenio.findBySolicitudServicioConvenioConfirmado", query = "SELECT t FROM TbSolicitudServicioConvenio t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado and t.tokenConfirmacion = :tokenConfirmacion")
})

public class TbSolicitudServicioConvenio implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud_servicio_convenio")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioConvenio")
//    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioConvenio", sequenceName = "se_solicitud_servicio_convenio", allocationSize = 1)
    private Long numSolicitudServicioConvenio;    
    /*
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    private Long numSolicitud;   
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    */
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
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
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
    @Column(name = "id_tipo_solicitante_convenio_t")
    private String idTipoSolicitanteConvenioT;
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
    @Basic(optional = false)
    @Column(name = "id_tipo_convenio_t")
    private String idTipoConvenioT;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "filiacion_otro")
    private String filiacionOtro;
    @Column(name = "id_corr_categoria")
    private Integer idCorrCategoria;
    @Basic(optional = false)
    @Column(name = "tam")
    private BigDecimal tam;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "tasa")
    private BigDecimal tasa;
    @Column(name = "id_corr_convenio_anterior")
    private Long idCorrConvenioAnterior;
    @Column(name = "monto_convenio_anterior")
    private BigDecimal montoConvenioAnterior;
    @Basic(optional = false)
    @Column(name = "num_recibos")
    private Integer numRecibos;
    @Basic(optional = false)
    @Column(name = "monto_total_recibos")
    private BigDecimal montoTotalRecibos;
    @Basic(optional = false)
    @Column(name = "min_cuota_inicial")
    private BigDecimal minCuotaInicial;
    @Basic(optional = false)
    @Column(name = "max_num_cuotas")
    private Integer maxNumCuotas;
    @Column(name = "monto_cuota_inicial")
    private BigDecimal montoCuotaInicial;
    @Column(name = "monto_saldo")
    private BigDecimal montoSaldo;
    @Column(name = "num_cuotas")
    private Integer numCuotas;
    @Column(name = "monto_cuota")
    private BigDecimal montoCuota;
    @Column(name = "monto_cuota_fija")
    private BigDecimal montoCuotaFija;    
    @Basic(optional = false)
    @Column(name = "num_documentos_adjuntos")
    private Integer numDocumentosAdjuntos;
    @Column(name = "flag_suministro_tiene_descuadre_cc")
    private Boolean flagSuministroTieneDescuadreCc;
    @Basic(optional = false)
    @Column(name = "observacion")
    private String observacion;    
    @Column(name = "flag_confirmado")
    private Boolean flagConfirmado;
    @Column(name = "flag_acepta_notificado_email")
    private Boolean flagAceptaNotificadoEmail;
//    @Column(name = "flag_solicita_facilidades_pago")
//    private Boolean flagSolicitaFacilidadesPago;
    @Basic(optional = false)
    @Column(name = "token_confirmacion")
    private String tokenConfirmacion;    
    
    @Column(name = "flag_titular_diferente")
    private Boolean flagTitularDiferente;
    @Column(name = "id_corr_convenio_generado")
    private Long idCorrConvenioGenerado;
    @Column(name = "fecha_convenio_generado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaConvenioGenerado;
    
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @OneToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @OneToOne(optional = false)
    private TbSuministro tbSuministro;    
    @OneToMany(mappedBy = "tbSolicitudServicioConvenio")
    private Collection<TbSolicitudServicioConvenioDocumentosAdjuntos> tbSolicitudServicioConvenioDocumentosAdjuntosCollection;

    public TbSolicitudServicioConvenio() {
    }

    public TbSolicitudServicioConvenio(Long numSolicitudServicioConvenio) {
        this.numSolicitudServicioConvenio = numSolicitudServicioConvenio;
    }

    public TbSolicitudServicioConvenio(Long numSolicitudServicioConvenio, int idProvincia, int idDistrito, String direccionPredio, Date fechaRegistro, String idUsuarioRegistro, String idTipoSolicitanteConvenioT, String idTipoDocumentoSolicitanteT, String idSolicitante, String nombreSolicitante, String apellidoPaternoSolicitante, String apellidoMaternoSolicitante, String nombreCompletoSolicitante, String direccionSolicitante, String telefonoCelularSolicitante, String emailSolicitante, String idTipoDocumentoRepresentanteT, String idRepresentante, String nombreRepresentante, String apellidoPaternoRepresentante, String apellidoMaternoRepresentante, String nombreCompletoRepresentante, String direccionRepresentante, String telefonoCelularRepresentante, String emailRepresentante, String idTipoConvenioT) {
        this.numSolicitudServicioConvenio = numSolicitudServicioConvenio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.direccionPredio = direccionPredio;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
        this.idTipoDocumentoSolicitanteT = idTipoDocumentoSolicitanteT;
        this.idSolicitante = idSolicitante;
        this.nombreSolicitante = nombreSolicitante;
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
        this.nombreCompletoSolicitante = nombreCompletoSolicitante;
        this.direccionSolicitante = direccionSolicitante;
        this.telefonoCelularSolicitante = telefonoCelularSolicitante;
        this.emailSolicitante = emailSolicitante;        
        this.idTipoDocumentoRepresentanteT = idTipoDocumentoRepresentanteT;
        this.idRepresentante = idRepresentante;
        this.nombreRepresentante = nombreRepresentante;
        this.apellidoPaternoRepresentante = apellidoPaternoRepresentante;
        this.apellidoMaternoRepresentante = apellidoMaternoRepresentante;
        this.nombreCompletoRepresentante = nombreCompletoRepresentante;
        this.direccionRepresentante = direccionRepresentante;
        this.telefonoCelularRepresentante = telefonoCelularRepresentante;
        this.emailRepresentante = emailRepresentante;        
        this.idTipoConvenioT = idTipoConvenioT;
    }
    public Long getNumSolicitudServicioConvenio() {
        return numSolicitudServicioConvenio;
    }

    public void setNumSolicitudServicioConvenio(Long numSolicitudServicioConvenio) {
        this.numSolicitudServicioConvenio = numSolicitudServicioConvenio;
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

    public String getIdTipoSolicitanteConvenioT() {
        return idTipoSolicitanteConvenioT;
    }

    public void setIdTipoSolicitanteConvenioT(String idTipoSolicitanteConvenioT) {
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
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

    public String getIdTipoConvenioT() {
        return idTipoConvenioT;
    }

    public void setIdTipoConvenioT(String idTipoConvenioT) {
        this.idTipoConvenioT = idTipoConvenioT;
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

    public BigDecimal getTam() {
        return tam;
    }

    public void setTam(BigDecimal tam) {
        this.tam = tam;
    }
    
    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public Long getIdCorrConvenioAnterior() {
        return idCorrConvenioAnterior;
    }

    public void setIdCorrConvenioAnterior(Long idCorrConvenioAnterior) {
        this.idCorrConvenioAnterior = idCorrConvenioAnterior;
    }

    public BigDecimal getMontoConvenioAnterior() {
        return montoConvenioAnterior;
    }

    public void setMontoConvenioAnterior(BigDecimal montoConvenioAnterior) {
        this.montoConvenioAnterior = montoConvenioAnterior;
    }

    public Integer getNumRecibos() {
        return numRecibos;
    }

    public void setNumRecibos(Integer numRecibos) {
        this.numRecibos = numRecibos;
    }

    public BigDecimal getMontoTotalRecibos() {
        return montoTotalRecibos;
    }

    public void setMontoTotalRecibos(BigDecimal montoTotalRecibos) {
        this.montoTotalRecibos = montoTotalRecibos;
    }

    public BigDecimal getMinCuotaInicial() {
        return minCuotaInicial;
    }

    public void setMinCuotaInicial(BigDecimal minCuotaInicial) {
        this.minCuotaInicial = minCuotaInicial;
    }

    public Integer getMaxNumCuotas() {
        return maxNumCuotas;
    }

    public void setMaxNumCuotas(Integer maxNumCuotas) {
        this.maxNumCuotas = maxNumCuotas;
    }

    public BigDecimal getMontoCuotaInicial() {
        return montoCuotaInicial;
    }

    public void setMontoCuotaInicial(BigDecimal montoCuotaInicial) {
        this.montoCuotaInicial = montoCuotaInicial;
    }

    public Integer getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(Integer numCuotas) {
        this.numCuotas = numCuotas;
    }

    public BigDecimal getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(BigDecimal montoCuota) {
        this.montoCuota = montoCuota;
    }

    public BigDecimal getMontoCuotaFija() {
        return montoCuotaFija;
    }

    public void setMontoCuotaFija(BigDecimal montoCuotaFija) {
        this.montoCuotaFija = montoCuotaFija;
    }

    public BigDecimal getMontoSaldo() {
        return montoSaldo;
    }

    public void setMontoSaldo(BigDecimal montoSaldo) {
        this.montoSaldo = montoSaldo;
    }

    public Integer getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(Integer numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }

    public Boolean getFlagSuministroTieneDescuadreCc() {
        return flagSuministroTieneDescuadreCc;
    }

    public void setFlagSuministroTieneDescuadreCc(Boolean flagSuministroTieneDescuadreCc) {
        this.flagSuministroTieneDescuadreCc = flagSuministroTieneDescuadreCc;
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

//    public Boolean getFlagSolicitaFacilidadesPago() {
//        return flagSolicitaFacilidadesPago;
//    }
//
//    public void setFlagSolicitaFacilidadesPago(Boolean flagSolicitaFacilidadesPago) {
//        this.flagSolicitaFacilidadesPago = flagSolicitaFacilidadesPago;
//    }
    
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

    public Long getIdCorrConvenioGenerado() {
        return idCorrConvenioGenerado;
    }

    public void setIdCorrConvenioGenerado(Long idCorrConvenioGenerado) {
        this.idCorrConvenioGenerado = idCorrConvenioGenerado;
    }

    public Date getFechaConvenioGenerado() {
        return fechaConvenioGenerado;
    }

    public void setFechaConvenioGenerado(Date fechaConvenioGenerado) {
        this.fechaConvenioGenerado = fechaConvenioGenerado;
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
    public Collection<TbSolicitudServicioConvenioDocumentosAdjuntos> getTbSolicitudServicioConvenioDocumentosAdjuntosCollection() {
        return tbSolicitudServicioConvenioDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudServicioConvenioDocumentosAdjuntosCollection(Collection<TbSolicitudServicioConvenioDocumentosAdjuntos> tbSolicitudServicioConvenioDocumentosAdjuntosCollection) {
        this.tbSolicitudServicioConvenioDocumentosAdjuntosCollection = tbSolicitudServicioConvenioDocumentosAdjuntosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitudServicioConvenio != null ? numSolicitudServicioConvenio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioConvenio)) {
            return false;
        }
        TbSolicitudServicioConvenio other = (TbSolicitudServicioConvenio) object;
        if ((this.numSolicitudServicioConvenio == null && other.numSolicitudServicioConvenio != null) || (this.numSolicitudServicioConvenio != null && !this.numSolicitudServicioConvenio.equals(other.numSolicitudServicioConvenio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudServicioConvenio[ numSolicitudServicioConvenio=" + numSolicitudServicioConvenio + " ]";
    }    

}
