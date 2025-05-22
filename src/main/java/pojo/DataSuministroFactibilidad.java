/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.helper.Parametro;
import java.util.List;
import to.TO_Cliente;
import to.TO_Direccion;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class DataSuministroFactibilidad {

    private boolean faltaAgua;
    private boolean faltaDesague;
    private Parametro faltante;
    private TO_Direccion direccionPredio;
    private TO_Direccion direccionTitular;
    private TO_Cliente cliente;
    private int idTipoServicioContenido;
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
    private Double costoFactibilidadAgua;
    private Double costoFactibilidadDesague;

    public void setFaltante(Parametro faltante) {
        this.faltante = faltante;
    }

    public Parametro getFaltante() {
        return faltante;
    }

    public void setDireccionPredio(TO_Direccion direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public void setDireccionTitular(TO_Direccion direccionTitular) {
        this.direccionTitular = direccionTitular;
    }   

    public TO_Direccion getDireccionPredio() {
        return direccionPredio;
    }
    
    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }    
    
    public TO_Direccion getDireccionTitular() {
        return direccionTitular;
    }
    /*
    public TO_Cliente getTitular() {
        return titular;
    }
    
    public void setTitular(TO_Cliente titular) {
        this.titular = titular;
    }
    */
    
    public boolean isFaltaAgua() {
        return faltaAgua;
    }

    public boolean isFaltaDesague() {
        return faltaDesague;
    }

    public void setFaltaAgua(boolean faltaAgua) {
        this.faltaAgua = faltaAgua;
    }

    public void setFaltaDesague(boolean faltaDesague) {
        this.faltaDesague = faltaDesague;
    }

    public void setIdTipoServicioContenido(int idTipoServicioContenido) {
        this.idTipoServicioContenido = idTipoServicioContenido;
    }

    public int getIdTipoServicioContenido() {
        return idTipoServicioContenido;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public long getNumInscripcion() {
        return numInscripcion;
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

    public Double getCostoFactibilidadAgua() {
        return costoFactibilidadAgua;
    }

    public void setCostoFactibilidadAgua(Double costoFactibilidadAgua) {
        this.costoFactibilidadAgua = costoFactibilidadAgua;
    }

    public Double getCostoFactibilidadDesague() {
        return costoFactibilidadDesague;
    }

    public void setCostoFactibilidadDesague(Double costoFactibilidadDesague) {
        this.costoFactibilidadDesague = costoFactibilidadDesague;
    }    
}