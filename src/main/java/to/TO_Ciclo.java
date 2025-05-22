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
public class TO_Ciclo implements Serializable {
    
    String idCicloCompleto;
    String idCiclo;
    String descripcion;
    String lugar;
    String idProvincia;
    String idDistrito;
    Boolean vigente;
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(String idCiclo) {
        this.idCiclo = idCiclo;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(String idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(String idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdCicloCompleto() {
        return idCicloCompleto;
    }

    public void setIdCicloCompleto(String idCicloCompleto) {
        this.idCicloCompleto = idCicloCompleto;
    }

    public Boolean getVigente() {
        return vigente;
    }

    public void setVigente(Boolean vigente) {
        this.vigente = vigente;
    }
    
    

    public TO_Ciclo() {
    }

    public TO_Ciclo(String idCicloCompleto, String idCiclo, String descripcion, String lugar, String idProvincia, String idDistrito, boolean vigente) {
        this.idCicloCompleto = idCicloCompleto;
        this.idCiclo = idCiclo;
        this.descripcion = descripcion;
        this.lugar = lugar;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.vigente = vigente;
    }

    
     
    
}
