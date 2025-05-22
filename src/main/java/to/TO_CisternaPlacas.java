/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

public class TO_CisternaPlacas implements Serializable{
    
    private Long idCorrCisterna;
    private String idTipoMedioDespachoT;
    private String descTipoMedioDespachoT;
    private String numeroPlaca;
    private String tarjetaPropiedad;
    private String numCertificadoDesinfeccion;
    private String fecEmisionCert;
    private String fecCaducidadCert;
    private String numAutorizacionSanitaria;

    public TO_CisternaPlacas() {
    }
    
    public Long getIdCorrCisterna() {
        return idCorrCisterna;
    }

    public void setIdCorrCisterna(Long idCorrCisterna) {
        this.idCorrCisterna = idCorrCisterna;
    }

    public String getIdTipoMedioDespachoT() {
        return idTipoMedioDespachoT;
    }

    public void setIdTipoMedioDespachoT(String idTipoMedioDespachoT) {
        this.idTipoMedioDespachoT = idTipoMedioDespachoT;
    }

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
        this.numeroPlaca = numeroPlaca;
    }

    public String getTarjetaPropiedad() {
        return tarjetaPropiedad;
    }

    public void setTarjetaPropiedad(String tarjetaPropiedad) {
        this.tarjetaPropiedad = tarjetaPropiedad;
    }

    public String getNumCertificadoDesinfeccion() {
        return numCertificadoDesinfeccion;
    }

    public void setNumCertificadoDesinfeccion(String numCertificadoDesinfeccion) {
        this.numCertificadoDesinfeccion = numCertificadoDesinfeccion;
    }

    public String getFecEmisionCert() {
        return fecEmisionCert;
    }

    public void setFecEmisionCert(String fecEmisionCert) {
        this.fecEmisionCert = fecEmisionCert;
    }

    public String getFecCaducidadCert() {
        return fecCaducidadCert;
    }

    public void setFecCaducidadCert(String fecCaducidadCert) {
        this.fecCaducidadCert = fecCaducidadCert;
    }

    public String getNumAutorizacionSanitaria() {
        return numAutorizacionSanitaria;
    }

    public void setNumAutorizacionSanitaria(String numAutorizacionSanitaria) {
        this.numAutorizacionSanitaria = numAutorizacionSanitaria;
    }

    public String getDescTipoMedioDespachoT() {
        return descTipoMedioDespachoT;
    }

    public void setDescTipoMedioDespachoT(String descTipoMedioDespachoT) {
        this.descTipoMedioDespachoT = descTipoMedioDespachoT;
    }
    
}
