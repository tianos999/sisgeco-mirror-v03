/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.List;
import to.TO_ObjetoTipo;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class SuministroSecuenciaRutasLecturas implements Serializable {

    private TO_SuministroHeader suministroHeader;
    private List<TO_ObjetoTipo> listaRutas;
    private String numCorrRutaLectura;
    private String numRutaLectura;
    private String secuenciaLectura;
    private String sectorComercialSuministro;
    private String sectorComercialRuta;
    private String observacion;

    public SuministroSecuenciaRutasLecturas() {
    }

    public void setListaRutas(List<TO_ObjetoTipo> listaRutas) {
        this.listaRutas = listaRutas;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public List<TO_ObjetoTipo> getListaRutas() {
        return listaRutas;
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public String getNumCorrRutaLectura() {
        return numCorrRutaLectura;
    }

    public void setNumCorrRutaLectura(String numCorrRutaLectura) {
        this.numCorrRutaLectura = numCorrRutaLectura;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getSecuenciaLectura() {
        return secuenciaLectura;
    }

    public void setSecuenciaLectura(String secuenciaLectura) {
        this.secuenciaLectura = secuenciaLectura;
    }

    public void setNumRutaLectura(String numRutaLectura) {
        this.numRutaLectura = numRutaLectura;
    }

    public String getNumRutaLectura() {
        return numRutaLectura;
    }

    public String getSectorComercialSuministro() {
        return sectorComercialSuministro;
    }

    public void setSectorComercialSuministro(String sectorComercialSuministro) {
        this.sectorComercialSuministro = sectorComercialSuministro;
    }

    public String getSectorComercialRuta() {
        return sectorComercialRuta;
    }

    public void setSectorComercialRuta(String sectorComercialRuta) {
        this.sectorComercialRuta = sectorComercialRuta;
    }
}
