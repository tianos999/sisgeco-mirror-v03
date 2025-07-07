/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.Date;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author jacos
 */
public class TO_UsuarioPotencialVMA implements Serializable {
    private Long idCorrUsuarioPotencialVMA;
    private Long numInscripcion;
    private String fechaNotificacion;
    private String cartaNPU_VMA;
    private String notificador;
    //PARA INSPECCIÓN
    private String fechaInspeccion;
    private Date horaInspeccion;
    private String inspector;
    private String recepcionadoPor;
    private String nombreComercial;
    private String rucCliente;
    private String email;
    private String codCiiu;
    private String descripcionCiiu;
    private String idEstadoPuntoMuestra;
    private String ccPunto1;
    private String ccPunto2;
    private String ccPunto3;
    private String ccPunto4;
    private String cbrDescarga;
    private String ptarDescarga;
    private String observacion;
    private Boolean flagSinNotificar;
    private MultipartFile multiPartFileAdjunto;
    //PARA REGISTRO
    private Long idCorrUsuarioPotencialInspeccionado;
    private String nombreTitularSuministro;
    private String direccionPredio;
    
    public TO_UsuarioPotencialVMA() {
    }

    public Long getIdCorrUsuarioPotencialVMA() {
        return idCorrUsuarioPotencialVMA;
    }

    public void setIdCorrUsuarioPotencialVMA(Long idCorrUsuarioPotencialVMA) {
        this.idCorrUsuarioPotencialVMA = idCorrUsuarioPotencialVMA;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(String fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getCartaNPU_VMA() {
        return cartaNPU_VMA;
    }

    public void setCartaNPU_VMA(String cartaNPU_VMA) {
        this.cartaNPU_VMA = cartaNPU_VMA;
    }

    public String getNotificador() {
        return notificador;
    }

    public void setNotificador(String notificador) {
        this.notificador = notificador;
    }

    public String getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(String fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(Date horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getRecepcionadoPor() {
        return recepcionadoPor;
    }

    public void setRecepcionadoPor(String recepcionadoPor) {
        this.recepcionadoPor = recepcionadoPor;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getRucCliente() {
        return rucCliente;
    }

    public void setRucCliente(String rucCliente) {
        this.rucCliente = rucCliente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescripcionCiiu() {
        return descripcionCiiu;
    }

    public void setDescripcionCiiu(String descripcionCiiu) {
        this.descripcionCiiu = descripcionCiiu;
    }

    public String getIdEstadoPuntoMuestra() {
        return idEstadoPuntoMuestra;
    }

    public void setIdEstadoPuntoMuestra(String idEstadoPuntoMuestra) {
        this.idEstadoPuntoMuestra = idEstadoPuntoMuestra;
    }

    public String getCcPunto1() {
        return ccPunto1;
    }

    public void setCcPunto1(String ccPunto1) {
        this.ccPunto1 = ccPunto1;
    }

    public String getCcPunto2() {
        return ccPunto2;
    }

    public void setCcPunto2(String ccPunto2) {
        this.ccPunto2 = ccPunto2;
    }

    public String getCcPunto3() {
        return ccPunto3;
    }

    public void setCcPunto3(String ccPunto3) {
        this.ccPunto3 = ccPunto3;
    }

    public String getCcPunto4() {
        return ccPunto4;
    }

    public void setCcPunto4(String ccPunto4) {
        this.ccPunto4 = ccPunto4;
    }

    public String getCbrDescarga() {
        return cbrDescarga;
    }

    public void setCbrDescarga(String cbrDescarga) {
        this.cbrDescarga = cbrDescarga;
    }

    public String getPtarDescarga() {
        return ptarDescarga;
    }

    public void setPtarDescarga(String ptarDescarga) {
        this.ptarDescarga = ptarDescarga;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public MultipartFile getMultiPartFileAdjunto() {
        return multiPartFileAdjunto;
    }

    public void setMultiPartFileAdjunto(MultipartFile multiPartFileAdjunto) {
        this.multiPartFileAdjunto = multiPartFileAdjunto;
    }

    public Boolean getFlagSinNotificar() {
        return flagSinNotificar;
    }

    public void setFlagSinNotificar(Boolean flagSinNotificar) {
        this.flagSinNotificar = flagSinNotificar;
    }

    public Long getIdCorrUsuarioPotencialInspeccionado() {
        return idCorrUsuarioPotencialInspeccionado;
    }

    public void setIdCorrUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }
}
