/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import to.*;
import java.io.Serializable;

/**
 *
 * @author root
 */
public class TO_FichaCatastralCliente_Otass implements Serializable{
    
    private String idTipoDocT;
    private String idCliente;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String razonSocial;
    private String telefono;
    private String celular;    
    private String idTipoResponsableT;    
    private String email;    
    private Boolean flagNombresActualizados;    

    public String getIdTipoDocT() {
        return idTipoDocT;
    }

    public void setIdTipoDocT(String idTipoDocT) {
        this.idTipoDocT = idTipoDocT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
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

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getIdTipoResponsableT() {
        return idTipoResponsableT;
    }

    public void setIdTipoResponsableT(String idTipoResponsableT) {
        this.idTipoResponsableT = idTipoResponsableT;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }    

    public Boolean getFlagNombresActualizados() {
        return flagNombresActualizados;
    }

    public void setFlagNombresActualizados(Boolean flagNombresActualizados) {
        this.flagNombresActualizados = flagNombresActualizados;
    }
    
}
