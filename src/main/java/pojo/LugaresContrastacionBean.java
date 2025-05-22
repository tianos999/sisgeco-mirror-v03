/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class LugaresContrastacionBean implements Serializable{

    public LugaresContrastacionBean() {
    }
    
    public LugaresContrastacionBean(String cod_lugar, String empresa) {
        this.cod_lugar = cod_lugar;
        this.empresa = empresa;
    }

    public String getCod_lugar() {
        return cod_lugar;
    }

    public void setCod_lugar(String cod_lugar) {
        this.cod_lugar = cod_lugar;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    @Override
    public String toString(){
        return this.cod_lugar + " - " + this.empresa;
    }
    private String cod_lugar;
    private String empresa;

}
