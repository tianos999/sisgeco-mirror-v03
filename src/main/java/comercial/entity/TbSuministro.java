/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministro.findAll", query = "SELECT t FROM TbSuministro t"),
    @NamedQuery(name = "TbSuministro.findByNumInscripcion", query = "SELECT t FROM TbSuministro t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSuministro.findByIdProvincia", query = "SELECT t FROM TbSuministro t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSuministro.findByIdDistrito", query = "SELECT t FROM TbSuministro t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSuministro.findByIdSector", query = "SELECT t FROM TbSuministro t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbSuministro.findByIdManzana", query = "SELECT t FROM TbSuministro t WHERE t.idManzana = :idManzana"),
    @NamedQuery(name = "TbSuministro.findByLote", query = "SELECT t FROM TbSuministro t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbSuministro.findBySublote", query = "SELECT t FROM TbSuministro t WHERE t.sublote = :sublote"),
    @NamedQuery(name = "TbSuministro.findByFechaRegistro", query = "SELECT t FROM TbSuministro t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbSuministro.findByIdOrigenT", query = "SELECT t FROM TbSuministro t WHERE t.idOrigenT = :idOrigenT"),
    @NamedQuery(name = "TbSuministro.findByIdTipoSuministroT", query = "SELECT t FROM TbSuministro t WHERE t.idTipoSuministroT = :idTipoSuministroT"),
    @NamedQuery(name = "TbSuministro.findByNumVia", query = "SELECT t FROM TbSuministro t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbSuministro.findByNumZona", query = "SELECT t FROM TbSuministro t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbSuministro.findByDireccionPredio", query = "SELECT t FROM TbSuministro t WHERE t.direccionPredio = :direccionPredio"),
    @NamedQuery(name = "TbSuministro.findByIdTipoServicioT", query = "SELECT t FROM TbSuministro t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbSuministro.findByDireccionRepartoRecibo", query = "SELECT t FROM TbSuministro t WHERE t.direccionRepartoRecibo = :direccionRepartoRecibo"),
    @NamedQuery(name = "TbSuministro.findByNombreTitularSuministro", query = "SELECT t FROM TbSuministro t WHERE t.nombreTitularSuministro = :nombreTitularSuministro"),
    @NamedQuery(name = "TbSuministro.findByDireccionTitularSuministro", query = "SELECT t FROM TbSuministro t WHERE t.direccionTitularSuministro = :direccionTitularSuministro"),
    @NamedQuery(name = "TbSuministro.findByNumInscripcionPadre", query = "SELECT t FROM TbSuministro t WHERE t.numInscripcionPadre = :numInscripcionPadre"),
    @NamedQuery(name = "TbSuministro.findByNumUnidades", query = "SELECT t FROM TbSuministro t WHERE t.numUnidades = :numUnidades"),
    @NamedQuery(name = "TbSuministro.findByHabilitado", query = "SELECT t FROM TbSuministro t WHERE t.habilitado = :habilitado"),
    @NamedQuery(name = "TbSuministro.findByFlagEspecial", query = "SELECT t FROM TbSuministro t WHERE t.flagEspecial = :flagEspecial"),
    @NamedQuery(name = "TbSuministro.findByFlagFacturacion", query = "SELECT t FROM TbSuministro t WHERE t.flagFacturacion = :flagFacturacion"),
    @NamedQuery(name = "TbSuministro.findByProgramaCorte", query = "SELECT t FROM TbSuministro t WHERE t.programaCorte = :programaCorte"),
    @NamedQuery(name = "TbSuministro.findByFechaCorte", query = "SELECT t FROM TbSuministro t WHERE t.fechaCorte = :fechaCorte"),
    @NamedQuery(name = "TbSuministro.findByNumConexionesSecundarias", query = "SELECT t FROM TbSuministro t WHERE t.numConexionesSecundarias = :numConexionesSecundarias"),
    @NamedQuery(name = "TbSuministro.findBySaldoAnterior", query = "SELECT t FROM TbSuministro t WHERE t.saldoAnterior = :saldoAnterior"),
    @NamedQuery(name = "TbSuministro.findBySaldoFacturadoPendiente", query = "SELECT t FROM TbSuministro t WHERE t.saldoFacturadoPendiente = :saldoFacturadoPendiente"),
    @NamedQuery(name = "TbSuministro.findBySaldoCreditos", query = "SELECT t FROM TbSuministro t WHERE t.saldoCreditos = :saldoCreditos"),
    @NamedQuery(name = "TbSuministro.findByNroMesAnterior", query = "SELECT t FROM TbSuministro t WHERE t.nroMesAnterior = :nroMesAnterior"),
    @NamedQuery(name = "TbSuministro.findByNroMesesActual", query = "SELECT t FROM TbSuministro t WHERE t.nroMesesActual = :nroMesesActual"),
    @NamedQuery(name = "TbSuministro.findByVolumenPromUlt", query = "SELECT t FROM TbSuministro t WHERE t.volumenPromUlt = :volumenPromUlt"),
    @NamedQuery(name = "TbSuministro.findByFlagReclamo", query = "SELECT t FROM TbSuministro t WHERE t.flagReclamo = :flagReclamo"),
    @NamedQuery(name = "TbSuministro.findByIdTipoFacturacionT", query = "SELECT t FROM TbSuministro t WHERE t.idTipoFacturacionT = :idTipoFacturacionT"),
    @NamedQuery(name = "TbSuministro.findByFlagFacturacionDesagueIndustrial", query = "SELECT t FROM TbSuministro t WHERE t.flagFacturacionDesagueIndustrial = :flagFacturacionDesagueIndustrial"),
    @NamedQuery(name = "TbSuministro.findByVolumenPendiente", query = "SELECT t FROM TbSuministro t WHERE t.volumenPendiente = :volumenPendiente"),
    @NamedQuery(name = "TbSuministro findBySaldoPendiente", query = "SELECT t FROM TbSuministro t WHERE t.saldoPendiente = :saldoPendiente"),
    @NamedQuery(name = "TbSuministro.findByFlagImpedimentoTomaLecturas", query = "SELECT t FROM TbSuministro t WHERE t.flagImpedimentoTomaLecturas = :flagImpedimentoTomaLecturas"),
    @NamedQuery(name = "TbSuministro.findByIdTipoVolumenPromedioT", query = "SELECT t FROM TbSuministro t WHERE t.idTipoVolumenPromedioT = :idTipoVolumenPromedioT"),
    @NamedQuery(name = "TbSuministro.findByVolumenPromedioAsignadoDuracion", query = "SELECT t FROM TbSuministro t WHERE t.volumenPromedioAsignadoDuracion = :volumenPromedioAsignadoDuracion"),
    @NamedQuery(name = "TbSuministro.findByFechaAnulacion", query = "SELECT t FROM TbSuministro t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbSuministro.findByIdUsuarioAnulacion", query = "SELECT t FROM TbSuministro t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbSuministro.findSuministrosHabilitadoByNumPredio", query = "SELECT t FROM TbSuministro t WHERE t.tbPredio.numPredio = :numPredio and t.habilitado=true"),
    @NamedQuery(name = "TbSuministro.findByFlagConsumoAtribuible", query = "SELECT t FROM TbSuministro t WHERE t.flagConsumoAtribuible = :flagConsumoAtribuible")
})
public class TbSuministro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_sector")
    private int idSector;
    @Basic(optional = false)
    @Column(name = "id_manzana")
    private int idManzana;
    @Basic(optional = false)
    @Column(name = "lote")
    private int lote;
    @Basic(optional = false)
    @Column(name = "sublote")
    private int sublote;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_origen_t")
    private String idOrigenT;
    @Basic(optional = false)
    @Column(name = "id_tipo_suministro_t")
    private String idTipoSuministroT;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "num_zona")
    private Integer numZona;
    @Basic(optional = false)
    @Column(name = "direccion_predio")
    private String direccionPredio;
    @Basic(optional = false)
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Basic(optional = false)
    @Column(name = "direccion_reparto_recibo")
    private String direccionRepartoRecibo;
    @Basic(optional = false)
    @Column(name = "nombre_titular_suministro")
    private String nombreTitularSuministro;
    @Basic(optional = false)
    @Column(name = "direccion_titular_suministro")
    private String direccionTitularSuministro;
    @Column(name = "num_inscripcion_padre")
    private Long numInscripcionPadre;
    @Column(name = "num_unidades")
    private Integer numUnidades;
    @Basic(optional = false)
    @Column(name = "habilitado")
    private boolean habilitado;
    @Basic(optional = false)
    @Column(name = "flag_especial")
    private boolean flagEspecial;
    @Basic(optional = false)
    @Column(name = "flag_facturacion")
    private boolean flagFacturacion;
    @Column(name = "programa_corte")
    private Integer programaCorte;
    @Column(name = "fecha_corte")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCorte;
    @Column(name = "num_conexiones_secundarias")
    private Integer numConexionesSecundarias;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "saldo_anterior")
    private Double saldoAnterior;
    @Column(name = "saldo_facturado_pendiente")
    private Double saldoFacturadoPendiente;
    @Column(name = "saldo_creditos")
    private Double saldoCreditos;
    @Column(name = "nro_mes_anterior")
    private Integer nroMesAnterior;
    @Column(name = "nro_meses_actual")
    private Integer nroMesesActual;
    @Basic(optional = false)
    @Column(name = "volumen_prom_ult")
    private double volumenPromUlt;
    @Basic(optional = false)
    @Column(name = "flag_reclamo")
    private boolean flagReclamo;
    @Column(name = "id_tipo_facturacion_t")
    private String idTipoFacturacionT;
    @Column(name = "volumen_pendiente")
    private Integer volumenPendiente;
    @Column(name = "saldo_pendiente")
    private Double saldoPendiente;
