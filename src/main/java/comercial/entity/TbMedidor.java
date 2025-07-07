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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_medidor")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMedidor.findAll", query = "SELECT t FROM TbMedidor t"),
    @NamedQuery(name = "TbMedidor.findByIdMedidor", query = "SELECT t FROM TbMedidor t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbMedidor.findByLecturaInicial", query = "SELECT t FROM TbMedidor t WHERE t.lecturaInicial = :lecturaInicial"),
    @NamedQuery(name = "TbMedidor.findByLecturaActual", query = "SELECT t FROM TbMedidor t WHERE t.lecturaActual = :lecturaActual"),
    @NamedQuery(name = "TbMedidor.findByIdDiametroT", query = "SELECT t FROM TbMedidor t WHERE t.idDiametroT = :idDiametroT"),
    @NamedQuery(name = "TbMedidor.findByIdLugarFabricacionT", query = "SELECT t FROM TbMedidor t WHERE t.idLugarFabricacionT = :idLugarFabricacionT"),
    @NamedQuery(name = "TbMedidor.findByIdTipoTransmisionT", query = "SELECT t FROM TbMedidor t WHERE t.idTipoTransmisionT = :idTipoTransmisionT"),
    @NamedQuery(name = "TbMedidor.findByIdTipoEsferaT", query = "SELECT t FROM TbMedidor t WHERE t.idTipoEsferaT = :idTipoEsferaT"),
    @NamedQuery(name = "TbMedidor.findByIdSentidoFlujoT", query = "SELECT t FROM TbMedidor t WHERE t.idSentidoFlujoT = :idSentidoFlujoT"),
    @NamedQuery(name = "TbMedidor.findByIdTipoLecturaT", query = "SELECT t FROM TbMedidor t WHERE t.idTipoLecturaT = :idTipoLecturaT"),
    @NamedQuery(name = "TbMedidor.findByIdTipoMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idTipoMedidorT = :idTipoMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdSubtipoMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idSubtipoMedidorT = :idSubtipoMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdClaseMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idClaseMedidorT = :idClaseMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdCapacidadMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idCapacidadMedidorT = :idCapacidadMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdProcedenciaT", query = "SELECT t FROM TbMedidor t WHERE t.idProcedenciaT = :idProcedenciaT"),
    @NamedQuery(name = "TbMedidor.findByIdColorMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idColorMedidorT = :idColorMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdMaterialMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idMaterialMedidorT = :idMaterialMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdEstadoMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idEstadoMedidorT = :idEstadoMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdCondicionIngresoT", query = "SELECT t FROM TbMedidor t WHERE t.idCondicionIngresoT = :idCondicionIngresoT"),
    @NamedQuery(name = "TbMedidor.findByNumPrecinto", query = "SELECT t FROM TbMedidor t WHERE t.numPrecinto = :numPrecinto"),
    @NamedQuery(name = "TbMedidor.findByIdEstadoT", query = "SELECT t FROM TbMedidor t WHERE t.idEstadoT = :idEstadoT"),
    @NamedQuery(name = "TbMedidor.findByNumPlanMantenimiento", query = "SELECT t FROM TbMedidor t WHERE t.numPlanMantenimiento = :numPlanMantenimiento"),
    @NamedQuery(name = "TbMedidor.findByNumMovimiento", query = "SELECT t FROM TbMedidor t WHERE t.numMovimiento = :numMovimiento"),
    @NamedQuery(name = "TbMedidor.findByIdDistrito", query = "SELECT t FROM TbMedidor t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbMedidor.findByIdProvincia", query = "SELECT t FROM TbMedidor t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbMedidor.findByLocali", query = "SELECT t FROM TbMedidor t WHERE t.locali = :locali"),
    @NamedQuery(name = "TbMedidor.findByUrba", query = "SELECT t FROM TbMedidor t WHERE t.urba = :urba"),
    @NamedQuery(name = "TbMedidor.findByCalle", query = "SELECT t FROM TbMedidor t WHERE t.calle = :calle"),
    @NamedQuery(name = "TbMedidor.findBySector", query = "SELECT t FROM TbMedidor t WHERE t.sector = :sector"),
    @NamedQuery(name = "TbMedidor.findBySubgrupo", query = "SELECT t FROM TbMedidor t WHERE t.subgrupo = :subgrupo"),
    @NamedQuery(name = "TbMedidor.findByFecInstalacion", query = "SELECT t FROM TbMedidor t WHERE t.fecInstalacion = :fecInstalacion"),
    @NamedQuery(name = "TbMedidor.findByFecUltContrastacion", query = "SELECT t FROM TbMedidor t WHERE t.fecUltContrastacion = :fecUltContrastacion"),
    @NamedQuery(name = "TbMedidor.findByFecRegistro", query = "SELECT t FROM TbMedidor t WHERE t.fecRegistro = :fecRegistro"),
    @NamedQuery(name = "TbMedidor.findByOperador", query = "SELECT t FROM TbMedidor t WHERE t.operador = :operador"),
    @NamedQuery(name = "TbMedidor.findByAnio", query = "SELECT t FROM TbMedidor t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbMedidor.findByIdTipoMedicionMedidorT", query = "SELECT t FROM TbMedidor t WHERE t.idTipoMedicionMedidorT = :idTipoMedicionMedidorT"),
    @NamedQuery(name = "TbMedidor.findByIdEstadoConservacionT", query = "SELECT t FROM TbMedidor t WHERE t.idEstadoConservacionT = :idEstadoConservacionT")
})

