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
public class SuministrosAptosProgramaCortesArchivo implements Serializable{
    
    private ArrayList<TO_SuministroGrupo> suministrosAptosCorte;
    
    public SuministrosAptosProgramaCortesArchivo() {
    }

    public ArrayList<TO_SuministroGrupo> getSuministrosAptosCorte() {
        return suministrosAptosCorte;
    }

    public void setSuministrosAptosCorte(ArrayList<TO_SuministroGrupo> suministrosAptosCorte) {
        this.suministrosAptosCorte = suministrosAptosCorte;
    }        
}
