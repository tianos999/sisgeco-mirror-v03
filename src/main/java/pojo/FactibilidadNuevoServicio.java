/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author pablojesus
 */
public class FactibilidadNuevoServicio implements Serializable {

    private BigInteger idEstadoReciboT_R1;
    private String recColCodigo_R1;
    private BigInteger idCorrRecCol_R1;
    private String recColSerie_R1;
    private String recColVerificacion_R1;
    private Date fechaCancelado_R1;
    private Date fechaEmision_R1;    
    private BigInteger numSolicitud_S1;
    private BigInteger numInscripcion_S1;
    private String idTipoServicioT_S1;
    private Integer idEstadoPagoT_S1;
    private String oficioNumero;
    private BigInteger numFactibilidad;
    private BigInteger numSolicitud;
    private String idTipoServicioFactibleT;
    private Boolean coaguaResultadoFactibilidad;
    private Boolean codesaResultadoFactibilidad;
    private BigInteger numSolicitud_S2;
    private BigInteger numInscripcion_S2;
    private String idTipoServicioT_S2;
    private Integer idEstadoPagoT_S2;
    private BigInteger idEstadoReciboT_R2;
    private String recColCodigo_R2;
    private BigInteger idCorrRecCol_R2;
    private String recColSerie_R2;
    private String recColVerificacion_R2;
    private Date fechaCancelado_R2;
    private Date fechaEmision_R2;    
    private String idAreaActualT;
    private String idAreaSiguienteT;
    private Integer numContrato;
    private Boolean independizacion;

    public FactibilidadNuevoServicio() {
    }

    public Boolean getCoaguaResultadoFactibilidad() {
        return coaguaResultadoFactibilidad;
    }

    public void setCoaguaResultadoFactibilidad(Boolean coaguaResultadoFactibilidad) {
        this.coaguaResultadoFactibilidad = coaguaResultadoFactibilidad;
    }

    public Boolean getCodesaResultadoFactibilidad() {
        return codesaResultadoFactibilidad;
    }

    public void setCodesaResultadoFactibilidad(Boolean codesaResultadoFactibilidad) {
        this.codesaResultadoFactibilidad = codesaResultadoFactibilidad;
    }

    public Date getFechaCancelado_R1() {
        return fechaCancelado_R1;
    }

    public void setFechaCancelado_R1(Date fechaCancelado_R1) {
        this.fechaCancelado_R1 = fechaCancelado_R1;
    }

    public Date getFechaCancelado_R2() {
        return fechaCancelado_R2;
    }

    public void setFechaCancelado_R2(Date fechaCancelado_R2) {
        this.fechaCancelado_R2 = fechaCancelado_R2;
    }

    public Date getFechaEmision_R1() {
        return fechaEmision_R1;
    }

    public void setFechaEmision_R1(Date fechaEmision_R1) {
        this.fechaEmision_R1 = fechaEmision_R1;
    }

    public Date getFechaEmision_R2() {
        return fechaEmision_R2;
    }

    public void setFechaEmision_R2(Date fechaEmision_R2) {
        this.fechaEmision_R2 = fechaEmision_R2;
    }

    public BigInteger getIdCorrRecCol_R1() {
        return idCorrRecCol_R1;
    }

    public void setIdCorrRecCol_R1(BigInteger idCorrRecCol_R1) {
        this.idCorrRecCol_R1 = idCorrRecCol_R1;
    }

    public BigInteger getIdCorrRecCol_R2() {
        return idCorrRecCol_R2;
    }

    public void setIdCorrRecCol_R2(BigInteger idCorrRecCol_R2) {
        this.idCorrRecCol_R2 = idCorrRecCol_R2;
    }

    public Integer getIdEstadoPagoT_S1() {
        return idEstadoPagoT_S1;
    }

    public void setIdEstadoPagoT_S1(Integer idEstadoPagoT_S1) {
        this.idEstadoPagoT_S1 = idEstadoPagoT_S1;
    }

    public Integer getIdEstadoPagoT_S2() {
        return idEstadoPagoT_S2;
    }

    public void setIdEstadoPagoT_S2(Integer idEstadoPagoT_S2) {
        this.idEstadoPagoT_S2 = idEstadoPagoT_S2;
    }

    public BigInteger getIdEstadoReciboT_R1() {
        return idEstadoReciboT_R1;
    }

    public void setIdEstadoReciboT_R1(BigInteger idEstadoReciboT_R1) {
        this.idEstadoReciboT_R1 = idEstadoReciboT_R1;
    }

    public BigInteger getIdEstadoReciboT_R2() {
        return idEstadoReciboT_R2;
    }

    public void setIdEstadoReciboT_R2(BigInteger idEstadoReciboT_R2) {
        this.idEstadoReciboT_R2 = idEstadoReciboT_R2;
    }

    public String getIdTipoServicioFactibleT() {
        return idTipoServicioFactibleT;
    }

    public void setIdTipoServicioFactibleT(String idTipoServicioFactibleT) {
        this.idTipoServicioFactibleT = idTipoServicioFactibleT;
    }

    public String getIdTipoServicioT_S1() {
        return idTipoServicioT_S1;
    }

