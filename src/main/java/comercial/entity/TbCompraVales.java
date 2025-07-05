/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_compra_vales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCompraVales.findAll", query = "SELECT t FROM TbCompraVales t"),
    @NamedQuery(name = "TbCompraVales.findByIdCorrCompraVales", query = "SELECT t FROM TbCompraVales t WHERE t.idCorrCompraVales = :idCorrCompraVales"),
    @NamedQuery(name = "TbCompraVales.findByIdProvincia", query = "SELECT t FROM TbCompraVales t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbCompraVales.findByIdDistrito", query = "SELECT t FROM TbCompraVales t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbCompraVales.findByFechaCompra", query = "SELECT t FROM TbCompraVales t WHERE t.fechaCompra = :fechaCompra"),
    @NamedQuery(name = "TbCompraVales.findByIdTipoCompraAguaT", query = "SELECT t FROM TbCompraVales t WHERE t.idTipoCompraAguaT = :idTipoCompraAguaT"),
    @NamedQuery(name = "TbCompraVales.findByIdConceptoAbastecimientoT", query = "SELECT t FROM TbCompraVales t WHERE t.idConceptoAbastecimientoT = :idConceptoAbastecimientoT"),
    @NamedQuery(name = "TbCompraVales.findByIdMotivoVentaAguaT", query = "SELECT t FROM TbCompraVales t WHERE t.idMotivoVentaAguaT = :idMotivoVentaAguaT"),
    @NamedQuery(name = "TbCompraVales.findByIdTipoAguaVentaT", query = "SELECT t FROM TbCompraVales t WHERE t.idTipoAguaVentaT = :idTipoAguaVentaT"),
    @NamedQuery(name = "TbCompraVales.findByFlagRecupero", query = "SELECT t FROM TbCompraVales t WHERE t.flagRecupero = :flagRecupero"),
    @NamedQuery(name = "TbCompraVales.findByIdTipoPagoT", query = "SELECT t FROM TbCompraVales t WHERE t.idTipoPagoT = :idTipoPagoT"),
    @NamedQuery(name = "TbCompraVales.findByColateralSerie", query = "SELECT t FROM TbCompraVales t WHERE t.colateralSerie = :colateralSerie"),
    @NamedQuery(name = "TbCompraVales.findByColateralNumero", query = "SELECT t FROM TbCompraVales t WHERE t.colateralNumero = :colateralNumero"),
    @NamedQuery(name = "TbCompraVales.findByColateralVerificacion", query = "SELECT t FROM TbCompraVales t WHERE t.colateralVerificacion = :colateralVerificacion"),
    @NamedQuery(name = "TbCompraVales.findByColateralImporteTotal", query = "SELECT t FROM TbCompraVales t WHERE t.colateralImporteTotal = :colateralImporteTotal"),
    @NamedQuery(name = "TbCompraVales.findByMetrosCubicosComprados", query = "SELECT t FROM TbCompraVales t WHERE t.metrosCubicosComprados = :metrosCubicosComprados"),
    @NamedQuery(name = "TbCompraVales.findByMetrosCubicosDespachados", query = "SELECT t FROM TbCompraVales t WHERE t.metrosCubicosDespachados = :metrosCubicosDespachados"),
    @NamedQuery(name = "TbCompraVales.findByMetrosCubicosPendientes", query = "SELECT t FROM TbCompraVales t WHERE t.metrosCubicosPendientes = :metrosCubicosPendientes"),
    @NamedQuery(name = "TbCompraVales.findByFlagValesIguales", query = "SELECT t FROM TbCompraVales t WHERE t.flagValesIguales = :flagValesIguales"),
    @NamedQuery(name = "TbCompraVales.findByCantidadVales", query = "SELECT t FROM TbCompraVales t WHERE t.cantidadVales = :cantidadVales"),
    @NamedQuery(name = "TbCompraVales.findByIdTipoCliente", query = "SELECT t FROM TbCompraVales t WHERE t.idTipoCliente = :idTipoCliente"),
    @NamedQuery(name = "TbCompraVales.findByNumInscripcion", query = "SELECT t FROM TbCompraVales t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbCompraVales.findByIdTipoDocumentoT", query = "SELECT t FROM TbCompraVales t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbCompraVales.findByNombreCliente", query = "SELECT t FROM TbCompraVales t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbCompraVales.findByIdCliente", query = "SELECT t FROM TbCompraVales t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbCompraVales.findByDniUsuario", query = "SELECT t FROM TbCompraVales t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbCompraVales.findByNumZona", query = "SELECT t FROM TbCompraVales t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbCompraVales.findByNumVia", query = "SELECT t FROM TbCompraVales t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbCompraVales.findByReferencia", query = "SELECT t FROM TbCompraVales t WHERE t.referencia = :referencia"),
    @NamedQuery(name = "TbCompraVales.findByNumCertificadoDesinfeccion", query = "SELECT t FROM TbCompraVales t WHERE t.numCertificadoDesinfeccion = :numCertificadoDesinfeccion"),
    @NamedQuery(name = "TbCompraVales.findByFechaEmisionCertificado", query = "SELECT t FROM TbCompraVales t WHERE t.fechaEmisionCertificado = :fechaEmisionCertificado"),
    @NamedQuery(name = "TbCompraVales.findByFechaCaducidadCertificado", query = "SELECT t FROM TbCompraVales t WHERE t.fechaCaducidadCertificado = :fechaCaducidadCertificado"),
    @NamedQuery(name = "TbCompraVales.findByNumLicenciaChofer", query = "SELECT t FROM TbCompraVales t WHERE t.numLicenciaChofer = :numLicenciaChofer"),
    @NamedQuery(name = "TbCompraVales.findByNombresChofer", query = "SELECT t FROM TbCompraVales t WHERE t.nombresChofer = :nombresChofer"),
    @NamedQuery(name = "TbCompraVales.findByApellidoPaternoChofer", query = "SELECT t FROM TbCompraVales t WHERE t.apellidoPaternoChofer = :apellidoPaternoChofer"),
    @NamedQuery(name = "TbCompraVales.findByApellidoMaternoChofer", query = "SELECT t FROM TbCompraVales t WHERE t.apellidoMaternoChofer = :apellidoMaternoChofer"),
    @NamedQuery(name = "TbCompraVales.findByTelefonoChofer", query = "SELECT t FROM TbCompraVales t WHERE t.telefonoChofer = :telefonoChofer"),
    @NamedQuery(name = "TbCompraVales.findByDireccionChofer", query = "SELECT t FROM TbCompraVales t WHERE t.direccionChofer = :direccionChofer"),
    @NamedQuery(name = "TbCompraVales.findByTarjetaPropiedadVehiculo", query = "SELECT t FROM TbCompraVales t WHERE t.tarjetaPropiedadVehiculo = :tarjetaPropiedadVehiculo"),
    @NamedQuery(name = "TbCompraVales.findByNumAutorizacionSanitaria", query = "SELECT t FROM TbCompraVales t WHERE t.numAutorizacionSanitaria = :numAutorizacionSanitaria")
})
public class TbCompraVales implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCompraVales")
    @SequenceGenerator(name = "myGeneradorTbCompraVales", sequenceName = "tb_compra_vales_id_corr_compra_vales_seq", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_compra_vales")
    private Long idCorrCompraVales;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_compra")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCompra;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_compra_agua_t")
    private String idTipoCompraAguaT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_concepto_abastecimiento_t")
    private String idConceptoAbastecimientoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_motivo_venta_agua_t")
    private String idMotivoVentaAguaT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_agua_venta_t")
    private String idTipoAguaVentaT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_recupero")
    private boolean flagRecupero;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_recupero_recuperado")
    private boolean flagRecuperoRecuperado;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_pago_t")
    private String idTipoPagoT;
    @Size(max = 4)
    @Column(name = "colateral_serie")
    private String colateralSerie;
    @Size(max = 8)
    @Column(name = "colateral_numero")
    private String colateralNumero;
    @Size(max = 2)
    @Column(name = "colateral_verificacion")
    private String colateralVerificacion;
    @Size(max = 110)
    @Column(name = "autorizado_por")
    private String autorizadoPor;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "colateral_importe_total")
    private BigDecimal colateralImporteTotal;
    @Basic(optional = false)
    @NotNull
    @Column(name = "metros_cubicos_comprados")
    private BigDecimal metrosCubicosComprados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "metros_cubicos_despachados")
    private BigDecimal metrosCubicosDespachados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "metros_cubicos_pendientes")
    private BigDecimal metrosCubicosPendientes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_vales_iguales")
    private boolean flagValesIguales;
    @Basic(optional = false)
    @NotNull
    @Column(name = "cantidad_vales")
    private int cantidadVales;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_cliente")
    private String idTipoCliente;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 110)
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 11)
    @Column(name = "id_cliente")
    private String idCliente;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "num_via")
    private Integer numVia;
    @Column (name = "referencia")
    private String referencia;
    @Column(name = "id_tipo_medio_despacho_t", length = 5)
    private String idTipoMedioDespachoT;
    @Column(name = "placa_cisterna", length = 15)
    private String placaCisterna;
    @Column(name = "num_certificado_desinfeccion", length = 15)
    private String numCertificadoDesinfeccion;
    @Column(name = "fecha_emision_certificado")
    @Temporal(TemporalType.DATE)
    private Date fechaEmisionCertificado;
    @Column(name = "fecha_caducidad_certificado")
    @Temporal(TemporalType.DATE)
    private Date fechaCaducidadCertificado;
    @Column(name = "num_licencia_chofer", length = 10)
    private String numLicenciaChofer;
    @Column(name = "id_tipo_doc_chofer_t", length = 5)
    private String idTipoDocChoferT;
    @Column(name = "id_chofer", length = 15)
    private String idChofer;
    @Column(name = "nombres_chofer", length = 50)
    private String nombresChofer;
    @Column(name = "apellido_paterno_chofer", length = 30)
    private String apellidoPaternoChofer;
    @Column(name = "apellido_materno_chofer", length = 30)
    private String apellidoMaternoChofer;
    @Column(name = "telefono_chofer", length = 15)
    private String telefonoChofer;
    @Column(name = "direccion_chofer", length = 100)
    private String direccionChofer;
    @Column(name = "tarjeta_propiedad_vehiculo", length = 15)
    private String tarjetaPropiedadVehiculo;
    @Column(name = "num_autorizacion_sanitaria", length = 15)
    private String numAutorizacionSanitaria;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private TbSolicitudServicio tbSolicitudServicio;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria")
    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    private TbCategoria tbCategoria;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCompraVales", fetch = FetchType.LAZY)
    private Collection<TbVale> tbValeCollection;
    @OneToMany(mappedBy = "tbCompraVales", fetch = FetchType.LAZY)
    private Collection<TbCargosSuministro> tbCargosSuministroCollection;

    public TbCompraVales() {
    }

    public TbCompraVales(Long idCorrCompraVales) {
        this.idCorrCompraVales = idCorrCompraVales;
    }

    public TbCompraVales(Long idCorrCompraVales, int idProvincia, int idDistrito, Date fechaCompra, String idTipoCompraAguaT, String idConceptoAbastecimientoT, String idMotivoVentaAguaT, String idTipoAguaVentaT, boolean flagRecupero, String idTipoPagoT, BigDecimal metrosCubicosComprados, BigDecimal metrosCubicosDespachados, BigDecimal metrosCubicosPendientes, boolean flagValesIguales, int cantidadVales, String idTipoCliente, String idTipoDocumentoT, String nombreCliente, String idCliente, String dniUsuario) {
        this.idCorrCompraVales = idCorrCompraVales;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.fechaCompra = fechaCompra;
        this.idTipoCompraAguaT = idTipoCompraAguaT;
        this.idConceptoAbastecimientoT = idConceptoAbastecimientoT;
        this.idMotivoVentaAguaT = idMotivoVentaAguaT;
        this.idTipoAguaVentaT = idTipoAguaVentaT;
        this.flagRecupero = flagRecupero;
        this.idTipoPagoT = idTipoPagoT;
        this.metrosCubicosComprados = metrosCubicosComprados;
        this.metrosCubicosDespachados = metrosCubicosDespachados;
        this.metrosCubicosPendientes = metrosCubicosPendientes;
        this.flagValesIguales = flagValesIguales;
        this.cantidadVales = cantidadVales;
        this.idTipoCliente = idTipoCliente;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.nombreCliente = nombreCliente;
        this.idCliente = idCliente;
        this.dniUsuario = dniUsuario;
    }

    public Long getIdCorrCompraVales() {
        return idCorrCompraVales;
    }

    public void setIdCorrCompraVales(Long idCorrCompraVales) {
        this.idCorrCompraVales = idCorrCompraVales;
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

    public Date getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(Date fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    public String getIdTipoCompraAguaT() {
        return idTipoCompraAguaT;
    }

    public void setIdTipoCompraAguaT(String idTipoCompraAguaT) {
        this.idTipoCompraAguaT = idTipoCompraAguaT;
    }

    public String getIdConceptoAbastecimientoT() {
        return idConceptoAbastecimientoT;
    }

    public void setIdConceptoAbastecimientoT(String idConceptoAbastecimientoT) {
        this.idConceptoAbastecimientoT = idConceptoAbastecimientoT;
    }

    public String getIdMotivoVentaAguaT() {
        return idMotivoVentaAguaT;
    }

    public void setIdMotivoVentaAguaT(String idMotivoVentaAguaT) {
        this.idMotivoVentaAguaT = idMotivoVentaAguaT;
    }

    public String getIdTipoAguaVentaT() {
        return idTipoAguaVentaT;
    }

    public void setIdTipoAguaVentaT(String idTipoAguaVentaT) {
        this.idTipoAguaVentaT = idTipoAguaVentaT;
    }

    public boolean getFlagRecupero() {
        return flagRecupero;
    }

    public void setFlagRecupero(boolean flagRecupero) {
        this.flagRecupero = flagRecupero;
    }

    public boolean isFlagRecuperoRecuperado() {
        return flagRecuperoRecuperado;
    }

    public void setFlagRecuperoRecuperado(boolean flagRecuperoRecuperado) {
        this.flagRecuperoRecuperado = flagRecuperoRecuperado;
    }

    public String getIdTipoPagoT() {
        return idTipoPagoT;
    }

    public void setIdTipoPagoT(String idTipoPagoT) {
        this.idTipoPagoT = idTipoPagoT;
    }

    public String getColateralSerie() {
        return colateralSerie;
    }

    public void setColateralSerie(String colateralSerie) {
        this.colateralSerie = colateralSerie;
    }

    public String getColateralNumero() {
        return colateralNumero;
    }

    public void setColateralNumero(String colateralNumero) {
        this.colateralNumero = colateralNumero;
    }

    public String getColateralVerificacion() {
        return colateralVerificacion;
    }

    public void setColateralVerificacion(String colateralVerificacion) {
        this.colateralVerificacion = colateralVerificacion;
    }

    public BigDecimal getColateralImporteTotal() {
        return colateralImporteTotal;
    }

    public void setColateralImporteTotal(BigDecimal colateralImporteTotal) {
        this.colateralImporteTotal = colateralImporteTotal;
    }

    public BigDecimal getMetrosCubicosComprados() {
        return metrosCubicosComprados;
    }

    public void setMetrosCubicosComprados(BigDecimal metrosCubicosComprados) {
        this.metrosCubicosComprados = metrosCubicosComprados;
    }

    public BigDecimal getMetrosCubicosDespachados() {
        return metrosCubicosDespachados;
    }

    public void setMetrosCubicosDespachados(BigDecimal metrosCubicosDespachados) {
        this.metrosCubicosDespachados = metrosCubicosDespachados;
    }

    public BigDecimal getMetrosCubicosPendientes() {
        return metrosCubicosPendientes;
    }

    public void setMetrosCubicosPendientes(BigDecimal metrosCubicosPendientes) {
        this.metrosCubicosPendientes = metrosCubicosPendientes;
    }

    public boolean getFlagValesIguales() {
        return flagValesIguales;
    }

    public void setFlagValesIguales(boolean flagValesIguales) {
        this.flagValesIguales = flagValesIguales;
    }

    public int getCantidadVales() {
        return cantidadVales;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public void setCantidadVales(int cantidadVales) {
        this.cantidadVales = cantidadVales;
    }

    public String getIdTipoCliente() {
        return idTipoCliente;
    }

    public void setIdTipoCliente(String idTipoCliente) {
        this.idTipoCliente = idTipoCliente;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }

    public String getAutorizadoPor() {
        return autorizadoPor;
    }

    public void setAutorizadoPor(String autorizadoPor) {
        this.autorizadoPor = autorizadoPor;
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

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getApellidoMaternoChofer() {
        return apellidoMaternoChofer;
    }

    public void setApellidoMaternoChofer(String apellidoMaternoChofer) {
        this.apellidoMaternoChofer = apellidoMaternoChofer;
    }

    public String getApellidoPaternoChofer() {
        return apellidoPaternoChofer;
    }

    public void setApellidoPaternoChofer(String apellidoPaternoChofer) {
        this.apellidoPaternoChofer = apellidoPaternoChofer;
    }

    public String getDireccionChofer() {
        return direccionChofer;
    }

    public void setDireccionChofer(String direccionChofer) {
        this.direccionChofer = direccionChofer;
    }

    public Date getFechaCaducidadCertificado() {
        return fechaCaducidadCertificado;
    }

    public void setFechaCaducidadCertificado(Date fechaCaducidadCertificado) {
        this.fechaCaducidadCertificado = fechaCaducidadCertificado;
    }

    public Date getFechaEmisionCertificado() {
        return fechaEmisionCertificado;
    }

    public void setFechaEmisionCertificado(Date fechaEmisionCertificado) {
        this.fechaEmisionCertificado = fechaEmisionCertificado;
    }

    public String getNombresChofer() {
        return nombresChofer;
    }

    public void setNombresChofer(String nombresChofer) {
        this.nombresChofer = nombresChofer;
    }

    public String getNumAutorizacionSanitaria() {
        return numAutorizacionSanitaria;
    }

    public void setNumAutorizacionSanitaria(String numAutorizacionSanitaria) {
        this.numAutorizacionSanitaria = numAutorizacionSanitaria;
    }

    public String getNumCertificadoDesinfeccion() {
        return numCertificadoDesinfeccion;
    }

    public void setNumCertificadoDesinfeccion(String numCertificadoDesinfeccion) {
        this.numCertificadoDesinfeccion = numCertificadoDesinfeccion;
    }

    public String getNumLicenciaChofer() {
        return numLicenciaChofer;
    }

    public void setNumLicenciaChofer(String numLicenciaChofer) {
        this.numLicenciaChofer = numLicenciaChofer;
    }

    public String getTarjetaPropiedadVehiculo() {
        return tarjetaPropiedadVehiculo;
    }

    public void setTarjetaPropiedadVehiculo(String tarjetaPropiedadVehiculo) {
        this.tarjetaPropiedadVehiculo = tarjetaPropiedadVehiculo;
    }

    public String getTelefonoChofer() {
        return telefonoChofer;
    }

    public void setTelefonoChofer(String telefonoChofer) {
        this.telefonoChofer = telefonoChofer;
    }
    
    public Collection<TbCargosSuministro> getTbCargosSuministroCollection() {
        return tbCargosSuministroCollection;
    }

    public void setTbCargosSuministroCollection(Collection<TbCargosSuministro> tbCargosSuministroCollection) {
        this.tbCargosSuministroCollection = tbCargosSuministroCollection;
    }

    public String getIdTipoMedioDespachoT() {
        return idTipoMedioDespachoT;
    }

    public void setIdTipoMedioDespachoT(String idTipoMedioDespachoT) {
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
    }

    public String getPlacaCisterna() {
        return placaCisterna;
    }

    public void setPlacaCisterna(String placaCisterna) {
        this.placaCisterna = placaCisterna;
    }

    public String getIdTipoDocChoferT() {
        return idTipoDocChoferT;
    }

    public void setIdTipoDocChoferT(String idTipoDocChoferT) {
        this.idTipoDocChoferT = idTipoDocChoferT;
    }

    public String getIdChofer() {
        return idChofer;
    }

    public void setIdChofer(String idChofer) {
        this.idChofer = idChofer;
    }

    @XmlTransient
    public Collection<TbVale> getTbValeCollection() {
        return tbValeCollection;
    }

    public void setTbValeCollection(Collection<TbVale> tbValeCollection) {
        this.tbValeCollection = tbValeCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCompraVales != null ? idCorrCompraVales.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCompraVales)) {
            return false;
        }
        TbCompraVales other = (TbCompraVales) object;
        if ((this.idCorrCompraVales == null && other.idCorrCompraVales != null) || (this.idCorrCompraVales != null && !this.idCorrCompraVales.equals(other.idCorrCompraVales))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sa.TbCompraVales[ idCorrCompraVales=" + idCorrCompraVales + " ]";
    }
}
