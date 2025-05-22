/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author jacostap
 */
public class TO_TipoAccion implements Serializable{
    private Integer idTipoAccion;
    private String descAccion;
    private BigDecimal costoTipoAccion;
    private String descCategoriaAccion;
    private boolean reqSuministro;
    private boolean flagVigente;

    public TO_TipoAccion() {
    }

    public Integer getIdTipoAccion() {
        return idTipoAccion;
    }

    public void setIdTipoAccion(Integer idTipoAccion) {
        this.idTipoAccion = idTipoAccion;
    }

    public String getDescAccion() {
        return descAccion;
    }

    public void setDescAccion(String descAccion) {
        this.descAccion = descAccion;
    }

    public BigDecimal getCostoTipoAccion() {
        return costoTipoAccion;
    }

    public void setCostoTipoAccion(BigDecimal costoTipoAccion) {
        this.costoTipoAccion = costoTipoAccion;
    }

    public String getDescCategoriaAccion() {
        return descCategoriaAccion;
    }

    public void setDescCategoriaAccion(String descCategoriaAccion) {
        this.descCategoriaAccion = descCategoriaAccion;
    }

    public boolean getReqSuministro() {
        return reqSuministro;
    }

    public void setReqSuministro(boolean reqSuministro) {
        this.reqSuministro = reqSuministro;
    }

    public boolean getFlagVigente() {
        return flagVigente;
    }

    public void setFlagVigente(boolean flagVigente) {
        this.flagVigente = flagVigente;
    }
    
}
