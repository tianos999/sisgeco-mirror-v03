/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import pojo.entity.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;

/**
 *
 * @author cpulachev8
 */
public class TO_CargaTrabajo implements Serializable{
    
    private List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaAcciones;
    private List<TO_DetalleResumenCargaTrabajo> toResumenCargaTrabajo;

    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAcciones() {
        return listaAcciones;
    }

    public void setListaAcciones(List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> listaAcciones) {
        this.listaAcciones = listaAcciones;
    }

    public List<TO_DetalleResumenCargaTrabajo> getToResumenCargaTrabajo() {
        return toResumenCargaTrabajo;
    }

    public void setToResumenCargaTrabajo(List<TO_DetalleResumenCargaTrabajo> toResumenCargaTrabajo) {
        this.toResumenCargaTrabajo = toResumenCargaTrabajo;
    }
    
}
