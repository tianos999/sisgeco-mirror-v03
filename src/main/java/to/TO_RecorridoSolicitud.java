/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_RecorridoSolicitud implements Serializable {

//    private TbSolicitudDatosComplementarios solicitudServicioDC;
    private TO_ObjetoTipo estadoSolicitud;
    private List<TO_TbSeguimientoSolicitud> listSeguimientoSolicitud;
    private String codigoCliente;
    private String nombreCliente;
    private String direccion;
    private String fechaSolicitud;
    private String servicios;
    private String fechaVencimientoSolicitud;
    private Integer numDiasAtendido;
    private String fechaAtencion;
    private Long numInscripcion;
    
    public TO_RecorridoSolicitud() {
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public TO_ObjetoTipo getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(TO_ObjetoTipo estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(String fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }


    public List<TO_TbSeguimientoSolicitud> getListSeguimientoSolicitud() {
        return listSeguimientoSolicitud;
    }

    public void setListSeguimientoSolicitud(List<TO_TbSeguimientoSolicitud> listSeguimientoSolicitud) {
        this.listSeguimientoSolicitud = listSeguimientoSolicitud;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getServicios() {
        return servicios;
    }

    public void setServicios(String servicios) {
        this.servicios = servicios;
    }

    public String getFechaVencimientoSolicitud() {
        return fechaVencimientoSolicitud;
    }

    public void setFechaVencimientoSolicitud(String fechaVencimientoSolicitud) {
        this.fechaVencimientoSolicitud = fechaVencimientoSolicitud;
    }

    public Integer getNumDiasAtendido() {
        return numDiasAtendido;
    }

    public void setNumDiasAtendido(Integer numDiasAtendido) {
        this.numDiasAtendido = numDiasAtendido;
    }

    public String getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(String fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
}
