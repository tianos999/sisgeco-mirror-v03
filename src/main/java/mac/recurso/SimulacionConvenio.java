/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.math.BigDecimal;

/**
 *
 * @author Luis Gabriel
 */
public class SimulacionConvenio {
    private String id;
    private String num_cuota;
    private String periodo;
    private BigDecimal capital;
    private BigDecimal intereses;
    private BigDecimal total_cuota;
    private BigDecimal moraCalculada;
    private BigDecimal moraIncluida;
    
    public SimulacionConvenio() {
    }

    public SimulacionConvenio(String id, String num_cuota, String periodo, BigDecimal capital, BigDecimal intereses, BigDecimal total_cuota) {
        this.id = id;
        this.num_cuota = num_cuota;
        this.periodo = periodo;
        this.capital = capital;
        this.intereses = intereses;
        this.total_cuota = total_cuota;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNum_cuota() {
        return num_cuota;
    }

    public void setNum_cuota(String num_cuota) {
        this.num_cuota = num_cuota;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public BigDecimal getCapital() {
        return capital;
    }

    public void setCapital(BigDecimal capital) {
        this.capital = capital;
    }

    public BigDecimal getIntereses() {
        return intereses;
    }

    public void setIntereses(BigDecimal intereses) {
        this.intereses = intereses;
    }

    public BigDecimal getTotal_cuota() {
        return total_cuota;
    }

    public void setTotal_cuota(BigDecimal total_cuota) {
        this.total_cuota = total_cuota;
    }

    public BigDecimal getMoraCalculada() {
        return moraCalculada;
    }

    public void setMoraCalculada(BigDecimal moraCalculada) {
        this.moraCalculada = moraCalculada;
    }

    public BigDecimal getMoraIncluida() {
        return moraIncluida;
    }

    public void setMoraIncluida(BigDecimal moraIncluida) {
        this.moraIncluida = moraIncluida;
    }
    
}
