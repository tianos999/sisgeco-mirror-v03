/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author kelly
 */
public class TO_AmbitoTarifarioCategoria implements Serializable {

    long ambitoTarifarioCategoria;
    long idAmbitoTarifario;
    long idCategoria;
    String descCategoria;
    List<TO_AmbitoTarifarioTarifa> list_TOAmbitoTarifarioTarifa;
    private int volumenMinimo;

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public long getAmbitoTarifarioCategoria() {
        return ambitoTarifarioCategoria;
    }

    public void setAmbitoTarifarioCategoria(long ambitoTarifarioCategoria) {
        this.ambitoTarifarioCategoria = ambitoTarifarioCategoria;
    }

    public long getIdAmbitoTarifario() {
        return idAmbitoTarifario;
    }

    public void setIdAmbitoTarifario(long idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }

    public long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public List<TO_AmbitoTarifarioTarifa> getList_TOAmbitoTarifarioTarifa() {
        return list_TOAmbitoTarifarioTarifa;
    }

    public void setList_TOAmbitoTarifarioTarifa(List<TO_AmbitoTarifarioTarifa> list_TOAmbitoTarifarioTarifa) {
        this.list_TOAmbitoTarifarioTarifa = list_TOAmbitoTarifarioTarifa;
    }

    public int getVolumenMinimo() {
        return volumenMinimo;
    }

    public void setVolumenMinimo(int volumenMinimo) {
        this.volumenMinimo = volumenMinimo;
    }
}
