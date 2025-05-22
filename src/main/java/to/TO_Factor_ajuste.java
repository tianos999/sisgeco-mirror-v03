/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacostap
 */
public class TO_Factor_ajuste implements Serializable{
    private BigDecimal factorAjusteDbo;
    private BigDecimal factorAjusteDqo;
    private BigDecimal factorAjusteSst;
    private BigDecimal factorAjusteAyg;
    private BigDecimal factorAjusteTotal;

    public TO_Factor_ajuste() {
    }

    public BigDecimal getFactorAjusteDbo() {
        return factorAjusteDbo;
    }

    public void setFactorAjusteDbo(BigDecimal factorAjusteDbo) {
        this.factorAjusteDbo = factorAjusteDbo;
    }

    public BigDecimal getFactorAjusteDqo() {
        return factorAjusteDqo;
    }

    public void setFactorAjusteDqo(BigDecimal factorAjusteDqo) {
        this.factorAjusteDqo = factorAjusteDqo;
    }

    public BigDecimal getFactorAjusteSst() {
        return factorAjusteSst;
    }

    public void setFactorAjusteSst(BigDecimal factorAjusteSst) {
        this.factorAjusteSst = factorAjusteSst;
    }

    public BigDecimal getFactorAjusteAyg() {
        return factorAjusteAyg;
    }

    public void setFactorAjusteAyg(BigDecimal factorAjusteAyg) {
        this.factorAjusteAyg = factorAjusteAyg;
    }

    public BigDecimal getFactorAjusteTotal() {
        return factorAjusteTotal;
    }

    public void setFactorAjusteTotal(BigDecimal factorAjusteTotal) {
        this.factorAjusteTotal = factorAjusteTotal;
    }
    
    
}
