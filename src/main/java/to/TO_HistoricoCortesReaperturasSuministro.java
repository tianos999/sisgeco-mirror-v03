/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.util.List;
import pojo.entity.TableBeanBinding_HistoricoCortesReaperturasSuministro;

/**
 *
 * @author jacostap
 */
public class TO_HistoricoCortesReaperturasSuministro {
    private String nombre;
    private String direccion;
    private String codCatastral;
    private Boolean sumiActivo;
    private List<TableBeanBinding_HistoricoCortesReaperturasSuministro> listaHistorico;
    public TO_HistoricoCortesReaperturasSuministro() {
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public Boolean isSumiActivo() {
        return sumiActivo;
    }

    public void setSumiActivo(Boolean sumiActivo) {
        this.sumiActivo = sumiActivo;
    }

    public List<TableBeanBinding_HistoricoCortesReaperturasSuministro> getListaHistorico() {
        return listaHistorico;
    }

    public void setListaHistorico(List<TableBeanBinding_HistoricoCortesReaperturasSuministro> listaHistorico) {
        this.listaHistorico = listaHistorico;
    }
    
}
