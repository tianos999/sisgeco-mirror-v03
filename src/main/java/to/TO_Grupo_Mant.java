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
public class TO_Grupo_Mant implements Serializable{

    Integer numGrupo;
    String descripcion;
    String idGrupoAntes;
    String idProvincia;
    String idDistrito;
    String distrito;
    String provincia;
    Boolean flagHabilitado;

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(String idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdGrupoAntes() {
        return idGrupoAntes;
    }

    public void setIdGrupoAntes(String idGrupoAntes) {
        this.idGrupoAntes = idGrupoAntes;
    }

    public String getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(String idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }
    

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public TO_Grupo_Mant() {
    }

    public TO_Grupo_Mant(Integer numGrupo, String descripcion, String idGrupoAntes, String idProvincia, String idDistrito,String provincia, String distrito, Boolean flagHabilitado) {
        this.numGrupo = numGrupo;
        this.descripcion = descripcion;
        this.idGrupoAntes = idGrupoAntes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.distrito = distrito;
        this.provincia = provincia;
        this.flagHabilitado = flagHabilitado;
    }
    
    
}
