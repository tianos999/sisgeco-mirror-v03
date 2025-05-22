/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author aandres
 */
public class Incidencia implements Serializable {

    private Long numIncidencia;
    private Long numInscripcion;
    private String nombreCliente;
    private String direccion;
    private String desIncidencia;
    private Integer idProvincia;
    private Integer idDistrito;
    private Boolean flagPendiente;
    private Date fecha;

    public Long getNumIncidencia() {
        return numIncidencia;
    }

    public void setNumIncidencia(Long numIncidencia) {
        this.numIncidencia = numIncidencia;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDesIncidencia() {
        return desIncidencia;
    }

    public void setDesIncidencia(String desIncidencia) {
        this.desIncidencia = desIncidencia;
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

    public Boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(Boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

}
