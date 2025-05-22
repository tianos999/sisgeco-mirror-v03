/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.recurso;

import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbPredio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import java.io.Serializable;
import java.util.List;
import to.TO_TableBeanBinding_UnidadUso;

/**
 *
 * @author cesar
 */
public class ObjetoRegistrarSuministro implements Serializable {

    private TbSuministro tbSuministro;
    private TbConexionAgua tbConexionAgua;
    private TbConexionDesague tbConexionDesague;
    private TbSuministroTitular listTbSuministroTitular;
    private List<TO_TableBeanBinding_UnidadUso> listaTO_TableBeanBinding_UnidadUso;
    private TbPredio tbPredio;
    //private List<TO_TableBeanBinding_Cliente_UnidadUso> listTO_TableBeanBinding_Cliente_UnidadUso;
    //private List<TbUnidadUso> listaUnidadesUso;

    public ObjetoRegistrarSuministro() {
    }

    public ObjetoRegistrarSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public ObjetoRegistrarSuministro(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public ObjetoRegistrarSuministro(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public ObjetoRegistrarSuministro(TbSuministroTitular tbSuministrosUsuarios) {
        this.listTbSuministroTitular = tbSuministrosUsuarios;
    }

    public TbConexionAgua getTbConexionAgua() {
        return tbConexionAgua;
    }

    public void setTbConexionAgua(TbConexionAgua tbConexionAgua) {
        this.tbConexionAgua = tbConexionAgua;
    }

    public TbConexionDesague getTbConexionDesague() {
        return tbConexionDesague;
    }

    public void setTbConexionDesague(TbConexionDesague tbConexionDesague) {
        this.tbConexionDesague = tbConexionDesague;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbSuministroTitular getTbSuministroTitular() {
        return listTbSuministroTitular;
    }

    public void setTbSuministroTitular(TbSuministroTitular tbSuministroTitular) {
        this.listTbSuministroTitular = tbSuministroTitular;
    }

    public List<TO_TableBeanBinding_UnidadUso> getListaTO_TableBeanBinding_UnidadUso() {
        return listaTO_TableBeanBinding_UnidadUso;
    }

    public void setListaTO_TableBeanBinding_UnidadUso(List<TO_TableBeanBinding_UnidadUso> listaTO_TableBeanBinding_UnidadUso) {
        this.listaTO_TableBeanBinding_UnidadUso = listaTO_TableBeanBinding_UnidadUso;
    }

    public TbPredio getTbPredio() {
        return tbPredio;
    }

    /* public List<TO_TableBeanBinding_Cliente_UnidadUso> getListTO_TableBeanBinding_Cliente_UnidadUso() {
    return listTO_TableBeanBinding_Cliente_UnidadUso;
    }
    
    public void setListTO_TableBeanBinding_Cliente_UnidadUso(List<TO_TableBeanBinding_Cliente_UnidadUso> listTO_TableBeanBinding_Cliente_UnidadUso) {
    this.listTO_TableBeanBinding_Cliente_UnidadUso = listTO_TableBeanBinding_Cliente_UnidadUso;
    }
    
    
    public List<TbUnidadUso> getListaUnidadesUso() {
    return listaUnidadesUso;
    }
    
    public void setListaUnidadesUso(List<TbUnidadUso> listaUnidadesUso) {
    this.listaUnidadesUso = listaUnidadesUso;
    }*/
    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }
}
