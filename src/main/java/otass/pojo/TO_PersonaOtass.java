/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.io.Serializable;
import java.util.List;
import otass.entity.TbProyectoOtassActividad;

public class TO_PersonaOtass implements Serializable{
        
    private String idUsuario;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCompletoUsuario;
    private Long idProyectoOtass;
    private Long idProyectoOtassZonal;    
    private Integer idTipoPersonalT;    
    private String desTipoPersonalT;    
    private String idSuperior;    
    private String fechaInicioTrabajo;    
    private String fechaFinTrabajo;    
    private Boolean flagHabilitado;    
    
    public TO_PersonaOtass() {
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCompletoUsuario() {
        return nombreCompletoUsuario;
    }

    public void setNombreCompletoUsuario(String nombreCompletoUsuario) {
        this.nombreCompletoUsuario = nombreCompletoUsuario;
    }

    public Integer getIdTipoPersonalT() {
        return idTipoPersonalT;
    }

    public void setIdTipoPersonalT(Integer idTipoPersonalT) {
        this.idTipoPersonalT = idTipoPersonalT;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
    }

    public Long getIdProyectoOtass() {
        return idProyectoOtass;
    }

    public void setIdProyectoOtass(Long idProyectoOtass) {
        this.idProyectoOtass = idProyectoOtass;
    }

    public Long getIdProyectoOtassZonal() {
        return idProyectoOtassZonal;
    }

    public void setIdProyectoOtassZonal(Long idProyectoOtassZonal) {
        this.idProyectoOtassZonal = idProyectoOtassZonal;
    }   

    public String getFechaInicioTrabajo() {
        return fechaInicioTrabajo;
    }

    public void setFechaInicioTrabajo(String fechaInicioTrabajo) {
        this.fechaInicioTrabajo = fechaInicioTrabajo;
    }

    public String getFechaFinTrabajo() {
        return fechaFinTrabajo;
    }

    public void setFechaFinTrabajo(String fechaFinTrabajo) {
        this.fechaFinTrabajo = fechaFinTrabajo;
    }

    public String getIdSuperior() {
        return idSuperior;
    }

    public void setIdSuperior(String idSuperior) {
        this.idSuperior = idSuperior;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
}
