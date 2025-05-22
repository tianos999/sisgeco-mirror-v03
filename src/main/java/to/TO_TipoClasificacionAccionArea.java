/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author JACOSTA
 */
public class TO_TipoClasificacionAccionArea implements Serializable {

    public TO_TipoClasificacionAccionArea() {
    }
    
    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public String getDescTipoAccion() {
        return descTipoAccion;
    }

    public void setDescTipoAccion(String descTipoAccion) {
        this.descTipoAccion = descTipoAccion;
    }

    public String getIdClasificacionAccion() {
        return idClasificacionAccion;
    }

    public void setIdClasificacionAccion(String idClasificacionAccion) {
        this.idClasificacionAccion = idClasificacionAccion;
    }

   

    public int getIdAreaT() {
        return idAreaT;
    }

    public void setIdAreaT(int idAreaT) {
        this.idAreaT = idAreaT;
    }

    
    
    private int codTipoAccion;
    private String idClasificacionAccion;    
    private int idAreaT;
    private String descTipoAccion;
}
