/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class Recaudador implements Serializable {

    private String dni;
    private String nombres;
    private OficinaRecaudacion oficinaRecaudacion;
    private boolean habilitado;
    private boolean cars;
    private Long idCorrCars;
    private Boolean administradorCars;
    private Integer idGrupoRecaudador;
    private boolean flagRecaudadorElectronico;
    private String idTipoRecaudadorElectronico;

    public Recaudador() {
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public OficinaRecaudacion getOficinaRecaudacion() {
        return oficinaRecaudacion;
    }

    public void setOficinaRecaudacion(OficinaRecaudacion oficinaRecaudacion) {
        this.oficinaRecaudacion = oficinaRecaudacion;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public boolean getCars() {
        return cars;
    }

    public void setCars(boolean cars) {
        this.cars = cars;
    }

    public Long getIdCorrCars() {
        return idCorrCars;
    }

    public void setIdCorrCars(Long idCorrCars) {
        this.idCorrCars = idCorrCars;
    }

    public Boolean getAdministradorCars() {
        return administradorCars;
    }

    public void setAdministradorCars(Boolean administradorCars) {
        this.administradorCars = administradorCars;
    }

    public Integer getIdGrupoRecaudador() {
        return idGrupoRecaudador;
    }

    public void setIdGrupoRecaudador(Integer idGrupoRecaudador) {
        this.idGrupoRecaudador = idGrupoRecaudador;
    }

    public boolean getFlagRecaudadorElectronico() {
        return flagRecaudadorElectronico;
    }

    public void setFlagRecaudadorElectronico(boolean flagRecaudadorElectronico) {
        this.flagRecaudadorElectronico = flagRecaudadorElectronico;
    }

    public String getIdTipoRecaudadorElectronico() {
        return idTipoRecaudadorElectronico;
    }

    public void setIdTipoRecaudadorElectronico(String idTipoRecaudadorElectronico) {
        this.idTipoRecaudadorElectronico = idTipoRecaudadorElectronico;
    }
}
