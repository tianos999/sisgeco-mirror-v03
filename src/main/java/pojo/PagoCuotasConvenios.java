/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author pjatoche
 */
public class PagoCuotasConvenios implements Serializable {

    //del recibo de facturacion
    private List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos;
    private List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenio;
    //de la nota de pago
    private List<TbNotaDetalleCargos> listTbNotaDetalleCargos;
    private List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenio;
    //del convenio
    private List<TbConvenio> listTbConvenio;
    private List<TbConvenioCuotas> listTbConvenioCuotas;
    private List<TbConvenioRecibos> listTbConvenioRecibos;
    private List<TbConvenioRecibosCargos> listTbConvenioRecibosCargos;
    //de los recibos asociados al convenio
    private List<TbReciboFacturacion> listTbReciboFacturacionEnConvenio;
    private List<TbReciboColateral> listTbReciboColateralEnConvenio;
    private List<TbNota> listTbNotaEnConvenio;
    private List<TbNotaCobranza> listTbNotaCobranzaEnConvenio;
    private Long idCorrTicket;

    public PagoCuotasConvenios() {
        listTbConvenio = Collections.synchronizedList(new ArrayList<TbConvenio>(0));
        listTbReciboFacturacionCargos = Collections.synchronizedList(new ArrayList<TbReciboFacturacionCargos>(0));
        listTbReciboFacturacionCargos_Convenio = Collections.synchronizedList(new ArrayList<TbReciboFacturacionCargos>(0));
        listTbNotaDetalleCargos = Collections.synchronizedList(new ArrayList<TbNotaDetalleCargos>(0));
        listTbNotaDetalleCargos_Convenio = Collections.synchronizedList(new ArrayList<TbNotaDetalleCargos>(0));
        listTbConvenioCuotas = Collections.synchronizedList(new ArrayList<TbConvenioCuotas>(0));
        listTbConvenioRecibos = Collections.synchronizedList(new ArrayList<TbConvenioRecibos>(0));
        listTbConvenioRecibosCargos = Collections.synchronizedList(new ArrayList<TbConvenioRecibosCargos>(0));
        listTbReciboFacturacionEnConvenio = Collections.synchronizedList(new ArrayList<TbReciboFacturacion>(0));
        listTbReciboColateralEnConvenio = Collections.synchronizedList(new ArrayList<TbReciboColateral>(0));
        listTbNotaEnConvenio = Collections.synchronizedList(new ArrayList<TbNota>(0));
        listTbNotaCobranzaEnConvenio = Collections.synchronizedList(new ArrayList<TbNotaCobranza>(0));
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void addPagoCuotasConvenios(PagoCuotasConvenios pcc) {
        this.listTbConvenio.addAll(pcc.listTbConvenio);
        this.listTbReciboFacturacionCargos.addAll(pcc.listTbReciboFacturacionCargos);
//        this.listTbReciboFacturacionCargos_Convenio.addAll(pcc.listTbReciboFacturacionCargos_Convenio);
        this.listTbNotaDetalleCargos.addAll(pcc.listTbNotaDetalleCargos);
//        this.listTbNotaDetalleCargos_Convenio.addAll(pcc.listTbNotaDetalleCargos_Convenio);
        this.listTbConvenioCuotas.addAll(pcc.listTbConvenioCuotas);
        this.listTbConvenioRecibos.addAll(pcc.listTbConvenioRecibos);
        this.listTbConvenioRecibosCargos.addAll(pcc.listTbConvenioRecibosCargos);
        this.listTbReciboFacturacionEnConvenio.addAll(pcc.listTbReciboFacturacionEnConvenio);
        this.listTbReciboColateralEnConvenio.addAll(pcc.listTbReciboColateralEnConvenio);
        this.listTbNotaEnConvenio.addAll(pcc.listTbNotaEnConvenio);
    }

    public List<TbConvenio> getListTbConvenio() {
        return listTbConvenio;
    }

    public void setListTbConvenio(List<TbConvenio> listTbConvenio) {
        this.listTbConvenio = listTbConvenio;
    }

    public List<TbConvenioCuotas> getListTbConvenioCuotas() {
        return listTbConvenioCuotas;
    }

    public void setListTbConvenioCuotas(List<TbConvenioCuotas> listTbConvenioCuotas) {
        this.listTbConvenioCuotas = listTbConvenioCuotas;
    }

    public List<TbConvenioRecibos> getListTbConvenioRecibos() {
        return listTbConvenioRecibos;
    }

    public void setListTbConvenioRecibos(List<TbConvenioRecibos> listTbConvenioRecibos) {
        this.listTbConvenioRecibos = listTbConvenioRecibos;
    }

    public List<TbConvenioRecibosCargos> getListTbConvenioRecibosCargos() {
        return listTbConvenioRecibosCargos;
    }

    public void setListTbConvenioRecibosCargos(List<TbConvenioRecibosCargos> listTbConvenioRecibosCargos) {
        this.listTbConvenioRecibosCargos = listTbConvenioRecibosCargos;
    }

    public List<TbReciboFacturacionCargos> getListTbReciboFacturacionCargos() {
        return listTbReciboFacturacionCargos;
    }

    public void setListTbReciboFacturacionCargos(List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos) {
        this.listTbReciboFacturacionCargos = listTbReciboFacturacionCargos;
    }

    public List<TbReciboFacturacionCargos> getListTbReciboFacturacionCargos_Convenio() {
        return listTbReciboFacturacionCargos_Convenio;
    }

    public void setListTbReciboFacturacionCargos_Convenio(List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenio) {
        this.listTbReciboFacturacionCargos_Convenio = listTbReciboFacturacionCargos_Convenio;
    }

    public List<TbNotaDetalleCargos> getListTbNotaDetalleCargos() {
        return listTbNotaDetalleCargos;
    }

    public void setListTbNotaDetalleCargos(List<TbNotaDetalleCargos> listTbNotaDetalleCargos) {
        this.listTbNotaDetalleCargos = listTbNotaDetalleCargos;
    }

    public List<TbNotaDetalleCargos> getListTbNotaDetalleCargos_Convenio() {
        return listTbNotaDetalleCargos_Convenio;
    }

    public void setListTbNotaDetalleCargos_Convenio(List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenio) {
        this.listTbNotaDetalleCargos_Convenio = listTbNotaDetalleCargos_Convenio;
    }

    public List<TbNota> getListTbNotaEnConvenio() {
        return listTbNotaEnConvenio;
    }

    public void setListTbNotaEnConvenio(List<TbNota> listTbNotaEnConvenio) {
        this.listTbNotaEnConvenio = listTbNotaEnConvenio;
    }

    public List<TbReciboColateral> getListTbReciboColateralEnConvenio() {
        return listTbReciboColateralEnConvenio;
    }

    public void setListTbReciboColateralEnConvenio(List<TbReciboColateral> listTbReciboColateralEnConvenio) {
        this.listTbReciboColateralEnConvenio = listTbReciboColateralEnConvenio;
    }

    public List<TbReciboFacturacion> getListTbReciboFacturacionEnConvenio() {
        return listTbReciboFacturacionEnConvenio;
    }

    public void setListTbReciboFacturacionEnConvenio(List<TbReciboFacturacion> listTbReciboFacturacionEnConvenio) {
        this.listTbReciboFacturacionEnConvenio = listTbReciboFacturacionEnConvenio;
    }

    public List<TbNotaCobranza> getListTbNotaCobranzaEnConvenio() {
        return listTbNotaCobranzaEnConvenio;
    }

    public void setListTbNotaCobranzaEnConvenio(List<TbNotaCobranza> listTbNotaCobranzaEnConvenio) {
        this.listTbNotaCobranzaEnConvenio = listTbNotaCobranzaEnConvenio;
    }

}
