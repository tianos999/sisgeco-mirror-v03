/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;

/**
 *
 * @author Administrador
 */
public class TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado {
    
    private Long numInscripcion;
    private String fechaPago;
    private String fechaVencimiento;
    private String nombreUsuario;
    private String numOperacion;
    private Integer numAgencia;
    private String fechaFacturacion;
    private String motivoObservacion;
    private BigDecimal montoRecibo;
    private BigDecimal montoRedondeo;//Se usa para mostrar redondeo desde 2019 al pagar 

    public TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado() {
    }

    public String getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(String fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getMotivoObservacion() {
        return motivoObservacion;
    }

    public void setMotivoObservacion(String motivoObservacion) {
        this.motivoObservacion = motivoObservacion;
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

    public BigDecimal getMontoRecibo() {
        return montoRecibo;
    }

    public void setMontoRecibo(BigDecimal montoRecibo) {
        this.montoRecibo = montoRecibo;
    }

    public BigDecimal getMontoRedondeo() {
        return montoRedondeo;
    }

    public void setMontoRedondeo(BigDecimal montoRedondeo) {
        this.montoRedondeo = montoRedondeo;
    }
    
}
