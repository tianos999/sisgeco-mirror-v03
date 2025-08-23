package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author root
 */
public class TO_ComprobanteElectronico implements Serializable{
    
    private Long idCorrComprobante;
    private String idTipoComprobanteT;
    private String descTipoComprobanteT;
    private String nroComprobante;
    private String fechaEmision;
    private BigDecimal totalPendiente;    

    public Long getIdCorrComprobante() {
        return idCorrComprobante;
    }

    public void setIdCorrComprobante(Long idCorrComprobante) {
        this.idCorrComprobante = idCorrComprobante;
    }

    public String getIdTipoComprobanteT() {
        return idTipoComprobanteT;
    }

    public void setIdTipoComprobanteT(String idTipoComprobanteT) {
        this.idTipoComprobanteT = idTipoComprobanteT;
    }

    public String getDescTipoComprobanteT() {
        return descTipoComprobanteT;
    }

    public void setDescTipoComprobanteT(String descTipoComprobanteT) {
        this.descTipoComprobanteT = descTipoComprobanteT;
    }

    public String getNroComprobante() {
        return nroComprobante;
    }

    public void setNroComprobante(String nroComprobante) {
        this.nroComprobante = nroComprobante;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public BigDecimal getTotalPendiente() {
        return totalPendiente;
    }

    public void setTotalPendiente(BigDecimal totalPendiente) {
        this.totalPendiente = totalPendiente;
    }
    
}
