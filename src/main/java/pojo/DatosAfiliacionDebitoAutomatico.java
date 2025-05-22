/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.EntityResult;
import javax.persistence.FieldResult;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SqlResultSetMapping;

/**
 *
 * @author LuisGabriel
 */
@Entity
@NamedNativeQuery(name = "DatosAfiliacionDebitoAutomatico.getDatosAfiliacionDebitoAutomatico",
        query = "select * from sp_rec_getdatosafiliaciondebitoautomatico(:v_num_inscripcion);",
        resultSetMapping = "mappingDatosAfiliacionDebitoAutomatico")
@SqlResultSetMapping(name = "mappingDatosAfiliacionDebitoAutomatico", entities = {
    @EntityResult(entityClass = DatosAfiliacionDebitoAutomatico.class, fields = {
        @FieldResult(name = "idCorrAfiliadoPagoProgramadoVisanet", column = "id_corr_afiliado_pago_programado"),
        @FieldResult(name = "idEstadoAfiliacionT", column = "id_estado_afiliado_t"),
        @FieldResult(name = "descEstadoAfiliacionT", column = "desc_estado_afiliado"),
        @FieldResult(name = "numeroTarjeta", column = "numero_tarjeta"),
        @FieldResult(name = "vencimientoTarjeta", column = "vencimiento_tarjeta"),
        @FieldResult(name = "numInscripcion", column = "num_inscripcion"),
        @FieldResult(name = "idTipoDocumentoTarjetahabienteT", column = "id_tipo_documento_th"),
        @FieldResult(name = "descTipoDocumentoTarjetahabienteT", column = "desc_tipo_documento_th"),
        @FieldResult(name = "idDocumentoTarjetahabiente", column = "id_documento_th"),
        @FieldResult(name = "nombreTarjetahabiente", column = "nombre_th"),
        @FieldResult(name = "apellidoPaternoTarjetahabiente", column = "apellido_paterno_th"),
        @FieldResult(name = "apellidoMaternoTarjetahabiente", column = "apellido_materno_th"),
        @FieldResult(name = "celularTarjetahabiente", column = "celular_th"),
        @FieldResult(name = "correoTarjetahabiente", column = "correo_th"),
        @FieldResult(name = "diaPago", column = "dia_pago"),
        @FieldResult(name = "montoMaximo", column = "monto_maximo"),
        @FieldResult(name = "fechaAlta", column = "fecha_alta"),
        @FieldResult(name = "fechaBaja", column = "fecha_baja"),})})

public class DatosAfiliacionDebitoAutomatico implements Serializable {

    @Id
    private Long idCorrAfiliadoPagoProgramadoVisanet;
    private String idEstadoAfiliacionT;
    private String descEstadoAfiliacionT;
    private String numeroTarjeta;
    private String vencimientoTarjeta;
    private Long numInscripcion;
    private String idTipoDocumentoTarjetahabienteT;
    private String descTipoDocumentoTarjetahabienteT;
    private String idDocumentoTarjetahabiente;
    private String nombreTarjetahabiente;
    private String apellidoPaternoTarjetahabiente;
    private String apellidoMaternoTarjetahabiente;
    private String celularTarjetahabiente;
    private String correoTarjetahabiente;
    private String diaPago;
    private BigDecimal montoMaximo;
    private String fechaAlta;
    private String fechaBaja;

    public DatosAfiliacionDebitoAutomatico() {
    }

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

    public String getDescEstadoAfiliacionT() {
        return descEstadoAfiliacionT;
    }

    public void setDescEstadoAfiliacionT(String descEstadoAfiliacionT) {
        this.descEstadoAfiliacionT = descEstadoAfiliacionT;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getVencimientoTarjeta() {
        return vencimientoTarjeta;
    }

    public void setVencimientoTarjeta(String vencimientoTarjeta) {
        this.vencimientoTarjeta = vencimientoTarjeta;
    }

    public String getDescTipoDocumentoTarjetahabienteT() {
        return descTipoDocumentoTarjetahabienteT;
    }

    public void setDescTipoDocumentoTarjetahabienteT(String descTipoDocumentoTarjetahabienteT) {
        this.descTipoDocumentoTarjetahabienteT = descTipoDocumentoTarjetahabienteT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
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

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public String getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

}
