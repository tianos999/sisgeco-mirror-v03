/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author edwinrogger
 */
public class TO_ConexionDesagueIDI implements Serializable{
    
    private Long numinscripcion;
    private String situacion;
    private String marcotapa;
    private String material; 
    private String ubicacion;
    private String estadocaja;
    private String tipocaja;
    private boolean trampagrasa;
    
    public TO_ConexionDesagueIDI(){}

    public String getSituacion() {
        return situacion;
    }

    public void setSituacion(String situacion) {
        this.situacion = situacion;
    }

    public String getMarcotapa() {
        return marcotapa;
    }

    public void setMarcotapa(String marcotapa) {
        this.marcotapa = marcotapa;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEstadocaja() {
        return estadocaja;
    }

    public void setEstadocaja(String estadocaja) {
        this.estadocaja = estadocaja;
    }

    public String getTipocaja() {
        return tipocaja;
    }

    public void setTipocaja(String tipocaja) {
        this.tipocaja = tipocaja;
    }

    public boolean isTrampagrasa() {
        return trampagrasa;
    }

    public void setTrampagrasa(boolean trampagrasa) {
        this.trampagrasa = trampagrasa;
    }

    public Long getNuminscripcion() {
        return numinscripcion;
    }

    public void setNuminscripcion(Long num_inscripcion) {
        this.numinscripcion = num_inscripcion;
    }
    
    
    
}
