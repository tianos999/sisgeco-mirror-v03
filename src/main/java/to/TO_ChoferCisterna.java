/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;


public class TO_ChoferCisterna implements  Serializable{
    
    private String idTipoDocumentoT;
    private String idChofer;
    private String nombreChofer;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefonoChofer;
    private String numLicencia;
    private String direccionChofer;
    private String descTipoDocumentoT;

    public TO_ChoferCisterna() {
    }
    
    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdChofer() {
        return idChofer;
    }

    public void setIdChofer(String idChofer) {
        this.idChofer = idChofer;
    }

    public String getNombreChofer() {
        return nombreChofer;
    }

    public void setNombreChofer(String nombreChofer) {
        this.nombreChofer = nombreChofer;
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

    public String getTelefonoChofer() {
        return telefonoChofer;
    }

    public void setTelefonoChofer(String telefonoChofer) {
        this.telefonoChofer = telefonoChofer;
    }

    public String getNumLicencia() {
        return numLicencia;
    }

    public void setNumLicencia(String numLicencia) {
        this.numLicencia = numLicencia;
    }

    public String getDireccionChofer() {
        return direccionChofer;
    }

    public void setDireccionChofer(String direccionChofer) {
        this.direccionChofer = direccionChofer;
    }

    public String getDescTipoDocumentoT() {
        return descTipoDocumentoT;
    }

    public void setDescTipoDocumentoT(String descTipoDocumentoT) {
        this.descTipoDocumentoT = descTipoDocumentoT;
    }
    
}
