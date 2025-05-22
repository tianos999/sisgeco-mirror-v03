/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author Pk
 */
public class SolicitudServicioRecibos implements Serializable {
    
    String codigoRecibo;
    String estadoReciboRegistro;
    String estadoReciboActual;
    String fechaEmision;
    String periodo;
    String monto;
    
    public SolicitudServicioRecibos() {
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }

    public String getEstadoReciboRegistro() {
        return estadoReciboRegistro;
    }

    public void setEstadoReciboRegistro(String estadoReciboRegistro) {
        this.estadoReciboRegistro = estadoReciboRegistro;
    }

    public String getEstadoReciboActual() {
        return estadoReciboActual;
    }

    public void setEstadoReciboActual(String estadoReciboActual) {
        this.estadoReciboActual = estadoReciboActual;
    }
       
    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getMonto() {
        return monto;
    }

    public void setMonto(String monto) {
        this.monto = monto;
    }            

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }    
}
