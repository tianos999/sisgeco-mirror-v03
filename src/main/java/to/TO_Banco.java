/*
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbBanco;
import java.io.Serializable;

/**
 *
 * @author pk
 */
public class TO_Banco implements Serializable {

    private Integer id;
    private String descripcion;

    public TO_Banco() {
    }

    public TO_Banco(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }
    
    public TO_Banco(TbBanco tbBanco) {
        this.id = tbBanco.getIdBanco();
        this.descripcion = tbBanco.getDescripcion();
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

}
