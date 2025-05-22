/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbVia;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_Via implements Serializable {

    private Integer numVia;
    private int idVia;
    private String idTipoViaT;
    private String descripcionVia;

    public TO_Via() {
    }

    public TO_Via(TbVia tbVia) {
        this.numVia = tbVia.getNumVia();
        this.idVia = tbVia.getIdVia();
        this.idTipoViaT = tbVia.getIdTipoViaT();
        this.descripcionVia = tbVia.getDescripcionVia();
    }

    public String getDescripcionVia() {
        return descripcionVia;
    }

    public void setDescripcionVia(String descripcionVia) {
        this.descripcionVia = descripcionVia;
    }

    public String getIdTipoViaT() {
        return idTipoViaT;
    }

    public void setIdTipoViaT(String idTipoViaT) {
        this.idTipoViaT = idTipoViaT;
    }

    public int getIdVia() {
        return idVia;
    }

    public void setIdVia(int idVia) {
        this.idVia = idVia;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }
}
