/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.ArrayList;
import to.TO_Suministro;
import to.TO_SuministroDatos;

/**
 *
 * @author Roberto Carlos
 */
public class SuministrosAceptados implements Serializable{
    
    private ArrayList<TO_SuministroDatos> listaTOSuministroDatos;

    public SuministrosAceptados() {
    }

    public ArrayList<TO_SuministroDatos> getListaTOSuministroDatos() {
        return listaTOSuministroDatos;
    }

    public void setListaTOSuministroDatos(ArrayList<TO_SuministroDatos> listaTOSuministroDatos) {
        this.listaTOSuministroDatos = listaTOSuministroDatos;
    }

    @Override
    public String toString() {
        return "SuministrosAceptados{" + "listaTOSuministroDatos=" + listaTOSuministroDatos + '}';
    }    
}
