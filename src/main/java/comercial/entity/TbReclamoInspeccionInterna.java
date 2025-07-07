/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

/**
 *
 * @author pk
 */
@Entity
@Table(name = "tb_reclamo_inspeccion_interna")
@NamedQueries({
    @NamedQuery(name = "TbReclamoInspeccionInterna.findAll", query = "SELECT t FROM TbReclamoInspeccionInterna t"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdCorrReclamoInspeccionInterna", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idCorrReclamoInspeccionInterna = :idCorrReclamoInspeccionInterna"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNumInscripcion", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByFecha", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByHoraInicio", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByHoraFin", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdCliente", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByApPaterno", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.apPaterno = :apPaterno"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByApMaterno", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.apMaterno = :apMaterno"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNombres", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByRazonSocial", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.razonSocial = :razonSocial"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdProvincia", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdDistrito", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByVia", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.via = :via"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByZona", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.zona = :zona"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNumero", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByManzana", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByLote", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdMedidor", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByDiametroMedidor", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.diametroMedidor = :diametroMedidor"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByMedidorUltimaLectura", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.medidorUltimaLectura = :medidorUltimaLectura"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroSocial", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroSocial = :nroSocial"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroDomestica", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroDomestica = :nroDomestica"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroComercial", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroComercial = :nroComercial"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroIndustrial", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroIndustrial = :nroIndustrial"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroEstatal", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroEstatal = :nroEstatal"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNVia", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nVia = :nVia"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNZona", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nZona = :nZona"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNNumero", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nNumero = :nNumero"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNManzana", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nManzana = :nManzana"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNLote", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nLote = :nLote"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNIdProvincia", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nIdProvincia = :nIdProvincia"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNIdDistrito", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nIdDistrito = :nIdDistrito"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroSocialOcupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroSocialOcupada = :nroSocialOcupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroSocialDesocupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroSocialDesocupada = :nroSocialDesocupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroDomesticaOcupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroDomesticaOcupada = :nroDomesticaOcupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroDomesticaDesocupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroDomesticaDesocupada = :nroDomesticaDesocupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroComercialOcupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroComercialOcupada = :nroComercialOcupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroComercialDesocupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroComercialDesocupada = :nroComercialDesocupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroIndustrialOcupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroIndustrialOcupada = :nroIndustrialOcupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroIndustrialDesocupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroIndustrialDesocupada = :nroIndustrialDesocupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdEstadoAbastecimientoInspeccionT", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idEstadoAbastecimientoInspeccionT = :idEstadoAbastecimientoInspeccionT"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByObservacionInstalaciones", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.observacionInstalaciones = :observacionInstalaciones"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByIdCorrTbReclamoInspeccionPersona", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.idCorrTbReclamoInspeccionPersona = :idCorrTbReclamoInspeccionPersona"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByFlagFugasVisibles", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.flagFugasVisibles = :flagFugasVisibles"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByFlagFugasNovisibles", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.flagFugasNovisibles = :flagFugasNovisibles"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroEstatalOcupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroEstatalOcupada = :nroEstatalOcupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByNroEstatalDesocupada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.nroEstatalDesocupada = :nroEstatalDesocupada"),
    @NamedQuery(name = "TbReclamoInspeccionInterna.findByFlagInspeccionRealizada", query = "SELECT t FROM TbReclamoInspeccionInterna t WHERE t.flagInspeccionRealizada = :flagInspeccionRealizada")})
public class TbReclamoInspeccionInterna implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneratorTbReclamoInspeccionInterna")
    @SequenceGenerator(name="myGeneratorTbReclamoInspeccionInterna", sequenceName="tb_reclamo_inspeccion_interna_id_corr_reclamo_inspeccion_in_seq", allocationSize=1)
    @Column(name = "id_corr_reclamo_inspeccion_interna", nullable = false)
    private Long idCorrReclamoInspeccionInterna;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;//se cambio de dni (char 8) a idCliente varchar 12 para que acepte carnet de extranjeria 
    @Basic(optional = false)
    @Column(name = "ap_paterno")
    private String apPaterno;
    @Basic(optional = false)
    @Column(name = "ap_materno")
    private String apMaterno;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Column(name = "razon_social")
    private String razonSocial;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "via")
    private String via;
    @Column(name = "zona")
    private String zona;
    @Column(name = "numero")
    private String numero;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "diametro_medidor")
    private String diametroMedidor;
    @Column(name = "medidor_ultima_lectura")
    private Integer medidorUltimaLectura;
    @Column(name = "nro_social")
    private Integer nroSocial;
    @Column(name = "nro_domestica")
    private Integer nroDomestica;
    @Column(name = "nro_comercial")
    private Integer nroComercial;
    @Column(name = "nro_industrial")
    private Integer nroIndustrial;
    @Column(name = "nro_estatal")
    private Integer nroEstatal;
    @Column(name = "n_via")
    private String nVia;
    @Column(name = "n_zona")
    private String nZona;
    @Column(name = "n_numero")
    private String nNumero;
    @Column(name = "n_manzana")
    private String nManzana;
    @Column(name = "n_lote")
    private String nLote;
    @Column(name = "n_id_provincia")
    private Integer nIdProvincia;
    @Column(name = "n_id_distrito")
    private Integer nIdDistrito;
    @Column(name = "nro_social_ocupada")
    private Integer nroSocialOcupada;
    @Column(name = "nro_social_desocupada")
    private Integer nroSocialDesocupada;
    @Column(name = "nro_domestica_ocupada")
    private Integer nroDomesticaOcupada;
    @Column(name = "nro_domestica_desocupada")
    private Integer nroDomesticaDesocupada;
    @Column(name = "nro_comercial_ocupada")
    private Integer nroComercialOcupada;
    @Column(name = "nro_comercial_desocupada")
    private Integer nroComercialDesocupada;
    @Column(name = "nro_industrial_ocupada")
    private Integer nroIndustrialOcupada;
    @Column(name = "nro_industrial_desocupada")
    private Integer nroIndustrialDesocupada;
    @Column(name = "id_estado_abastecimiento_inspeccion_t")
    private Integer idEstadoAbastecimientoInspeccionT;
    @Column(name = "observacion_instalaciones")
    private String observacionInstalaciones;
    @Column(name = "id_corr_tb_reclamo_inspeccion_persona")
    private BigInteger idCorrTbReclamoInspeccionPersona;
    @Column(name = "flag_fugas_visibles")
    private Boolean flagFugasVisibles;
    @Column(name = "flag_fugas_novisibles")
    private Boolean flagFugasNovisibles;
    @Column(name = "nro_estatal_ocupada")
    private Integer nroEstatalOcupada;
    @Column(name = "nro_estatal_desocupada")
    private Integer nroEstatalDesocupada;
    @Column(name = "flag_inspeccion_realizada")
    private Boolean flagInspeccionRealizada;
    @Column(name = "num_acta")
    private Integer numActa;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name = "id_corr_reclamo", referencedColumnName = "id_corr_reclamo")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbReclamo tbReclamo;
    //@OneToMany(mappedBy = "tbReclamoInspeccionInterna", fetch = FetchType.LAZY)
    //private Collection<TbReclamoInspeccionPersona> tbReclamoInspeccionPersonaCollection;
    @OneToOne(mappedBy = "tbReclamoInspeccionInterna", fetch = FetchType.LAZY)
    private TbReclamoInspeccionPersona tbReclamoInspeccionPersona;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamoInspeccionInterna", fetch = FetchType.LAZY)
    private Collection<TbReclamoInspeccionInternaInstalaciones> tbReclamoInspeccionInternaInstalacionesCollection;

    public TbReclamoInspeccionInterna() {
    }

    public TbReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public TbReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna, long numInscripcion, String idCliente, String apPaterno, String apMaterno, String nombres) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
        this.numInscripcion = numInscripcion;
        this.idCliente = idCliente;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.nombres = nombres;
    }

    public Long getIdCorrReclamoInspeccionInterna() {
        return idCorrReclamoInspeccionInterna;
    }

    public void setIdCorrReclamoInspeccionInterna(Long idCorrReclamoInspeccionInterna) {
        this.idCorrReclamoInspeccionInterna = idCorrReclamoInspeccionInterna;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        this.apMaterno = apMaterno;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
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

    public String getVia() {
        return via;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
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

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getDiametroMedidor() {
        return diametroMedidor;
    }

    public void setDiametroMedidor(String diametroMedidor) {
        this.diametroMedidor = diametroMedidor;
    }

    public Integer getMedidorUltimaLectura() {
        return medidorUltimaLectura;
    }

    public void setMedidorUltimaLectura(Integer medidorUltimaLectura) {
        this.medidorUltimaLectura = medidorUltimaLectura;
    }

    public Integer getNroSocial() {
        return nroSocial;
    }

    public void setNroSocial(Integer nroSocial) {
        this.nroSocial = nroSocial;
    }

    public Integer getNroDomestica() {
        return nroDomestica;
    }

    public void setNroDomestica(Integer nroDomestica) {
        this.nroDomestica = nroDomestica;
    }

    public Integer getNroComercial() {
        return nroComercial;
    }

    public void setNroComercial(Integer nroComercial) {
        this.nroComercial = nroComercial;
    }

    public Integer getNroIndustrial() {
        return nroIndustrial;
    }

    public void setNroIndustrial(Integer nroIndustrial) {
        this.nroIndustrial = nroIndustrial;
    }

    public Integer getNroEstatal() {
        return nroEstatal;
    }

    public void setNroEstatal(Integer nroEstatal) {
        this.nroEstatal = nroEstatal;
    }

    public String getNVia() {
        return nVia;
    }

    public void setNVia(String nVia) {
        this.nVia = nVia;
    }

    public String getNZona() {
        return nZona;
    }

    public void setNZona(String nZona) {
        this.nZona = nZona;
    }

    public String getNNumero() {
        return nNumero;
    }

    public void setNNumero(String nNumero) {
        this.nNumero = nNumero;
    }

    public String getNManzana() {
        return nManzana;
    }

    public void setNManzana(String nManzana) {
        this.nManzana = nManzana;
    }

    public String getNLote() {
        return nLote;
    }

    public void setNLote(String nLote) {
        this.nLote = nLote;
    }

    public Integer getNIdProvincia() {
        return nIdProvincia;
    }

    public void setNIdProvincia(Integer nIdProvincia) {
        this.nIdProvincia = nIdProvincia;
    }

    public Integer getNIdDistrito() {
        return nIdDistrito;
    }

    public void setNIdDistrito(Integer nIdDistrito) {
        this.nIdDistrito = nIdDistrito;
    }

    public Integer getNroSocialOcupada() {
        return nroSocialOcupada;
    }

    public void setNroSocialOcupada(Integer nroSocialOcupada) {
        this.nroSocialOcupada = nroSocialOcupada;
    }

    public Integer getNroSocialDesocupada() {
        return nroSocialDesocupada;
    }

    public void setNroSocialDesocupada(Integer nroSocialDesocupada) {
        this.nroSocialDesocupada = nroSocialDesocupada;
    }

    public Integer getNroDomesticaOcupada() {
        return nroDomesticaOcupada;
    }

    public void setNroDomesticaOcupada(Integer nroDomesticaOcupada) {
        this.nroDomesticaOcupada = nroDomesticaOcupada;
    }

    public Integer getNroDomesticaDesocupada() {
        return nroDomesticaDesocupada;
    }

    public void setNroDomesticaDesocupada(Integer nroDomesticaDesocupada) {
        this.nroDomesticaDesocupada = nroDomesticaDesocupada;
    }

    public Integer getNroComercialOcupada() {
        return nroComercialOcupada;
    }

    public void setNroComercialOcupada(Integer nroComercialOcupada) {
        this.nroComercialOcupada = nroComercialOcupada;
    }

    public Integer getNroComercialDesocupada() {
        return nroComercialDesocupada;
    }

    public void setNroComercialDesocupada(Integer nroComercialDesocupada) {
        this.nroComercialDesocupada = nroComercialDesocupada;
    }

    public Integer getNroIndustrialOcupada() {
        return nroIndustrialOcupada;
    }

    public void setNroIndustrialOcupada(Integer nroIndustrialOcupada) {
        this.nroIndustrialOcupada = nroIndustrialOcupada;
    }

    public Integer getNroIndustrialDesocupada() {
        return nroIndustrialDesocupada;
    }

    public void setNroIndustrialDesocupada(Integer nroIndustrialDesocupada) {
        this.nroIndustrialDesocupada = nroIndustrialDesocupada;
    }

    public Integer getIdEstadoAbastecimientoInspeccionT() {
        return idEstadoAbastecimientoInspeccionT;
    }

    public void setIdEstadoAbastecimientoInspeccionT(Integer idEstadoAbastecimientoInspeccionT) {
        this.idEstadoAbastecimientoInspeccionT = idEstadoAbastecimientoInspeccionT;
    }

    public String getObservacionInstalaciones() {
        return observacionInstalaciones;
    }

    public void setObservacionInstalaciones(String observacionInstalaciones) {
        this.observacionInstalaciones = observacionInstalaciones;
    }

    public BigInteger getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(BigInteger idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public Boolean getFlagFugasVisibles() {
        return flagFugasVisibles;
    }

    public void setFlagFugasVisibles(Boolean flagFugasVisibles) {
        this.flagFugasVisibles = flagFugasVisibles;
    }

    public Boolean getFlagFugasNovisibles() {
        return flagFugasNovisibles;
    }

    public void setFlagFugasNovisibles(Boolean flagFugasNovisibles) {
        this.flagFugasNovisibles = flagFugasNovisibles;
    }

    public Integer getNroEstatalOcupada() {
        return nroEstatalOcupada;
    }

    public void setNroEstatalOcupada(Integer nroEstatalOcupada) {
        this.nroEstatalOcupada = nroEstatalOcupada;
    }

    public Integer getNroEstatalDesocupada() {
        return nroEstatalDesocupada;
    }

    public void setNroEstatalDesocupada(Integer nroEstatalDesocupada) {
        this.nroEstatalDesocupada = nroEstatalDesocupada;
    }

    public Boolean getFlagInspeccionRealizada() {
        return flagInspeccionRealizada;
    }

    public void setFlagInspeccionRealizada(Boolean flagInspeccionRealizada) {
        this.flagInspeccionRealizada = flagInspeccionRealizada;
    }
    
    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbReclamo getTbReclamo() {
        return tbReclamo;
    }

    public void setTbReclamo(TbReclamo tbReclamo) {
        this.tbReclamo = tbReclamo;
    }
    /*
    public Collection<TbReclamoInspeccionPersona> getTbReclamoInspeccionPersonaCollection() {
        return tbReclamoInspeccionPersonaCollection;
    }

    public void setTbReclamoInspeccionPersonaCollection(Collection<TbReclamoInspeccionPersona> tbReclamoInspeccionPersonaCollection) {
        this.tbReclamoInspeccionPersonaCollection = tbReclamoInspeccionPersonaCollection;
    }
    */

    public TbReclamoInspeccionPersona getTbReclamoInspeccionPersona() {
        return tbReclamoInspeccionPersona;
    }

    public void setTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) {
        this.tbReclamoInspeccionPersona = tbReclamoInspeccionPersona;
    }
    
    public Collection<TbReclamoInspeccionInternaInstalaciones> getTbReclamoInspeccionInternaInstalacionesCollection() {
        return tbReclamoInspeccionInternaInstalacionesCollection;
    }

    public void setTbReclamoInspeccionInternaInstalacionesCollection(Collection<TbReclamoInspeccionInternaInstalaciones> tbReclamoInspeccionInternaInstalacionesCollection) {
        this.tbReclamoInspeccionInternaInstalacionesCollection = tbReclamoInspeccionInternaInstalacionesCollection;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoInspeccionInterna != null ? idCorrReclamoInspeccionInterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoInspeccionInterna)) {
            return false;
        }
        TbReclamoInspeccionInterna other = (TbReclamoInspeccionInterna) object;
        if ((this.idCorrReclamoInspeccionInterna == null && other.idCorrReclamoInspeccionInterna != null) || (this.idCorrReclamoInspeccionInterna != null && !this.idCorrReclamoInspeccionInterna.equals(other.idCorrReclamoInspeccionInterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamoInspeccionInterna{" + "idCorrReclamoInspeccionInterna=" + idCorrReclamoInspeccionInterna + ", numInscripcion=" + numInscripcion + ", fecha=" + fecha + ", horaInicio=" + horaInicio + ", horaFin=" + horaFin + ", idCliente=" + idCliente + ", apPaterno=" + apPaterno + ", apMaterno=" + apMaterno + ", nombres=" + nombres + ", razonSocial=" + razonSocial + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", via=" + via + ", zona=" + zona + ", numero=" + numero + ", manzana=" + manzana + ", lote=" + lote + ", idMedidor=" + idMedidor + ", diametroMedidor=" + diametroMedidor + ", medidorUltimaLectura=" + medidorUltimaLectura + ", nroSocial=" + nroSocial + ", nroDomestica=" + nroDomestica + ", nroComercial=" + nroComercial + ", nroIndustrial=" + nroIndustrial + ", nroEstatal=" + nroEstatal + ", nVia=" + nVia + ", nZona=" + nZona + ", nNumero=" + nNumero + ", nManzana=" + nManzana + ", nLote=" + nLote + ", nIdProvincia=" + nIdProvincia + ", nIdDistrito=" + nIdDistrito + ", nroSocialOcupada=" + nroSocialOcupada + ", nroSocialDesocupada=" + nroSocialDesocupada + ", nroDomesticaOcupada=" + nroDomesticaOcupada + ", nroDomesticaDesocupada=" + nroDomesticaDesocupada + ", nroComercialOcupada=" + nroComercialOcupada + ", nroComercialDesocupada=" + nroComercialDesocupada + ", nroIndustrialOcupada=" + nroIndustrialOcupada + ", nroIndustrialDesocupada=" + nroIndustrialDesocupada + ", idEstadoAbastecimientoInspeccionT=" + idEstadoAbastecimientoInspeccionT + ", observacionInstalaciones=" + observacionInstalaciones + ", idCorrTbReclamoInspeccionPersona=" + idCorrTbReclamoInspeccionPersona + ", flagFugasVisibles=" + flagFugasVisibles + ", flagFugasNovisibles=" + flagFugasNovisibles + ", nroEstatalOcupada=" + nroEstatalOcupada + ", nroEstatalDesocupada=" + nroEstatalDesocupada + ", flagInspeccionRealizada=" + flagInspeccionRealizada + '}';
    }
    
}

