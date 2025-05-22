/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Christian Pulache
 */
public class MontosPagosSuministro {
    
    private BigDecimal montoRecPendAnt;
//    private List<BigDecimal> lMontos;

    public BigDecimal getMontoRecPendAnt() {
        return montoRecPendAnt;
    }

    public void setMontoRecPendAnt(BigDecimal montoRecPendAnt) {
        this.montoRecPendAnt = montoRecPendAnt;
    }
    
}
