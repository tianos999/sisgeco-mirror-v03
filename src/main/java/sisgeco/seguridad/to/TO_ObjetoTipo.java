/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.to;

import java.io.Serializable;

/**
 *
 * @author Pablo Jesus
 */
public class TO_ObjetoTipo implements Serializable {

    private String id;
    private String descripcion;
    private String tipo;

    public TO_ObjetoTipo(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public TO_ObjetoTipo(String id, String descripcion, String tipo) {
        this.id = id;
        this.descripcion = descripcion;
        this.tipo = tipo;
    }

    public TO_ObjetoTipo() {
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "TO_ObjetoTipo{" + "id=" + id + ", descripcion=" + descripcion + ", tipo=" + tipo + '}';
    }
}
