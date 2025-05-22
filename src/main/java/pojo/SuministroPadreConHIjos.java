/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbSuministro;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class SuministroPadreConHIjos implements Serializable {

    private TbSuministro tbSuministro;
    private List<ca_TableBeanBinding_Suministros_Hijos> listaHijos;

    public SuministroPadreConHIjos() {
    }

    public SuministroPadreConHIjos(TbSuministro tbSuministro, List<ca_TableBeanBinding_Suministros_Hijos> listaHijos) {
        this.tbSuministro = tbSuministro;
        this.listaHijos = listaHijos;
    }

    public List<ca_TableBeanBinding_Suministros_Hijos> getListaHijos() {
        return listaHijos;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setListaHijos(List<ca_TableBeanBinding_Suministros_Hijos> listaHijos) {
        this.listaHijos = listaHijos;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }
}
