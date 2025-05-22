/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author christian
 */
public class TO_ReciboPagado implements Serializable {

    private Long idCorrTicket;
    private String numReciboPagado;
    private boolean puedeSolicitarReapertura;
    private boolean esCorteDrastico;

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public String getNumReciboPagado() {
        return numReciboPagado;
    }

    public void setNumReciboPagado(String numReciboPagado) {
        this.numReciboPagado = numReciboPagado;
    }

    public boolean isPuedeSolicitarReapertura() {
        return puedeSolicitarReapertura;
    }

    public void setPuedeSolicitarReapertura(boolean puedeSolicitarReapertura) {
        this.puedeSolicitarReapertura = puedeSolicitarReapertura;
    }

    public boolean isEsCorteDrastico() {
        return esCorteDrastico;
    }

    public void setEsCorteDrastico(boolean esCorteDrastico) {
        this.esCorteDrastico = esCorteDrastico;
    }
    
}
