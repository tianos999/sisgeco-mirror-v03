/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;


import java.io.Serializable;
import java.util.List;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;

/**
 *
 * @author cesar
 */
public class ReciboFacturacionSanearCliente implements Serializable {

    private TO_SuministroHeader suministroHeader;
    private List<TO_ReciboFacturacion> listaRecibosFacturacion;
    private boolean recibosSaneados;

    public ReciboFacturacionSanearCliente() {
    }


    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }


    public List<TO_ReciboFacturacion> getListaRecibosFacturacion() {
        return listaRecibosFacturacion;
    }

    public void setListaRecibosFacturacion(List<TO_ReciboFacturacion> listaRecibosFacturacion) {
        this.listaRecibosFacturacion = listaRecibosFacturacion;
    }

    public boolean isRecibosSaneados() {
        return recibosSaneados;
    }

    public void setRecibosSaneados(boolean recibosSaneados) {
        this.recibosSaneados = recibosSaneados;
    }

    

   

   
}
