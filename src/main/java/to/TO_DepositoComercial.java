/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;

/**
 *
 * @author cmop
 */
public class TO_DepositoComercial {

    private TO_TicketDeposito deposito;
    private List<TO_DepositoComercialDetalle> detalle;

    public TO_DepositoComercial() {
    }

    public TO_DepositoComercial(TO_TicketDeposito deposito, List<TO_DepositoComercialDetalle> detalle) {
        this.deposito = deposito;
        this.detalle = detalle;
    }

}
