/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author cesar
 */
public class TO_SuministroActivarDesactivarFacturacion  implements Serializable{

    private TO_SuministroHeader toSuministroHeader;
    private boolean flagFacturacion;

    public void setFlagFacturacion(boolean flagFacturacion) {
        this.flagFacturacion = flagFacturacion;
    }

    public void setToSuministroHeader(TO_SuministroHeader toSuministroHeader) {
        this.toSuministroHeader = toSuministroHeader;
    }

    public TO_SuministroHeader getToSuministroHeader() {
        return toSuministroHeader;
    }

    public boolean isFlagFacturacion() {
        return flagFacturacion;
    }

    @Override
    public String toString() {
        return toSuministroHeader.getCodCatastral() + " - " + flagFacturacion;
    }
}
