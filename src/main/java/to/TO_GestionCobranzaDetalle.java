/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;


/**
 *
 * @author Roberto Carlos
 */
public class TO_GestionCobranzaDetalle {
    
    BigInteger numInscripcion; 
    Integer idProvincia;
    Integer idDistrito;
    Integer idSector;
    Integer idCategoriaT;
    String codCatastral;
    String idTipoDocumentoT;
    String desTipoDocumentoT;
    String idCliente;
    String nombreCliente;
    String direccionPredio;
    String idMedidor;
    Integer mesesDeuda;    
    BigDecimal montoDeuda;
    BigDecimal montoIncremento;
    BigDecimal montoRebaja;
    BigDecimal saldo;
    Boolean flagConvenio;
    Boolean flagJudicial;
    Boolean flagHabilitado;
    String ultimoImpedimentoCierre;
    String v_fecha_ultimo_recibo_facturado;
    Date v_fecha_vencimiento_ultimo_recibo_facturado;
    String v_numero_convenio;
    Date v_fecha_convenio;
    String v_tipo_convenio;

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getIdCategoriaT() {
        return idCategoriaT;
    }

    public void setIdCategoriaT(Integer idCategoriaT) {
        this.idCategoriaT = idCategoriaT;
    }
    
    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getDesTipoDocumentoT() {
        return desTipoDocumentoT;
    }

    public void setDesTipoDocumentoT(String desTipoDocumentoT) {
        this.desTipoDocumentoT = desTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }
    
    public Integer getMesesDeuda() {
        return mesesDeuda;
    }

    public void setMesesDeuda(Integer mesesDeuda) {
        this.mesesDeuda = mesesDeuda;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public BigDecimal getMontoIncremento() {
        return montoIncremento;
    }

    public void setMontoIncremento(BigDecimal montoIncremento) {
        this.montoIncremento = montoIncremento;
    }
    
    public BigDecimal getMontoRebaja() {
        return montoRebaja;
    }

    public void setMontoRebaja(BigDecimal montoRebaja) {
        this.montoRebaja = montoRebaja;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Boolean getFlagConvenio() {
        return flagConvenio;
    }

    public void setFlagConvenio(Boolean flagConvenio) {
        this.flagConvenio = flagConvenio;
    }

    public Boolean getFlagJudicial() {
        return flagJudicial;
    }

    public void setFlagJudicial(Boolean flagJudicial) {
        this.flagJudicial = flagJudicial;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getUltimoImpedimentoCierre() {
        return ultimoImpedimentoCierre;
    }

    public void setUltimoImpedimentoCierre(String ultimoImpedimentoCierre) {
        this.ultimoImpedimentoCierre = ultimoImpedimentoCierre;
    }

    public String getV_fecha_ultimo_recibo_facturado() {
        return v_fecha_ultimo_recibo_facturado;
    }

    public void setV_fecha_ultimo_recibo_facturado(String v_fecha_ultimo_recibo_facturado) {
        this.v_fecha_ultimo_recibo_facturado = v_fecha_ultimo_recibo_facturado;
    }

    public Date getV_fecha_vencimiento_ultimo_recibo_facturado() {
        return v_fecha_vencimiento_ultimo_recibo_facturado;
    }

    public void setV_fecha_vencimiento_ultimo_recibo_facturado(Date v_fecha_vencimiento_ultimo_recibo_facturado) {
        this.v_fecha_vencimiento_ultimo_recibo_facturado = v_fecha_vencimiento_ultimo_recibo_facturado;
    }

    public String getV_numero_convenio() {
        return v_numero_convenio;
    }

    public void setV_numero_convenio(String v_numero_convenio) {
        this.v_numero_convenio = v_numero_convenio;
    }

    public Date getV_fecha_convenio() {
        return v_fecha_convenio;
    }

    public void setV_fecha_convenio(Date v_fecha_convenio) {
        this.v_fecha_convenio = v_fecha_convenio;
    }

    public String getV_tipo_convenio() {
        return v_tipo_convenio;
    }

    public void setV_tipo_convenio(String v_tipo_convenio) {
        this.v_tipo_convenio = v_tipo_convenio;
    }
    
}
