/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Administrador
 */
public class TO_PagoReciboEntidadFinanciera implements Serializable{

    private Long numInscripcion;
    private Long idCorrRecFac;
    private String fechaPago;
    private Boolean flagPago;
    private Integer idTipoDocumentoPagado;
    private BigDecimal monto;
    private BigDecimal montoRedondeo;
    
    public TO_PagoReciboEntidadFinanciera() {
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Long getIdCorrRecFac() {
        return idCorrRecFac;
    }

    public void setIdCorrRecFac(Long idCorrRecFac) {
        this.idCorrRecFac = idCorrRecFac;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Boolean getFlagPago() {
        return flagPago;
    }

    public void setFlagPago(Boolean flagPago) {
        this.flagPago = flagPago;
    }

    public Integer getIdTipoDocumentoPagado() {
        return idTipoDocumentoPagado;
    }

    public void setIdTipoDocumentoPagado(Integer idTipoDocumentoPagado) {
        this.idTipoDocumentoPagado = idTipoDocumentoPagado;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public BigDecimal getMontoRedondeo() {
        return montoRedondeo;
    }

    public void setMontoRedondeo(BigDecimal montoRedondeo) {
        this.montoRedondeo = montoRedondeo;
    }
    
}
