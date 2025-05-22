/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import to.TO_Cliente;
import to.TO_SuministroHeader;

/**
 *
 * @author PK 
 */
public class DataSuministroClienteOficinaVirtual {

    private TO_SuministroHeader suministroHeader;
    private TO_Cliente cliente;
    private String contrasena;
    private String emailEPS;
    private String flagVerificacionDNI;  
    private String flagVerificacionDigitoVerificadorDNI;
    private int maximoTamanoArchivoSubirMB;    
    private String urlImagenDocumentoIdentidad;

    public DataSuministroClienteOficinaVirtual() {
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

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {    
        this.suministroHeader = suministroHeader;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
    
    public String getEmailEPS() {
        return emailEPS;
    }

    public void setEmailEPS(String emailEPS) {
        this.emailEPS = emailEPS;
    }

    public String getFlagVerificacionDNI() {
        return flagVerificacionDNI;
    }

    public void setFlagVerificacionDNI(String flagVerificacionDNI) {
        this.flagVerificacionDNI = flagVerificacionDNI;
    }

    public String getFlagVerificacionDigitoVerificadorDNI() {
        return flagVerificacionDigitoVerificadorDNI;
    }

    public void setFlagVerificacionDigitoVerificadorDNI(String flagVerificacionDigitoVerificadorDNI) {
        this.flagVerificacionDigitoVerificadorDNI = flagVerificacionDigitoVerificadorDNI;
    }   

    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    } 

    public String getUrlImagenDocumentoIdentidad() {
        return urlImagenDocumentoIdentidad;
    }

    public void setUrlImagenDocumentoIdentidad(String urlImagenDocumentoIdentidad) {
        this.urlImagenDocumentoIdentidad = urlImagenDocumentoIdentidad;
    }
}