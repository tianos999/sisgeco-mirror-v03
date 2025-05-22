/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import javax.persistence.Embeddable;

/**
 *
 * @author Luis Gabriel
 */
@Embeddable
public class Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK implements Serializable{
 private Integer cod_concepto;
 private String descripcion;

    public Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK() {
    }

    public Mac_TableBeanBinding_Detalle_Recibos_x_SuministroPK(Integer cod_concepto, String descripcion) {
        this.cod_concepto = cod_concepto;
        this.descripcion = descripcion;
    }

    public Integer getCod_concepto() {
        return cod_concepto;
    }

    public void setCod_concepto(Integer cod_concepto) {
        this.cod_concepto = cod_concepto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
 
}
