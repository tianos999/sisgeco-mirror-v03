/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

import java.io.Serializable;

/**
 *
 * @author cristina
 */
public class RolPredeterminadosRoles_TO implements Serializable {

    private int numRolPredeterminado;
    private Long numRol;
    private String descripcionRol;

    public RolPredeterminadosRoles_TO() {
    }

    public String getDescripcionRol() {
        return descripcionRol;
    }

    public void setDescripcionRol(String descripcionRol) {
        this.descripcionRol = descripcionRol;
    }

    public Long getNumRol() {
        return numRol;
    }

    public void setNumRol(Long numRol) {
        this.numRol = numRol;
    }

    public int getNumRolPredeterminado() {
        return numRolPredeterminado;
    }

    public void setNumRolPredeterminado(int numRolPredeterminado) {
        this.numRolPredeterminado = numRolPredeterminado;
    }

    @Override
    public String toString() {
        return "RolPredeterminadosRoles_TO{" + "numRolPredeterminado=" + numRolPredeterminado + ", numRol=" + numRol + ", descripcionRol=" + descripcionRol + '}';
    }

    
    
    
}
