/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import to.TO_Negociacion;
import comercial.entity.TbNegociacion;
import comercial.entity.TbReclamosResoluciones;
import java.util.List;
import to.TO_ReciboFacturacionParaNegociacion;
import to.TO_Reclamo;
import to.TO_ReclamosResoluciones;

/**
 *
 * @author jacosta
 */
public class ObjetoNegociacion {

    private Long numReclamo;
    private Long numRecursoReconsideracion;
    private TO_Negociacion toNegociacion;
    private TO_ReclamosResoluciones toReclamosResoluciones;        
    private String mensajeRegistroNegociacion;     
    //Datos necesarios para mostrar en "Autorizar edición negociacion"
    private TO_Reclamo toReclamo;
    private NegociacionEdicionAutorizada negociacionEdicionAutorizada;
    private Integer idTipoOperacionNegociacion;    
    private List<TO_ReciboFacturacionParaNegociacion> listaRecibosFacturacionNegociacion;
        
    public ObjetoNegociacion() {
    }

    public TO_Negociacion getToNegociacion() {
        return toNegociacion;
    }

    public void setToNegociacion(TO_Negociacion toNegociacion) {
        this.toNegociacion = toNegociacion;
    }

    public TO_ReclamosResoluciones getToReclamosResoluciones() {
        return toReclamosResoluciones;
    }

    public void setToReclamosResoluciones(TO_ReclamosResoluciones toReclamosResoluciones) {
        this.toReclamosResoluciones = toReclamosResoluciones;
    }

    public List<TO_ReciboFacturacionParaNegociacion> getListaRecibosFacturacionNegociacion() {
        return listaRecibosFacturacionNegociacion;
    }

    public void setListaRecibosFacturacionNegociacion(List<TO_ReciboFacturacionParaNegociacion> listaRecibosFacturacionNegociacion) {
        this.listaRecibosFacturacionNegociacion = listaRecibosFacturacionNegociacion;
    }

    public Long getNumReclamo() {
        return numReclamo;
    }

    public void setNumReclamo(Long numReclamo) {
        this.numReclamo = numReclamo;
    }

    public Long getNumRecursoReconsideracion() {
        return numRecursoReconsideracion;
    }

    public void setNumRecursoReconsideracion(Long numRecursoReconsideracion) {
        this.numRecursoReconsideracion = numRecursoReconsideracion;
    }

    public String getMensajeRegistroNegociacion() {
        return mensajeRegistroNegociacion;
    }

    public void setMensajeRegistroNegociacion(String mensajeRegistroNegociacion) {
        this.mensajeRegistroNegociacion = mensajeRegistroNegociacion;
    }

    public TO_Reclamo getToReclamo() {
        return toReclamo;
    }

    public void setToReclamo(TO_Reclamo toReclamo) {
        this.toReclamo = toReclamo;
    }

    public NegociacionEdicionAutorizada getNegociacionEdicionAutorizada() {
        return negociacionEdicionAutorizada;
    }

    public void setNegociacionEdicionAutorizada(NegociacionEdicionAutorizada negociacionEdicionAutorizada) {
        this.negociacionEdicionAutorizada = negociacionEdicionAutorizada;
    }

    public Integer getIdTipoOperacionNegociacion() {
        return idTipoOperacionNegociacion;
    }

    public void setIdTipoOperacionNegociacion(Integer idTipoOperacionNegociacion) {
        this.idTipoOperacionNegociacion = idTipoOperacionNegociacion;
    }    
}