//    @JoinColumn(name = "id_corr_categoria_volumen_asignado", referencedColumnName = "id_corr_categoria_volumen_asignado")
//    @ManyToOne
//    private TbCategoriaVolumenesAsignados tbCategoriaVolumenesAsignados;
    @Basic(optional = false)
    @Column(name = "flag_facturacion_desague_industrial")
    private boolean flagFacturacionDesagueIndustrial;
    @Basic(optional = false)
    @Column(name = "flag_impedimento_toma_lecturas")
    private boolean flagImpedimentoTomaLecturas;
    @Column(name = "id_tipo_volumen_promedio_t")
    private String idTipoVolumenPromedioT;
    @Column(name = "volumen_promedio_asignado_duracion")
    private Integer volumenPromedioAsignadoDuracion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Basic(optional = false)
    @Column(name = "flag_venta_agua_credito")
    private Boolean flagVentaAguaCredito;
    @Column(name = "volumen_minimo_venta_agua_credito")
    private Integer volumenMinimoVentaAguaCredito;
    @Column(name = "volumen_maximo_venta_agua_credito")
    private Integer volumenMaximoVentaAguaCredito;
    @Column(name = "observaciones_venta_agua_credito")
    private String observacionesVentaAguaCredito;
    @Column(name = "monto_observado_reclamo")
    private Double montoObservadoReclamo;
    @Column(name = "flag_nuevo_redondeo")
    private Boolean flagNuevoRedondeo;
    @Column(name = "num_grupo_control")
    private Integer numGrupoControl;
    @JoinColumn(name = "id_corr_cliente_ruc_establecimiento", referencedColumnName = "id_corr_cliente_ruc_establecimiento")
    @ManyToOne
    private TbClienteRucEstablecimiento tbClienteRucEstablecimiento;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TbPredio tbPredio;
    @JoinColumn(name = "num_grupo", referencedColumnName = "num_grupo")
    @ManyToOne
    private TbGrupo tbGrupo;
    @JoinColumn(name = "id_corr_num_contrato", referencedColumnName = "id_corr_num_contrato")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbContratoSuministro tbContratoSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_ciclo", referencedColumnName = "id_ciclo"),
        @JoinColumn(name = "id_provincia_ciclo", referencedColumnName = "id_provincia_ciclo"),
        @JoinColumn(name = "id_distrito_ciclo", referencedColumnName = "id_distrito_ciclo")})
    @ManyToOne(optional = false)
    private TbCiclo tbCiclo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private Collection<TbSuministroImpedimento> tbSuministroImpedimentoCollection;
    @OneToMany(mappedBy = "tbSuministro")
    private Collection<TbSolicitudServicio> tbSolicitudServicioCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbSecuenciaLectura> tbSecuenciaLecturaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbUnidadUso> tbUnidadUsoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbSecuenciaReparto> tbSecuenciaRepartoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbHistoricoLecturas> tbHistoricoLecturasCollection;
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private TbConexionAgua tbConexionAgua;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbSuministroTitular> tbSuministroTitularCollection;
    //@OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    //private Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection;
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private TbCuentaCorriente tbCuentaCorriente;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro", fetch = FetchType.LAZY)
    private Collection<TbComportamientoComercial> tbComportamientoComercialCollection;
    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private TbConexionDesague tbConexionDesague;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbClienteMedidorHistorico> tbClienteMedidorHistoricoCollection;
    @OneToMany(mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbDocumentosEscaneados> tbDocumentosEscaneadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbHisconsfac> tbHisconsfacCollection;
//    @JoinColumn(name = "id_corr_categoria_volumen_asignado", referencedColumnName = "id_corr_categoria_volumen_asignado", insertable = false, updatable = false)
//    @ManyToOne
//    private TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private TbDescuentoPlanilla tbDescuentoPlanilla;
    @OneToMany(mappedBy = "tbSuministro")
    private Collection<TbAccionCliente> tbAccionClienteCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private Collection<TbReclamo> tbReclamoCollection;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro", fetch = FetchType.LAZY)
    private Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro", fetch = FetchType.LAZY)
    private Collection<TbFichaCatastral> tbFichaCatastralCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private Collection<TbProblema> tbProblemaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSuministro")
    private Collection<TbSuministroSubsidiado> tbSuministroSubsidiadoCollection;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "id_corr_categoria")
    private Integer idCorrCategoria;
    @Column(name = "desc_categoria")
    private String descCategoria;
    @Basic(optional = false)
    @Column(name = "flag_subsidiado")
    private boolean flagSubsidiado;
    @Column(name = "id_tipo_estrato_socio_economico")
    private String idTipoEstratoSocioEconomico;
    @Column(name = "longitud")
    private BigDecimal longitud;
    @Column(name = "latitud")
    private BigDecimal latitud;
    @Column(name = "ultimo_promedio_historico_valido")
    private Integer ultimoPromedioHistoricoValido;
    @Basic(optional = false)
    @Column(name = "flag_consumo_atribuible")
    private boolean flagConsumoAtribuible;
    @Basic(optional = false)
    @Column(name = "en_proyecto_otass")
    private boolean enProyectoOtass;
    @Column(name = "id_corr_cliente_receptor_notificacion")
    private Long idCorrClienteReceptorNotificacion;
    @Column(name = "id_tipo_actividad_no_domestica_t")
    private String idTipoActividadNoDomesticaT;
    @Column(name = "nombre_actividad_no_domestica")
    private String nombreActividadNoDomestica;
    @Basic(optional = false)
    @Column(name = "flag_es_institucion_educativa")
    private boolean flagEsInstitucionEducativa;
    
    public TbSuministro() {
    }

    public TbSuministro(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbSuministro(Long numInscripcion, int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, Date fechaRegistro, String idTipoSuministroT, String direccionPredio, String idTipoServicioT, String direccionRepartoRecibo, String nombreTitularSuministro, String direccionTitularSuministro, boolean habilitado, boolean flagEspecial, boolean flagFacturacion, double volumenPromUlt, boolean flagReclamo, boolean flagSubsidiado, boolean flagConsumoAtribuible, boolean enProyectoOtass, boolean flagEsInstitucionEducativa) {
        this.numInscripcion = numInscripcion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idSector = idSector;
        this.idManzana = idManzana;
        this.lote = lote;
        this.sublote = sublote;
        this.fechaRegistro = fechaRegistro;
        this.idTipoSuministroT = idTipoSuministroT;
        this.direccionPredio = direccionPredio;
        this.idTipoServicioT = idTipoServicioT;
        this.direccionRepartoRecibo = direccionRepartoRecibo;
        this.nombreTitularSuministro = nombreTitularSuministro;
        this.direccionTitularSuministro = direccionTitularSuministro;
        this.habilitado = habilitado;
        this.flagEspecial = flagEspecial;
        this.flagFacturacion = flagFacturacion;
        this.volumenPromUlt = volumenPromUlt;
        this.flagReclamo = flagReclamo;
        this.flagSubsidiado = flagSubsidiado;
        this.flagConsumoAtribuible = flagConsumoAtribuible;
        this.enProyectoOtass = enProyectoOtass;
        this.flagEsInstitucionEducativa = flagEsInstitucionEducativa;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public void setTbClienteRucEstablecimiento(TbClienteRucEstablecimiento tbClienteRucEstablecimiento) {
        this.tbClienteRucEstablecimiento = tbClienteRucEstablecimiento;
    }

    public TbClienteRucEstablecimiento getTbClienteRucEstablecimiento() {
        return tbClienteRucEstablecimiento;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public int getIdSector() {
        return idSector;
    }

    public void setIdSector(int idSector) {
        this.idSector = idSector;
    }

    public int getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(int idManzana) {
        this.idManzana = idManzana;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdOrigenT() {
        return idOrigenT;
    }

    public void setIdOrigenT(String idOrigenT) {
        this.idOrigenT = idOrigenT;
    }

    public String getIdTipoSuministroT() {
        return idTipoSuministroT;
    }

    public void setIdTipoSuministroT(String idTipoSuministroT) {
        this.idTipoSuministroT = idTipoSuministroT;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getDireccionRepartoRecibo() {
        return direccionRepartoRecibo;
    }

    public void setDireccionRepartoRecibo(String direccionRepartoRecibo) {
        this.direccionRepartoRecibo = direccionRepartoRecibo;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionTitularSuministro() {
        return direccionTitularSuministro;
    }

    public void setDireccionTitularSuministro(String direccionTitularSuministro) {
        this.direccionTitularSuministro = direccionTitularSuministro;
    }

    public Long getNumInscripcionPadre() {
        return numInscripcionPadre;
    }

    public void setNumInscripcionPadre(Long numInscripcionPadre) {
        this.numInscripcionPadre = numInscripcionPadre;
    }

    public Integer getNumUnidades() {
        return numUnidades;
    }

    public void setNumUnidades(Integer numUnidades) {
        this.numUnidades = numUnidades;
    }

    public boolean getHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean getFlagEspecial() {
        return flagEspecial;
    }

    public void setFlagEspecial(boolean flagEspecial) {
        this.flagEspecial = flagEspecial;
    }

    public boolean getFlagFacturacion() {
        return flagFacturacion;
    }

    public void setFlagFacturacion(boolean flagFacturacion) {
        this.flagFacturacion = flagFacturacion;
    }

    public Integer getProgramaCorte() {
        return programaCorte;
    }

    public void setProgramaCorte(Integer programaCorte) {
        this.programaCorte = programaCorte;
    }

    public Date getFechaCorte() {
        return fechaCorte;
    }

    public void setFechaCorte(Date fechaCorte) {
        this.fechaCorte = fechaCorte;
    }

    public Integer getNumConexionesSecundarias() {
        return numConexionesSecundarias;
    }

    public void setNumConexionesSecundarias(Integer numConexionesSecundarias) {
        this.numConexionesSecundarias = numConexionesSecundarias;
    }

    public Double getSaldoAnterior() {
        return saldoAnterior;
    }

    public void setSaldoAnterior(Double saldoAnterior) {
        this.saldoAnterior = saldoAnterior;
    }

    public Double getSaldoFacturadoPendiente() {
        return saldoFacturadoPendiente;
    }

    public void setSaldoFacturadoPendiente(Double saldoFacturadoPendiente) {
        this.saldoFacturadoPendiente = saldoFacturadoPendiente;
    }

    public Double getSaldoCreditos() {
        return saldoCreditos;
    }

    public void setSaldoCreditos(Double saldoCreditos) {
        this.saldoCreditos = saldoCreditos;
    }

    public Integer getNroMesAnterior() {
        return nroMesAnterior;
    }

    public void setNroMesAnterior(Integer nroMesAnterior) {
        this.nroMesAnterior = nroMesAnterior;
    }

    public Integer getNroMesesActual() {
        return nroMesesActual;
    }

    public void setNroMesesActual(Integer nroMesesActual) {
        this.nroMesesActual = nroMesesActual;
    }

    public double getVolumenPromUlt() {
        return volumenPromUlt;
    }

    public void setVolumenPromUlt(double volumenPromUlt) {
        this.volumenPromUlt = volumenPromUlt;
    }

    public boolean getFlagReclamo() {
        return flagReclamo;
    }

    public void setFlagReclamo(boolean flagReclamo) {
        this.flagReclamo = flagReclamo;
    }

    public String getIdTipoFacturacionT() {
        return idTipoFacturacionT;
    }

    public void setIdTipoFacturacionT(String idTipoFacturacionT) {
        this.idTipoFacturacionT = idTipoFacturacionT;
    }

    public String getIdTipoVolumenPromedioT() {
        return idTipoVolumenPromedioT;
    }

    public void setIdTipoVolumenPromedioT(String idTipoVolumenPromedioT) {
        this.idTipoVolumenPromedioT = idTipoVolumenPromedioT;
    }

    public Integer getVolumenPromedioAsignadoDuracion() {
        return volumenPromedioAsignadoDuracion;
    }

    public void setVolumenPromedioAsignadoDuracion(Integer volumenPromedioAsignadoDuracion) {
        this.volumenPromedioAsignadoDuracion = volumenPromedioAsignadoDuracion;
    }

    public Boolean getFlagVentaAguaCredito() {
        return flagVentaAguaCredito;
    }

    public void setFlagVentaAguaCredito(Boolean flagVentaAguaCredito) {
        this.flagVentaAguaCredito = flagVentaAguaCredito;
    }

    public Integer getVolumenMaximoVentaAguaCredito() {
        return volumenMaximoVentaAguaCredito;
    }

    public void setVolumenMaximoVentaAguaCredito(Integer volumenMaximoVentaAguaCredito) {
        this.volumenMaximoVentaAguaCredito = volumenMaximoVentaAguaCredito;
    }

    public Integer getVolumenMinimoVentaAguaCredito() {
        return volumenMinimoVentaAguaCredito;
    }

    public void setVolumenMinimoVentaAguaCredito(Integer volumenMinimoVentaAguaCredito) {
        this.volumenMinimoVentaAguaCredito = volumenMinimoVentaAguaCredito;
    }
    
    public Integer getNumGrupoControl() {
        return numGrupoControl;
    }

    public void setNumGrupoControl(Integer numGrupoControl) {
        this.numGrupoControl = numGrupoControl;
    }
    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    public TbGrupo getTbGrupo() {
        return tbGrupo;
    }

    public void setTbGrupo(TbGrupo tbGrupo) {
        this.tbGrupo = tbGrupo;
    }

    public TbContratoSuministro getTbContratoSuministro() {
        return tbContratoSuministro;
    }

    public void setTbContratoSuministro(TbContratoSuministro tbContratoSuministro) {
        this.tbContratoSuministro = tbContratoSuministro;
    }

    public TbCiclo getTbCiclo() {
        return tbCiclo;
    }

    public void setTbCiclo(TbCiclo tbCiclo) {
        this.tbCiclo = tbCiclo;
    }

    public boolean isFlagFacturacionDesagueIndustrial() {
        return flagFacturacionDesagueIndustrial;
    }

    public void setFlagFacturacionDesagueIndustrial(boolean flagFacturacionDesagueIndustrial) {
        this.flagFacturacionDesagueIndustrial = flagFacturacionDesagueIndustrial;
    }

    public TbDescuentoPlanilla getTbDescuentoPlanilla() {
        return tbDescuentoPlanilla;
    }

    public void setTbDescuentoPlanilla(TbDescuentoPlanilla tbDescuentoPlanilla) {
        this.tbDescuentoPlanilla = tbDescuentoPlanilla;
    }

//    public TbCategoriaVolumenesAsignados getTbCategoriaVolumenesAsignados() {
//        return tbCategoriaVolumenesAsignados;
//    }
//
//    public void setTbCategoriaVolumenesAsignados(TbCategoriaVolumenesAsignados tbCategoriaVolumenesAsignados) {
//        this.tbCategoriaVolumenesAsignados = tbCategoriaVolumenesAsignados;
//    }
    public Double getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(Double saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public Integer getVolumenPendiente() {
        return volumenPendiente;
    }

    public void setVolumenPendiente(Integer volumenPendiente) {
        this.volumenPendiente = volumenPendiente;
    }

    public String getObservacionesVentaAguaCredito() {
        return observacionesVentaAguaCredito;
    }

    public void setObservacionesVentaAguaCredito(String observacionesVentaAguaCredito) {
        this.observacionesVentaAguaCredito = observacionesVentaAguaCredito;
    }

    public Double getMontoObservadoReclamo() {
        return montoObservadoReclamo;
    }

    public void setMontoObservadoReclamo(Double montoObservadoReclamo) {
        this.montoObservadoReclamo = montoObservadoReclamo;
    }

    public Boolean getFlagNuevoRedondeo() {
        return flagNuevoRedondeo;
    }

    public void setFlagNuevoRedondeo(Boolean flagNuevoRedondeo) {
        this.flagNuevoRedondeo = flagNuevoRedondeo;
    }
    
    @XmlTransient
    public Collection<TbSuministroImpedimento> getTbSuministroImpedimentoCollection() {
        return tbSuministroImpedimentoCollection;
    }

    public void setTbSuministroImpedimentoCollection(Collection<TbSuministroImpedimento> tbSuministroImpedimentoCollection) {
        this.tbSuministroImpedimentoCollection = tbSuministroImpedimentoCollection;
    }

    @XmlTransient
    public Collection<TbSolicitudServicio> getTbSolicitudServicioCollection() {
        return tbSolicitudServicioCollection;
    }

    public void setTbSolicitudServicioCollection(Collection<TbSolicitudServicio> tbSolicitudServicioCollection) {
        this.tbSolicitudServicioCollection = tbSolicitudServicioCollection;
    }

    @XmlTransient
    public Collection<TbSecuenciaLectura> getTbSecuenciaLecturaCollection() {
        return tbSecuenciaLecturaCollection;
    }

    public void setTbSecuenciaLecturaCollection(Collection<TbSecuenciaLectura> tbSecuenciaLecturaCollection) {
        this.tbSecuenciaLecturaCollection = tbSecuenciaLecturaCollection;
    }

    @XmlTransient
    public Collection<TbUnidadUso> getTbUnidadUsoCollection() {
        return tbUnidadUsoCollection;
    }

    public void setTbUnidadUsoCollection(Collection<TbUnidadUso> tbUnidadUsoCollection) {
        this.tbUnidadUsoCollection = tbUnidadUsoCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoFacturacionesXConsumo> getTbHistoricoFacturacionesXConsumoCollection() {
        return tbHistoricoFacturacionesXConsumoCollection;
    }

    public void setTbHistoricoFacturacionesXConsumoCollection(Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection) {
        this.tbHistoricoFacturacionesXConsumoCollection = tbHistoricoFacturacionesXConsumoCollection;
    }

    @XmlTransient
    public Collection<TbSecuenciaReparto> getTbSecuenciaRepartoCollection() {
        return tbSecuenciaRepartoCollection;
    }

    public void setTbSecuenciaRepartoCollection(Collection<TbSecuenciaReparto> tbSecuenciaRepartoCollection) {
        this.tbSecuenciaRepartoCollection = tbSecuenciaRepartoCollection;
    }

    @XmlTransient
    public Collection<TbHistoricoLecturas> getTbHistoricoLecturasCollection() {
        return tbHistoricoLecturasCollection;
    }

    public void setTbHistoricoLecturasCollection(Collection<TbHistoricoLecturas> tbHistoricoLecturasCollection) {
        this.tbHistoricoLecturasCollection = tbHistoricoLecturasCollection;
    }

    @XmlTransient
    public Collection<TbCorteServicioPeticion> getTbCorteServicioPeticionCollection() {
        return tbCorteServicioPeticionCollection;
    }

    public void setTbCorteServicioPeticionCollection(Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection) {
        this.tbCorteServicioPeticionCollection = tbCorteServicioPeticionCollection;
    }

    public TbConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public void setTbConexionAgua(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }
    
    @XmlTransient
    public Collection<TbFichaCatastral> getTbFichaCatastralCollection() {
        return tbFichaCatastralCollection;
    }

    public void setTbFichaCatastralCollection(Collection<TbFichaCatastral> tbFichaCatastralCollection) {
        this.tbFichaCatastralCollection = tbFichaCatastralCollection;
    }
    

//    public TbAmbitoTarifarioCategoriaVolumenesAsignados getTbAmbitoTarifarioCategoriaVolumenesAsignados() {
//        return tbAmbitoTarifarioCategoriaVolumenesAsignados;
//    }
//
//    public void setTbAmbitoTarifarioCategoriaVolumenesAsignados(TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados) {
//        this.tbAmbitoTarifarioCategoriaVolumenesAsignados = tbAmbitoTarifarioCategoriaVolumenesAsignados;
//    }
    @XmlTransient
    public Collection<TbSuministroTitular> getTbSuministroTitularCollection() {
        return tbSuministroTitularCollection;
    }

    public void setTbSuministroTitularCollection(Collection<TbSuministroTitular> tbSuministroTitularCollection) {
        this.tbSuministroTitularCollection = tbSuministroTitularCollection;
    }

//    @XmlTransient
//    public Collection<TbHistoricoConsumos> getTbHistoricoConsumosCollection() {
//        return tbHistoricoConsumosCollection;
//    }
//
//    public void setTbHistoricoConsumosCollection(Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection) {
//        this.tbHistoricoConsumosCollection = tbHistoricoConsumosCollection;
//    }
    public TbCuentaCorriente getTbCuentaCorriente() {
        return tbCuentaCorriente;
    }

    public void setTbCuentaCorriente(TbCuentaCorriente tbCuentaCorriente) {
        this.tbCuentaCorriente = tbCuentaCorriente;
    }

    @XmlTransient
    public Collection<TbComportamientoComercial> getTbComportamientoComercialCollection() {
        return tbComportamientoComercialCollection;
    }

    public void setTbComportamientoComercialCollection(Collection<TbComportamientoComercial> tbComportamientoComercialCollection) {
        this.tbComportamientoComercialCollection = tbComportamientoComercialCollection;
    }

    public TbConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionDesague(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    @XmlTransient
    public Collection<TbClienteMedidorHistorico> getTbClienteMedidorHistoricoCollection() {
        return tbClienteMedidorHistoricoCollection;
    }

    public void setTbClienteMedidorHistoricoCollection(Collection<TbClienteMedidorHistorico> tbClienteMedidorHistoricoCollection) {
        this.tbClienteMedidorHistoricoCollection = tbClienteMedidorHistoricoCollection;
    }

    @XmlTransient
    public Collection<TbDocumentosEscaneados> getTbDocumentosEscaneadosCollection() {
        return tbDocumentosEscaneadosCollection;
    }

    public void setTbDocumentosEscaneadosCollection(Collection<TbDocumentosEscaneados> tbDocumentosEscaneadosCollection) {
        this.tbDocumentosEscaneadosCollection = tbDocumentosEscaneadosCollection;
    }

    @XmlTransient
    public Collection<TbHisconsfac> getTbHisconsfacCollection() {
        return tbHisconsfacCollection;
    }

    public void setTbHisconsfacCollection(Collection<TbHisconsfac> tbHisconsfacCollection) {
        this.tbHisconsfacCollection = tbHisconsfacCollection;
    }

    @XmlTransient
    public Collection<TbAccionCliente> getTbAccionClienteCollection() {
        return tbAccionClienteCollection;
    }

    public void setTbAccionClienteCollection(Collection<TbAccionCliente> tbAccionClienteCollection) {
        this.tbAccionClienteCollection = tbAccionClienteCollection;
    }

    @XmlTransient
    public Collection<TbReclamo> getTbReclamoCollection() {
        return tbReclamoCollection;
    }

    public void setTbReclamoCollection(Collection<TbReclamo> tbReclamoCollection) {
        this.tbReclamoCollection = tbReclamoCollection;
    }
    
    @XmlTransient
    public Collection<TbSuministroSubsidiado> getTbSuministroSubsidiadoCollection() {
        return tbSuministroSubsidiadoCollection;
    }

    public void setTbSuministroSubsidiadoCollection(Collection<TbSuministroSubsidiado> tbSuministroSubsidiadoCollection) {
        this.tbSuministroSubsidiadoCollection = tbSuministroSubsidiadoCollection;
    }
    
    public Collection<TbProblema> getTbProblemaCollection() {
        return tbProblemaCollection;
    }

    public void setTbProblemaCollection(Collection<TbProblema> tbProblemaCollection) {
        this.tbProblemaCollection = tbProblemaCollection;
    }
    
    public boolean isFlagImpedimentoTomaLecturas() {
        return flagImpedimentoTomaLecturas;
    }

    public void setFlagImpedimentoTomaLecturas(boolean flagImpedimentoTomaLecturas) {
        this.flagImpedimentoTomaLecturas = flagImpedimentoTomaLecturas;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }
    
    public boolean getFlagSubsidiado() {
        return flagSubsidiado;
    }

    public void setFlagSubsidiado(boolean flagSubsidiado) {
        this.flagSubsidiado = flagSubsidiado;
    }
    
    public String getIdTipoEstratoSocioEconomico() {
        return idTipoEstratoSocioEconomico;
    }

    public void setIdTipoEstratoSocioEconomico(String idTipoEstratoSocioEconomico) {
        this.idTipoEstratoSocioEconomico = idTipoEstratoSocioEconomico;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }
    
    public Integer getUltimoPromedioHistoricoValido() {
        return ultimoPromedioHistoricoValido;
    }

    public void setUltimoPromedioHistoricoValido(Integer ultimoPromedioHistoricoValido) {
        this.ultimoPromedioHistoricoValido = ultimoPromedioHistoricoValido;
    }

    public boolean getFlagConsumoAtribuible() {
        return flagConsumoAtribuible;
    }

    public void setFlagConsumoAtribuible(boolean flagConsumoAtribuible) {
        this.flagConsumoAtribuible = flagConsumoAtribuible;
    }

    public boolean getEnProyectoOtass() {
        return enProyectoOtass;
    }

    public void setEnProyectoOtass(boolean enProyectoOtass) {
        this.enProyectoOtass = enProyectoOtass;
    }

    public Long getIdCorrClienteReceptorNotificacion() {
        return idCorrClienteReceptorNotificacion;
    }

    public void setIdCorrClienteReceptorNotificacion(Long idCorrClienteReceptorNotificacion) {
        this.idCorrClienteReceptorNotificacion = idCorrClienteReceptorNotificacion;
    }

    public String getIdTipoActividadNoDomesticaT() {
        return idTipoActividadNoDomesticaT;
    }

    public void setIdTipoActividadNoDomesticaT(String idTipoActividadNoDomesticaT) {
        this.idTipoActividadNoDomesticaT = idTipoActividadNoDomesticaT;
    }

    public String getNombreActividadNoDomestica() {
        return nombreActividadNoDomestica;
    }

    public void setNombreActividadNoDomestica(String nombreActividadNoDomestica) {
        this.nombreActividadNoDomestica = nombreActividadNoDomestica;
    }

    public boolean getFlagEsInstitucionEducativa() {
        return flagEsInstitucionEducativa;
    }

    public void setFlagEsInstitucionEducativa(boolean flagEsInstitucionEducativa) {
        this.flagEsInstitucionEducativa = flagEsInstitucionEducativa;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministro)) {
            return false;
        }
        TbSuministro other = (TbSuministro) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
            return "comercial.entity.TbSuministro[ numInscripcion=" + numInscripcion + " ]";
    }
}
