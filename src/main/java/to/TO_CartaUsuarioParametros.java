/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package to;

import java.io.Serializable;

/**
 *
 * @author jacostap
 */
public class TO_CartaUsuarioParametros implements Serializable{
    private Long idCorrCartaUsuario;
    private String nombreTitularSuministro;
    private String direccionSuministro;
    private String asuntoCarta;
    private String referenciaCarta;
    private String cabeceraCarta;
    private String cuerpoCarta;
    
    public TO_CartaUsuarioParametros() {
    }

    public Long getIdCorrCartaUsuario() {
        return idCorrCartaUsuario;
    }

    public void setIdCorrCartaUsuario(Long idCorrCartaUsuario) {
        this.idCorrCartaUsuario = idCorrCartaUsuario;
    }
    
    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public String getDireccionSuministro() {
        return direccionSuministro;
    }

    public void setDireccionSuministro(String direccionSuministro) {
        this.direccionSuministro = direccionSuministro;
    }

    public String getAsuntoCarta() {
        return asuntoCarta;
    }

    public void setAsuntoCarta(String asuntoCarta) {
        this.asuntoCarta = asuntoCarta;
    }

    public String getReferenciaCarta() {
        return referenciaCarta;
    }

    public void setReferenciaCarta(String referenciaCarta) {
        this.referenciaCarta = referenciaCarta;
    }

    public String getCabeceraCarta() {
        return cabeceraCarta;
    }

    public void setCabeceraCarta(String cabeceraCarta) {
        this.cabeceraCarta = cabeceraCarta;
    }

    public String getCuerpoCarta() {
        return cuerpoCarta;
    }

    public void setCuerpoCarta(String cuerpoCarta) {
        this.cuerpoCarta = cuerpoCarta;
    }
    
}
