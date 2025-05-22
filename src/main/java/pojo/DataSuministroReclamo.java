/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.List;
import to.TO_Cliente;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;

/**
 *
 * @author pjatoche
 */
public class DataSuministroReclamo {
    
    private TO_SuministroHeader suministroHeader;
    private TO_Cliente cliente;
    private TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro;
    private List<TO_ReciboFacturacion> listaReciboFacturacion;
    private List<TO_ObjetoTipo> listaCategorias;
    private boolean existeDiaNegociacion;
    private boolean existeDiaInspeccion;
    private String fechaHoraInicioAtencion;
    //PARA WS
    private int maximoTamanoArchivoSubirMB;
    private Long numSolicitud;
    private String emailEPS;
    private String documentosAdjuntosParaEmail;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;    

    public DataSuministroReclamo() {
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }
    
    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

//    public TO_SuministroHeader getHeader() {
//        return header;
//    }
//    
//    public void setHeader(TO_SuministroHeader header) {
//        this.header = header;
//    }
    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {    
        this.suministroHeader = suministroHeader;
    }

    public List<TO_ObjetoTipo> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<TO_ObjetoTipo> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }

    public List<TO_ReciboFacturacion> getListaReciboFacturacion() {
        return listaReciboFacturacion;
    }

    public void setListaReciboFacturacion(List<TO_ReciboFacturacion> listaReciboFacturacion) {
        this.listaReciboFacturacion = listaReciboFacturacion;
    }

    public TableBeanBinding_BuscarPredioPorNumInscripcion getPredioSuministro() {
        return predioSuministro;
    }

    public void setPredioSuministro(TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro) {
        this.predioSuministro = predioSuministro;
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

    public String getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(String fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    
}