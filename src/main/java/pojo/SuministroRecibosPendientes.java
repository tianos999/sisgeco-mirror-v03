/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;

/**
 *
 * @author jacostap
 */
public class SuministroRecibosPendientes implements Serializable {

    private TO_SuministroHeader suministroHeader;
    private List<TO_ReciboFacturacion> listaRecibosPendientesFacturacion;
    private List<SuministroDocumentosNegocio> listaDocumentosNegocioPendientes;
    private MontosPagosSuministro montosPagosSuministro;
    private Boolean flagPagarCualquierRecibo;
    private Long idCorrSuministroAutorizacionPagoEspecial;

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public List<TO_ReciboFacturacion> getListaRecibosPendientesFacturacion() {
        return listaRecibosPendientesFacturacion;
    }

    public void setListaRecibosPendientesFacturacion(List<TO_ReciboFacturacion> listaRecibosPendientesFacturacion) {
        this.listaRecibosPendientesFacturacion = listaRecibosPendientesFacturacion;
    }

    public List<SuministroDocumentosNegocio> getListaDocumentosNegocioPendientes() {
        return listaDocumentosNegocioPendientes;
    }

    public void setListaDocumentosNegocioPendientes(List<SuministroDocumentosNegocio> listaDocumentosNegocioPendientes) {
        this.listaDocumentosNegocioPendientes = listaDocumentosNegocioPendientes;
    }

    public MontosPagosSuministro getMontosPagosSuministro() {
        return montosPagosSuministro;
    }

    public void setMontosPagosSuministro(MontosPagosSuministro montosPagosSuministro) {
        this.montosPagosSuministro = montosPagosSuministro;
    }

    public Boolean getFlagPagarCualquierRecibo() {
        return flagPagarCualquierRecibo;
    }

    public void setFlagPagarCualquierRecibo(Boolean flagPagarCualquierRecibo) {
        this.flagPagarCualquierRecibo = flagPagarCualquierRecibo;
    }

    public Long getIdCorrSuministroAutorizacionPagoEspecial() {
        return idCorrSuministroAutorizacionPagoEspecial;
    }

    public void setIdCorrSuministroAutorizacionPagoEspecial(Long idCorrSuministroAutorizacionPagoEspecial) {
        this.idCorrSuministroAutorizacionPagoEspecial = idCorrSuministroAutorizacionPagoEspecial;
    }    
}
