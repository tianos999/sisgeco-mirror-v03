/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Vanessa
 */
public class TbResultadoS implements Serializable {   
    
    private Long idAccion;
    private Date fechaEjecucion;    
    private Date fechaRegistro;    
    private Boolean flagEjecutada;
    private String observacion;    
    private String dniOpe1;    
    private String dniOpe2;
    private String nroPapeleta;    
    private String idUsuario;            
    private String idTipoObservacion;
    private String dniSupervisor;

    public TbResultadoS() {
    }

    public Date getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(Date fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    
    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public String getIdTipoObservacion() {
        return idTipoObservacion;
    }

    public void setIdTipoObservacion(String idTipoObservacion) {
        this.idTipoObservacion = idTipoObservacion;
    }    

    public String getNroPapeleta() {
        return nroPapeleta;
    }

    public void setNroPapeleta(String nroPapeleta) {
        this.nroPapeleta = nroPapeleta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public String getDniOpe1() {
        return dniOpe1;
    }

    public void setDniOpe1(String dniOpe1) {
        this.dniOpe1 = dniOpe1;
    }

    public String getDniOpe2() {
        return dniOpe2;
    }

    public void setDniOpe2(String dniOpe2) {
        this.dniOpe2 = dniOpe2;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getFlagEjecutada() {
        return flagEjecutada;
    }

    public void setFlagEjecutada(Boolean flagEjecutada) {
        this.flagEjecutada = flagEjecutada;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }
   
}


