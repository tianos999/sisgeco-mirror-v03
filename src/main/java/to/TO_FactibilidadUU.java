/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_FactibilidadUU implements Serializable {

    public TO_FactibilidadUU() {
    }

    public String getDescriCategoria() {
        return descriCategoria;
    }

    public void setDescriCategoria(String descriCategoria) {
        this.descriCategoria = descriCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdCiuu() {
        return idCiuu;
    }

    public void setIdCiuu(String idCiuu) {
        this.idCiuu = idCiuu;
    }

    public long getNumCorrelativo() {
        return numCorrelativo;
    }

    public void setNumCorrelativo(long numCorrelativo) {
        this.numCorrelativo = numCorrelativo;
    }

    public long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    private long numCorrelativo;
    private long numFactibilidad;
    private int idCategoria;
    private String descriCategoria;
    private String idCiuu;
    private String descripcion;
}
