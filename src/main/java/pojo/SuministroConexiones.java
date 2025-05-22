/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_SectorAgua;
import to.TO_SectorDesague;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class SuministroConexiones implements Serializable {

    private TO_SuministroHeader suministroHeader;
    private TableBeanBinding_ConexionDesague conexionDesague;
    private TableBeanBinding_ConexionAgua conexionAgua;
    private List<TO_SectorAgua> listaSectorAguas;
    private List<TO_SectorDesague> listaSectorDesagues;

    public SuministroConexiones() {
    }

    public TableBeanBinding_ConexionAgua getConexionAgua() {
        return conexionAgua;
    }

    public void setConexionAgua(TableBeanBinding_ConexionAgua conexionAgua) {
        this.conexionAgua = conexionAgua;
    }

    public TableBeanBinding_ConexionDesague getConexionDesague() {
        return conexionDesague;
    }

    public void setConexionDesague(TableBeanBinding_ConexionDesague conexionDesague) {
        this.conexionDesague = conexionDesague;
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public void setListaSectorAguas(List<TO_SectorAgua> listaSectorAguas) {
        this.listaSectorAguas = listaSectorAguas;
    }

    public List<TO_SectorAgua> getListaSectorAguas() {
        return listaSectorAguas;
    }

    public void setListaSectorDesagues(List<TO_SectorDesague> listaSectorDesagues) {
        this.listaSectorDesagues = listaSectorDesagues;
    }

    public List<TO_SectorDesague> getListaSectorDesagues() {
        return listaSectorDesagues;
    }

}
