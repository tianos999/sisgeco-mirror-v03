/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author cpulachev8
 */
public class CabeceraArchivoBanco implements Serializable {

    private Long cantRegistros;
    private BigDecimal totalPlanilla;

    public CabeceraArchivoBanco() {
    }

    public BigDecimal getTotalPlanilla() {
        return totalPlanilla;
    }

    public void setTotalPlanilla(BigDecimal totalPlanilla) {
        this.totalPlanilla = totalPlanilla;
    }

    public Long getCantRegistros() {
        return cantRegistros;
    }

    public void setCantRegistros(Long cantRegistros) {
        this.cantRegistros = cantRegistros;
    }

}
