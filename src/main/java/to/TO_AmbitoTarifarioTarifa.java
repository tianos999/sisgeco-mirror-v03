/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author kelly
 */
public class TO_AmbitoTarifarioTarifa {

    long idAmbitoTarifarioTarifa;
    long idAmbitoTarifarioCat;
    String idTipoServicio;
    String descTipoServicio;
    int rangoMin;
    int rangoMax;
    Double tarifa;
    int operacion;

    
    public TO_AmbitoTarifarioTarifa(){
        
    }
    
    public TO_AmbitoTarifarioTarifa(long idAmbitoTarifarioTarifa) {
        this.idAmbitoTarifarioTarifa = idAmbitoTarifarioTarifa;
    }

    public String getDescTipoServicio() {
        return descTipoServicio;
    }

    public void setDescTipoServicio(String descTipoServicio) {
        this.descTipoServicio = descTipoServicio;
    }

    public long getIdAmbitoTarifarioCat() {
        return idAmbitoTarifarioCat;
    }

    public void setIdAmbitoTarifarioCat(long idAmbitoTarifarioCat) {
        this.idAmbitoTarifarioCat = idAmbitoTarifarioCat;
    }

    public long getIdAmbitoTarifarioTarifa() {
        return idAmbitoTarifarioTarifa;
    }

    public void setIdAmbitoTarifarioTarifa(long idAmbitoTarifarioTarifa) {
        this.idAmbitoTarifarioTarifa = idAmbitoTarifarioTarifa;
    }

    public String getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(String idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public int getRangoMax() {
        return rangoMax;
    }

    public void setRangoMax(int rangoMax) {
        this.rangoMax = rangoMax;
    }

    public int getRangoMin() {
        return rangoMin;
    }

    public void setRangoMin(int rangoMin) {
        this.rangoMin = rangoMin;
    }

    public Double getTarifa() {
        return tarifa;
    }

    public void setTarifa(Double tarifa) {
        this.tarifa = tarifa;
    }

    public int getOperacion() {
        return operacion;
    }

    public void setOperacion(int operacion) {
        this.operacion = operacion;
    }
}
