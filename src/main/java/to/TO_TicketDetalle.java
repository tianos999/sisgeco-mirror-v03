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
public class TO_TicketDetalle implements Serializable{
    
    private String codigoRecibo;
    private String periodoRecibo;
    private BigDecimal importeRecibo;
    private String tipoDocumento;

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }

    public BigDecimal getImporteRecibo() {
        return importeRecibo;
    }

    public void setImporteRecibo(BigDecimal importeRecibo) {
        this.importeRecibo = importeRecibo;
    }

    public String getPeriodoRecibo() {
        return periodoRecibo;
    }

    public void setPeriodoRecibo(String periodoRecibo) {
        this.periodoRecibo = periodoRecibo;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
}
