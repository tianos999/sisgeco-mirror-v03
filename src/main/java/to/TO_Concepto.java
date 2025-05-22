/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbConceptos;
import java.io.Serializable;

/**
 *
 * @author pk
 */
public class TO_Concepto implements Serializable {

    private Long id;
    private String descripcion;

    public TO_Concepto(Long id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public TO_Concepto(TbConceptos tbConceptos) {
        this.id = tbConceptos.getIdConcepto();
        this.descripcion = tbConceptos.getDescripcion();
    }

    public TO_Concepto() {
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
