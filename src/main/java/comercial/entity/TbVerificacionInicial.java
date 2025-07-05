/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_verificacion_inicial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbVerificacionInicial.findAll", query = "SELECT t FROM TbVerificacionInicial t"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdCorrVerificacionInicial", query = "SELECT t FROM TbVerificacionInicial t WHERE t.idCorrVerificacionInicial = :idCorrVerificacionInicial"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdMedidor", query = "SELECT t FROM TbVerificacionInicial t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbVerificacionInicial.findByCodigoRegistro", query = "SELECT t FROM TbVerificacionInicial t WHERE t.codigoRegistro = :codigoRegistro"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdTipoCertificadoAprobacionT", query = "SELECT t FROM TbVerificacionInicial t WHERE t.idTipoCertificadoAprobacionT = :idTipoCertificadoAprobacionT"),
    @NamedQuery(name = "TbVerificacionInicial.findByNumCertificado", query = "SELECT t FROM TbVerificacionInicial t WHERE t.numCertificado = :numCertificado"),
    @NamedQuery(name = "TbVerificacionInicial.findByRazonSocial", query = "SELECT t FROM TbVerificacionInicial t WHERE t.razonSocial = :razonSocial"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaEmision", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbVerificacionInicial.findByDireccion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbVerificacionInicial.findByNumExpediente", query = "SELECT t FROM TbVerificacionInicial t WHERE t.numExpediente = :numExpediente"),
    @NamedQuery(name = "TbVerificacionInicial.findByLugarInspeccion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.lugarInspeccion = :lugarInspeccion"),
    @NamedQuery(name = "TbVerificacionInicial.findByNmpResultado", query = "SELECT t FROM TbVerificacionInicial t WHERE t.nmpResultado = :nmpResultado"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaEnsayoPresionEstatica = :fechaEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionEnsayoPresionEstatica = :presionEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByTiempoEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.tiempoEnsayoPresionEstatica = :tiempoEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByResultadoEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.resultadoEnsayoPresionEstatica = :resultadoEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByRequisitoEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.requisitoEnsayoPresionEstatica = :requisitoEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByConclusionEnsayoPresionEstatica", query = "SELECT t FROM TbVerificacionInicial t WHERE t.conclusionEnsayoPresionEstatica = :conclusionEnsayoPresionEstatica"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaEnsayoErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaEnsayoErroresIndicacion = :fechaEnsayoErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByCaudalEnsayo1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.caudalEnsayo1ErroresIndicacion = :caudalEnsayo1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionEntrada1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionEntrada1ErroresIndicacion = :presionEntrada1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionSalida1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionSalida1ErroresIndicacion = :presionSalida1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByTemperaturaAgua1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.temperaturaAgua1ErroresIndicacion = :temperaturaAgua1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByVolumenPrueba1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.volumenPrueba1ErroresIndicacion = :volumenPrueba1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByError1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.error1ErroresIndicacion = :error1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByRequisito1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.requisito1ErroresIndicacion = :requisito1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByConclusion1ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.conclusion1ErroresIndicacion = :conclusion1ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByCaudalEnsayo2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.caudalEnsayo2ErroresIndicacion = :caudalEnsayo2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionEntrada2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionEntrada2ErroresIndicacion = :presionEntrada2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionSalida2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionSalida2ErroresIndicacion = :presionSalida2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByTemperaturaAgua2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.temperaturaAgua2ErroresIndicacion = :temperaturaAgua2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByVolumenPrueba2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.volumenPrueba2ErroresIndicacion = :volumenPrueba2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByError2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.error2ErroresIndicacion = :error2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByRequisito2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.requisito2ErroresIndicacion = :requisito2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByConclusion2ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.conclusion2ErroresIndicacion = :conclusion2ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByCaudalEnsayo3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.caudalEnsayo3ErroresIndicacion = :caudalEnsayo3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionEntrada3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionEntrada3ErroresIndicacion = :presionEntrada3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByPresionSalida3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.presionSalida3ErroresIndicacion = :presionSalida3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByTemperaturaAgua3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.temperaturaAgua3ErroresIndicacion = :temperaturaAgua3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByVolumenPrueba3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.volumenPrueba3ErroresIndicacion = :volumenPrueba3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByError3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.error3ErroresIndicacion = :error3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByRequisito3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.requisito3ErroresIndicacion = :requisito3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByConclusion3ErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.conclusion3ErroresIndicacion = :conclusion3ErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByConclusionErroresIndicacion", query = "SELECT t FROM TbVerificacionInicial t WHERE t.conclusionErroresIndicacion = :conclusionErroresIndicacion"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdentificacionEquipos1Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.identificacionEquipos1Trazabilidad = :identificacionEquipos1Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByDocumentosCalibracion1Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.documentosCalibracion1Trazabilidad = :documentosCalibracion1Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaCalibracion1Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaCalibracion1Trazabilidad = :fechaCalibracion1Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdentificacionEquipos2Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.identificacionEquipos2Trazabilidad = :identificacionEquipos2Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByDocumentosCalibracion2Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.documentosCalibracion2Trazabilidad = :documentosCalibracion2Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaCalibracion2Trazabilidad", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaCalibracion2Trazabilidad = :fechaCalibracion2Trazabilidad"),
    @NamedQuery(name = "TbVerificacionInicial.findByObservaciones", query = "SELECT t FROM TbVerificacionInicial t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbVerificacionInicial.findByFechaRegistro", query = "SELECT t FROM TbVerificacionInicial t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbVerificacionInicial.findByIdUsuarioRegistro", query = "SELECT t FROM TbVerificacionInicial t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbVerificacionInicial implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbVerificacionInicial")
    @SequenceGenerator(name = "myGeneradorTbVerificacionInicial", sequenceName = "tb_verificacion_inicial_id_corr_verificacion_inicial_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_verificacion_inicial")
    private Long idCorrVerificacionInicial;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Column(name = "codigo_registro")
    private String codigoRegistro;
    @Column(name = "id_tipo_certificado_aprobacion_t")
    private String idTipoCertificadoAprobacionT;
    @Column(name = "num_certificado")
    private String numCertificado;
    @Column(name = "razon_social")
    private String razonSocial;
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "num_expediente")
    private String numExpediente;
    @Column(name = "lugar_inspeccion")
    private String lugarInspeccion;
    @Column(name = "nmp_resultado")
    private String nmpResultado;
    @Column(name = "fecha_ensayo_presion_estatica")
    @Temporal(TemporalType.DATE)
    private Date fechaEnsayoPresionEstatica;
    @Column(name = "presion_ensayo_presion_estatica")
    private BigDecimal presionEnsayoPresionEstatica;
    @Column(name = "tiempo_ensayo_presion_estatica")
    private Integer tiempoEnsayoPresionEstatica;
    @Column(name = "resultado_ensayo_presion_estatica")
    private String resultadoEnsayoPresionEstatica;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "requisito_ensayo_presion_estatica")
    private BigDecimal requisitoEnsayoPresionEstatica;
    @Column(name = "conclusion_ensayo_presion_estatica")
    private String conclusionEnsayoPresionEstatica;
    @Column(name = "fecha_ensayo_errores_indicacion")
    @Temporal(TemporalType.DATE)
    private Date fechaEnsayoErroresIndicacion;
    @Column(name = "caudal_ensayo1_errores_indicacion")
    private BigDecimal caudalEnsayo1ErroresIndicacion;
    @Column(name = "presion_entrada1_errores_indicacion")
    private BigDecimal presionEntrada1ErroresIndicacion;
    @Column(name = "presion_salida1_errores_indicacion")
    private BigDecimal presionSalida1ErroresIndicacion;
    @Column(name = "temperatura_agua1_errores_indicacion")
    private BigDecimal temperaturaAgua1ErroresIndicacion;
    @Column(name = "volumen_prueba1_errores_indicacion")
    private BigDecimal volumenPrueba1ErroresIndicacion;
    @Column(name = "error1_errores_indicacion")
    private BigDecimal error1ErroresIndicacion;
    @Column(name = "requisito1_errores_indicacion")
    private BigDecimal requisito1ErroresIndicacion;
    @Column(name = "conclusion1_errores_indicacion")
    private String conclusion1ErroresIndicacion;
    @Column(name = "caudal_ensayo2_errores_indicacion")
    private BigDecimal caudalEnsayo2ErroresIndicacion;
    @Column(name = "presion_entrada2_errores_indicacion")
    private BigDecimal presionEntrada2ErroresIndicacion;
    @Column(name = "presion_salida2_errores_indicacion")
    private BigDecimal presionSalida2ErroresIndicacion;
    @Column(name = "temperatura_agua2_errores_indicacion")
    private BigDecimal temperaturaAgua2ErroresIndicacion;
    @Column(name = "volumen_prueba2_errores_indicacion")
    private BigDecimal volumenPrueba2ErroresIndicacion;
    @Column(name = "error2_errores_indicacion")
    private BigDecimal error2ErroresIndicacion;
    @Column(name = "requisito2_errores_indicacion")
    private BigDecimal requisito2ErroresIndicacion;
    @Column(name = "conclusion2_errores_indicacion")
    private String conclusion2ErroresIndicacion;
    @Column(name = "caudal_ensayo3_errores_indicacion")
    private BigDecimal caudalEnsayo3ErroresIndicacion;
    @Column(name = "presion_entrada3_errores_indicacion")
    private BigDecimal presionEntrada3ErroresIndicacion;
    @Column(name = "presion_salida3_errores_indicacion")
    private BigDecimal presionSalida3ErroresIndicacion;
    @Column(name = "temperatura_agua3_errores_indicacion")
    private BigDecimal temperaturaAgua3ErroresIndicacion;
    @Column(name = "volumen_prueba3_errores_indicacion")
    private BigDecimal volumenPrueba3ErroresIndicacion;
    @Column(name = "error3_errores_indicacion")
    private BigDecimal error3ErroresIndicacion;
    @Column(name = "requisito3_errores_indicacion")
    private BigDecimal requisito3ErroresIndicacion;
    @Column(name = "conclusion3_errores_indicacion")
    private String conclusion3ErroresIndicacion;
    @Column(name = "conclusion_errores_indicacion")
    private String conclusionErroresIndicacion;
    @Column(name = "identificacion_equipos1_trazabilidad")
    private String identificacionEquipos1Trazabilidad;
    @Column(name = "documentos_calibracion1_trazabilidad")
    private String documentosCalibracion1Trazabilidad;
    @Column(name = "fecha_calibracion1_trazabilidad")
    @Temporal(TemporalType.DATE)
    private Date fechaCalibracion1Trazabilidad;
    @Column(name = "identificacion_equipos2_trazabilidad")
    private String identificacionEquipos2Trazabilidad;
    @Column(name = "documentos_calibracion2_trazabilidad")
    private String documentosCalibracion2Trazabilidad;
    @Column(name = "fecha_calibracion2_trazabilidad")
    @Temporal(TemporalType.DATE)
    private Date fechaCalibracion2Trazabilidad;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;

    public TbVerificacionInicial() {
    }

    public TbVerificacionInicial(Long idCorrVerificacionInicial) {
        this.idCorrVerificacionInicial = idCorrVerificacionInicial;
    }

    public Long getIdCorrVerificacionInicial() {
        return idCorrVerificacionInicial;
    }

    public void setIdCorrVerificacionInicial(Long idCorrVerificacionInicial) {
        this.idCorrVerificacionInicial = idCorrVerificacionInicial;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getIdTipoCertificadoAprobacionT() {
        return idTipoCertificadoAprobacionT;
    }

    public void setIdTipoCertificadoAprobacionT(String idTipoCertificadoAprobacionT) {
        this.idTipoCertificadoAprobacionT = idTipoCertificadoAprobacionT;
    }

    public String getNumCertificado() {
        return numCertificado;
    }

    public void setNumCertificado(String numCertificado) {
        this.numCertificado = numCertificado;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumExpediente() {
        return numExpediente;
    }

    public void setNumExpediente(String numExpediente) {
        this.numExpediente = numExpediente;
    }

    public String getLugarInspeccion() {
        return lugarInspeccion;
    }

    public void setLugarInspeccion(String lugarInspeccion) {
        this.lugarInspeccion = lugarInspeccion;
    }

    public String getNmpResultado() {
        return nmpResultado;
    }

    public void setNmpResultado(String nmpResultado) {
        this.nmpResultado = nmpResultado;
    }

    public Date getFechaEnsayoPresionEstatica() {
        return fechaEnsayoPresionEstatica;
    }

    public void setFechaEnsayoPresionEstatica(Date fechaEnsayoPresionEstatica) {
        this.fechaEnsayoPresionEstatica = fechaEnsayoPresionEstatica;
    }

    public BigDecimal getPresionEnsayoPresionEstatica() {
        return presionEnsayoPresionEstatica;
    }

    public void setPresionEnsayoPresionEstatica(BigDecimal presionEnsayoPresionEstatica) {
        this.presionEnsayoPresionEstatica = presionEnsayoPresionEstatica;
    }

    public Integer getTiempoEnsayoPresionEstatica() {
        return tiempoEnsayoPresionEstatica;
    }

    public void setTiempoEnsayoPresionEstatica(Integer tiempoEnsayoPresionEstatica) {
        this.tiempoEnsayoPresionEstatica = tiempoEnsayoPresionEstatica;
    }

    public String getResultadoEnsayoPresionEstatica() {
        return resultadoEnsayoPresionEstatica;
    }

    public void setResultadoEnsayoPresionEstatica(String resultadoEnsayoPresionEstatica) {
        this.resultadoEnsayoPresionEstatica = resultadoEnsayoPresionEstatica;
    }

    public BigDecimal getRequisitoEnsayoPresionEstatica() {
        return requisitoEnsayoPresionEstatica;
    }

    public void setRequisitoEnsayoPresionEstatica(BigDecimal requisitoEnsayoPresionEstatica) {
        this.requisitoEnsayoPresionEstatica = requisitoEnsayoPresionEstatica;
    }

    public String getConclusionEnsayoPresionEstatica() {
        return conclusionEnsayoPresionEstatica;
    }

    public void setConclusionEnsayoPresionEstatica(String conclusionEnsayoPresionEstatica) {
        this.conclusionEnsayoPresionEstatica = conclusionEnsayoPresionEstatica;
    }

    public Date getFechaEnsayoErroresIndicacion() {
        return fechaEnsayoErroresIndicacion;
    }

    public void setFechaEnsayoErroresIndicacion(Date fechaEnsayoErroresIndicacion) {
        this.fechaEnsayoErroresIndicacion = fechaEnsayoErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo1ErroresIndicacion() {
        return caudalEnsayo1ErroresIndicacion;
    }

    public void setCaudalEnsayo1ErroresIndicacion(BigDecimal caudalEnsayo1ErroresIndicacion) {
        this.caudalEnsayo1ErroresIndicacion = caudalEnsayo1ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada1ErroresIndicacion() {
        return presionEntrada1ErroresIndicacion;
    }

    public void setPresionEntrada1ErroresIndicacion(BigDecimal presionEntrada1ErroresIndicacion) {
        this.presionEntrada1ErroresIndicacion = presionEntrada1ErroresIndicacion;
    }

    public BigDecimal getPresionSalida1ErroresIndicacion() {
        return presionSalida1ErroresIndicacion;
    }

    public void setPresionSalida1ErroresIndicacion(BigDecimal presionSalida1ErroresIndicacion) {
        this.presionSalida1ErroresIndicacion = presionSalida1ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua1ErroresIndicacion() {
        return temperaturaAgua1ErroresIndicacion;
    }

    public void setTemperaturaAgua1ErroresIndicacion(BigDecimal temperaturaAgua1ErroresIndicacion) {
        this.temperaturaAgua1ErroresIndicacion = temperaturaAgua1ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba1ErroresIndicacion() {
        return volumenPrueba1ErroresIndicacion;
    }

    public void setVolumenPrueba1ErroresIndicacion(BigDecimal volumenPrueba1ErroresIndicacion) {
        this.volumenPrueba1ErroresIndicacion = volumenPrueba1ErroresIndicacion;
    }

    public BigDecimal getError1ErroresIndicacion() {
        return error1ErroresIndicacion;
    }

    public void setError1ErroresIndicacion(BigDecimal error1ErroresIndicacion) {
        this.error1ErroresIndicacion = error1ErroresIndicacion;
    }

    public BigDecimal getRequisito1ErroresIndicacion() {
        return requisito1ErroresIndicacion;
    }

    public void setRequisito1ErroresIndicacion(BigDecimal requisito1ErroresIndicacion) {
        this.requisito1ErroresIndicacion = requisito1ErroresIndicacion;
    }

    public String getConclusion1ErroresIndicacion() {
        return conclusion1ErroresIndicacion;
    }

    public void setConclusion1ErroresIndicacion(String conclusion1ErroresIndicacion) {
        this.conclusion1ErroresIndicacion = conclusion1ErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo2ErroresIndicacion() {
        return caudalEnsayo2ErroresIndicacion;
    }

    public void setCaudalEnsayo2ErroresIndicacion(BigDecimal caudalEnsayo2ErroresIndicacion) {
        this.caudalEnsayo2ErroresIndicacion = caudalEnsayo2ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada2ErroresIndicacion() {
        return presionEntrada2ErroresIndicacion;
    }

    public void setPresionEntrada2ErroresIndicacion(BigDecimal presionEntrada2ErroresIndicacion) {
        this.presionEntrada2ErroresIndicacion = presionEntrada2ErroresIndicacion;
    }

    public BigDecimal getPresionSalida2ErroresIndicacion() {
        return presionSalida2ErroresIndicacion;
    }

    public void setPresionSalida2ErroresIndicacion(BigDecimal presionSalida2ErroresIndicacion) {
        this.presionSalida2ErroresIndicacion = presionSalida2ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua2ErroresIndicacion() {
        return temperaturaAgua2ErroresIndicacion;
    }

    public void setTemperaturaAgua2ErroresIndicacion(BigDecimal temperaturaAgua2ErroresIndicacion) {
        this.temperaturaAgua2ErroresIndicacion = temperaturaAgua2ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba2ErroresIndicacion() {
        return volumenPrueba2ErroresIndicacion;
    }

    public void setVolumenPrueba2ErroresIndicacion(BigDecimal volumenPrueba2ErroresIndicacion) {
        this.volumenPrueba2ErroresIndicacion = volumenPrueba2ErroresIndicacion;
    }

    public BigDecimal getError2ErroresIndicacion() {
        return error2ErroresIndicacion;
    }

    public void setError2ErroresIndicacion(BigDecimal error2ErroresIndicacion) {
        this.error2ErroresIndicacion = error2ErroresIndicacion;
    }

    public BigDecimal getRequisito2ErroresIndicacion() {
        return requisito2ErroresIndicacion;
    }

    public void setRequisito2ErroresIndicacion(BigDecimal requisito2ErroresIndicacion) {
        this.requisito2ErroresIndicacion = requisito2ErroresIndicacion;
    }

    public String getConclusion2ErroresIndicacion() {
        return conclusion2ErroresIndicacion;
    }

    public void setConclusion2ErroresIndicacion(String conclusion2ErroresIndicacion) {
        this.conclusion2ErroresIndicacion = conclusion2ErroresIndicacion;
    }

    public BigDecimal getCaudalEnsayo3ErroresIndicacion() {
        return caudalEnsayo3ErroresIndicacion;
    }

    public void setCaudalEnsayo3ErroresIndicacion(BigDecimal caudalEnsayo3ErroresIndicacion) {
        this.caudalEnsayo3ErroresIndicacion = caudalEnsayo3ErroresIndicacion;
    }

    public BigDecimal getPresionEntrada3ErroresIndicacion() {
        return presionEntrada3ErroresIndicacion;
    }

    public void setPresionEntrada3ErroresIndicacion(BigDecimal presionEntrada3ErroresIndicacion) {
        this.presionEntrada3ErroresIndicacion = presionEntrada3ErroresIndicacion;
    }

    public BigDecimal getPresionSalida3ErroresIndicacion() {
        return presionSalida3ErroresIndicacion;
    }

    public void setPresionSalida3ErroresIndicacion(BigDecimal presionSalida3ErroresIndicacion) {
        this.presionSalida3ErroresIndicacion = presionSalida3ErroresIndicacion;
    }

    public BigDecimal getTemperaturaAgua3ErroresIndicacion() {
        return temperaturaAgua3ErroresIndicacion;
    }

    public void setTemperaturaAgua3ErroresIndicacion(BigDecimal temperaturaAgua3ErroresIndicacion) {
        this.temperaturaAgua3ErroresIndicacion = temperaturaAgua3ErroresIndicacion;
    }

    public BigDecimal getVolumenPrueba3ErroresIndicacion() {
        return volumenPrueba3ErroresIndicacion;
    }

    public void setVolumenPrueba3ErroresIndicacion(BigDecimal volumenPrueba3ErroresIndicacion) {
        this.volumenPrueba3ErroresIndicacion = volumenPrueba3ErroresIndicacion;
    }

    public BigDecimal getError3ErroresIndicacion() {
        return error3ErroresIndicacion;
    }

    public void setError3ErroresIndicacion(BigDecimal error3ErroresIndicacion) {
        this.error3ErroresIndicacion = error3ErroresIndicacion;
    }

    public BigDecimal getRequisito3ErroresIndicacion() {
        return requisito3ErroresIndicacion;
    }

    public void setRequisito3ErroresIndicacion(BigDecimal requisito3ErroresIndicacion) {
        this.requisito3ErroresIndicacion = requisito3ErroresIndicacion;
    }

    public String getConclusion3ErroresIndicacion() {
        return conclusion3ErroresIndicacion;
    }

    public void setConclusion3ErroresIndicacion(String conclusion3ErroresIndicacion) {
        this.conclusion3ErroresIndicacion = conclusion3ErroresIndicacion;
    }

    public String getConclusionErroresIndicacion() {
        return conclusionErroresIndicacion;
    }

    public void setConclusionErroresIndicacion(String conclusionErroresIndicacion) {
        this.conclusionErroresIndicacion = conclusionErroresIndicacion;
    }

    public String getIdentificacionEquipos1Trazabilidad() {
        return identificacionEquipos1Trazabilidad;
    }

    public void setIdentificacionEquipos1Trazabilidad(String identificacionEquipos1Trazabilidad) {
        this.identificacionEquipos1Trazabilidad = identificacionEquipos1Trazabilidad;
    }

    public String getDocumentosCalibracion1Trazabilidad() {
        return documentosCalibracion1Trazabilidad;
    }

    public void setDocumentosCalibracion1Trazabilidad(String documentosCalibracion1Trazabilidad) {
        this.documentosCalibracion1Trazabilidad = documentosCalibracion1Trazabilidad;
    }

    public Date getFechaCalibracion1Trazabilidad() {
        return fechaCalibracion1Trazabilidad;
    }

    public void setFechaCalibracion1Trazabilidad(Date fechaCalibracion1Trazabilidad) {
        this.fechaCalibracion1Trazabilidad = fechaCalibracion1Trazabilidad;
    }

    public String getIdentificacionEquipos2Trazabilidad() {
        return identificacionEquipos2Trazabilidad;
    }

    public void setIdentificacionEquipos2Trazabilidad(String identificacionEquipos2Trazabilidad) {
        this.identificacionEquipos2Trazabilidad = identificacionEquipos2Trazabilidad;
    }

    public String getDocumentosCalibracion2Trazabilidad() {
        return documentosCalibracion2Trazabilidad;
    }

    public void setDocumentosCalibracion2Trazabilidad(String documentosCalibracion2Trazabilidad) {
        this.documentosCalibracion2Trazabilidad = documentosCalibracion2Trazabilidad;
    }

    public Date getFechaCalibracion2Trazabilidad() {
        return fechaCalibracion2Trazabilidad;
    }

    public void setFechaCalibracion2Trazabilidad(Date fechaCalibracion2Trazabilidad) {
        this.fechaCalibracion2Trazabilidad = fechaCalibracion2Trazabilidad;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrVerificacionInicial != null ? idCorrVerificacionInicial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbVerificacionInicial)) {
            return false;
        }
        TbVerificacionInicial other = (TbVerificacionInicial) object;
        if ((this.idCorrVerificacionInicial == null && other.idCorrVerificacionInicial != null) || (this.idCorrVerificacionInicial != null && !this.idCorrVerificacionInicial.equals(other.idCorrVerificacionInicial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbVerificacionInicial[ idCorrVerificacionInicial=" + idCorrVerificacionInicial + " ]";
    }
    
}
