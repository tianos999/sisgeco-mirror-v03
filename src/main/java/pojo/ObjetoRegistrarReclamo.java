/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import java.util.List;
import to.TO_ReciboFacturacion;

/**
 *
 * @author jacosta
 */
public class ObjetoRegistrarReclamo {

    private DatoSolicitanteReclamo datoSolicitanteReclamo;
    private List<String> relacionPruebasEntregadas;
    private List<TO_ReciboFacturacion> listaRecibosFacturacion;
    private PojoReclamo pojoReclamo;
    private TbReclamoInspeccionExterna tbReclamoInspeccionExterna;
    private TbReclamoInspeccionInterna tbReclamoInspeccionInterna;
    private TbReclamoInspeccionPersona tbReclamoInspeccionPersona;
    
    public ObjetoRegistrarReclamo() {
    }

    public DatoSolicitanteReclamo getDatoSolicitanteReclamo() {
        return datoSolicitanteReclamo;
    }

    public void setDatoSolicitanteReclamo(DatoSolicitanteReclamo datoSolicitanteReclamo) {
        this.datoSolicitanteReclamo = datoSolicitanteReclamo;
    }

    public List<String> getRelacionPruebasEntregadas() {
        return relacionPruebasEntregadas;
    }

    public void setRelacionPruebasEntregadas(List<String> relacionPruebasEntregadas) {
        this.relacionPruebasEntregadas = relacionPruebasEntregadas;
    }

    public List<TO_ReciboFacturacion> getListaRecibosFacturacion() {
        return listaRecibosFacturacion;
    }

    public void setListaRecibosFacturacion(List<TO_ReciboFacturacion> listaRecibosFacturacion) {
        this.listaRecibosFacturacion = listaRecibosFacturacion;
    }

    public PojoReclamo getPojoReclamo() {
        return pojoReclamo;
    }

    public void setPojoReclamo(PojoReclamo pojoReclamo) {
        this.pojoReclamo = pojoReclamo;
    }

    public TbReclamoInspeccionExterna getTbReclamoInspeccionExterna() {
        return tbReclamoInspeccionExterna;
    }

    public void setTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) {
        this.tbReclamoInspeccionExterna = tbReclamoInspeccionExterna;
    }

    public TbReclamoInspeccionInterna getTbReclamoInspeccionInterna() {
        return tbReclamoInspeccionInterna;
    }

    public void setTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) {
        this.tbReclamoInspeccionInterna = tbReclamoInspeccionInterna;
    }

    public TbReclamoInspeccionPersona getTbReclamoInspeccionPersona() {
        return tbReclamoInspeccionPersona;
    }

    public void setTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) {
        this.tbReclamoInspeccionPersona = tbReclamoInspeccionPersona;
    }   
}
