/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.util.List;
import pojo.entity.TableBeanBinding_HistoricoLecturasCriticas;

/**
 *
 * @author jacostap
 */
public class TO_HistoricoLecturasCriticasSuministro {
    private String nombre;
    private String direccion;
    private String codCatastral;
    private Boolean sumiActivo;
    private List<TableBeanBinding_HistoricoLecturasCriticas> listaHistorico;

    public TO_HistoricoLecturasCriticasSuministro() {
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

    public List<TableBeanBinding_HistoricoLecturasCriticas> getListaHistorico() {
        return listaHistorico;
    }

    public void setListaHistorico(List<TableBeanBinding_HistoricoLecturasCriticas> listaHistorico) {
        this.listaHistorico = listaHistorico;
    }
    
    
}
