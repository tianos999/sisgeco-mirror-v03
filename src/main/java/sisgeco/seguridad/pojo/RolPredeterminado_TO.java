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
public class RolPredeterminado_TO implements Serializable {

    private int numRolPredeterminado;
    private String descripcion;
    
    public RolPredeterminado_TO() {
    }
    

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNumRolPredeterminado() {
        return numRolPredeterminado;
    }

    public void setNumRolPredeterminado(int numRolPredeterminado) {
        this.numRolPredeterminado = numRolPredeterminado;
    }
}
