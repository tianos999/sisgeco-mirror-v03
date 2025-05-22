/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_AdmUnidUsoSuministro implements Serializable {

    private Long numInscripcion;
    private TO_UnidadUso unidadUso;
    private List<TO_UnidadUso> listaUnidadesUsoSuministro;
    private boolean manual;
    private Double nuevoProrrateo;

    public TO_AdmUnidUsoSuministro() {
    }

    public List<TO_UnidadUso> getListaUnidadesUsoSuministro() {
        return listaUnidadesUsoSuministro;
    }

    public void setListaUnidadesUsoSuministro(List<TO_UnidadUso> listaUnidadesUsoSuministro) {
        this.listaUnidadesUsoSuministro = listaUnidadesUsoSuministro;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TO_UnidadUso getUnidadUso() {
        return unidadUso;
    }

    public void setUnidadUso(TO_UnidadUso unidadUso) {
        this.unidadUso = unidadUso;
    }

    public void setManual(boolean manual) {
        this.manual = manual;
    }

    public void setNuevoProrrateo(Double nuevoProrrateo) {
        this.nuevoProrrateo = nuevoProrrateo;
    }

    public Double getNuevoProrrateo() {
        return nuevoProrrateo;
    }

    public boolean isManual() {
        return manual;
    }
}
