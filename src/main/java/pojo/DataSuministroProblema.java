/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.List;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;

/**
 *
 * @author test
 */
public class DataSuministroProblema {
    private Problema problema;
    private TO_SuministroHeader suministroHeader;
    private TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro;
    private List<TO_ReciboFacturacion> listaReciboFacturacion;
    private List<TO_ObjetoTipo> listaCategorias;

    public DataSuministroProblema() {
    }

    public List<TO_ObjetoTipo> getListaCategorias() {
        return listaCategorias;
    }

    public void setListaCategorias(List<TO_ObjetoTipo> listaCategorias) {
        this.listaCategorias = listaCategorias;
    }

    public List<TO_ReciboFacturacion> getListaReciboFacturacion() {
        return listaReciboFacturacion;
    }

    public void setListaReciboFacturacion(List<TO_ReciboFacturacion> listaReciboFacturacion) {
        this.listaReciboFacturacion = listaReciboFacturacion;
    }
        
    public TableBeanBinding_BuscarPredioPorNumInscripcion getPredioSuministro() {
        return predioSuministro;
    }

    public void setPredioSuministro(TableBeanBinding_BuscarPredioPorNumInscripcion predioSuministro) {
        this.predioSuministro = predioSuministro;
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public Problema getProblema() {
        return problema;
    }

    public void setProblema(Problema problema) {
        this.problema = problema;
    }
    
}