public class TbMedidor implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_medidor")
    private String idMedidor;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "lectura_inicial")
    private Double lecturaInicial;
    @Column(name = "lectura_actual")
    private Double lecturaActual;
    @Column(name = "id_diametro_t")
    private String idDiametroT;
    @Column(name = "id_lugar_fabricacion_t")
    private String idLugarFabricacionT;
    @Column(name = "id_tipo_transmision_t")
    private String idTipoTransmisionT;
    @Column(name = "id_tipo_esfera_t")
    private String idTipoEsferaT;
    @Column(name = "id_sentido_flujo_t")
    private String idSentidoFlujoT;
    @Column(name = "id_tipo_lectura_t")
    private String idTipoLecturaT;
    @Column(name = "id_tipo_medidor_t")
    private String idTipoMedidorT;
    @Column(name = "id_subtipo_medidor_t")
    private String idSubtipoMedidorT;
    @Column(name = "id_clase_medidor_t")
    private String idClaseMedidorT;
    @Column(name = "id_capacidad_medidor_t")
    private String idCapacidadMedidorT;
    @Column(name = "id_procedencia_t")
    private String idProcedenciaT;
    @Column(name = "id_color_medidor_t")
    private String idColorMedidorT;
    @Column(name = "id_material_medidor_t")
    private String idMaterialMedidorT;
    @Column(name = "id_estado_medidor_t")
    private String idEstadoMedidorT;
    @Column(name = "id_condicion_ingreso_t")
    private String idCondicionIngresoT;
    @Column(name = "num_precinto")
    private String numPrecinto;
    @Column(name = "id_estado_t")
    private String idEstadoT;
    @Column(name = "num_plan_mantenimiento")
    private Integer numPlanMantenimiento;
    @Column(name = "num_movimiento")
    private Integer numMovimiento;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "locali")
    private Integer locali;
    @Column(name = "urba")
    private Integer urba;
    @Column(name = "calle")
    private Integer calle;
    @Column(name = "sector")
    private Integer sector;
    @Column(name = "subgrupo")
    private Integer subgrupo;
    @Column(name = "fec_instalacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecInstalacion;
    @Column(name = "fec_ult_contrastacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecUltContrastacion;
    @Column(name = "fec_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecRegistro;
    @Column(name = "operador")
    private String operador;
    @Column(name = "anio")
    private String anio;
    @Column(name = "id_tipo_medicion_medidor_t")
    private String idTipoMedicionMedidorT;
    @Basic(optional = false)
    @Column(name = "id_estado_conservacion_t")
    private String idEstadoConservacionT;
    @Column(name = "id_tipo_uvm_t")
    private String idTipoUvmT;
    @Column(name = "id_tipo_certificado_aprobacion_t")
    private String idTipoCertificadoAprobacionT;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbMediCate> tbMediCateCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbDetallePlanMantenimiento> tbDetallePlanMantenimientoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbMedidoresInoperativos> tbMedidoresInoperativosCollection;
    @JoinColumns({
        @JoinColumn(name = "id_marca", referencedColumnName = "id_marca"),
        @JoinColumn(name = "id_modelo", referencedColumnName = "id_modelo")})
    @ManyToOne(optional = false)
    private TbModeloMarca tbModeloMarca;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbMovimientoMedidor> tbMovimientoMedidorCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbPrecinto> tbPrecintoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMedidor")
    private Collection<TbClienteMedidorHistorico> tbClienteMedidorHistoricoCollection;
    @Column(name = "id_llaves_paso_t")
    private String idLlavesPasoT;
    @Column(name = "id_seguridad_medidor_t")
    private String idSeguridadMedidorT;
    @Column(name = "id_posicion_medidor_t")
    private String idPosicionMedidorT;
    @Column(name = "id_fabricante_medidor_t")
    private String idFabricanteMedidorT;
    @Column(name = "id_alcance_medidor_t")
    private String idAlcanceMedidorT;
    @Column(name = "tma_medidor")
    private BigDecimal tmaMedidor;
    @Column(name = "pma_medidor")
    private BigDecimal pmaMedidor;
    @Column(name = "id_sensibilidad_medidor_t")
    private String idSensibilidadMedidorT;
    @Column(name = "nro_certificado_verificacion")
    private String nroCertificadoVerificacion;
    @Column(name = "fecha_verificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaVerificacion;
    @Column(name = "error_relativo_q_permanente")
    private BigDecimal errorRelativoQPermanente;
    @Column(name = "error_relativo_q_transicion")
    private BigDecimal errorRelativoQTransicion;
    @Column(name = "error_relativo_q_minimo")
    private BigDecimal errorRelativoQMinimo;
    @Column(name = "id_resultado_t")
    private String idResultadoT;
    @Column(name = "id_tipo_verificacion")
    private String idTipoVerificacion;
    @Column(name = "id_tipo_solicitante_verificacion")
    private String idTipoSolicitanteVerificacion;

    public TbMedidor() {
    }

    public TbMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Double getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Double lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public Double getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Double lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public String getIdDiametroT() {
        return idDiametroT;
    }

    public void setIdDiametroT(String idDiametroT) {
        this.idDiametroT = idDiametroT;
    }

    public String getIdLugarFabricacionT() {
        return idLugarFabricacionT;
    }

    public void setIdLugarFabricacionT(String idLugarFabricacionT) {
        this.idLugarFabricacionT = idLugarFabricacionT;
    }

    public String getIdTipoTransmisionT() {
        return idTipoTransmisionT;
    }

    public void setIdTipoTransmisionT(String idTipoTransmisionT) {
        this.idTipoTransmisionT = idTipoTransmisionT;
    }

    public String getIdTipoEsferaT() {
        return idTipoEsferaT;
    }

    public void setIdTipoEsferaT(String idTipoEsferaT) {
        this.idTipoEsferaT = idTipoEsferaT;
    }

    public String getIdSentidoFlujoT() {
        return idSentidoFlujoT;
    }

    public void setIdSentidoFlujoT(String idSentidoFlujoT) {
        this.idSentidoFlujoT = idSentidoFlujoT;
    }

    public String getIdTipoLecturaT() {
        return idTipoLecturaT;
    }

    public void setIdTipoLecturaT(String idTipoLecturaT) {
        this.idTipoLecturaT = idTipoLecturaT;
    }

    public String getIdTipoMedidorT() {
        return idTipoMedidorT;
    }

    public void setIdTipoMedidorT(String idTipoMedidorT) {
        this.idTipoMedidorT = idTipoMedidorT;
    }

    public String getIdSubtipoMedidorT() {
        return idSubtipoMedidorT;
    }

    public void setIdSubtipoMedidorT(String idSubtipoMedidorT) {
        this.idSubtipoMedidorT = idSubtipoMedidorT;
    }

    public String getIdClaseMedidorT() {
        return idClaseMedidorT;
    }

    public void setIdClaseMedidorT(String idClaseMedidorT) {
        this.idClaseMedidorT = idClaseMedidorT;
    }

    public String getIdCapacidadMedidorT() {
        return idCapacidadMedidorT;
    }

    public void setIdCapacidadMedidorT(String idCapacidadMedidorT) {
        this.idCapacidadMedidorT = idCapacidadMedidorT;
    }

    public String getIdProcedenciaT() {
        return idProcedenciaT;
    }

    public void setIdProcedenciaT(String idProcedenciaT) {
        this.idProcedenciaT = idProcedenciaT;
    }

    public String getIdColorMedidorT() {
        return idColorMedidorT;
    }

    public void setIdColorMedidorT(String idColorMedidorT) {
        this.idColorMedidorT = idColorMedidorT;
    }

    public String getIdMaterialMedidorT() {
        return idMaterialMedidorT;
    }

    public void setIdMaterialMedidorT(String idMaterialMedidorT) {
        this.idMaterialMedidorT = idMaterialMedidorT;
    }

    public String getIdEstadoMedidorT() {
        return idEstadoMedidorT;
    }

    public void setIdEstadoMedidorT(String idEstadoMedidorT) {
        this.idEstadoMedidorT = idEstadoMedidorT;
    }

    public String getIdCondicionIngresoT() {
        return idCondicionIngresoT;
    }

    public void setIdCondicionIngresoT(String idCondicionIngresoT) {
        this.idCondicionIngresoT = idCondicionIngresoT;
    }

    public String getNumPrecinto() {
        return numPrecinto;
    }

    public void setNumPrecinto(String numPrecinto) {
        this.numPrecinto = numPrecinto;
    }

    public String getIdEstadoT() {
        return idEstadoT;
    }

    public void setIdEstadoT(String idEstadoT) {
        this.idEstadoT = idEstadoT;
    }

    public Integer getNumPlanMantenimiento() {
        return numPlanMantenimiento;
    }

    public void setNumPlanMantenimiento(Integer numPlanMantenimiento) {
        this.numPlanMantenimiento = numPlanMantenimiento;
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getLocali() {
        return locali;
    }

    public void setLocali(Integer locali) {
        this.locali = locali;
    }

    public Integer getUrba() {
        return urba;
    }

    public void setUrba(Integer urba) {
        this.urba = urba;
    }

    public Integer getCalle() {
        return calle;
    }

    public void setCalle(Integer calle) {
        this.calle = calle;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }

    public Integer getSubgrupo() {
        return subgrupo;
    }

    public void setSubgrupo(Integer subgrupo) {
        this.subgrupo = subgrupo;
    }

    public Date getFecInstalacion() {
        return fecInstalacion;
    }

    public void setFecInstalacion(Date fecInstalacion) {
        this.fecInstalacion = fecInstalacion;
    }

    public Date getFecUltContrastacion() {
        return fecUltContrastacion;
    }

    public void setFecUltContrastacion(Date fecUltContrastacion) {
        this.fecUltContrastacion = fecUltContrastacion;
    }

    public Date getFecRegistro() {
        return fecRegistro;
    }

    public void setFecRegistro(Date fecRegistro) {
        this.fecRegistro = fecRegistro;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getIdTipoMedicionMedidorT() {
        return idTipoMedicionMedidorT;
    }

    public void setIdTipoMedicionMedidorT(String idTipoMedicionMedidorT) {
        this.idTipoMedicionMedidorT = idTipoMedicionMedidorT;
    }

    public String getIdEstadoConservacionT() {
        return idEstadoConservacionT;
    }

    public void setIdEstadoConservacionT(String idEstadoConservacionT) {
        this.idEstadoConservacionT = idEstadoConservacionT;
    }
    public String getIdTipoUvmT() {
        return idTipoUvmT;
    }

    public void setIdTipoUvmT(String idTipoUvmT) {
        this.idTipoUvmT = idTipoUvmT;
    }

    public String getIdTipoCertificadoAprobacionT() {
        return idTipoCertificadoAprobacionT;
    }

    public void setIdTipoCertificadoAprobacionT(String idTipoCertificadoAprobacionT) {
        this.idTipoCertificadoAprobacionT = idTipoCertificadoAprobacionT;
    }
    
    @XmlTransient
    public Collection<TbMediCate> getTbMediCateCollection() {
        return tbMediCateCollection;
    }

    public void setTbMediCateCollection(Collection<TbMediCate> tbMediCateCollection) {
        this.tbMediCateCollection = tbMediCateCollection;
    }

    @XmlTransient
    public Collection<TbDetallePlanMantenimiento> getTbDetallePlanMantenimientoCollection() {
        return tbDetallePlanMantenimientoCollection;
    }

    public void setTbDetallePlanMantenimientoCollection(Collection<TbDetallePlanMantenimiento> tbDetallePlanMantenimientoCollection) {
        this.tbDetallePlanMantenimientoCollection = tbDetallePlanMantenimientoCollection;
    }

    @XmlTransient
    public Collection<TbMedidoresInoperativos> getTbMedidoresInoperativosCollection() {
        return tbMedidoresInoperativosCollection;
    }

    public void setTbMedidoresInoperativosCollection(Collection<TbMedidoresInoperativos> tbMedidoresInoperativosCollection) {
        this.tbMedidoresInoperativosCollection = tbMedidoresInoperativosCollection;
    }

    public TbModeloMarca getTbModeloMarca() {
        return tbModeloMarca;
    }

    public void setTbModeloMarca(TbModeloMarca tbModeloMarca) {
        this.tbModeloMarca = tbModeloMarca;
    }

    @XmlTransient
    public Collection<TbMovimientoMedidor> getTbMovimientoMedidorCollection() {
        return tbMovimientoMedidorCollection;
    }

    public void setTbMovimientoMedidorCollection(Collection<TbMovimientoMedidor> tbMovimientoMedidorCollection) {
        this.tbMovimientoMedidorCollection = tbMovimientoMedidorCollection;
    }

    @XmlTransient
    public Collection<TbPrecinto> getTbPrecintoCollection() {
        return tbPrecintoCollection;
    }

    public void setTbPrecintoCollection(Collection<TbPrecinto> tbPrecintoCollection) {
        this.tbPrecintoCollection = tbPrecintoCollection;
    }

    @XmlTransient
    public Collection<TbClienteMedidorHistorico> getTbClienteMedidorHistoricoCollection() {
        return tbClienteMedidorHistoricoCollection;
    }

    public void setTbClienteMedidorHistoricoCollection(Collection<TbClienteMedidorHistorico> tbClienteMedidorHistoricoCollection) {
        this.tbClienteMedidorHistoricoCollection = tbClienteMedidorHistoricoCollection;
    }

    public String getIdLlavesPasoT() {
        return idLlavesPasoT;
    }

    public void setIdLlavesPasoT(String idLlavesPasoT) {
        this.idLlavesPasoT = idLlavesPasoT;
    }

    public String getIdSeguridadMedidorT() {
        return idSeguridadMedidorT;
    }

    public void setIdSeguridadMedidorT(String idSeguridadMedidorT) {
        this.idSeguridadMedidorT = idSeguridadMedidorT;
    }

    public String getIdPosicionMedidorT() {
        return idPosicionMedidorT;
    }

    public void setIdPosicionMedidorT(String idPosicionMedidorT) {
        this.idPosicionMedidorT = idPosicionMedidorT;
    }

    public String getIdFabricanteMedidorT() {
        return idFabricanteMedidorT;
    }

    public void setIdFabricanteMedidorT(String idFabricanteMedidorT) {
        this.idFabricanteMedidorT = idFabricanteMedidorT;
    }

    public String getIdAlcanceMedidorT() {
        return idAlcanceMedidorT;
    }

    public void setIdAlcanceMedidorT(String idAlcanceMedidorT) {
        this.idAlcanceMedidorT = idAlcanceMedidorT;
    }

    public BigDecimal getTmaMedidor() {
        return tmaMedidor;
    }

    public void setTmaMedidor(BigDecimal tmaMedidor) {
        this.tmaMedidor = tmaMedidor;
    }

    public BigDecimal getPmaMedidor() {
        return pmaMedidor;
    }

    public void setPmaMedidor(BigDecimal pmaMedidor) {
        this.pmaMedidor = pmaMedidor;
    }

    public String getIdSensibilidadMedidorT() {
        return idSensibilidadMedidorT;
    }

    public void setIdSensibilidadMedidorT(String idSensibilidadMedidorT) {
        this.idSensibilidadMedidorT = idSensibilidadMedidorT;
    }
    
    public String getNroCertificadoVerificacion() {
        return nroCertificadoVerificacion;
    }

    public void setNroCertificadoVerificacion(String nroCertificadoVerificacion) {
        this.nroCertificadoVerificacion = nroCertificadoVerificacion;
    }

    public Date getFechaVerificacion() {
        return fechaVerificacion;
    }

    public void setFechaVerificacion(Date fechaVerificacion) {
        this.fechaVerificacion = fechaVerificacion;
    }

    public BigDecimal getErrorRelativoQPermanente() {
        return errorRelativoQPermanente;
    }

    public void setErrorRelativoQPermanente(BigDecimal errorRelativoQPermanente) {
        this.errorRelativoQPermanente = errorRelativoQPermanente;
    }

    public BigDecimal getErrorRelativoQTransicion() {
        return errorRelativoQTransicion;
    }

    public void setErrorRelativoQTransicion(BigDecimal errorRelativoQTransicion) {
        this.errorRelativoQTransicion = errorRelativoQTransicion;
    }

    public BigDecimal getErrorRelativoQMinimo() {
        return errorRelativoQMinimo;
    }

    public void setErrorRelativoQMinimo(BigDecimal errorRelativoQMinimo) {
        this.errorRelativoQMinimo = errorRelativoQMinimo;
    }

    public String getIdResultadoT() {
        return idResultadoT;
    }

    public void setIdResultadoT(String idResultadoT) {
        this.idResultadoT = idResultadoT;
    }

    public String getIdTipoVerificacion() {
        return idTipoVerificacion;
    }

    public void setIdTipoVerificacion(String idTipoVerificacion) {
        this.idTipoVerificacion = idTipoVerificacion;
    }

    public String getIdTipoSolicitanteVerificacion() {
        return idTipoSolicitanteVerificacion;
    }

    public void setIdTipoSolicitanteVerificacion(String idTipoSolicitanteVerificacion) {
        this.idTipoSolicitanteVerificacion = idTipoSolicitanteVerificacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMedidor != null ? idMedidor.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMedidor)) {
            return false;
        }
        TbMedidor other = (TbMedidor) object;
        if ((this.idMedidor == null && other.idMedidor != null) || (this.idMedidor != null && !this.idMedidor.equals(other.idMedidor))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMedidor[ idMedidor=" + idMedidor + " ]";
    }
    
}
