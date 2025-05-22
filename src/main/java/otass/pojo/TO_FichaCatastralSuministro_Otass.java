/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import to.*;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author root
 */
public class TO_FichaCatastralSuministro_Otass implements Serializable{
    
    private String idTipoSuministroT;
    private String idTipoServicioT;
    private Integer idCorrCategoriaPrincipal;
    private List<TO_UnidadUso> listUnidadesUso;
    private TO_ConexionAgua toConexionAgua;
    private TO_ConexionDesague toConexionDesague;

    public TO_FichaCatastralSuministro_Otass() {
    }   

    public String getIdTipoSuministroT() {
        return idTipoSuministroT;
    }

    public void setIdTipoSuministroT(String idTipoSuministroT) {
        this.idTipoSuministroT = idTipoSuministroT;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public List<TO_UnidadUso> getListUnidadesUso() {
        return listUnidadesUso;
    }

    public void setListUnidadesUso(List<TO_UnidadUso> listUnidadesUso) {
        this.listUnidadesUso = listUnidadesUso;
    }

    public TO_ConexionAgua getToConexionAgua() {
        return toConexionAgua;
    }

    public void setToConexionAgua(TO_ConexionAgua toConexionAgua) {
        this.toConexionAgua = toConexionAgua;
    }

    public TO_ConexionDesague getToConexionDesague() {
        return toConexionDesague;
    }

    public void setToConexionDesague(TO_ConexionDesague toConexionDesague) {
        this.toConexionDesague = toConexionDesague;
    }

    public Integer getIdCorrCategoriaPrincipal() {
        return idCorrCategoriaPrincipal;
    }

    public void setIdCorrCategoriaPrincipal(Integer idCorrCategoriaPrincipal) {
        this.idCorrCategoriaPrincipal = idCorrCategoriaPrincipal;
    }
    
}
