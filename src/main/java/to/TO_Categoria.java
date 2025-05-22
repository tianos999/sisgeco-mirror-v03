/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author kelly
 */
public class TO_Categoria implements Serializable {

    private long id;//idCategoria
    private String descripcion;
    private String abreviatura;
    private String idClaseUnidUso;
    private int volumenMinimo;
    private List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listaVolumenesAsignadoses;
    private String volumenesAsignados;
    private String descClaseUnidUso;

    public TO_Categoria() {
    }

    public List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> getListaVolumenesAsignadoses() {
        return listaVolumenesAsignadoses;
    }

    public void setListaVolumenesAsignadoses(List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listaVolumenesAsignadoses) {
        this.listaVolumenesAsignadoses = listaVolumenesAsignadoses;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDescClaseUnidUso() {
        return descClaseUnidUso;
    }

    public void setDescClaseUnidUso(String descClaseUnidUso) {
        this.descClaseUnidUso = descClaseUnidUso;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIdClaseUnidUso() {
        return idClaseUnidUso;
    }

    public void setIdClaseUnidUso(String idClaseUnidUso) {
        this.idClaseUnidUso = idClaseUnidUso;
    }

    public int getVolumenMinimo() {
        return volumenMinimo;
    }

    public void setVolumenMinimo(int volumenMinimo) {
        this.volumenMinimo = volumenMinimo;
    }

    public String getVolumenesAsignados() {
        return volumenesAsignados;
    }

    public void setVolumenesAsignados(String volumenesAsignados) {
        this.volumenesAsignados = volumenesAsignados;
    }
}
