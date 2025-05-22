/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_Cliente;
import to.TO_Direccion;
import to.TO_SuministroHeader;

/**
 *
 * @author jacos
 */
public class DataSolicitudServicioWeb implements Serializable{
    private TO_Direccion direccionPredio;
    private TO_Direccion direccionTitular;
    private TO_Cliente cliente;
    private long numInscripcion;
    private String descripcionEstablecimientoCliente;
    private int idCategoria;       
    //PARA WS    
    private int maximoTamanoArchivoSubirMB;
    private Long numSolicitud;
    private String emailEPS;
    private String documentosAdjuntosParaEmail;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
    private TO_SuministroHeader suministroHeader;    
    private String mensaje;

    public TO_Direccion getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(TO_Direccion direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public TO_Direccion getDireccionTitular() {
        return direccionTitular;
    }

    public void setDireccionTitular(TO_Direccion direccionTitular) {
        this.direccionTitular = direccionTitular;
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescripcionEstablecimientoCliente() {
        return descripcionEstablecimientoCliente;
    }

    public void setDescripcionEstablecimientoCliente(String descripcionEstablecimientoCliente) {
        this.descripcionEstablecimientoCliente = descripcionEstablecimientoCliente;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getEmailEPS() {
        return emailEPS;
    }

    public void setEmailEPS(String emailEPS) {
        this.emailEPS = emailEPS;
    }

    public String getDocumentosAdjuntosParaEmail() {
        return documentosAdjuntosParaEmail;
    }

    public void setDocumentosAdjuntosParaEmail(String documentosAdjuntosParaEmail) {
        this.documentosAdjuntosParaEmail = documentosAdjuntosParaEmail;
    }

    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    
}
