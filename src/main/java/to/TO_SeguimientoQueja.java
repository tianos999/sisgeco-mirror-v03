/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author Eyler Cruz
 */
public class TO_SeguimientoQueja implements Serializable {

    private List<TO_RecorridoQueja> lista;
    private long numDocQueja;
    private String fecha;
    private String idCliente;
    private String cliente;
    private String direccion;
    private String tipoProblema; 
    private String plazoMaxAtencion; 
    private Integer numDiasTransc;
    private String desEstadoQueja;
    private TO_ObjetoTipo tipoDocQueja;
    private Long numInscripcion;

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public List<TO_RecorridoQueja> getLista() {
        return lista;
    }

    public void setLista(List<TO_RecorridoQueja> lista) {
        this.lista = lista;
    }
    
    public TO_ObjetoTipo getTipoDocQueja() {
        return tipoDocQueja;
    }

    public void setTipoDocQueja(TO_ObjetoTipo tipoDocQueja) {
        this.tipoDocQueja = tipoDocQueja;
    }

    public long getNumDocQueja() {
        return numDocQueja;
    }

    public void setNumDocQueja(long numDocQueja) {
        this.numDocQueja = numDocQueja;
    }

    public String getPlazoMaxAtencion() {
        return plazoMaxAtencion;
    }

    public void setPlazoMaxAtencion(String plazoMaxAtencion) {
        this.plazoMaxAtencion = plazoMaxAtencion;
    }

    public String getTipoProblema() {
        return tipoProblema;
    }

    public void setTipoProblema(String tipoProblema) {
        this.tipoProblema = tipoProblema;
    }

    public Integer getNumDiasTransc() {
        return numDiasTransc;
    }

    public void setNumDiasTransc(Integer numDiasTransc) {
        this.numDiasTransc = numDiasTransc;
    }

    public String getDesEstadoQueja() {
        return desEstadoQueja;
    }

    public void setDesEstadoQueja(String desEstadoQueja) {
        this.desEstadoQueja = desEstadoQueja;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
        
}
