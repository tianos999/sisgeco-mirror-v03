/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author luico
 */
public class TO_Pozo implements Serializable {

    private int idProvincia;
    private int idDistrito;
    private String descripcion;
    private Long idCorrPozo;
    private String descProvincia;
    private String descDistrito;
    private String estado;

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getIdCorrPozo() {
        return idCorrPozo;
    }

    public void setIdCorrPozo(Long idCorrPozo) {
        this.idCorrPozo = idCorrPozo;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public TO_Pozo(int idProvincia, int idDistrito, String descripcion, Long idCorrPozo, String descProvincia, String descDistrito) {
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descripcion = descripcion;
        this.idCorrPozo = idCorrPozo;
        this.descProvincia = descProvincia;
        this.descDistrito = descDistrito;
    }

    public TO_Pozo() {
    }
}
