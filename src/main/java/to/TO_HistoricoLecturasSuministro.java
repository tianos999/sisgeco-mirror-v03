/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigInteger;

/**
 *
 * @author kelly
 */
public class TO_HistoricoLecturasSuministro {
    private BigInteger numInscripcion;
    private int periodoAnio;
    private int periodoMes;
    private String idTipoLectura;  
    private int idProvincia;
    private int idDistrito;
    private String descProvincia;
    private String descDistrito;

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    
    
    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoLectura() {
        return idTipoLectura;
    }

    public void setIdTipoLectura(String idTipoLectura) {
        this.idTipoLectura = idTipoLectura;
    }

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getPeriodoAnio() {
        return periodoAnio;
    }

    public void setPeriodoAnio(int periodoAnio) {
        this.periodoAnio = periodoAnio;
    }

    public int getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(int periodoMes) {
        this.periodoMes = periodoMes;
    }

}
