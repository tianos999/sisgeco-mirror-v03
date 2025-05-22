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
public class TO_RecibosFacturacionDatos2 implements Serializable{
    private Long numInscripcion;
    private String fGetcodigocatastral;
    private Integer numGrupo;
    private Integer idCorrRutaReparto;
    private Integer numSecuenciaReparto;
    private String rutacon;

    public TO_RecibosFacturacionDatos2() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getfGetcodigocatastral() {
        return fGetcodigocatastral;
    }

    public void setfGetcodigocatastral(String fGetcodigocatastral) {
        this.fGetcodigocatastral = fGetcodigocatastral;
    }

    public Integer getNumGrupo() {
        return numGrupo;
    }

    public void setNumGrupo(Integer numGrupo) {
        this.numGrupo = numGrupo;
    }

    public Integer getIdCorrRutaReparto() {
        return idCorrRutaReparto;
    }

    public void setIdCorrRutaReparto(Integer idCorrRutaReparto) {
        this.idCorrRutaReparto = idCorrRutaReparto;
    }

    public Integer getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(Integer numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public String getRutacon() {
        return rutacon;
    }

    public void setRutacon(String rutacon) {
        this.rutacon = rutacon;
    }
}