    public void setIdTipoServicioT_S1(String idTipoServicioT_S1) {
        this.idTipoServicioT_S1 = idTipoServicioT_S1;
    }

    public String getIdTipoServicioT_S2() {
        return idTipoServicioT_S2;
    }

    public void setIdTipoServicioT_S2(String idTipoServicioT_S2) {
        this.idTipoServicioT_S2 = idTipoServicioT_S2;
    }

    public BigInteger getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(BigInteger numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public BigInteger getNumInscripcion_S1() {
        return numInscripcion_S1;
    }

    public void setNumInscripcion_S1(BigInteger numInscripcion_S1) {
        this.numInscripcion_S1 = numInscripcion_S1;
    }

    public BigInteger getNumInscripcion_S2() {
        return numInscripcion_S2;
    }

    public void setNumInscripcion_S2(BigInteger numInscripcion_S2) {
        this.numInscripcion_S2 = numInscripcion_S2;
    }

    public BigInteger getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(BigInteger numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public BigInteger getNumSolicitud_S1() {
        return numSolicitud_S1;
    }

    public void setNumSolicitud_S1(BigInteger numSolicitud_S1) {
        this.numSolicitud_S1 = numSolicitud_S1;
    }

    public BigInteger getNumSolicitud_S2() {
        return numSolicitud_S2;
    }

    public void setNumSolicitud_S2(BigInteger numSolicitud_S2) {
        this.numSolicitud_S2 = numSolicitud_S2;
    }

    public String getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(String oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getRecColCodigo_R1() {
        return recColCodigo_R1;
    }

    public void setRecColCodigo_R1(String recColCodigo_R1) {
        this.recColCodigo_R1 = recColCodigo_R1;
    }

    public String getRecColCodigo_R2() {
        return recColCodigo_R2;
    }

    public void setRecColCodigo_R2(String recColCodigo_R2) {
        this.recColCodigo_R2 = recColCodigo_R2;
    }

    public String getRecColSerie_R1() {
        return recColSerie_R1;
    }

    public void setRecColSerie_R1(String recColSerie_R1) {
        this.recColSerie_R1 = recColSerie_R1;
    }

    public String getRecColSerie_R2() {
        return recColSerie_R2;
    }

    public void setRecColSerie_R2(String recColSerie_R2) {
        this.recColSerie_R2 = recColSerie_R2;
    }

    public String getRecColVerificacion_R1() {
        return recColVerificacion_R1;
    }

    public void setRecColVerificacion_R1(String recColVerificacion_R1) {
        this.recColVerificacion_R1 = recColVerificacion_R1;
    }

    public String getRecColVerificacion_R2() {
        return recColVerificacion_R2;
    }

    public void setRecColVerificacion_R2(String recColVerificacion_R2) {
        this.recColVerificacion_R2 = recColVerificacion_R2;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public Integer getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(Integer numContrato) {
        this.numContrato = numContrato;
    }

    public Boolean getIndependizacion() {
        return independizacion;
    }

    public void setIndependizacion(Boolean independizacion) {
        this.independizacion = independizacion;
    }
    
    @Override
    public String toString() {
        return "FactibilidadNuevoServicio{" + "idEstadoReciboT_R1=" + idEstadoReciboT_R1 + ", recColCodigo_R1=" + recColCodigo_R1 + ", idCorrRecCol_R1=" + idCorrRecCol_R1 + ", recColSerie_R1=" + recColSerie_R1 + ", recColVerificacion_R1=" + recColVerificacion_R1 + ", fechaCancelado_R1=" + fechaCancelado_R1 + ", fechaEmision_R1=" + fechaEmision_R1 + ", numSolicitud_S1=" + numSolicitud_S1 + ", numInscripcion_S1=" + numInscripcion_S1 + ", idTipoServicioT_S1=" + idTipoServicioT_S1 + ", idEstadoPagoT_S1=" + idEstadoPagoT_S1 + ", oficioNumero=" + oficioNumero + ", numFactibilidad=" + numFactibilidad + ", numSolicitud=" + numSolicitud + ", idTipoServicioFactibleT=" + idTipoServicioFactibleT + ", coaguaResultadoFactibilidad=" + coaguaResultadoFactibilidad + ", codesaResultadoFactibilidad=" + codesaResultadoFactibilidad + ", numSolicitud_S2=" + numSolicitud_S2 + ", numInscripcion_S2=" + numInscripcion_S2 + ", idTipoServicioT_S2=" + idTipoServicioT_S2 + ", idEstadoPagoT_S2=" + idEstadoPagoT_S2 + ", idEstadoReciboT_R2=" + idEstadoReciboT_R2 + ", recColCodigo_R2=" + recColCodigo_R2 + ", idCorrRecCol_R2=" + idCorrRecCol_R2 + ", recColSerie_R2=" + recColSerie_R2 + ", recColVerificacion_R2=" + recColVerificacion_R2 + ", fechaCancelado_R2=" + fechaCancelado_R2 + ", fechaEmision_R2=" + fechaEmision_R2 + ", idAreaActualT=" + idAreaActualT + ", idAreaSiguienteT=" + idAreaSiguienteT + ", numContrato=" + numContrato + '}';
    }    
}
