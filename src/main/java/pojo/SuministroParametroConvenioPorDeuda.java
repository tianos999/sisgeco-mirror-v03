/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author christian
 */
public class SuministroParametroConvenioPorDeuda {
        private Long numInscripcion;
        private String titular;
        private String tipoSuministro;
        private Boolean flagAutorizaCuotaInicial;
        private Boolean flagAutorizaNumeroCuotas;
        private Boolean flagPermiteUnRecibo;

    public Boolean getFlagAutorizaCuotaInicial() {
        return flagAutorizaCuotaInicial;
    }

    public void setFlagAutorizaCuotaInicial(Boolean flagAutorizaCuotaInicial) {
        this.flagAutorizaCuotaInicial = flagAutorizaCuotaInicial;
    }

    public Boolean getFlagAutorizaNumeroCuotas() {
        return flagAutorizaNumeroCuotas;
    }

    public void setFlagAutorizaNumeroCuotas(Boolean flagAutorizaNumeroCuotas) {
        this.flagAutorizaNumeroCuotas = flagAutorizaNumeroCuotas;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTipoSuministro() {
        return tipoSuministro;
    }

    public void setTipoSuministro(String tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Boolean getFlagPermiteUnRecibo() {
        return flagPermiteUnRecibo;
    }

    public void setFlagPermiteUnRecibo(Boolean flagPermiteUnRecibo) {
        this.flagPermiteUnRecibo = flagPermiteUnRecibo;
    }
        
        
}
