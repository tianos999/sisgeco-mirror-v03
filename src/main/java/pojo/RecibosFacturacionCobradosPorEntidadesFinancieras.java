/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Administrador
 */
public class RecibosFacturacionCobradosPorEntidadesFinancieras implements Serializable{

    private Long numInscripcion;
    private Date fechaPago;
    private Date fechaVencimiento;
    private Double impPago;
    private Double impMora;
    private Double impTotalPago;
    private String nombreUsuario;
    private String numOperacion;
    private Integer numAgencia;
    private Date fechaFacturacion;
    
    public RecibosFacturacionCobradosPorEntidadesFinancieras() {
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Double getImpMora() {
        return impMora;
    }

    public void setImpMora(Double impMora) {
        this.impMora = impMora;
    }

    public Double getImpPago() {
        return impPago;
    }

    public void setImpPago(Double impPago) {
        this.impPago = impPago;
    }

    public Double getImpTotalPago() {
        return impTotalPago;
    }

    public void setImpTotalPago(Double impTotalPago) {
        this.impTotalPago = impTotalPago;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public Integer getNumAgencia() {
        return numAgencia;
    }

    public void setNumAgencia(Integer numAgencia) {
        this.numAgencia = numAgencia;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNumOperacion() {
        return numOperacion;
    }

    public void setNumOperacion(String numOperacion) {
        this.numOperacion = numOperacion;
    }
    
    
}
