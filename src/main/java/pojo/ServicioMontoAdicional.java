/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbServicio;
import java.io.Serializable;

/**
 *
 * @author Luis Gabriel
 */
public class ServicioMontoAdicional implements Serializable{
    private TbServicio tbServicio;
    private Double montoAdicional;

    public ServicioMontoAdicional() {
    }

    public TbServicio getTbServicio() {
        return tbServicio;
    }

    public void setTbServicio(TbServicio tbServicio) {
        this.tbServicio = tbServicio;
    }

    public Double getMontoAdicional() {
        return montoAdicional;
    }

    public void setMontoAdicional(Double montoAdicional) {
        this.montoAdicional = montoAdicional;
    }
    
}
