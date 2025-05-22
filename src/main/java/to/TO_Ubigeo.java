/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Angel
 */
public class TO_Ubigeo implements Serializable {

    private String id; // codigo de ubigeo para autocompletado

    private Integer otroCampo; //id ubigeo para autocompletado

    private String descripcion;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getOtroCampo() {
        return otroCampo;
    }

    public void setOtroCampo(Integer otroCampo) {
        this.otroCampo = otroCampo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
   
}
