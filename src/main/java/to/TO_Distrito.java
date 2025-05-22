/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbDistrito;
import java.io.Serializable;

/**
 *
 * @author Pablo Jesus
 */
public class TO_Distrito implements Serializable {

    private Integer id;
    private Integer idProvincia;
    private String descripcion;

    public TO_Distrito(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public TO_Distrito() {
    }

    public TO_Distrito(Integer id, Integer idProvincia, String descripcion) {
        this.id = id;
        this.idProvincia = idProvincia;
        this.descripcion = descripcion;
    }

    public TO_Distrito(TbDistrito tbDistrito) {
        this.id = tbDistrito.getTbDistritoPK().getIdDistrito();
        this.idProvincia = tbDistrito.getTbDistritoPK().getIdProvincia();
        this.descripcion = tbDistrito.getDescripcionDistrito();
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdProvincia() {
        return idProvincia;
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
