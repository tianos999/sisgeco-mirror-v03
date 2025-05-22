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
public class TO_Notificador implements Serializable{
    private String idTipoDocumentoT;
    private String idNotificador;
    private String nombreNotificador;
    private int idProvincia;
    private int idDistrito;
    private String descProvincia;
    private String descDistrito;
    private boolean flagHabilitado;
    private String idUsuarioAlta;
    private String nombreUsuarioAlta;
    private String fechaAlta;

    public TO_Notificador() {
    }

    public TO_Notificador(String idTipoDocumentoT, String idNotificador, String nombreNotificador, int idProvincia, int idDistrito, String descProvincia, String descDistrito, boolean flagHabilitado, String idUsuarioAlta, String nombreUsuarioAlta, String fechaAlta) {
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.idNotificador = idNotificador;
        this.nombreNotificador = nombreNotificador;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.descProvincia = descProvincia;
        this.descDistrito = descDistrito;
        this.flagHabilitado = flagHabilitado;
        this.idUsuarioAlta = idUsuarioAlta;
        this.nombreUsuarioAlta = nombreUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdNotificador() {
        return idNotificador;
    }

    public void setIdNotificador(String idNotificador) {
        this.idNotificador = idNotificador;
    }

    public String getNombreNotificador() {
        return nombreNotificador;
    }

    public void setNombreNotificador(String nombreNotificador) {
        this.nombreNotificador = nombreNotificador;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getIdUsuarioAlta() {
        return idUsuarioAlta;
    }

    public void setIdUsuarioAlta(String idUsuarioAlta) {
        this.idUsuarioAlta = idUsuarioAlta;
    }

    public String getNombreUsuarioAlta() {
        return nombreUsuarioAlta;
    }

    public void setNombreUsuarioAlta(String nombreUsuarioAlta) {
        this.nombreUsuarioAlta = nombreUsuarioAlta;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

}
