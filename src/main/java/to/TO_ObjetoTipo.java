/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Pablo Jesus
 */
public class TO_ObjetoTipo implements Serializable {

    private String id;
    private String descripcion;
    private String tipo;
    private String otroCampo;
    
    public TO_ObjetoTipo() {
    }

    public TO_ObjetoTipo(String id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
    }

    public TO_ObjetoTipo(String id, String descripcion, String tipo) {
        this.id = id;
        this.descripcion = descripcion;
        this.tipo = tipo;
    }
        
    public TO_ObjetoTipo(String id, String descripcion, String tipo, String otroCampo) {
        this.id = id;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.otroCampo = otroCampo;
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

    public String getOtroCampo() {
        return otroCampo;
    }

    public void setOtroCampo(String otroCampo) {
        this.otroCampo = otroCampo;
    }
    
    @Override
    public String toString() {
        return "TO_ObjetoTipo{" + "id=" + id + ", descripcion=" + descripcion + ", tipo=" + tipo + '}';
    }
}
