/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_ObjetoTipo;

/**
 *
 * @author luico
 */
public class Supervisor implements Serializable {

    private Long idCorrTbSupervisor;
    private String dniSupervisor;
    private String nombres;
    private boolean flagHabilitado;
    private OficinaRecaudacion oficinaRecaudacion;
    private Boolean flagAdmin;
    private List<Recaudador> listaRecaudadores;
    private List<TO_ObjetoTipo> listaOficinaRecaudacion;

    public Supervisor() {
    }

    public Supervisor(Long idCorrTbSupervisor, String dniSupervisor, String nombres, boolean flagHabilitado) {
        this.idCorrTbSupervisor = idCorrTbSupervisor;
        this.dniSupervisor = dniSupervisor;
        this.nombres = nombres;
        this.flagHabilitado = flagHabilitado;
    }

    public OficinaRecaudacion getOficinaRecaudacion() {
        return oficinaRecaudacion;
    }

    public void setOficinaRecaudacion(OficinaRecaudacion oficinaRecaudacion) {
        this.oficinaRecaudacion = oficinaRecaudacion;
    }

    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrTbSupervisor() {
        return idCorrTbSupervisor;
    }

    public void setIdCorrTbSupervisor(Long idCorrTbSupervisor) {
        this.idCorrTbSupervisor = idCorrTbSupervisor;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setFlagAdmin(Boolean flagAdmin) {
        this.flagAdmin = flagAdmin;
    }

    public Boolean getFlagAdmin() {
        return flagAdmin;
    }

    public List<Recaudador> getListaRecaudadores() {
        return listaRecaudadores;
    }

    public void setListaRecaudadores(List<Recaudador> listaRecaudadores) {
        this.listaRecaudadores = listaRecaudadores;
    }

    public void setListaOficinaRecaudacion(List<TO_ObjetoTipo> listaOficinaRecaudacion) {
        this.listaOficinaRecaudacion = listaOficinaRecaudacion;
    }

    public List<TO_ObjetoTipo> getListaOficinaRecaudacion() {
        return listaOficinaRecaudacion;
    }
}
