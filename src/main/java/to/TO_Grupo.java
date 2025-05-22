/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TO_Grupo implements Serializable {

    public TO_Grupo() {
    }

    public TO_Grupo(int numgrupo, String descripciongrupo, int numgrupoantes) {
        this.numgrupo = numgrupo;
        this.descripciongrupo = descripciongrupo;
        this.numgrupoantes = numgrupoantes;
    }    

    public String getDescripciongrupo() {
        return descripciongrupo;
    }

    public void setDescripciongrupo(String descripciongrupo) {
        this.descripciongrupo = descripciongrupo;
    }

    public int getNumgrupo() {
        return numgrupo;
    }

    public void setNumgrupo(int numgrupo) {
        this.numgrupo = numgrupo;
    }

    public int getNumgrupoantes() {
        return numgrupoantes;
    }

    public void setNumgrupoantes(int numgrupoantes) {
        this.numgrupoantes = numgrupoantes;
    }
    private int numgrupo;
    private String descripciongrupo;
    private int numgrupoantes;
}
