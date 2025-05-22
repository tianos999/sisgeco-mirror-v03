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
public class TO_Negociador implements Serializable{

    private String dniNegociador;
    private String nombres;
    private boolean flagHabilitado;
    private String dniUsuarioAlta;
    private String fechaAlta;

    public String getDniNegociador() {
        return dniNegociador;
    }

    public void setDniNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }

    public String getDniUsuarioAlta() {
        return dniUsuarioAlta;
    }

    public void setDniUsuarioAlta(String dniUsuarioAlta) {
        this.dniUsuarioAlta = dniUsuarioAlta;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public TO_Negociador(String dniNegociador, String nombres, boolean flagHabilitado, String dniUsuarioAlta, String fechaAlta) {
        this.dniNegociador = dniNegociador;
        this.nombres = nombres;
        this.flagHabilitado = flagHabilitado;
        this.dniUsuarioAlta = dniUsuarioAlta;
        this.fechaAlta = fechaAlta;
    }

    public TO_Negociador() {
    }
}
