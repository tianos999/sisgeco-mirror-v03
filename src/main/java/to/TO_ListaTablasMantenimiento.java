/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author Cmop
 */
public class TO_ListaTablasMantenimiento {

    private String idTablaTipo;
    private String descripcion;
    private String descCampo;
    private String sistema;

    public String getDescCampo() {
        return descCampo;
    }

    public void setDescCampo(String descCampo) {
        this.descCampo = descCampo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdTablaTipo() {
        return idTablaTipo;
    }

    public void setIdTablaTipo(String idTablaTipo) {
        this.idTablaTipo = idTablaTipo;
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }

    public TO_ListaTablasMantenimiento(String idTablaTipo, String descripcion, String descCampo, String sistema) {
        this.idTablaTipo = idTablaTipo;
        this.descripcion = descripcion;
        this.descCampo = descCampo;
        this.sistema = sistema;
    }

    public TO_ListaTablasMantenimiento() {
    }
}
