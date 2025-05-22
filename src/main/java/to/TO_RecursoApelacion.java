/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author edwinrogger
 */
public class TO_RecursoApelacion implements Serializable {

    private BigInteger numeroRecursoApelacion;
    private String fechaRecursoApelacion;
    private BigInteger suministro;
    private BigInteger numeroReclamo;
    private String fechaReclamo;
    private String cliente;
    private String direccion;
    private String direccion_notificar;
    private BigInteger resolucionApelada;
    private String resolucionApeladaAnioZonal;
    private String fechaHoraInicioAtencion;

    public TO_RecursoApelacion() {
    }

    public BigInteger getNumeroRecursoApelacion() {
        return numeroRecursoApelacion;
    }

    public void setNumeroRecursoApelacion(BigInteger numeroRecursoApelacion) {
        this.numeroRecursoApelacion = numeroRecursoApelacion;
    }

    public String getFechaRecursoApelacion() {
        return fechaRecursoApelacion;
    }

    public void setFechaRecursoApelacion(String fechaRecursoApelacion) {
        this.fechaRecursoApelacion = fechaRecursoApelacion;
    }
    
    public BigInteger getSuministro() {
        return suministro;
    }

    public void setSuministro(BigInteger suministro) {
        this.suministro = suministro;
    }

    public BigInteger getNumeroReclamo() {
        return numeroReclamo;
    }

    public void setNumeroReclamo(BigInteger numeroReclamo) {
        this.numeroReclamo = numeroReclamo;
    }
    
    public String getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(String fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccion_notificar() {
        return direccion_notificar;
    }

    public void setDireccion_notificar(String direccion_notificar) {
        this.direccion_notificar = direccion_notificar;
    }

    public BigInteger getResolucionApelada() {
        return resolucionApelada;
    }

    public void setResolucionApelada(BigInteger resolucionApelada) {
        this.resolucionApelada = resolucionApelada;
    }

    public String getResolucionApeladaAnioZonal() {
        return resolucionApeladaAnioZonal;
    }

    public void setResolucionApeladaAnioZonal(String resolucionApeladaAnioZonal) {
        this.resolucionApeladaAnioZonal = resolucionApeladaAnioZonal;
    }    

    public String getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(String fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
}
