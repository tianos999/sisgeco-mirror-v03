/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author LuisGabriel
 */
public class TO_Recaudador implements Serializable {

    private Long idCorrOficinaRecaudacion;
    private String descOficinaRecaudacion;
    private String dniRecaudador;
    private String nombres;
    private Boolean flagHabilitado;
    private Boolean flagCars;
    private Boolean flagAdministradorCars;
    private Boolean flagRecaudadorElectronico;
    private String idTipoRecaudadorElectronico;
    private Integer idGrupoRecaudadorT;

    public TO_Recaudador(Long idCorrOficinaRecaudacion, String descOficinaRecaudacion, String dniRecaudador, String nombres, Boolean flagHabilitado, Boolean flagCars, Boolean flagAdministradorCars, Boolean flagRecaudadorElectronico, String idTipoRecaudadorElectronico, Integer idGrupoRecaudadorT) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.descOficinaRecaudacion = descOficinaRecaudacion;
        this.dniRecaudador = dniRecaudador;
        this.nombres = nombres;
        this.flagHabilitado = flagHabilitado;
        this.flagCars = flagCars;
        this.flagAdministradorCars = flagAdministradorCars;
        this.flagRecaudadorElectronico = flagRecaudadorElectronico;
        this.idTipoRecaudadorElectronico = idTipoRecaudadorElectronico;
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }

    public Long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(Long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public String getDescOficinaRecaudacion() {
        return descOficinaRecaudacion;
    }

    public void setDescOficinaRecaudacion(String descOficinaRecaudacion) {
        this.descOficinaRecaudacion = descOficinaRecaudacion;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Boolean getFlagCars() {
        return flagCars;
    }

    public void setFlagCars(Boolean flagCars) {
        this.flagCars = flagCars;
    }

    public Boolean getFlagAdministradorCars() {
        return flagAdministradorCars;
    }

    public void setFlagAdministradorCars(Boolean flagAdministradorCars) {
        this.flagAdministradorCars = flagAdministradorCars;
    }

    public Boolean getFlagRecaudadorElectronico() {
        return flagRecaudadorElectronico;
    }

    public void setFlagRecaudadorElectronico(Boolean flagRecaudadorElectronico) {
        this.flagRecaudadorElectronico = flagRecaudadorElectronico;
    }

    public String getIdTipoRecaudadorElectronico() {
        return idTipoRecaudadorElectronico;
    }

    public void setIdTipoRecaudadorElectronico(String idTipoRecaudadorElectronico) {
        this.idTipoRecaudadorElectronico = idTipoRecaudadorElectronico;
    }

    public Integer getIdGrupoRecaudadorT() {
        return idGrupoRecaudadorT;
    }

    public void setIdGrupoRecaudadorT(Integer idGrupoRecaudadorT) {
        this.idGrupoRecaudadorT = idGrupoRecaudadorT;
    }

    public TO_Recaudador() {
    }

}
