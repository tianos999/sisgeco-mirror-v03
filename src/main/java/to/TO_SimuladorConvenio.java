/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import mac.recurso.SimulacionConvenio;

/**
 *
 * @author jacos
 */
public class TO_SimuladorConvenio implements Serializable{
    private Long numSuministro;
    private  BigDecimal montoInteresMoratorioCalculadoSuministro;
    private  BigDecimal montoInteresMoratorioIncluidoSuministro;
    List<SimulacionConvenio> listaSimulacionConvenio;

    public TO_SimuladorConvenio() {
    }
    
    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }
    
    public BigDecimal getMontoInteresMoratorioCalculadoSuministro() {
        return montoInteresMoratorioCalculadoSuministro;
    }

    public void setMontoInteresMoratorioCalculadoSuministro(BigDecimal montoInteresMoratorioCalculadoSuministro) {
        this.montoInteresMoratorioCalculadoSuministro = montoInteresMoratorioCalculadoSuministro;
    }

    public BigDecimal getMontoInteresMoratorioIncluidoSuministro() {
        return montoInteresMoratorioIncluidoSuministro;
    }

    public void setMontoInteresMoratorioIncluidoSuministro(BigDecimal montoInteresMoratorioIncluidoSuministro) {
        this.montoInteresMoratorioIncluidoSuministro = montoInteresMoratorioIncluidoSuministro;
    }

    public List<SimulacionConvenio> getListaSimulacionConvenio() {
        return listaSimulacionConvenio;
    }

    public void setListaSimulacionConvenio(List<SimulacionConvenio> listaSimulacionConvenio) {
        this.listaSimulacionConvenio = listaSimulacionConvenio;
    }
    
}
