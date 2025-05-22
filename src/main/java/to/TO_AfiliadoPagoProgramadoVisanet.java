/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author Luis Gabriel
 */
public class TO_AfiliadoPagoProgramadoVisanet implements Serializable {

    private Long idCorrAfiliadoPagoProgramadoVisanet;
    private String idEstadoAfiliacionT;
    private String token;
    private String numeroTarjeta;
    private Integer mesVencimiento;
    private Integer anioVencimiento;
    private Long numInscripcion;
    private String emisor;
    private String nombreTarjeta;
    private String idTipoTarjetaT;
    private String idTipoDocumentoTarjetahabienteT;
    private String idDocumentoTarjetahabiente;
    private String nombreTarjetahabiente;
    private String apellidoPaternoTarjetahabiente;
    private String apellidoMaternoTarjetahabiente;
    private String celularTarjetahabiente;
    private String correoTarjetahabiente;
    private String diaPago;
    private BigDecimal montoMaximo;
    private Date fechaAlta;
    private Date fechaInicioAfiliacion;
    private Date fechaBaja;
    private String idUsuarioBaja;

    public Long getIdCorrAfiliadoPagoProgramadoVisanet() {
        return idCorrAfiliadoPagoProgramadoVisanet;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanet(Long idCorrAfiliadoPagoProgramadoVisanet) {
        this.idCorrAfiliadoPagoProgramadoVisanet = idCorrAfiliadoPagoProgramadoVisanet;
    }

    public String getIdEstadoAfiliacionT() {
        return idEstadoAfiliacionT;
    }

    public void setIdEstadoAfiliacionT(String idEstadoAfiliacionT) {
        this.idEstadoAfiliacionT = idEstadoAfiliacionT;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public Integer getMesVencimiento() {
        return mesVencimiento;
    }

    public void setMesVencimiento(Integer mesVencimiento) {
        this.mesVencimiento = mesVencimiento;
    }

    public Integer getAnioVencimiento() {
        return anioVencimiento;
    }

    public void setAnioVencimiento(Integer anioVencimiento) {
        this.anioVencimiento = anioVencimiento;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getEmisor() {
        return emisor;
    }

    public void setEmisor(String emisor) {
        this.emisor = emisor;
    }

    public String getNombreTarjeta() {
        return nombreTarjeta;
    }

    public void setNombreTarjeta(String nombreTarjeta) {
        this.nombreTarjeta = nombreTarjeta;
    }

    public String getIdTipoTarjetaT() {
        return idTipoTarjetaT;
    }

    public void setIdTipoTarjetaT(String idTipoTarjetaT) {
        this.idTipoTarjetaT = idTipoTarjetaT;
    }

    public String getIdTipoDocumentoTarjetahabienteT() {
        return idTipoDocumentoTarjetahabienteT;
    }

    public void setIdTipoDocumentoTarjetahabienteT(String idTipoDocumentoTarjetahabienteT) {
        this.idTipoDocumentoTarjetahabienteT = idTipoDocumentoTarjetahabienteT;
    }

    public String getIdDocumentoTarjetahabiente() {
        return idDocumentoTarjetahabiente;
    }

    public void setIdDocumentoTarjetahabiente(String idDocumentoTarjetahabiente) {
        this.idDocumentoTarjetahabiente = idDocumentoTarjetahabiente;
    }

    public String getNombreTarjetahabiente() {
        return nombreTarjetahabiente;
    }

    public void setNombreTarjetahabiente(String nombreTarjetahabiente) {
        this.nombreTarjetahabiente = nombreTarjetahabiente;
    }

    public String getApellidoPaternoTarjetahabiente() {
        return apellidoPaternoTarjetahabiente;
    }

    public void setApellidoPaternoTarjetahabiente(String apellidoPaternoTarjetahabiente) {
        this.apellidoPaternoTarjetahabiente = apellidoPaternoTarjetahabiente;
    }

    public String getApellidoMaternoTarjetahabiente() {
        return apellidoMaternoTarjetahabiente;
    }

    public void setApellidoMaternoTarjetahabiente(String apellidoMaternoTarjetahabiente) {
        this.apellidoMaternoTarjetahabiente = apellidoMaternoTarjetahabiente;
    }

    public String getCelularTarjetahabiente() {
        return celularTarjetahabiente;
    }

    public void setCelularTarjetahabiente(String celularTarjetahabiente) {
        this.celularTarjetahabiente = celularTarjetahabiente;
    }

    public String getCorreoTarjetahabiente() {
        return correoTarjetahabiente;
    }

    public void setCorreoTarjetahabiente(String correoTarjetahabiente) {
        this.correoTarjetahabiente = correoTarjetahabiente;
    }

    public String getDiaPago() {
        return diaPago;
    }

    public void setDiaPago(String diaPago) {
        this.diaPago = diaPago;
    }

    public BigDecimal getMontoMaximo() {
        return montoMaximo;
    }

    public void setMontoMaximo(BigDecimal montoMaximo) {
        this.montoMaximo = montoMaximo;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getIdUsuarioBaja() {
        return idUsuarioBaja;
    }

    public void setIdUsuarioBaja(String idUsuarioBaja) {
        this.idUsuarioBaja = idUsuarioBaja;
    }

    public Date getFechaInicioAfiliacion() {
        return fechaInicioAfiliacion;
    }

    public void setFechaInicioAfiliacion(Date fechaInicioAfiliacion) {
        this.fechaInicioAfiliacion = fechaInicioAfiliacion;
    }

}
