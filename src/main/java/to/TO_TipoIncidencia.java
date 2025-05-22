/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author aandres
 */
public class TO_TipoIncidencia {

    private Integer id;
    private String descripcion;
    private String otroCampo;

    public TO_TipoIncidencia(Integer id, String descripcion, String otroCampo) {
        this.id = id;
        this.descripcion = descripcion;
        this.otroCampo = otroCampo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getOtroCampo() {
        return otroCampo;
    }

    public void setOtroCampo(String otroCampo) {
        this.otroCampo = otroCampo;
    }

}
