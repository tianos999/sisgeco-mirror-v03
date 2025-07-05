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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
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
 * @author pjatoche
 */
@Entity
@Table(name = "tb_solicitud_servicio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicio.findAll", query = "SELECT t FROM TbSolicitudServicio t"),
    @NamedQuery(name = "TbSolicitudServicio.findByNumSolicitud", query = "SELECT t FROM TbSolicitudServicio t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdProvincia", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdDistrito", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbSolicitudServicio.findByFecha", query = "SELECT t FROM TbSolicitudServicio t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbSolicitudServicio.findBySuministroFechaRegistroEstadoSolicitud", query = "SELECT t FROM TbSolicitudServicio t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.fecha > :fecha and t.idEstadoAtencionT != :idEstadoAtencionT"),    
    @NamedQuery(name = "TbSolicitudServicio.findByIdEstadoPagoT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idEstadoPagoT = :idEstadoPagoT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdTipoSolicitanteT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idTipoSolicitanteT = :idTipoSolicitanteT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdMedidor", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdEntidadEjecutoraT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idEntidadEjecutoraT = :idEntidadEjecutoraT"),
    @NamedQuery(name = "TbSolicitudServicio.findByObservacion", query = "SELECT t FROM TbSolicitudServicio t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbSolicitudServicio.findByImporte", query = "SELECT t FROM TbSolicitudServicio t WHERE t.importe = :importe"),
    @NamedQuery(name = "TbSolicitudServicio.findByIgv", query = "SELECT t FROM TbSolicitudServicio t WHERE t.igv = :igv"),
    @NamedQuery(name = "TbSolicitudServicio.findByTotal", query = "SELECT t FROM TbSolicitudServicio t WHERE t.total = :total"),
    @NamedQuery(name = "TbSolicitudServicio.findByNumSeguimientoUlt", query = "SELECT t FROM TbSolicitudServicio t WHERE t.numSeguimientoUlt = :numSeguimientoUlt"),
    @NamedQuery(name = "TbSolicitudServicio.findByFechaSeguimientoUlt", query = "SELECT t FROM TbSolicitudServicio t WHERE t.fechaSeguimientoUlt = :fechaSeguimientoUlt"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdEstadoAtencionT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idEstadoAtencionT = :idEstadoAtencionT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdEstadoPredioT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idEstadoPredioT = :idEstadoPredioT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdAreaInicialT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idAreaInicialT = :idAreaInicialT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdUsuario", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdTipoServicioT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdCategoria", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbSolicitudServicio.findByFlagPoderRp", query = "SELECT t FROM TbSolicitudServicio t WHERE t.flagPoderRp = :flagPoderRp"),
    @NamedQuery(name = "TbSolicitudServicio.findByRedondeo", query = "SELECT t FROM TbSolicitudServicio t WHERE t.redondeo = :redondeo"),
    @NamedQuery(name = "TbSolicitudServicio.findByFlagRespuestaSimple", query = "SELECT t FROM TbSolicitudServicio t WHERE t.flagRespuestaSimple = :flagRespuestaSimple"),
    @NamedQuery(name = "TbSolicitudServicio.findByMotivoAnulacion", query = "SELECT t FROM TbSolicitudServicio t WHERE t.motivoAnulacion = :motivoAnulacion"),
    @NamedQuery(name = "TbSolicitudServicio.findByFechaAnulacion", query = "SELECT t FROM TbSolicitudServicio t WHERE t.fechaAnulacion = :fechaAnulacion"),
    @NamedQuery(name = "TbSolicitudServicio.findByDniUsuarioAnulacion", query = "SELECT t FROM TbSolicitudServicio t WHERE t.dniUsuarioAnulacion = :dniUsuarioAnulacion"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdAreaSiguienteT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idAreaSiguienteT = :idAreaSiguienteT"),
    @NamedQuery(name = "TbSolicitudServicio.findByIdTipoPlataformaT", query = "SELECT t FROM TbSolicitudServicio t WHERE t.idTipoPlataformaT = :idTipoPlataformaT"),
    @NamedQuery(name = "TbSolicitudServicio.findByFlagGeneroFacturaElectronica", query = "SELECT t FROM TbSolicitudServicio t WHERE t.flagGeneroFacturaElectronica = :flagGeneroFacturaElectronica")
})
public class TbSolicitudServicio implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_solicitud")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicio")
    @SequenceGenerator(name = "myGeneradorTbSolicitudServicio", sequenceName = "se_solicitudes_servicios", allocationSize = 1)
    private Long numSolicitud;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "id_estado_pago_t")
    private int idEstadoPagoT;
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante_t")
    private String idTipoSolicitanteT;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "id_entidad_ejecutora_t")
    private String idEntidadEjecutoraT;
    
    @Column(name = "observacion", length = 640)
    private String observacion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "importe")
    private BigDecimal importe;
    @Basic(optional = false)
    @Column(name = "igv")
    private BigDecimal igv;
    @Basic(optional = false)
    @Column(name = "total")
    private BigDecimal total;
    @Basic(optional = false)
    @Column(name = "num_seguimiento_ult")
    private int numSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "fecha_seguimiento_ult")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSeguimientoUlt;
    @Basic(optional = false)
    @Column(name = "id_estado_atencion_t")
    private String idEstadoAtencionT;
    @Column(name = "id_estado_predio_t")
    private String idEstadoPredioT;
    @Column(name = "id_area_inicial_t")
    private String idAreaInicialT;
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Column(name = "id_categoria")
    private Integer idCategoria;
    @Column(name = "flag_poder_rp")
    private Boolean flagPoderRp;
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Column(name = "flag_respuesta_simple")
    private Boolean flagRespuestaSimple;
    @Column(name = "flag_d4")
    private Boolean flagD4;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "dni_usuario_anulacion")
    private String dniUsuarioAnulacion;
    @Column(name = "id_codesa_diametro_t")
    private String idCodesaDiametroT;
    @Column(name = "id_coagua_diametro_t")
    private String idCoaguaDiametroT;
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @Column(name = "num_predio")
    private Long numPredio;
    @Column(name = "flag_independizacion")
    private Boolean flagIndependizacion;
    @Column(name = "flag_cambio_titular_ejecutado")
    private Boolean flagCambioTitularEjecutado;
    @Column(name = "fecha_cambio_titular_ejecutado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambioTitularEjecutado;
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;
    @Column(name = "id_corr_uvm")
    private Integer idCorrUVM;
    @Column(name = "monto_uvm")
    private BigDecimal montoUVM;
    @Column(name = "flag_genero_factura_electronica")
    private boolean flagGeneroFacturaElectronica;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio")
    private Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio")
    private Collection<TbReciboColateral> tbReciboColateralCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private Collection<TbCompraVales> tbCompraValesCollection;
    @OneToMany(mappedBy = "tbSolicitudServicio")
    private Collection<TbOficioRpta> tbOficioRptaCollection;
//    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio")
//    private TbFactibilidad tbFactibilidad;
    @OneToMany(mappedBy = "tbSolicitudServicio")    
    private Collection<TbFactibilidad> tbFactibilidad;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio")
    private Collection<TbSeguimientoSolicitudServicio> tbSeguimientoSolicitudServicioCollection;
    @OneToMany(mappedBy = "tbSolicitudServicio")
    private Collection<TbDocumentosEscaneados> tbDocumentosEscaneadosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioRecupero tbSolicitudServicioRecupero;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioConvenio tbSolicitudServicioConvenio;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioReclamo tbSolicitudServicioReclamo;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private TbSolicitudServicioWeb tbSolicitudServicioWeb;
    @JoinColumn(name = "id_corr_solicitud_cliente_ruc_establecimiento", referencedColumnName = "id_corr_solicitud_cliente_ruc_establecimiento")
    @ManyToOne
    private TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento;
    @JoinColumn(name = "id_corr_tb_bases_en_venta", referencedColumnName = "id_corr_tb_bases_en_venta")
    @ManyToOne
    private TbBasesEnVenta tbBasesEnVenta;
    @JoinColumns({
        @JoinColumn(name = "oficio_numero", referencedColumnName = "oficio_numero"),
        @JoinColumn(name = "oficio_anio", referencedColumnName = "oficio_anio")})
    @ManyToOne
    private TbOficioRpta tbOficioRpta;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudServicio", fetch = FetchType.LAZY)
    private Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection;

    public TbSolicitudServicio() {
    }

    public TbSolicitudServicio(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public TbSolicitudServicio(Long numSolicitud, int idProvincia, int idDistrito, Date fecha, int idEstadoPagoT, String idTipoSolicitanteT, BigDecimal importe, BigDecimal igv, BigDecimal total, int numSeguimientoUlt, Date fechaSeguimientoUlt, String idEstadoAtencionT) {
        this.numSolicitud = numSolicitud;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.fecha = fecha;
        this.idEstadoPagoT = idEstadoPagoT;
        this.idTipoSolicitanteT = idTipoSolicitanteT;
        this.importe = importe;
        this.igv = igv;
        this.total = total;
        this.numSeguimientoUlt = numSeguimientoUlt;
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
        this.idEstadoAtencionT = idEstadoAtencionT;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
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

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdEstadoPagoT() {
        return idEstadoPagoT;
    }

    public void setIdEstadoPagoT(int idEstadoPagoT) {
        this.idEstadoPagoT = idEstadoPagoT;
    }

    public String getIdTipoSolicitanteT() {
        return idTipoSolicitanteT;
    }

    public void setIdTipoSolicitanteT(String idTipoSolicitanteT) {
        this.idTipoSolicitanteT = idTipoSolicitanteT;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdEntidadEjecutoraT() {
        return idEntidadEjecutoraT;
    }

    public void setIdEntidadEjecutoraT(String idEntidadEjecutoraT) {
        this.idEntidadEjecutoraT = idEntidadEjecutoraT;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public BigDecimal getImporte() {
        return importe;
    }

    public void setImporte(BigDecimal importe) {
        this.importe = importe;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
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

        public String getIdEstadoAtencionT() {
        return idEstadoAtencionT;
    }

    public void setIdEstadoAtencionT(String idEstadoAtencionT) {
        this.idEstadoAtencionT = idEstadoAtencionT;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public String getIdAreaInicialT() {
        return idAreaInicialT;
    }

    public void setIdAreaInicialT(String idAreaInicialT) {
        this.idAreaInicialT = idAreaInicialT;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Boolean getFlagPoderRp() {
        return flagPoderRp;
    }

    public void setFlagPoderRp(Boolean flagPoderRp) {
        this.flagPoderRp = flagPoderRp;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public Boolean getFlagRespuestaSimple() {
        return flagRespuestaSimple;
    }

    public void setFlagRespuestaSimple(Boolean flagRespuestaSimple) {
        this.flagRespuestaSimple = flagRespuestaSimple;
    }

    public Boolean getFlagD4() {
        return flagD4;
    }

    public void setFlagD4(Boolean flagD4) {
        this.flagD4 = flagD4;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public Boolean getFlagCambioTitularEjecutado() {
        return flagCambioTitularEjecutado;
    }

    public void setFlagCambioTitularEjecutado(Boolean flagCambioTitularEjecutado) {
        this.flagCambioTitularEjecutado = flagCambioTitularEjecutado;
    }
    
    public TbSolicitudServicioRecupero getTbSolicitudServicioRecupero() {
        return tbSolicitudServicioRecupero;
    }

    public void setTbSolicitudServicioRecupero(TbSolicitudServicioRecupero tbSolicitudServicioRecupero) {
        this.tbSolicitudServicioRecupero = tbSolicitudServicioRecupero;
    }

    public TbSolicitudServicioConvenio getTbSolicitudServicioConvenio() {
        return tbSolicitudServicioConvenio;
    }

    public void setTbSolicitudServicioConvenio(TbSolicitudServicioConvenio tbSolicitudServicioConvenio) {
        this.tbSolicitudServicioConvenio = tbSolicitudServicioConvenio;
    }

    public TbSolicitudServicioReclamo getTbSolicitudServicioReclamo() {
        return tbSolicitudServicioReclamo;
    }

    public void setTbSolicitudServicioReclamo(TbSolicitudServicioReclamo tbSolicitudServicioReclamo) {
        this.tbSolicitudServicioReclamo = tbSolicitudServicioReclamo;
    }

    public TbSolicitudServicioFactibilidad getTbSolicitudServicioFactibilidad() {
        return tbSolicitudServicioFactibilidad;
    }

    public void setTbSolicitudServicioFactibilidad(TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad) {
        this.tbSolicitudServicioFactibilidad = tbSolicitudServicioFactibilidad;
    }

    public TbSolicitudServicioImpugnacion getTbSolicitudServicioImpugnacion() {
        return tbSolicitudServicioImpugnacion;
    }

    public void setTbSolicitudServicioImpugnacion(TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion) {
        this.tbSolicitudServicioImpugnacion = tbSolicitudServicioImpugnacion;
    }

    public TbSolicitudServicioWeb getTbSolicitudServicioWeb() {
        return tbSolicitudServicioWeb;
    }

    public void setTbSolicitudServicioWeb(TbSolicitudServicioWeb tbSolicitudServicioWeb) {
        this.tbSolicitudServicioWeb = tbSolicitudServicioWeb;
    }
    
    
    @XmlTransient
    public Collection<TbSolicitudDatosComplementarios> getTbSolicitudDatosComplementariosCollection() {
        return tbSolicitudDatosComplementariosCollection;
    }

    public void setTbSolicitudDatosComplementariosCollection(Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection) {
        this.tbSolicitudDatosComplementariosCollection = tbSolicitudDatosComplementariosCollection;
    }

    @XmlTransient
    public Collection<TbSolicitudServiciosSolicitados> getTbSolicitudServiciosSolicitadosCollection() {
        return tbSolicitudServiciosSolicitadosCollection;
    }

    public void setTbSolicitudServiciosSolicitadosCollection(Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection) {
        this.tbSolicitudServiciosSolicitadosCollection = tbSolicitudServiciosSolicitadosCollection;
    }

    @XmlTransient
    public Collection<TbReciboColateral> getTbReciboColateralCollection() {
        return tbReciboColateralCollection;
    }

    public void setTbReciboColateralCollection(Collection<TbReciboColateral> tbReciboColateralCollection) {
        this.tbReciboColateralCollection = tbReciboColateralCollection;
    }

    @XmlTransient
    public Collection<TbOficioRpta> getTbOficioRptaCollection() {
        return tbOficioRptaCollection;
    }

    public void setTbOficioRptaCollection(Collection<TbOficioRpta> tbOficioRptaCollection) {
        this.tbOficioRptaCollection = tbOficioRptaCollection;
    }

    @XmlTransient
    public Collection<TbCompraVales> getTbCompraValesCollection() {
        return tbCompraValesCollection;
    }

    public void setTbCompraValesCollection(Collection<TbCompraVales> tbCompraValesCollection) {
        this.tbCompraValesCollection = tbCompraValesCollection;
    }
    
    public Collection<TbFactibilidad> getTbFactibilidad() {
        return tbFactibilidad;
    }
    
    public void setTbFactibilidad(Collection<TbFactibilidad> tbFactibilidad) {    
        this.tbFactibilidad = tbFactibilidad;
    }
    
//    public TbFactibilidad getTbFactibilidad() {
//        return tbFactibilidad;
//    }
//
//    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
//        this.tbFactibilidad = tbFactibilidad;
//    }
    
    @XmlTransient
    public Collection<TbSeguimientoSolicitudServicio> getTbSeguimientoSolicitudServicioCollection() {
        return tbSeguimientoSolicitudServicioCollection;
    }

    public void setTbSeguimientoSolicitudServicioCollection(Collection<TbSeguimientoSolicitudServicio> tbSeguimientoSolicitudServicioCollection) {
        this.tbSeguimientoSolicitudServicioCollection = tbSeguimientoSolicitudServicioCollection;
    }

    @XmlTransient
    public Collection<TbDocumentosEscaneados> getTbDocumentosEscaneadosCollection() {
        return tbDocumentosEscaneadosCollection;
    }

    public void setTbDocumentosEscaneadosCollection(Collection<TbDocumentosEscaneados> tbDocumentosEscaneadosCollection) {
        this.tbDocumentosEscaneadosCollection = tbDocumentosEscaneadosCollection;
    }

    @XmlTransient
    public Collection<TbSolicitudDocumentosAdjuntos> getTbSolicitudDocumentosAdjuntosCollection() {
        return tbSolicitudDocumentosAdjuntosCollection;
    }

    public void setTbSolicitudDocumentosAdjuntosCollection(Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection) {
        this.tbSolicitudDocumentosAdjuntosCollection = tbSolicitudDocumentosAdjuntosCollection;
    }
    
    @XmlTransient
    public Collection<TbCorteServicioPeticion> getTbCorteServicioPeticionCollection() {
        return tbCorteServicioPeticionCollection;
    }

    public void setTbCorteServicioPeticionCollection(Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection) {
        this.tbCorteServicioPeticionCollection = tbCorteServicioPeticionCollection;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSolicitudClienteRucEstablecimiento getTbSolicitudClienteRucEstablecimiento() {
        return tbSolicitudClienteRucEstablecimiento;
    }

    public void setTbSolicitudClienteRucEstablecimiento(TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento) {
        this.tbSolicitudClienteRucEstablecimiento = tbSolicitudClienteRucEstablecimiento;
    }

    public TbOficioRpta getTbOficioRpta() {
        return tbOficioRpta;
    }

    public void setTbOficioRpta(TbOficioRpta tbOficioRpta) {
        this.tbOficioRpta = tbOficioRpta;
    }
    public String getDniUsuarioAnulacion() {
        return dniUsuarioAnulacion;
    }

    public void setDniUsuarioAnulacion(String dniUsuarioAnulacion) {
        this.dniUsuarioAnulacion = dniUsuarioAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public TbBasesEnVenta getTbBasesEnVenta() {
        return tbBasesEnVenta;
    }

    public void setTbBasesEnVenta(TbBasesEnVenta tbBasesEnVenta) {
        this.tbBasesEnVenta = tbBasesEnVenta;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public Date getFechaCambioTitularEjecutado() {
        return fechaCambioTitularEjecutado;
    }

    public void setFechaCambioTitularEjecutado(Date fechaCambioTitularEjecutado) {
        this.fechaCambioTitularEjecutado = fechaCambioTitularEjecutado;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }  

    public Integer getIdCorrUVM() {
        return idCorrUVM;
    }

    public void setIdCorrUVM(Integer idCorrUVM) {
        this.idCorrUVM = idCorrUVM;
    }

    public BigDecimal getMontoUVM() {
        return montoUVM;
    }

    public void setMontoUVM(BigDecimal montoUVM) {
        this.montoUVM = montoUVM;
    }
    
    public boolean getFlagGeneroFacturaElectronica() {
        return flagGeneroFacturaElectronica;
    }

    public void setFlagGeneroFacturaElectronica(boolean flagGeneroFacturaElectronica) {
        this.flagGeneroFacturaElectronica = flagGeneroFacturaElectronica;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numSolicitud != null ? numSolicitud.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicio)) {
            return false;
        }
        TbSolicitudServicio other = (TbSolicitudServicio) object;
        if ((this.numSolicitud == null && other.numSolicitud != null) || (this.numSolicitud != null && !this.numSolicitud.equals(other.numSolicitud))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbSolicitudServicio{" + "numSolicitud=" + numSolicitud + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", fecha=" + fecha + ", idEstadoPagoT=" + idEstadoPagoT + ", idTipoSolicitanteT=" + idTipoSolicitanteT + ", idMedidor=" + idMedidor + ", idEntidadEjecutoraT=" + idEntidadEjecutoraT + ", observacion=" + observacion + ", importe=" + importe + ", igv=" + igv + ", total=" + total + ", numSeguimientoUlt=" + numSeguimientoUlt + ", fechaSeguimientoUlt=" + fechaSeguimientoUlt + ", idEstadoAtencionT=" + idEstadoAtencionT + ", idEstadoPredioT=" + idEstadoPredioT + ", idAreaInicialT=" + idAreaInicialT + ", idUsuario=" + idUsuario + ", idTipoServicioT=" + idTipoServicioT + ", idCategoria=" + idCategoria + ", flagPoderRp=" + flagPoderRp + ", redondeo=" + redondeo + ", flagRespuestaSimple=" + flagRespuestaSimple + ", flagD4=" + flagD4 + ", motivoAnulacion=" + motivoAnulacion + ", fechaAnulacion=" + fechaAnulacion + ", dniUsuarioAnulacion=" + dniUsuarioAnulacion + ", idCodesaDiametroT=" + idCodesaDiametroT + ", idCoaguaDiametroT=" + idCoaguaDiametroT + ", idAreaSiguienteT=" + idAreaSiguienteT + ", tbSolicitudDatosComplementariosCollection=" + tbSolicitudDatosComplementariosCollection + ", tbSolicitudServiciosSolicitadosCollection=" + tbSolicitudServiciosSolicitadosCollection + ", tbReciboColateralCollection=" + tbReciboColateralCollection + ", tbCompraValesCollection=" + tbCompraValesCollection + ", tbOficioRptaCollection=" + tbOficioRptaCollection + ", tbFactibilidad=" + tbFactibilidad + ", tbSeguimientoSolicitudServicioCollection=" + tbSeguimientoSolicitudServicioCollection + ", tbDocumentosEscaneadosCollection=" + tbDocumentosEscaneadosCollection + ", tbSolicitudDocumentosAdjuntosCollection=" + tbSolicitudDocumentosAdjuntosCollection + ", tbSuministro=" + tbSuministro + ", tbSolicitudServicioRecupero=" + tbSolicitudServicioRecupero + ", tbSolicitudClienteRucEstablecimiento=" + tbSolicitudClienteRucEstablecimiento + ", tbBasesEnVenta=" + tbBasesEnVenta + ", tbOficioRpta=" + tbOficioRpta + ", tbCorteServicioPeticionCollection=" + tbCorteServicioPeticionCollection + '}';
    }       
}
