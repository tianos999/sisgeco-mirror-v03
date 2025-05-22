/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Administrador
 */
public class TO_Ticket implements Serializable{
    
    private TO_TicketCabecera toTicketCabecera;
    private List<TO_TicketDetalle> listRecibosPagados;

    public List<TO_TicketDetalle> getListRecibosPagados() {
        return listRecibosPagados;
    }

    public void setListRecibosPagados(List<TO_TicketDetalle> listRecibosPagados) {
        this.listRecibosPagados = listRecibosPagados;
    }

    public TO_TicketCabecera getToTicketCabecera() {
        return toTicketCabecera;
    }

    public void setToTicketCabecera(TO_TicketCabecera toTicketCabecera) {
        this.toTicketCabecera = toTicketCabecera;
    }
    
}
