/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.ArrayList;

/**
 *
 * @author cristina
 */
public class TO_SuministroCargos {
    private TO_SuministroHeader suministro;
    private ArrayList<TO_Cargo> cargos;

    public TO_SuministroCargos(TO_SuministroHeader suministro, ArrayList<TO_Cargo> cargos) {
        this.suministro = suministro;
        this.cargos = cargos;
    }

    public TO_SuministroCargos() {
    }

  
    public ArrayList<TO_Cargo> getCargos() {
        return cargos;
    }

    public void setCargos(ArrayList<TO_Cargo> cargos) {
        this.cargos = cargos;
    }

    public TO_SuministroHeader getSuministro() {
        return suministro;
    }

    public void setSuministro(TO_SuministroHeader suministro) {
        this.suministro = suministro;
    }
    
}
