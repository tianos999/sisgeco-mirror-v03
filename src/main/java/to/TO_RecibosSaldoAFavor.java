/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author cesar
 */
public class TO_RecibosSaldoAFavor implements Serializable{

    private Long numInscripcion;
    private Long corrRecFac;
    private BigDecimal saldoPendiente;
    private BigDecimal montoRecibo;

    public TO_RecibosSaldoAFavor() {
    }

    public TO_RecibosSaldoAFavor(Long numInscripcion, Long corrRecFac, BigDecimal saldoPendiente, BigDecimal montoRecibo) {
        this.numInscripcion = numInscripcion;
        this.corrRecFac = corrRecFac;
        this.saldoPendiente = saldoPendiente;
        this.montoRecibo = montoRecibo;
    }

    public Long getCorrRecFac() {
        return corrRecFac;
    }

    public void setCorrRecFac(Long corrRecFac) {
        this.corrRecFac = corrRecFac;
    }

    public BigDecimal getMontoRecibo() {
        return montoRecibo;
    }

    public void setMontoRecibo(BigDecimal montoRecibo) {
        this.montoRecibo = montoRecibo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(BigDecimal saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }
}
