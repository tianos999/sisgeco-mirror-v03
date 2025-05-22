/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author pablojesus
 */
public class TO_MarcaModelo {

    public TO_MarcaModelo() {
    }

    public TO_MarcaModelo(String modelo, String descripcion) {
        this.modelo = modelo;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    private String modelo;
    private String descripcion;
}
