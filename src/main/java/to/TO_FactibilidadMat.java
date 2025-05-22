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
public class TO_FactibilidadMat implements Serializable {

    public TO_FactibilidadMat() {
    }

    public int getIdMaterialConexion() {
        return idMaterialConexion;
    }

    public void setIdMaterialConexion(int idMaterialConexion) {
        this.idMaterialConexion = idMaterialConexion;
    }

    public String getIdTipoDiametro() {
        return idTipoDiametro;
    }

    public void setIdTipoDiametro(String idTipoDiametro) {
        this.idTipoDiametro = idTipoDiametro;
    }

    public String getIdTipoMaterial() {
        return idTipoMaterial;
    }

    public void setIdTipoMaterial(String idTipoMaterial) {
        this.idTipoMaterial = idTipoMaterial;
    }

    public long getNumCorrelativo() {
        return numCorrelativo;
    }

    public void setNumCorrelativo(long numCorrelativo) {
        this.numCorrelativo = numCorrelativo;
    }

    public long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public String getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(String tipoConexion) {
        this.tipoConexion = tipoConexion;
    }
    private long numCorrelativo;
    private long numFactibilidad;
    private String tipoConexion;
    private int idMaterialConexion;
    private String idTipoDiametro;
    private String idTipoMaterial;
}
