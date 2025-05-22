/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author EYLER CRUZ
 */
public class TO_presion_continuidad implements Serializable {
    
    public Integer id_corr_presion_continuidad_s;
    public BigInteger suministro_s;
    public Date fecha_presion_s;
    public String hora_s;
    public Float presion_s;
    public Float continuidad_s;

    public TO_presion_continuidad() {
    }
 
    public Integer getId_corr_presion_continuidad_s() {
        return id_corr_presion_continuidad_s;
    }

    public void setId_corr_presion_continuidad_s(Integer id_corr_presion_continuidad_s) {
        this.id_corr_presion_continuidad_s = id_corr_presion_continuidad_s;
    }

    public BigInteger getSuministro_s() {
        return suministro_s;
    }

    public void setSuministro_s(BigInteger suministro_s) {
        this.suministro_s = suministro_s;
    }

    public Date getFecha_presion_s() {
        return fecha_presion_s;
    }

    public void setFecha_presion_s(Date fecha_presion_s) {
        this.fecha_presion_s = fecha_presion_s;
    }

    public String getHora_s() {
        return hora_s;
    }

    public void setHora_s(String hora_s) {
        this.hora_s = hora_s;
    }

    public Float getPresion_s() {
        return presion_s;
    }

    public void setPresion_s(Float presion_s) {
        this.presion_s = presion_s;
    }

    public Float getContinuidad_s() {
        return continuidad_s;
    }

    public void setContinuidad_s(Float continuidad_s) {
        this.continuidad_s = continuidad_s;
    }
    
    
}
