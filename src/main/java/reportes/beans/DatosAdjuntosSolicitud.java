/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reportes.beans;

import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author pjatoche
 */
public class DatosAdjuntosSolicitud implements Serializable {

    private BigInteger numSolicitud;
    private String idDato;
    private String descripcionDato;
    private Boolean flagRecibido;
    private String numero;
    private String fecha;
    private String lugar;
    private String especifiqueDato;

    public DatosAdjuntosSolicitud() {
    }

    public String getDescripcionDato() {
        return descripcionDato;
    }

    public void setDescripcionDato(String descripcionDato) {
        this.descripcionDato = descripcionDato;
    }

    public String getIdDato() {
        return idDato;
    }

    public void setIdDato(String idDato) {
        this.idDato = idDato;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public BigInteger getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(BigInteger numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Boolean getFlagRecibido() {
        return flagRecibido;
    }

    public void setFlagRecibido(Boolean flagRecibido) {
        this.flagRecibido = flagRecibido;
    }

    public String getEspecifiqueDato() {
        return especifiqueDato;
    }

    public void setEspecifiqueDato(String especifiqueDato) {
        this.especifiqueDato = especifiqueDato;
    }
    

    @Override
    public String toString() {
        return "DatosAdjuntosSolicitud{" + "numSolicitud=" + numSolicitud + ", idDato=" + idDato + ", descripcionDato=" + descripcionDato + ", flagRecibido=" + flagRecibido + ", numero=" + numero + ", fecha=" + fecha + ", lugar=" + lugar +", especifiqueDato=" + especifiqueDato + '}';
    }
}