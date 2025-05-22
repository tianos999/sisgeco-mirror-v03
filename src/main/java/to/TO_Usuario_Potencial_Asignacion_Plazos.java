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
 * @author papu
 */
public class TO_Usuario_Potencial_Asignacion_Plazos implements Serializable {

    private Long idCorrUsuarioPotencialVMA;
    private Long idCorrUsuarioPotencialAmpliacionPlazos;
    private String idTipoControlT;
    private String numCarta;
    private MultipartFile multiPartFileCarta;
    private String rutaArchivoCarta;
    private Date fechaNotificacion;
    private Date fechaPlazoMaximoNotificacion;
    private Boolean flagEntregoDocumentos;
    private MultipartFile multiPartFileAdjunto;
    private String idEstadoSituacional;
    private String observacion;
    private MultipartFile multiPartFileActa;

    public TO_Usuario_Potencial_Asignacion_Plazos() {
    }

    public Long getIdCorrUsuarioPotencialVMA() {
        return idCorrUsuarioPotencialVMA;
    }

    public void setIdCorrUsuarioPotencialVMA(Long idCorrUsuarioPotencialVMA) {
        this.idCorrUsuarioPotencialVMA = idCorrUsuarioPotencialVMA;
    }

    public Long getIdCorrUsuarioPotencialAmpliacionPlazos() {
        return idCorrUsuarioPotencialAmpliacionPlazos;
    }

    public void setIdCorrUsuarioPotencialAmpliacionPlazos(Long idCorrUsuarioPotencialAmpliacionPlazos) {
        this.idCorrUsuarioPotencialAmpliacionPlazos = idCorrUsuarioPotencialAmpliacionPlazos;
    }

    public String getIdTipoControlT() {
        return idTipoControlT;
    }

    public void setIdTipoControlT(String idTipoControlT) {
        this.idTipoControlT = idTipoControlT;
    }

    public String getNumCarta() {
        return numCarta;
    }

    public void setNumCarta(String numCarta) {
        this.numCarta = numCarta;
    }

    public MultipartFile getMultiPartFileCarta() {
        return multiPartFileCarta;
    }

    public void setMultiPartFileCarta(MultipartFile multiPartFileCarta) {
        this.multiPartFileCarta = multiPartFileCarta;
    }

    public String getRutaArchivoCarta() {
        return rutaArchivoCarta;
    }

    public void setRutaArchivoCarta(String rutaArchivoCarta) {
        this.rutaArchivoCarta = rutaArchivoCarta;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public Date getFechaPlazoMaximoNotificacion() {
        return fechaPlazoMaximoNotificacion;
    }

    public void setFechaPlazoMaximoNotificacion(Date fechaPlazoMaximoNotificacion) {
        this.fechaPlazoMaximoNotificacion = fechaPlazoMaximoNotificacion;
    }

    public Boolean getFlagEntregoDocumentos() {
        return flagEntregoDocumentos;
    }

    public void setFlagEntregoDocumentos(Boolean flagEntregoDocumentos) {
        this.flagEntregoDocumentos = flagEntregoDocumentos;
    }

    public MultipartFile getMultiPartFileAdjunto() {
        return multiPartFileAdjunto;
    }

    public void setMultiPartFileAdjunto(MultipartFile multiPartFileAdjunto) {
        this.multiPartFileAdjunto = multiPartFileAdjunto;
    }

    public String getIdEstadoSituacional() {
        return idEstadoSituacional;
    }

    public void setIdEstadoSituacional(String idEstadoSituacional) {
        this.idEstadoSituacional = idEstadoSituacional;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public MultipartFile getMultiPartFileActa() {
        return multiPartFileActa;
    }

    public void setMultiPartFileActa(MultipartFile multiPartFileActa) {
        this.multiPartFileActa = multiPartFileActa;
    }

}
