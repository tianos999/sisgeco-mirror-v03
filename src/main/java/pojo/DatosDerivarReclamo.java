/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pjatoche
 */
public class DatosDerivarReclamo {

    private Long numReclamo;
    private Long numReconsideracion;
    private Long numApelacion;
    private String fechaTareaRealizada;
    private String idAreaActual;
    private String tareaRealizada;
    private String idAreaSiguiente;
    private String tareaAreaSiguiente;
    private String idusuario;

    public DatosDerivarReclamo() {
    }

    public String getFechaTareaRealizada() {
        return fechaTareaRealizada;
    }

    public void setFechaTareaRealizada(String fechaTareaRealizada) {
        this.fechaTareaRealizada = fechaTareaRealizada;
    }

    public String getIdAreaActual() {
        return idAreaActual;
    }

    public void setIdAreaActual(String idAreaActual) {
        this.idAreaActual = idAreaActual;
    }

    public String getIdAreaSiguiente() {
        return idAreaSiguiente;
    }

    public void setIdAreaSiguiente(String idAreaSiguiente) {
        this.idAreaSiguiente = idAreaSiguiente;
    }

    public String getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(String idusuario) {
        this.idusuario = idusuario;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public Long getNumReconsideracion() {
        return numReconsideracion;
    }

    public void setNumReconsideracion(Long numReconsideracion) {
        this.numReconsideracion = numReconsideracion;
    }

    public Long getNumApelacion() {
        return numApelacion;
    }

    public void setNumApelacion(Long numApelacion) {
        this.numApelacion = numApelacion;
    }
       
    public String getTareaAreaSiguiente() {
        return tareaAreaSiguiente;
    }

    public void setTareaAreaSiguiente(String tareaAreaSiguiente) {
        this.tareaAreaSiguiente = tareaAreaSiguiente;
    }

    public String getTareaRealizada() {
        return tareaRealizada;
    }

    public void setTareaRealizada(String tareaRealizada) {
        this.tareaRealizada = tareaRealizada;
    }
}
