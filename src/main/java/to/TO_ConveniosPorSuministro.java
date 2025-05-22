/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_ConveniosPorSuministro {

    private long numInscripcion;
    private String nombreCliente;
    private String dniCliente;
    private TO_ObjetoTipo tipoDocumento;
    private String direccionPredio;
    private List<TO_Convenio> listaDataConvenio;
    private boolean habilitado;

    public TO_ConveniosPorSuministro() {
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getDniCliente() {
        return dniCliente;
    }

    public void setDniCliente(String dniCliente) {
        this.dniCliente = dniCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public void setListaDataConvenio(List<TO_Convenio> listaDataConvenio) {
        this.listaDataConvenio = listaDataConvenio;
    }

    public List<TO_Convenio> getListaDataConvenio() {
        return listaDataConvenio;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public TO_ObjetoTipo getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TO_ObjetoTipo tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
}
