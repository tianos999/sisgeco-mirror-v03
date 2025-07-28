/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import pojo.entity.TableBeanBinding_DetalleReciboParaPago;

/**
 *
 * @author jacostap
 */
public class TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro implements Serializable{
    private Long numSuministro;
    private String nombreTitularSuministro;
    private String direccionPredio;
    private BigDecimal montoDeudaSuministroParaPago;
    private List<TableBeanBinding_DetalleReciboParaPago> listaDetalleReciboParaPago;

    public TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro() {
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public BigDecimal getMontoDeudaSuministroParaPago() {
        return montoDeudaSuministroParaPago;
    }

    public void setMontoDeudaSuministroParaPago(BigDecimal montoDeudaSuministroParaPago) {
        this.montoDeudaSuministroParaPago = montoDeudaSuministroParaPago;
    }

    public List<TableBeanBinding_DetalleReciboParaPago> getListaDetalleReciboParaPago() {
        return listaDetalleReciboParaPago;
    }

    public void setListaDetalleReciboParaPago(List<TableBeanBinding_DetalleReciboParaPago> listaDetalleReciboParaPago) {
        this.listaDetalleReciboParaPago = listaDetalleReciboParaPago;
    }
}
