/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import to.TO_ObjetoTipo;

/**
 *
 * @author pablojesus
 */
public class SolicitudAtencion implements Serializable {

    private String nombreCliente;
    private String codCatastral;
    private String direccion;
    private String servSolicitado;
    private Long numSolicitud;
    private String descripcionEstablecimiento;
    private TO_ObjetoTipo estadoSolicitud;
    private String idAreaActualT;

    public SolicitudAtencion() {
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getServSolicitado() {
        return servSolicitado;
    }

    public void setServSolicitado(String servSolicitado) {
        this.servSolicitado = servSolicitado;
    }

    public String getDescripcionEstablecimiento() {
        return descripcionEstablecimiento;
    }

    public void setDescripcionEstablecimiento(String descripcionEstablecimiento) {
        this.descripcionEstablecimiento = descripcionEstablecimiento;
    }

    public TO_ObjetoTipo getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(TO_ObjetoTipo estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getIdAreaActualT() {
        return idAreaActualT;
    }

    public void setIdAreaActualT(String idAreaActualT) {
        this.idAreaActualT = idAreaActualT;
    }    
}
