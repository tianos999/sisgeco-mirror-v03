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
public class DatosEmpadronamientoCliente {
    
    private String idTipoClienteEmpadronadoT;
    private String idTipoDocumentoT;    
    private String idCliente;
    private String digitoVerificadorDni;    
    private String nombreCliente;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String idTipoFiliacionT;
    private String filiacionOtro;
    private String celularCliente;
    private String whatsappCliente;
    private String emailCliente;    

    public String getIdTipoClienteEmpadronadoT() {
        return idTipoClienteEmpadronadoT;
    }

    public void setIdTipoClienteEmpadronadoT(String idTipoClienteEmpadronadoT) {
        this.idTipoClienteEmpadronadoT = idTipoClienteEmpadronadoT;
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

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliacionOtro() {
        return filiacionOtro;
    }

    public void setFiliacionOtro(String filiacionOtro) {
        this.filiacionOtro = filiacionOtro;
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

    @Override
    public String toString() {
        return "DatosEmpadronamientoCliente{" + "idTipoClienteEmpadronadoT=" + idTipoClienteEmpadronadoT + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", digitoVerificadorDni=" + digitoVerificadorDni + ", nombreCliente=" + nombreCliente + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", idTipoFiliacionT=" + idTipoFiliacionT + ", filiacionOtro=" + filiacionOtro + ", celularCliente=" + celularCliente + ", whatsappCliente=" + whatsappCliente + ", emailCliente=" + emailCliente + '}';
    }
}
