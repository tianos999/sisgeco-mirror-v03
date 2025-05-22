/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package contabilidad.entity;

import java.math.BigDecimal;

/**
 *
 * @author jacosta
 */
public class TbAsientosContables {
    private int anio;
    private int mes;
    private String hora_asiento;
    private String numero_cuenta;
    private Long id_concepto;
    private int id_tipo_movimiento;
    private BigDecimal monto;
    private int id_tipo_documento_sustento;
    private String documento_serie;
    private String documento_numero;
    private String documento_verificacion;
    private int id_momento;
    private int idProvincia;
    private int idDistrito;
    private Long numInscripcion;
    private String documentoSerieOri;
    private String documentoNumeroOri;
    private String documentoVerificacionOri;
    private String idTipoReciboOrigen;
    private Long numAsientoContableGenerado;
    private Integer idProvinciaCancelado;
    private Integer idDistritoCancelado;
    private Integer anioOrigen;
    private Integer mesOrigen;
    private Boolean flagReclasificacion;
    private String tipoCarteraContable;
    public TbAsientosContables() {
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getDocumento_numero() {
        return documento_numero;
    }

    public void setDocumento_numero(String documento_numero) {
        this.documento_numero = documento_numero;
    }

    public String getDocumento_serie() {
        return documento_serie;
    }

    public void setDocumento_serie(String documento_serie) {
        this.documento_serie = documento_serie;
    }

    public String getDocumento_verificacion() {
        return documento_verificacion;
    }

    public void setDocumento_verificacion(String documento_verificacion) {
        this.documento_verificacion = documento_verificacion;
    }

    public String getHora_asiento() {
        return hora_asiento;
    }

    public void setHora_asiento(String hora_asiento) {
        this.hora_asiento = hora_asiento;
    }

    public Long getId_concepto() {
        return id_concepto;
    }

    public void setId_concepto(Long id_concepto) {
        this.id_concepto = id_concepto;
    }

    public int getId_tipo_documento_sustento() {
        return id_tipo_documento_sustento;
    }

    public void setId_tipo_documento_sustento(int id_tipo_documento_sustento) {
        this.id_tipo_documento_sustento = id_tipo_documento_sustento;
    }

    public int getId_tipo_movimiento() {
        return id_tipo_movimiento;
    }

    public void setId_tipo_movimiento(int id_tipo_movimiento) {
        this.id_tipo_movimiento = id_tipo_movimiento;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getNumero_cuenta() {
        return numero_cuenta;
    }

    public void setNumero_cuenta(String numero_cuenta) {
        this.numero_cuenta = numero_cuenta;
    }

    public int getId_momento() {
        return id_momento;
    }

    public void setId_momento(int id_momento) {
        this.id_momento = id_momento;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDocumentoSerieOri() {
        return documentoSerieOri;
    }

    public void setDocumentoSerieOri(String documentoSerieOri) {
        this.documentoSerieOri = documentoSerieOri;
    }

    public String getDocumentoNumeroOri() {
        return documentoNumeroOri;
    }

    public void setDocumentoNumeroOri(String documentoNumeroOri) {
        this.documentoNumeroOri = documentoNumeroOri;
    }

    public String getDocumentoVerificacionOri() {
        return documentoVerificacionOri;
    }

    public void setDocumentoVerificacionOri(String documentoVerificacionOri) {
        this.documentoVerificacionOri = documentoVerificacionOri;
    }

    public String getIdTipoReciboOrigen() {
        return idTipoReciboOrigen;
    }

    public void setIdTipoReciboOrigen(String idTipoReciboOrigen) {
        this.idTipoReciboOrigen = idTipoReciboOrigen;
    }

    public Long getNumAsientoContableGenerado() {
        return numAsientoContableGenerado;
    }

    public void setNumAsientoContableGenerado(Long numAsientoContableGenerado) {
        this.numAsientoContableGenerado = numAsientoContableGenerado;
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

    public Integer getAnioOrigen() {
        return anioOrigen;
    }

    public void setAnioOrigen(Integer anioOrigen) {
        this.anioOrigen = anioOrigen;
    }

    public Integer getMesOrigen() {
        return mesOrigen;
    }

    public void setMesOrigen(Integer mesOrigen) {
        this.mesOrigen = mesOrigen;
    }

    public Boolean getFlagReclasificacion() {
        return flagReclasificacion;
    }

    public void setFlagReclasificacion(Boolean flagReclasificacion) {
        this.flagReclasificacion = flagReclasificacion;
    }

    public String getTipoCarteraContable() {
        return tipoCarteraContable;
    }

    public void setTipoCarteraContable(String tipoCarteraContable) {
        this.tipoCarteraContable = tipoCarteraContable;
    }
}
