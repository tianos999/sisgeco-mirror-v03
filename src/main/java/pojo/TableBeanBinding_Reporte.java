/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author vanessa
 */
public class TableBeanBinding_Reporte implements Serializable {

    public TableBeanBinding_Reporte(){
        
    }
    public TableBeanBinding_Reporte(int codigo, String nomReporte, String descParametros) {
        this.codigo = codigo;
        this.nomReporte = nomReporte;
        this.descParametros = descParametros;
    }

    public TableBeanBinding_Reporte(int codigo, String nomReporte, String descParametros, String descReporte) {
        this.codigo = codigo;
        this.nomReporte = nomReporte;
        this.descParametros = descParametros;
        this.descReporte = descReporte;
    }
    

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDescParametros() {
        return descParametros;
    }

    public void setDescParametros(String descParametros) {
        this.descParametros = descParametros;
    }

    public String getNomReporte() {
        return nomReporte;
    }

    public void setNomReporte(String nomReporte) {
        this.nomReporte = nomReporte;
    }

    public String getDescReporte() {
        return descReporte;
    }

    public void setDescReporte(String descReporte) {
        this.descReporte = descReporte;
    }


    @Override
    public String toString() {
        return codigo +" - " + nomReporte;
    }

    private int codigo;
    private String  nomReporte;
    private String  descParametros;
    private String  descReporte;
}
