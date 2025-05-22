/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Matrix
 */
public class TO_OficinaCars implements Serializable{
    
    private Long idOficinaCars;
    private String descripcion;
    private Integer cantidad;
    private Boolean esCars;

    public TO_OficinaCars(Long idOficinaCars, String descripcion, Boolean esCars) {
        this.idOficinaCars = idOficinaCars;
        this.descripcion = descripcion;
        this.esCars = esCars;
    }    

    public TO_OficinaCars() {
    }
    
    public Long getIdOficinaCars() {
        return idOficinaCars;
    }

    public void setIdOficinaCars(Long idOficinaCars) {
        this.idOficinaCars = idOficinaCars;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Boolean getEsCars() {
        return esCars;
    }

    public void setEsCars(Boolean esCars) {
        this.esCars = esCars;
    }
    
}
