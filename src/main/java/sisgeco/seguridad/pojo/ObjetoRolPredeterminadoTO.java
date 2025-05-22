/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author cristina
 */
public class ObjetoRolPredeterminadoTO implements Serializable {

    public ObjetoRolPredeterminadoTO() {
    }

    private RolPredeterminado_TO rolPredeterminadoTO;
    private ArrayList<RolPredeterminadosRoles_TO> rolPredeterminadoRoles;

    public ArrayList<RolPredeterminadosRoles_TO> getRolPredeterminadoRoles() {
        return rolPredeterminadoRoles;
    }

    public void setRolPredeterminadoRoles(ArrayList<RolPredeterminadosRoles_TO> rolPredeterminadoRoles) {
        this.rolPredeterminadoRoles = rolPredeterminadoRoles;
    }

    public RolPredeterminado_TO getRolPredeterminadoTO() {
        return rolPredeterminadoTO;
    }

    public void setRolPredeterminadoTO(RolPredeterminado_TO rolPredeterminadoTO) {
        this.rolPredeterminadoTO = rolPredeterminadoTO;
    }
}