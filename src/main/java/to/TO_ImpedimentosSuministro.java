/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;

/**
 *
 * @author jacostap
 */
public class TO_ImpedimentosSuministro {
    private long numInscripcion;
    private String nombreCliente;
    private String direccionPredio;
    private List<TableBeanBinding_ImpedimentosPermanentesSuministro> listaImpedimentosPermanentes;
    private boolean habilitado;

    public TO_ImpedimentosSuministro() {
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentes() {
        return listaImpedimentosPermanentes;
    }

    public void setListaImpedimentosPermanentes(List<TableBeanBinding_ImpedimentosPermanentesSuministro> listaImpedimentosPermanentes) {
        this.listaImpedimentosPermanentes = listaImpedimentosPermanentes;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }
}
