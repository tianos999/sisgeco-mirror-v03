/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.entity.mac_TableBeanBinding_IngresosDiariosPorZonales;
import pojo.entity.mac_TableBeanBinding_MetasIngresosDiariosPorZonales;

/**
 *
 * @author jacostap
 */
public class TO_IngresosDiariosMetasPorZonales implements Serializable{
    private List<mac_TableBeanBinding_IngresosDiariosPorZonales> listaIngresosDiariosPorZonales;
    private List<mac_TableBeanBinding_MetasIngresosDiariosPorZonales> listaMetasIngresosDiariosPorZonales;

    public TO_IngresosDiariosMetasPorZonales() {
    }

    public List<mac_TableBeanBinding_IngresosDiariosPorZonales> getListaIngresosDiariosPorZonales() {
        return listaIngresosDiariosPorZonales;
    }

    public void setListaIngresosDiariosPorZonales(List<mac_TableBeanBinding_IngresosDiariosPorZonales> listaIngresosDiariosPorZonales) {
        this.listaIngresosDiariosPorZonales = listaIngresosDiariosPorZonales;
    }

    public List<mac_TableBeanBinding_MetasIngresosDiariosPorZonales> getListaMetasIngresosDiariosPorZonales() {
        return listaMetasIngresosDiariosPorZonales;
    }

    public void setListaMetasIngresosDiariosPorZonales(List<mac_TableBeanBinding_MetasIngresosDiariosPorZonales> listaMetasIngresosDiariosPorZonales) {
        this.listaMetasIngresosDiariosPorZonales = listaMetasIngresosDiariosPorZonales;
    }
}
