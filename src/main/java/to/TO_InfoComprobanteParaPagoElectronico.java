/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import pojo.SuministroDocumentosNegocio;

/**
 *
 * @author jacostap
 */
public class TO_InfoComprobanteParaPagoElectronico implements Serializable{
    private Long idCorrSesionPagoVisa;
    private Long numSuministro;
    private String nombreTitularSuministro;
    private String direccionPredio;
    private BigDecimal deudaTotalSuministroParaPago;
    private String tokenParaPago;
    private Boolean flagFinSessionEstablecido;
    private String tokenSeguridadVisa;
    private String tokenSessionVisa;
    private String numeroDocumentoPagar;
    private List<SuministroDocumentosNegocio> listaDocumentosNegocioPendientes;

    public TO_InfoComprobanteParaPagoElectronico() {
    }

    public Long getIdCorrSesionPagoVisa() {
        return idCorrSesionPagoVisa;
    }

    public void setIdCorrSesionPagoVisa(Long idCorrSesionPagoVisa) {
        this.idCorrSesionPagoVisa = idCorrSesionPagoVisa;
    }

    public Long getNumSuministro() {
        return numSuministro;
    }

    public void setNumSuministro(Long numSuministro) {
        this.numSuministro = numSuministro;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public BigDecimal getDeudaTotalSuministroParaPago() {
        return deudaTotalSuministroParaPago;
    }

    public void setDeudaTotalSuministroParaPago(BigDecimal deudaTotalSuministroParaPago) {
        this.deudaTotalSuministroParaPago = deudaTotalSuministroParaPago;
    }

    public String getTokenParaPago() {
        return tokenParaPago;
    }

    public void setTokenParaPago(String tokenParaPago) {
        this.tokenParaPago = tokenParaPago;
    }

    public Boolean getFlagFinSessionEstablecido() {
        return flagFinSessionEstablecido;
    }

    public void setFlagFinSessionEstablecido(Boolean flagFinSessionEstablecido) {
        this.flagFinSessionEstablecido = flagFinSessionEstablecido;
    }

    public String getTokenSeguridadVisa() {
        return tokenSeguridadVisa;
    }

    public void setTokenSeguridadVisa(String tokenSeguridadVisa) {
        this.tokenSeguridadVisa = tokenSeguridadVisa;
    }

    public String getTokenSessionVisa() {
        return tokenSessionVisa;
    }

    public void setTokenSessionVisa(String tokenSessionVisa) {
        this.tokenSessionVisa = tokenSessionVisa;
    }

    public List<SuministroDocumentosNegocio> getListaDocumentosNegocioPendientes() {
        return listaDocumentosNegocioPendientes;
    }

    public void setListaDocumentosNegocioPendientes(List<SuministroDocumentosNegocio> listaDocumentosNegocioPendientes) {
        this.listaDocumentosNegocioPendientes = listaDocumentosNegocioPendientes;
    }

    public String getNumeroDocumentoPagar() {
        return numeroDocumentoPagar;
    }

    public void setNumeroDocumentoPagar(String numeroDocumentoPagar) {
        this.numeroDocumentoPagar = numeroDocumentoPagar;
    }
}
