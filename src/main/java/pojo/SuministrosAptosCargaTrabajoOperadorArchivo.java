/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.ArrayList;
import to.TO_SuministroGrupo;

/**
 *
 * @author jacostap
 */
public class SuministrosAptosCargaTrabajoOperadorArchivo implements Serializable{
    private ArrayList<TO_SuministroGrupo> suministrosAptosCargaTrabajoOperador;

    public SuministrosAptosCargaTrabajoOperadorArchivo() {
    }

    public ArrayList<TO_SuministroGrupo> getSuministrosAptosCargaTrabajoOperador() {
        return suministrosAptosCargaTrabajoOperador;
    }

    public void setSuministrosAptosCargaTrabajoOperador(ArrayList<TO_SuministroGrupo> suministrosAptosCargaTrabajoOperador) {
        this.suministrosAptosCargaTrabajoOperador = suministrosAptosCargaTrabajoOperador;
    }
}
