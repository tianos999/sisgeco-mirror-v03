/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Vanessa
 */
public class TO_TbSeguimientoSolicitud implements Serializable {

    private String numSeguimiento;
    private String fechaTareaRealizada;
    private String idAreaActualT;
    private String idAreaActualTDesc;
    private String tareaAreaActual;
    private String idAreaSiguienteT;
    private String idAreaSiguienteTDesc;
    private String tareaAreaSiguiente;
    private String fechaSeguimiento;
    private String idUsuario;
    private String desUsuario;
    

    public TO_TbSeguimientoSolicitud() {
    }

    public TO_TbSeguimientoSolicitud(String numSeguimiento, String fechaTareaRealizada, String idAreaActualT, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, String fechaSeguimiento, String idUsuario, String desUsuario) {
        this.numSeguimiento = numSeguimiento;
        this.fechaTareaRealizada = fechaTareaRealizada;
        this.idAreaActualT = idAreaActualT;
        this.tareaAreaActual = tareaAreaActual;
        this.idAreaSiguienteT = idAreaSiguienteT;
        this.tareaAreaSiguiente = tareaAreaSiguiente;
        this.fechaSeguimiento = fechaSeguimiento;
        this.idUsuario = idUsuario;
        this.desUsuario = desUsuario;
    }

    public String getFechaSeguimiento() {
        return fechaSeguimiento;
    }

    public String getFechaTareaRealizada() {
        return fechaTareaRealizada;
    }

    public String getNumSeguimiento() {
        return numSeguimiento;
    }

    public void setFechaSeguimiento(String fechaSeguimiento) {
        this.fechaSeguimiento = fechaSeguimiento;
    }

    public void setFechaTareaRealizada(String fechaTareaRealizada) {
        this.fechaTareaRealizada = fechaTareaRealizada;
    }

    public void setNumSeguimiento(String numSeguimiento) {
        this.numSeguimiento = numSeguimiento;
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

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTareaAreaActual() {
        return tareaAreaActual;
    }

    public void setTareaAreaActual(String tareaAreaActual) {
        this.tareaAreaActual = tareaAreaActual;
    }

    public String getTareaAreaSiguiente() {
        return tareaAreaSiguiente;
    }

    public void setTareaAreaSiguiente(String tareaAreaSiguiente) {
        this.tareaAreaSiguiente = tareaAreaSiguiente;
    }

    public void setIdAreaActualTDesc(String idAreaActualTDesc) {
        this.idAreaActualTDesc = idAreaActualTDesc;
    }

    public void setIdAreaSiguienteTDesc(String idAreaSiguienteTDesc) {
        this.idAreaSiguienteTDesc = idAreaSiguienteTDesc;
    }

    public String getIdAreaActualTDesc() {
        return idAreaActualTDesc;
    }

    public String getIdAreaSiguienteTDesc() {
        return idAreaSiguienteTDesc;
    }

    public String getDesUsuario() {
        return desUsuario;
    }

    public void setDesUsuario(String desUsuario) {
        this.desUsuario = desUsuario;
    }    
}