/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;

/**
 *
 * @author Luis Gabriel
 */
public class TO_ConveniosPorSuministroCliente {

    private long numInscripcion;
    private String nombreCliente;
    private String direccionPredio;
    private List<TO_Convenio> listaDataConvenio;
    private boolean habilitado;
    private TO_Cliente cliente;
    private String servicios;

    public TO_ConveniosPorSuministroCliente() {
    }

    public TO_ConveniosPorSuministroCliente(long numInscripcion, String nombreCliente, String direccionPredio, List<TO_Convenio> listaDataConvenio, boolean habilitado) {
        this.numInscripcion = numInscripcion;
        this.nombreCliente = nombreCliente;
        this.direccionPredio = direccionPredio;
        this.listaDataConvenio = listaDataConvenio;
        this.habilitado = habilitado;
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

    public List<TO_Convenio> getListaDataConvenio() {
        return listaDataConvenio;
    }

    public void setListaDataConvenio(List<TO_Convenio> listaDataConvenio) {
        this.listaDataConvenio = listaDataConvenio;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

}
