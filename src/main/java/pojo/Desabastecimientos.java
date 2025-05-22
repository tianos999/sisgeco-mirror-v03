/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;

/**
 *
 * @author denyl
 */
public class Desabastecimientos {
    
    private Long numInscripcion;            
    private BigDecimal porcentajeDescuento;
//    private BigDecimal porcentajeDescuentoConFormato;
    private String observacion;

    public Desabastecimientos() {
    }
    
    public Desabastecimientos(Long numInscripcion, BigDecimal porcentajeDescuento) {
        this.numInscripcion = numInscripcion;
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    public Desabastecimientos(Long numInscripcion, BigDecimal porcentajeDescuento, String observacion) {
        this.numInscripcion = numInscripcion;
        this.porcentajeDescuento = porcentajeDescuento;
//        this.porcentajeDescuentoConFormato = porcentajeDescuento.multiply(BigDecimal.valueOf(100)).setScale(2);
        this.observacion = observacion;
    }
    
    public Desabastecimientos(String observacion) {
        this.observacion = observacion;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }        

    public BigDecimal getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(BigDecimal porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
//        this.porcentajeDescuentoConFormato = porcentajeDescuento; //.multiply(BigDecimal.valueOf(100)).setScale(2);
    }

//    public BigDecimal getPorcentajeDescuentoConFormato() {
//        return porcentajeDescuentoConFormato;
//    }
//
//    public void setPorcentajeDescuentoConFormato(BigDecimal porcentajeDescuentoConFormato) {
//        this.porcentajeDescuentoConFormato = porcentajeDescuentoConFormato;
//    }
//    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
}
