/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;

import java.sql.Date;

/**
 *
 * @author Luis Gabriel
 */
public class TO_DepositoComercialesVoucherTarjetas {

    private Date fecha;
    private BigInteger id_localidad;
    private String localidad;
    private BigInteger id_tipo_pago_recibo;
    private String tarjeta;
    private BigDecimal monto_tarjeta_sisgeco;
    private Boolean agregado;
    private String numero_operacion;
    private Date fecha_abono;
    private BigInteger id_corr_banco_empresa;
    private String numero_cuenta_corriente_deposito;
    private BigDecimal importe_bruto_deposito;
    private BigDecimal importe_neto_deposito;
    private BigDecimal importe_comision_deposito;
    private BigDecimal importe_igv_deposito;
    private BigDecimal importe_portes_deposito;
    private String observaciones;
    private String id_usuario_registro;
    private String nombres_usuario_registro;
    private String fecha_registro;
    private Integer cantidad_de_operaciones;
    private String id_tarjeta_adicional_t;
    private Integer id_grupo;
    private String desc_grupo;

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public BigInteger getIdLocalidad() {
        return id_localidad;
    }

    public void setIdLocalidad(BigInteger idlocalidad) {
        this.id_localidad = idlocalidad;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public BigInteger getIdTipoPagoRecibo() {
        return id_tipo_pago_recibo;
    }

    public void setIdTipoPagoRecibo(BigInteger idTipoPagoRecibo) {
        this.id_tipo_pago_recibo = idTipoPagoRecibo;
    }

    public String getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(String tarjeta) {
        this.tarjeta = tarjeta;
    }

    public BigDecimal getMontoTarjetaSisgeco() {
        return monto_tarjeta_sisgeco;
    }

    public void setMontoTarjetaSisgeco(BigDecimal monto_tarjeta_sisgeco) {
        this.monto_tarjeta_sisgeco = monto_tarjeta_sisgeco;
    }

    public Boolean getAgregado() {
        return agregado;
    }

    public void setAgregado(Boolean agregado) {
        this.agregado = agregado;
    }

    public String getNumeroOperacion() {
        return numero_operacion;
    }

    public void setNumeroOperacion(String numero_operacion) {
        this.numero_operacion = numero_operacion;
    }

    public Date getFechaAbono() {
        return fecha_abono;
    }

    public void setFechaAbono(Date fecha_abono) {
        this.fecha_abono = fecha_abono;
    }

    public BigInteger getIdCorrBancoEmpresa() {
        return id_corr_banco_empresa;
    }

    public void setIdCorrBancoEmpresa(BigInteger id_corr_banco_empresa) {
        this.id_corr_banco_empresa = id_corr_banco_empresa;
    }

    public String getNumerocuentaCorrienteDeposito() {
        return numero_cuenta_corriente_deposito;
    }

    public void setNumeroCuentaCorrienteDeposito(String numero_cuenta_corriente_deposito) {
        this.numero_cuenta_corriente_deposito = numero_cuenta_corriente_deposito;
    }

    public BigDecimal getImporteBrutoDeposito() {
        return importe_bruto_deposito;
    }

    public void setImporteBrutoDeposito(BigDecimal importe_bruto_deposito) {
        this.importe_bruto_deposito = importe_bruto_deposito;
    }

    public BigDecimal getImporteNetoDeposito() {
        return importe_neto_deposito;
    }

    public void setImporteNetoDeposito(BigDecimal importe_neto_deposito) {
        this.importe_neto_deposito = importe_neto_deposito;
    }

    public BigDecimal getImporteComisionDeposito() {
        return importe_comision_deposito;
    }

    public void setImporteComisionDeposito(BigDecimal importe_comision_deposito) {
        this.importe_comision_deposito = importe_comision_deposito;
    }

    public BigDecimal getImporteIgvDeposito() {
        return importe_igv_deposito;
    }

    public void setImporteIgvDeposito(BigDecimal importe_igv_deposito) {
        this.importe_igv_deposito = importe_igv_deposito;
    }

    public BigDecimal getImportePortesDeposito() {
        return importe_portes_deposito;
    }

    public void setImportePortesDeposito(BigDecimal importe_portes_deposito) {
        this.importe_portes_deposito = importe_portes_deposito;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public String getIdUsuarioRegistro() {
        return id_usuario_registro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.id_usuario_registro = idUsuarioRegistro;
    }

    public String getNombresUsuarioRegistro() {
        return nombres_usuario_registro;
    }

    public void setNombresUsuarioRegistro(String nombresUsuarioRegistro) {
        this.nombres_usuario_registro = nombresUsuarioRegistro;
    }

    public String getFechaRegistro() {
        return fecha_registro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fecha_registro = fechaRegistro;
    }

    public Integer getCantidadDeOperaciones() {
        return cantidad_de_operaciones;
    }

    public void setCantidadDeOperaciones(Integer cantidadDeOperaciones) {
        this.cantidad_de_operaciones = cantidadDeOperaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getIdTarjetaAdicionalT() {
        return id_tarjeta_adicional_t;
    }

    public void setIdTarjetaAdicionalT(String idTarjetaAdicionalT) {
        this.id_tarjeta_adicional_t = idTarjetaAdicionalT;
    }

    public Integer getIdGrupo() {
        return id_grupo;
    }

    public void setIdGrupo(Integer id_grupo) {
        this.id_grupo = id_grupo;
    }

    public String getDescGrupo() {
        return desc_grupo;
    }

    public void setDescGrupo(String desc_grupo) {
        this.desc_grupo = desc_grupo;
    }

}
