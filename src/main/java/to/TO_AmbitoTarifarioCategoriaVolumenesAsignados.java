/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author kelly
 */
public class TO_AmbitoTarifarioCategoriaVolumenesAsignados implements Serializable {

    private long idCorrCategoriaVolumenAsignado;
    private int volumenAsignado;
    private long idAmbitoTarifarioCategoria;
    private int operacion;
    private boolean pmo;

    public int getOperacion() {
        return operacion;
    }

    public void setOperacion(int operacion) {
        this.operacion = operacion;
    }

    public long getIdAmbitoTarifarioCategoria() {
        return idAmbitoTarifarioCategoria;
    }

    public void setIdAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) {
        this.idAmbitoTarifarioCategoria = idAmbitoTarifarioCategoria;
    }

    public long getIdCorrCategoriaVolumenAsignado() {
        return idCorrCategoriaVolumenAsignado;
    }

    public void setIdCorrCategoriaVolumenAsignado(long idCorrCategoriaVolumenAsignado) {
        this.idCorrCategoriaVolumenAsignado = idCorrCategoriaVolumenAsignado;
    }

    public int getVolumenAsignado() {
        return volumenAsignado;
    }

    public void setVolumenAsignado(int volumenAsignado) {
        this.volumenAsignado = volumenAsignado;
    }

    public TO_AmbitoTarifarioCategoriaVolumenesAsignados(long idCatVolAsig, int volumenAsignado) {
        this.idCorrCategoriaVolumenAsignado = idCatVolAsig;
        this.volumenAsignado = volumenAsignado;
    }

    public boolean isPmo() {
        return pmo;
    }

    public void setPmo(boolean pmo) {
        this.pmo = pmo;
    }

    public TO_AmbitoTarifarioCategoriaVolumenesAsignados() {
    }
}
