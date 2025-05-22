/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author martin
 */
@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibos",
    query = "select * from a_cmop_baja_recibos_sector(?,?,?,?,?,?);",
    resultSetMapping = "mapping_BajaReciboFacturacion"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibosPeriodoSuministro",
    query = "select * from a_cmop_baja_recibos_periodo_suministros(?,?,?);",
    resultSetMapping = "mapping_BajaReciboFacturacion"),
    @NamedNativeQuery(name = "fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibosEspecialPeriodoSuministro",
    query = "select * from a_cmop_baja_recibos_especial_suministros(?,?,?);",
    resultSetMapping = "mapping_BajaReciboFacturacion")
})
@SqlResultSetMapping(name = "mapping_BajaReciboFacturacion", entities = {
    @EntityResult(entityClass = fac_TableBeanBinding_Baja_Recibo_Facturacion.class, fields = {
        @FieldResult( name = "idCorrRecfac", column = "id_corr_recfac"),
        @FieldResult( name = "reccolSerie", column = "reccol_serie"),
        @FieldResult( name = "reccolCodigo", column = "reccol_codigo"),
        @FieldResult( name = "reccolVerificacion", column = "reccol_verificacion"),
        @FieldResult( name = "idEstadoReciboT", column = "id_estado_recibo_t"),
        @FieldResult( name = "fechaEmision", column = "fecha_emision"),
        @FieldResult( name = "fechaVencimiento", column = "fecha_vencimiento"),
        @FieldResult( name = "fechaCancelado", column = "fecha_cancelado"),
        @FieldResult( name = "montoPendiente", column = "monto_pendiente"),
        @FieldResult( name = "montoPendienteNoImponible", column = "monto_pendiente_no_imponible"),
        @FieldResult( name = "igvCalculado", column = "igv_calculado"),
        @FieldResult( name = "igvUtilizado", column = "igv_utilizado"),
        @FieldResult( name = "totalPendiente", column = "total_pendiente"),
        @FieldResult( name = "redondeo", column = "redondeo"),
        @FieldResult( name = "mensajeBasico", column = "mensaje_basico"),
        @FieldResult( name = "mensajeAviso", column = "mensaje_aviso"),
        @FieldResult( name = "mensajeEspecial", column = "mensaje_especial"),
        @FieldResult( name = "mensajeDirigido", column = "mensaje_dirigido"),
        @FieldResult( name = "idTipoDocumentoT", column = "id_tipo_documento_t"),
        @FieldResult( name = "idCliente", column = "id_cliente"),
        @FieldResult( name = "nombreCompletoCliente", column = "nombre_completo_cliente"),
        @FieldResult( name = "numMesesAtrasados", column = "num_meses_atrasados"),
        @FieldResult( name = "idProvinciaCancelado", column = "id_provincia_cancelado"),
        @FieldResult( name = "idDistritoCancelado", column = "id_distrito_cancelado"),
        @FieldResult( name = "flagAfectadoNota", column = "flag_afectado_nota"),
        @FieldResult( name = "flagEnConvenio", column = "flag_en_convenio"),
        @FieldResult( name = "idCorrTbNota", column = "id_corr_tb_nota"),
        @FieldResult( name = "anioFacturacion", column = "anio_facturacion"),
        @FieldResult( name = "mesFacturacion", column = "mes_facturacion"),
        @FieldResult( name = "idUsuarioFacturacion", column = "id_usuario_facturacion"),
        @FieldResult( name = "idUsuarioPago", column = "id_usuario_pago"),
        @FieldResult( name = "volumenAgua", column = "volumen_agua"),
        @FieldResult( name = "volumenDesague", column = "volumen_desague"),
        @FieldResult( name = "reciboAnterior", column = "recibo_anterior"),
        @FieldResult( name = "saldoRecibosAnteriores", column = "saldo_recibos_anteriores"),
        @FieldResult( name = "idProvincia", column = "id_provincia"),
        @FieldResult( name = "idDistrito", column = "id_distrito"),
        @FieldResult( name = "idCorrTipoPagoRecibo", column = "id_corr_tipo_pago_recibo"),
        @FieldResult( name = "direccionCompleta", column = "direccion_completa"),
        @FieldResult( name = "fechaRegistroPago", column = "fecha_registro_pago"),
        @FieldResult( name = "idCiclo", column = "id_ciclo"),
        @FieldResult( name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult( name = "flagJudicial", column = "flag_judicial"),
        @FieldResult( name = "montoObservadoReclamo", column = "monto_observado_reclamo"),
        @FieldResult( name = "urlEstructuraTarifaria", column = "url_estructura_tarifaria")})})
public class fac_TableBeanBinding_Baja_Recibo_Facturacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "id_corr_recfac")
    private BigInteger idCorrRecfac;
    @Column(name = "reccol_serie")
    private String reccolSerie;
    @Column(name = "reccol_codigo")
    private String reccolCodigo;
    @Column(name = "reccol_verificacion")
    private String reccolVerificacion;
    @Column(name = "id_estado_recibo_t")
    private Short idEstadoReciboT;
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Column(name = "fecha_vencimiento")
    @Temporal(TemporalType.DATE)
    private Date fechaVencimiento;
    @Column(name = "fecha_cancelado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCancelado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_pendiente")
    private BigDecimal montoPendiente;
    @Column(name = "monto_pendiente_no_imponible")
    private BigDecimal montoPendienteNoImponible;
    @Column(name = "igv_calculado")
    private BigDecimal igvCalculado;
    @Column(name = "igv_utilizado")
    private String igvUtilizado;
    @Column(name = "total_pendiente")
    private BigDecimal totalPendiente;
    @Column(name = "redondeo")
    private BigDecimal redondeo;
    @Column(name = "mensaje_basico")
    private String mensajeBasico;
    @Column(name = "mensaje_aviso")
    private String mensajeAviso;
    @Column(name = "mensaje_especial")
    private String mensajeEspecial;
    @Column(name = "mensaje_dirigido")
    private String mensajeDirigido;
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "nombre_completo_cliente")
    private String nombreCompletoCliente;
    @Column(name = "num_meses_atrasados")
    private Integer numMesesAtrasados;
    @Column(name = "id_provincia_cancelado")
    private Integer idProvinciaCancelado;
    @Column(name = "id_distrito_cancelado")
    private Integer idDistritoCancelado;
    @Column(name = "flag_afectado_nota")
    private Boolean flagAfectadoNota;
    @Column(name = "flag_en_convenio")
    private Boolean flagEnConvenio;
    @Column(name = "id_corr_tb_nota")
    private BigInteger idCorrTbNota;
    @Column(name = "anio_facturacion")
    private Integer anioFacturacion;
    @Column(name = "mes_facturacion")
    private Integer mesFacturacion;
    @Column(name = "id_usuario_facturacion")
    private String idUsuarioFacturacion;
    @Column(name = "id_usuario_pago")
    private String idUsuarioPago;
    @Column(name = "volumen_agua")
    private Integer volumenAgua;
    @Column(name = "volumen_desague")
    private Integer volumenDesague;
    @Column(name = "recibo_anterior")
    private String reciboAnterior;
    @Column(name = "saldo_recibos_anteriores")
    private BigDecimal saldoRecibosAnteriores;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_corr_tipo_pago_recibo")
    private BigInteger idCorrTipoPagoRecibo;
    @Column(name = "direccion_completa")
    private String direccionCompleta;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "num_inscripcion")
    private BigInteger numInscripcion;
    @Column(name = "flag_judicial")
    private Boolean flagJudicial;
    @Column(name = "monto_observado_reclamo")
    private Double montoObservadoReclamo;
    @Column(name = "url_estructura_tarifaria")
    private String urlEstructuraTarifaria;

    public fac_TableBeanBinding_Baja_Recibo_Facturacion() {
    }

    public BigInteger getIdCorrRecfac() {
        return idCorrRecfac;
    }

    public void setIdCorrRecfac(BigInteger idCorrRecfac) {
        this.idCorrRecfac = idCorrRecfac;
    }

    public String getReccolSerie() {
        return reccolSerie;
    }

    public void setReccolSerie(String reccolSerie) {
        this.reccolSerie = reccolSerie;
    }

    public String getReccolCodigo() {
        return reccolCodigo;
    }

    public void setReccolCodigo(String reccolCodigo) {
        this.reccolCodigo = reccolCodigo;
    }

    public String getReccolVerificacion() {
        return reccolVerificacion;
    }

    public void setReccolVerificacion(String reccolVerificacion) {
        this.reccolVerificacion = reccolVerificacion;
    }

    public Short getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(Short idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Date getFechaCancelado() {
        return fechaCancelado;
    }

    public void setFechaCancelado(Date fechaCancelado) {
        this.fechaCancelado = fechaCancelado;
    }

    public BigDecimal getMontoPendiente() {
        return montoPendiente;
    }

    public void setMontoPendiente(BigDecimal montoPendiente) {
        this.montoPendiente = montoPendiente;
    }

    public BigDecimal getMontoPendienteNoImponible() {
        return montoPendienteNoImponible;
    }

    public void setMontoPendienteNoImponible(BigDecimal montoPendienteNoImponible) {
        this.montoPendienteNoImponible = montoPendienteNoImponible;
    }

    public BigDecimal getIgvCalculado() {
        return igvCalculado;
    }

    public void setIgvCalculado(BigDecimal igvCalculado) {
        this.igvCalculado = igvCalculado;
    }

    public String getIgvUtilizado() {
        return igvUtilizado;
    }

    public void setIgvUtilizado(String igvUtilizado) {
        this.igvUtilizado = igvUtilizado;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }

    public BigDecimal getRedondeo() {
        return redondeo;
    }

    public void setRedondeo(BigDecimal redondeo) {
        this.redondeo = redondeo;
    }

    public String getMensajeBasico() {
        return mensajeBasico;
    }

    public void setMensajeBasico(String mensajeBasico) {
        this.mensajeBasico = mensajeBasico;
    }

    public String getMensajeAviso() {
        return mensajeAviso;
    }

    public void setMensajeAviso(String mensajeAviso) {
        this.mensajeAviso = mensajeAviso;
    }

    public String getMensajeEspecial() {
        return mensajeEspecial;
    }

    public void setMensajeEspecial(String mensajeEspecial) {
        this.mensajeEspecial = mensajeEspecial;
    }

    public String getMensajeDirigido() {
        return mensajeDirigido;
    }

    public void setMensajeDirigido(String mensajeDirigido) {
        this.mensajeDirigido = mensajeDirigido;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public Integer getNumMesesAtrasados() {
        return numMesesAtrasados;
    }

    public void setNumMesesAtrasados(Integer numMesesAtrasados) {
        this.numMesesAtrasados = numMesesAtrasados;
    }

    public Integer getIdProvinciaCancelado() {
        return idProvinciaCancelado;
    }

    public void setIdProvinciaCancelado(Integer idProvinciaCancelado) {
        this.idProvinciaCancelado = idProvinciaCancelado;
    }

    public Integer getIdDistritoCancelado() {
        return idDistritoCancelado;
    }

    public void setIdDistritoCancelado(Integer idDistritoCancelado) {
        this.idDistritoCancelado = idDistritoCancelado;
    }

    public Boolean getFlagAfectadoNota() {
        return flagAfectadoNota;
    }

    public void setFlagAfectadoNota(Boolean flagAfectadoNota) {
        this.flagAfectadoNota = flagAfectadoNota;
    }

    public Boolean getFlagEnConvenio() {
        return flagEnConvenio;
    }

    public void setFlagEnConvenio(Boolean flagEnConvenio) {
        this.flagEnConvenio = flagEnConvenio;
    }

    public BigInteger getIdCorrTbNota() {
        return idCorrTbNota;
    }

    public void setIdCorrTbNota(BigInteger idCorrTbNota) {
        this.idCorrTbNota = idCorrTbNota;
    }

    public Integer getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(Integer anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public Integer getMesFacturacion() {
        return mesFacturacion;
    }

    public void setMesFacturacion(Integer mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }

    public String getIdUsuarioFacturacion() {
        return idUsuarioFacturacion;
    }

    public void setIdUsuarioFacturacion(String idUsuarioFacturacion) {
        this.idUsuarioFacturacion = idUsuarioFacturacion;
    }

    public String getIdUsuarioPago() {
        return idUsuarioPago;
    }

    public void setIdUsuarioPago(String idUsuarioPago) {
        this.idUsuarioPago = idUsuarioPago;
    }

    public Integer getVolumenAgua() {
        return volumenAgua;
    }

    public void setVolumenAgua(Integer volumenAgua) {
        this.volumenAgua = volumenAgua;
    }

    public Integer getVolumenDesague() {
        return volumenDesague;
    }

    public void setVolumenDesague(Integer volumenDesague) {
        this.volumenDesague = volumenDesague;
    }

    public String getReciboAnterior() {
        return reciboAnterior;
    }

    public void setReciboAnterior(String reciboAnterior) {
        this.reciboAnterior = reciboAnterior;
    }

    public BigDecimal getSaldoRecibosAnteriores() {
        return saldoRecibosAnteriores;
    }

    public void setSaldoRecibosAnteriores(BigDecimal saldoRecibosAnteriores) {
        this.saldoRecibosAnteriores = saldoRecibosAnteriores;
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

    public BigInteger getIdCorrTipoPagoRecibo() {
        return idCorrTipoPagoRecibo;
    }

    public void setIdCorrTipoPagoRecibo(BigInteger idCorrTipoPagoRecibo) {
        this.idCorrTipoPagoRecibo = idCorrTipoPagoRecibo;
    }

    public String getDireccionCompleta() {
        return direccionCompleta;
    }

    public void setDireccionCompleta(String direccionCompleta) {
        this.direccionCompleta = direccionCompleta;
    }

    public Date getFechaRegistroPago() {
        return fechaRegistroPago;
    }

    public void setFechaRegistroPago(Date fechaRegistroPago) {
        this.fechaRegistroPago = fechaRegistroPago;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public Double getMontoObservadoReclamo() {
        return montoObservadoReclamo;
    }

    public void setMontoObservadoReclamo(Double montoObservadoReclamo) {
        this.montoObservadoReclamo = montoObservadoReclamo;
    }

    public String getUrlEstructuraTarifaria() {
        return urlEstructuraTarifaria;
    }

    public void setUrlEstructuraTarifaria(String urlEstructuraTarifaria) {
        this.urlEstructuraTarifaria = urlEstructuraTarifaria;
    }
}
