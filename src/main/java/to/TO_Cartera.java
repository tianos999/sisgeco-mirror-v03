/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author test
 */
public class TO_Cartera implements Serializable {

    private Long idCorrCartera;
    private String idClaseUnidadUsoT;
    private String idTipoCarteraT;

    public TO_Cartera() {
    }

    public TO_Cartera(Long idCorrCartera, String idClaseUnidadUsoT, String idTipoCarteraT) {
        this.idCorrCartera = idCorrCartera;
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
        this.idTipoCarteraT = idTipoCarteraT;
    }

    public String getIdClaseUnidadUsoT() {
        return idClaseUnidadUsoT;
    }

    public void setIdClaseUnidadUsoT(String idClaseUnidadUsoT) {
        this.idClaseUnidadUsoT = idClaseUnidadUsoT;
    }

    public Long getIdCorrCartera() {
        return idCorrCartera;
    }

    public void setIdCorrCartera(Long idCorrCartera) {
        this.idCorrCartera = idCorrCartera;
    }

    public String getIdTipoCarteraT() {
        return idTipoCarteraT;
    }

    public void setIdTipoCarteraT(String idTipoCarteraT) {
        this.idTipoCarteraT = idTipoCarteraT;
    }
    
    
}
