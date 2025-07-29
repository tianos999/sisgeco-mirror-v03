/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;
import pojo.entity.TableBeanBinding_DetalleClienteMedidor;

/**
 *
 * @author cmop
 */
public class TO_HistoricoMedidor {

    private String nombre;
    private String direccion;
    private String codCatastral;
    private Boolean sumiActivo;
    private List<TableBeanBinding_DetalleClienteMedidor> listaHistorico;

    public TO_HistoricoMedidor() {
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<TableBeanBinding_DetalleClienteMedidor> getListaHistorico() {
        return listaHistorico;
    }

    public void setListaHistorico(List<TableBeanBinding_DetalleClienteMedidor> listaHistorico) {
        this.listaHistorico = listaHistorico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getSumiActivo() {
        return sumiActivo;
    }

    public void setSumiActivo(Boolean sumiActivo) {
        this.sumiActivo = sumiActivo;
    }
    
}
