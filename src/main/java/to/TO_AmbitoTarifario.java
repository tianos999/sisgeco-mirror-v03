/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;

/**
 *
 * @author kelly
 */
public class TO_AmbitoTarifario {

    long idAmbitoTarifario;
    Double cargoFijo;
    String descripcion;
    boolean habilitado;
    List<TO_AmbitoTarifarioCategoria> listTO_AmbitoTarifaCategoria;


    public Double getCargoFijo() {
        return cargoFijo;
    }

    public void setCargoFijo(Double cargoFijo) {
        this.cargoFijo = cargoFijo;
    }

    public List<TO_AmbitoTarifarioCategoria> getListTO_AmbitoTarifaCategoria() {
        return listTO_AmbitoTarifaCategoria;
    }

    public void setListTO_AmbitoTarifaCategoria(List<TO_AmbitoTarifarioCategoria> listTO_AmbitoTarifaCategoria) {
        this.listTO_AmbitoTarifaCategoria = listTO_AmbitoTarifaCategoria;
    }
    
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public long getIdAmbitoTarifario() {
        return idAmbitoTarifario;
    }

    public void setIdAmbitoTarifario(long idAmbitoTarifario) {
        this.idAmbitoTarifario = idAmbitoTarifario;
    }



}
