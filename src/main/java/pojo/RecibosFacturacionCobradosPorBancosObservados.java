/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author jacosta
 */
public class RecibosFacturacionCobradosPorBancosObservados implements Serializable{
    private ArrayList<RecibosFacturacionCobradosPorBancosRechazados> listaRecibosObservados;    

    public RecibosFacturacionCobradosPorBancosObservados() {
    }

    public ArrayList<RecibosFacturacionCobradosPorBancosRechazados> getListaRecibosObservados() {
        return listaRecibosObservados;
    }

    public void setListaRecibosObservados(ArrayList<RecibosFacturacionCobradosPorBancosRechazados> listaRecibosObservados) {
        this.listaRecibosObservados = listaRecibosObservados;
    }
}
