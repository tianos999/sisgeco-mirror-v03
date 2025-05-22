/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.Date;
import to.TO_Negociacion;

/**
 *
 * @author Roberto Carlos
 */
public class NegociacionEdicionAutorizada {
    
    private Long idCorrNegociacionEdicionAutorizada;    
    private String fechaAutorizacion;    
    private String idUsuarioAutorizacion;    
    private String nombreUsuarioAutorizacion;    
    private Boolean flagEdicionResolucion;    
    private Boolean flagEdicionActa;    
    private Boolean flagEdicionRecibo;        
    private String fechaEdicion;    
    private String idUsuarioEdicion;        
    private String nombreUsuarioEdicion;    
    private String observacion;    
    private TO_Negociacion toNegociacion;  

    public NegociacionEdicionAutorizada() {       
    }
    
    public NegociacionEdicionAutorizada(Boolean flagEdicionResolucion, Boolean flagEdicionActa, Boolean flagEdicionRecibo) {
        this.flagEdicionResolucion = flagEdicionResolucion;
        this.flagEdicionActa = flagEdicionActa;
        this.flagEdicionRecibo = flagEdicionRecibo;
    }
    
    public Long getIdCorrNegociacionEdicionAutorizada() {
        return idCorrNegociacionEdicionAutorizada;
    }

    public void setIdCorrNegociacionEdicionAutorizada(Long idCorrNegociacionEdicionAutorizada) {
        this.idCorrNegociacionEdicionAutorizada = idCorrNegociacionEdicionAutorizada;
    }    

    public String getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(String fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }
    
    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public String getNombreUsuarioAutorizacion() {
        return nombreUsuarioAutorizacion;
    }

    public void setNombreUsuarioAutorizacion(String nombreUsuarioAutorizacion) {
        this.nombreUsuarioAutorizacion = nombreUsuarioAutorizacion;
    }
    
    public Boolean getFlagEdicionResolucion() {
        return flagEdicionResolucion;
    }

    public void setFlagEdicionResolucion(Boolean flagEdicionResolucion) {
        this.flagEdicionResolucion = flagEdicionResolucion;
    }

    public Boolean getFlagEdicionActa() {
        return flagEdicionActa;
    }

    public void setFlagEdicionActa(Boolean flagEdicionActa) {
        this.flagEdicionActa = flagEdicionActa;
    }

    public Boolean getFlagEdicionRecibo() {
        return flagEdicionRecibo;
    }

    public void setFlagEdicionRecibo(Boolean flagEdicionRecibo) {
        this.flagEdicionRecibo = flagEdicionRecibo;
    }

    public String getFechaEdicion() {
        return fechaEdicion;
    }

    public void setFechaEdicion(String fechaEdicion) {
        this.fechaEdicion = fechaEdicion;
    }
    
    public String getIdUsuarioEdicion() {
        return idUsuarioEdicion;
    }

    public void setIdUsuarioEdicion(String idUsuarioEdicion) {
        this.idUsuarioEdicion = idUsuarioEdicion;
    }

    public String getNombreUsuarioEdicion() {
        return nombreUsuarioEdicion;
    }

    public void setNombreUsuarioEdicion(String nombreUsuarioEdicion) {
        this.nombreUsuarioEdicion = nombreUsuarioEdicion;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public TO_Negociacion getToNegociacion() {
        return toNegociacion;
    }

    public void setToNegociacion(TO_Negociacion toNegociacion) {
        this.toNegociacion = toNegociacion;
    }    
}
