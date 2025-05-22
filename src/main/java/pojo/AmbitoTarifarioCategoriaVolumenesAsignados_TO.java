/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author jacosta
 */
public class AmbitoTarifarioCategoriaVolumenesAsignados_TO implements Serializable{
    private BigInteger v_id_corr_categoria_volumen_asignado;
    private BigInteger v_id_ambito_tarifario_categoria;
    private Integer v_volumen_asignado;
    private Boolean v_flag_pmo;
    private Boolean v_flag_habilitado;
    public AmbitoTarifarioCategoriaVolumenesAsignados_TO() {
    }

    public BigInteger getV_id_ambito_tarifario_categoria() {
        return v_id_ambito_tarifario_categoria;
    }

    public void setV_id_ambito_tarifario_categoria(BigInteger v_id_ambito_tarifario_categoria) {
        this.v_id_ambito_tarifario_categoria = v_id_ambito_tarifario_categoria;
    }

    public BigInteger getV_id_corr_categoria_volumen_asignado() {
        return v_id_corr_categoria_volumen_asignado;
    }

    public void setV_id_corr_categoria_volumen_asignado(BigInteger v_id_corr_categoria_volumen_asignado) {
        this.v_id_corr_categoria_volumen_asignado = v_id_corr_categoria_volumen_asignado;
    }

    public Integer getV_volumen_asignado() {
        return v_volumen_asignado;
    }

    public void setV_volumen_asignado(Integer v_volumen_asignado) {
        this.v_volumen_asignado = v_volumen_asignado;
    }

    public Boolean getV_flag_habilitado() {
        return v_flag_habilitado;
    }

    public void setV_flag_habilitado(Boolean v_flag_habilitado) {
        this.v_flag_habilitado = v_flag_habilitado;
    }

    public Boolean getV_flag_pmo() {
        return v_flag_pmo;
    }

    public void setV_flag_pmo(Boolean v_flag_pmo) {
        this.v_flag_pmo = v_flag_pmo;
    }
    
    
}
