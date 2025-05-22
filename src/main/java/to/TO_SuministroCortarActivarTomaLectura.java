/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author cesar
 */
public class TO_SuministroCortarActivarTomaLectura {

    private TO_SuministroHeader toSuministroHeader;
    private boolean flagTomaLectura;

    public void setFlagTomaLectura(boolean flagTomaLectura) {
        this.flagTomaLectura = flagTomaLectura;
    }   

    public void setToSuministroHeader(TO_SuministroHeader toSuministroHeader) {
        this.toSuministroHeader = toSuministroHeader;
    }

    public TO_SuministroHeader getToSuministroHeader() {
        return toSuministroHeader;
    }

    public boolean isFlagTomaLectura() {
        return flagTomaLectura;
    }

    

    @Override
    public String toString() {
        return toSuministroHeader.getCodCatastral() + " - " + flagTomaLectura;
    }
}
