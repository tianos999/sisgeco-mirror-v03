/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author denyl
 */
public class DatosClienteOficinaVirtual {
    
    private String idTipoClienteRegistradoOficinaVirtualT;
    private String idTipoDocumentoT;    
    private String idCliente;
    private String digitoVerificadorDni;    
    private String nombreCliente;
    private String apellidoPaterno;
    private String apellidoMaterno;        
    private String telefonoCliente; 
    private String celularCliente;
    private String whatsappCliente;
    private String emailCliente;
    private String urlImagenDocumentoIdentidad;    
    

    public String getIdTipoClienteRegistradoOficinaVirtualT() {
        return idTipoClienteRegistradoOficinaVirtualT;
    }

    public void setIdTipoClienteRegistradoOficinaVirtualT(String idTipoClienteRegistradoOficinaVirtualT) {
        this.idTipoClienteRegistradoOficinaVirtualT = idTipoClienteRegistradoOficinaVirtualT;
    }

    
    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getDigitoVerificadorDni() {
        return digitoVerificadorDni;
    }

    public void setDigitoVerificadorDni(String digitoVerificadorDni) {
        this.digitoVerificadorDni = digitoVerificadorDni;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }  
    
    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getWhatsappCliente() {
        return whatsappCliente;
    }

    public void setWhatsappCliente(String whatsappCliente) {
        this.whatsappCliente = whatsappCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getUrlImagenDocumentoIdentidad() {
        return urlImagenDocumentoIdentidad;
    }

    public void setUrlImagenDocumentoIdentidad(String urlImagenDocumentoIdentidad) {
        this.urlImagenDocumentoIdentidad = urlImagenDocumentoIdentidad;
    }

    @Override
    public String toString() {
        return "DatosClienteOficinaVirtual{" + "idTipoClienteRegistradoOficinaVirtualT=" + idTipoClienteRegistradoOficinaVirtualT + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", digitoVerificadorDni=" + digitoVerificadorDni + ", nombreCliente=" + nombreCliente + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", telefonoCliente=" + telefonoCliente + ", celularCliente=" + celularCliente + ", whatsappCliente=" + whatsappCliente + ", emailCliente=" + emailCliente + ", urlImagenDocumentoIdentidad=" + urlImagenDocumentoIdentidad + '}';
    }        
}
