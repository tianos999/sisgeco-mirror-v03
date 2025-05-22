/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class DatoSolicitanteDeclaraciones implements Serializable{

        
    private String idCliente;
    private String idTipoDocumentoT;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCliente;
    private String emailCliente;
    private String telefonoCliente;
    private String celularCliente;
    private String idTipoFiliacion;
    private String especifiqueOther;
    private String motivo;
    private String idTipoCalidad;
    private String especifiqueOtherTipoCalidad;
    private Boolean flagCateDomI;
    private Boolean flagCateDomII;
    private Boolean flagCateCome;
    private Boolean flagCateEsta;
    private Boolean flagCateIndr;
    private Boolean flagCateSoci;
    
    public DatoSolicitanteDeclaraciones() {
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getEspecifiqueOther() {
        return especifiqueOther;
    }

    public void setEspecifiqueOther(String especifiqueOther) {
        this.especifiqueOther = especifiqueOther;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdTipoFiliacion() {
        return idTipoFiliacion;
    }

    public void setIdTipoFiliacion(String idTipoFiliacion) {
        this.idTipoFiliacion = idTipoFiliacion;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }
    
    public String getNombreCompleto() {        
        String aP = this.apellidoPaterno == null || this.apellidoPaterno.trim().isEmpty() ? "" : " " + this.apellidoPaterno.trim();
        String aM = this.apellidoMaterno == null || this.apellidoMaterno.trim().isEmpty() ? "" : " " + this.apellidoMaterno.trim();
        return this.nombreCliente + aP + aM;
    }

    public String getEspecifiqueOtherTipoCalidad() {
        return especifiqueOtherTipoCalidad;
    }

    public void setEspecifiqueOtherTipoCalidad(String especifiqueOtherTipoCalidad) {
        this.especifiqueOtherTipoCalidad = especifiqueOtherTipoCalidad;
    }

    public Boolean getFlagCateCome() {
        return flagCateCome;
    }

    public void setFlagCateCome(Boolean flagCateCome) {
        this.flagCateCome = flagCateCome;
    }

    public Boolean getFlagCateDomI() {
        return flagCateDomI;
    }

    public void setFlagCateDomI(Boolean flagCateDomI) {
        this.flagCateDomI = flagCateDomI;
    }

    public Boolean getFlagCateDomII() {
        return flagCateDomII;
    }

    public void setFlagCateDomII(Boolean flagCateDomII) {
        this.flagCateDomII = flagCateDomII;
    }

    public Boolean getFlagCateEsta() {
        return flagCateEsta;
    }

    public void setFlagCateEsta(Boolean flagCateEsta) {
        this.flagCateEsta = flagCateEsta;
    }

    public Boolean getFlagCateIndr() {
        return flagCateIndr;
    }

    public void setFlagCateIndr(Boolean flagCateIndr) {
        this.flagCateIndr = flagCateIndr;
    }

    public Boolean getFlagCateSoci() {
        return flagCateSoci;
    }

    public void setFlagCateSoci(Boolean flagCateSoci) {
        this.flagCateSoci = flagCateSoci;
    }
    
    public String getIdTipoCalidad() {
        return idTipoCalidad;
    }

    public void setIdTipoCalidad(String idTipoCalidad) {
        this.idTipoCalidad = idTipoCalidad;
    }   

    @Override
    public String toString() {
        return "DatoSolicitanteDeclaraciones{" + "idCliente=" + idCliente + ", idTipoDocumentoT=" + idTipoDocumentoT + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", nombreCliente=" + nombreCliente + ", emailCliente=" + emailCliente + ", telefonoCliente=" + telefonoCliente + ", celularCliente=" + celularCliente + ", idTipoFiliacion=" + idTipoFiliacion + ", especifiqueOther=" + especifiqueOther + ", motivo=" + motivo + ", idTipoCalidad=" + idTipoCalidad + ", especifiqueOtherTipoCalidad=" + especifiqueOtherTipoCalidad + ", flagCateDomI=" + flagCateDomI + ", flagCateDomII=" + flagCateDomII + ", flagCateCome=" + flagCateCome + ", flagCateEsta=" + flagCateEsta + ", flagCateIndr=" + flagCateIndr + ", flagCateSoci=" + flagCateSoci + '}';
    }    
}
