/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbProvincia;
import java.io.Serializable;

/**
 *
 * @author Pablo Jesus
 */
public class TO_Provincia implements Serializable {

    private Integer id;
    private String descripcion;

    public TO_Provincia(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public TO_Provincia(TbProvincia tbProvincia) {
        this.id = tbProvincia.getIdProvincia();
        this.descripcion = tbProvincia.getDescripcionProvincia();
    }

    public TO_Provincia() {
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
