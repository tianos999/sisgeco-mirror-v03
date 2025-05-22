/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos.modelo.registros;

import java.util.Date;

/**
 *
 * @author Administrador
 */
public class RegistroInterpretado {
    
    private Long numInscripcion;
    private Date fechaPago;
    private Double nTotalPago;

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Double getnTotalPago() {
        return nTotalPago;
    }

    public void setnTotalPago(Double nTotalPago) {
        this.nTotalPago = nTotalPago;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
}
