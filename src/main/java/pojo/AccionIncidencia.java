/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author aandres
 */
public class AccionIncidencia implements Serializable {

    private Long numIncidencia;
    private String fechaAccionRealizada;
    private String accionRealizada;
    private Boolean incidenciaSolucionada;
    private String idUsuario;

    public Long getNumIncidencia() {
        return numIncidencia;
    }

    public void setNumIncidencia(Long numIncidencia) {
        this.numIncidencia = numIncidencia;
    }

    public String getFechaAccionRealizada() {
        return fechaAccionRealizada;
    }

    public void setFechaAccionRealizada(String fechaAccionRealizada) {
        this.fechaAccionRealizada = fechaAccionRealizada;
    }

    public String getAccionRealizada() {
        return accionRealizada;
    }

    public void setAccionRealizada(String accionRealizada) {
        this.accionRealizada = accionRealizada;
    }

    public Boolean getIncidenciaSolucionada() {
        return incidenciaSolucionada;
    }

    public void setIncidenciaSolucionada(Boolean incidenciaSolucionada) {
        this.incidenciaSolucionada = incidenciaSolucionada;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

}
