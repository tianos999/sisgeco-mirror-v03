/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pjatoche
 */
public class TO_SeguimientoReclamo implements Serializable {

    private List<TO_RecorridoReclamo> lista;
    private long numDocReclamo;
    private String fecha;
    private String idCliente;
    private String cliente;
    private String direccion;
    private String tipoProblema; 
    private String plazoMaxAtencion; 
    private Integer numDiasTransc;
    private String desEstadoReclamo;
    private TO_ObjetoTipo tipoDocReclamo;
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

    public List<TO_RecorridoReclamo> getLista() {
        return lista;
    }

    public void setLista(List<TO_RecorridoReclamo> lista) {
        this.lista = lista;
    }

    public TO_ObjetoTipo getTipoDocReclamo() {
        return tipoDocReclamo;
    }

    public void setTipoDocReclamo(TO_ObjetoTipo tipoDocReclamo) {
        this.tipoDocReclamo = tipoDocReclamo;
    }

    public long getNumDocReclamo() {
        return numDocReclamo;
    }

    public void setNumDocReclamo(long numDocReclamo) {
        this.numDocReclamo = numDocReclamo;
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

    public String getDesEstadoReclamo() {
        return desEstadoReclamo;
    }

    public void setDesEstadoReclamo(String desEstadoReclamo) {
        this.desEstadoReclamo = desEstadoReclamo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
        
}
