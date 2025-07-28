/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;
import pojo.entity.ca_TableBeanBinding_Suministros_Hijos;

/**
 *
 * @author pablojesus
 */
public class TO_PromedioSuministro {

    private double promedioVolumen;
    private String volumenPromedio;
    private Long numInscripcion;
    private String nombreCliente;
    private boolean habilitado;
    private String descTipoSuministro_t;
    private String categoriaSuministro;
    private List<ca_TableBeanBinding_Suministros_Hijos> listSuministrosDependientes;

    public TO_PromedioSuministro() {
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public double getPromedioVolumen() {
        return promedioVolumen;
    }

    public void setPromedioVolumen(double promedioVolumen) {
        this.promedioVolumen = promedioVolumen;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public List<ca_TableBeanBinding_Suministros_Hijos> getListSuministrosDependientes() {
        return listSuministrosDependientes;
    }

    public void setListSuministrosDependientes(List<ca_TableBeanBinding_Suministros_Hijos> listSuministrosDependientes) {
        this.listSuministrosDependientes = listSuministrosDependientes;
    }

    public String getDescTipoSuministro_t() {
        return descTipoSuministro_t;
    }

    public void setDescTipoSuministro_t(String descTipoSuministro_t) {
        this.descTipoSuministro_t = descTipoSuministro_t;
    }

    public String getVolumenPromedio() {
        return volumenPromedio;
    }

    public void setVolumenPromedio(String volumenPromedio) {
        this.volumenPromedio = volumenPromedio;
    }

    public String getCategoriaSuministro() {
        return categoriaSuministro;
    }

    public void setCategoriaSuministro(String categoriaSuministro) {
        this.categoriaSuministro = categoriaSuministro;
    }
}
