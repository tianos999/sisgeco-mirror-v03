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
public class Solicitud implements Serializable {

    private String idTipoDocumentoT;
    private String codigoCliente;
    private String nombreCompleto;
    private Long numSolicitud;
    private Integer idProvincia;
    private Integer idDistrito;
    private TO_ObjetoTipo estadoAtencion;
    private String fecha;
    private Long numInscripcion;
    private String estadoSolicitud;
    private Long numSolicitudReclamo;    

    public Solicitud() {
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    public void setCodigoCliente(String codigoCliente) {
        this.codigoCliente = codigoCliente;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public TO_ObjetoTipo getEstadoAtencion() {
        return estadoAtencion;
    }

    public void setEstadoAtencion(TO_ObjetoTipo estadoAtencion) {
        this.estadoAtencion = estadoAtencion;
    }

    public void setNombreCompleto(String nombre, String apellidoPaterno, String apellidoMaterno) {
        String aP = apellidoPaterno == null || apellidoPaterno.trim().isEmpty() ? "" : " " + apellidoPaterno.trim();
        String aM = apellidoMaterno == null || apellidoMaterno.trim().isEmpty() ? "" : " " + apellidoMaterno.trim();
        this.nombreCompleto = nombre + aP + aM;
    }
    
    public void setNombreCompleto(String nombreCompleto) {        
        this.nombreCompleto = nombreCompleto;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }    

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }    

    public Long getNumSolicitudReclamo() {
        return numSolicitudReclamo;
    }

    public void setNumSolicitudReclamo(Long numSolicitudReclamo) {
        this.numSolicitudReclamo = numSolicitudReclamo;
    }        
}
