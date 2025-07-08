/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

import java.util.ArrayList;

import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;

/**
 *
 * @author cristina
 */
public class ObjetoRolPredeterminado {

    private TbRolesPredeterminados tbRolPredeterminado;
    private ArrayList<TbRolesPredeterminadosRoles> tbRolPredeterminadoRoles;

    public TbRolesPredeterminados getTbRolPredeterminado() {
        return tbRolPredeterminado;
    }

    public void setTbRolPredeterminado(TbRolesPredeterminados tbRolPredeterminado) {
        this.tbRolPredeterminado = tbRolPredeterminado;
    }

    public ArrayList<TbRolesPredeterminadosRoles> getTbRolPredeterminadoRoles() {
        return tbRolPredeterminadoRoles;
    }

    public void setTbRolPredeterminadoRoles(ArrayList<TbRolesPredeterminadosRoles> tbRolPredeterminadoRoles) {
        this.tbRolPredeterminadoRoles = tbRolPredeterminadoRoles;
    }

    
}
