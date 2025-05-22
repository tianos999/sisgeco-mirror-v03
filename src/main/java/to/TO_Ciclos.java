
package to;

import java.io.Serializable;

/**
 *
 * @author edwinrogger
 */
public class TO_Ciclos implements Serializable{
    
    private int p_id_ciclo;
    private String p_descripcion;
    
    public TO_Ciclos(){}

    /**
     * @return the p_id_ciclo
     */
    public int getP_id_ciclo() {
        return p_id_ciclo;
    }

    /**
     * @param p_id_ciclo the p_id_ciclo to set
     */
    public void setP_id_ciclo(int p_id_ciclo) {
        this.p_id_ciclo = p_id_ciclo;
    }

    /**
     * @return the descripcion
     */
    public String getP_Descripcion() {
        return p_descripcion;
    }

    /**
     * @param descripcion the descripcion to set
     */
    public void setDescripcion(String p_descripcion) {
        this.p_descripcion = p_descripcion;
    }
    
    
    
}
