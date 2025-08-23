package to;

import java.io.Serializable;

/**
 *
 * @author aandres
 */
public class TO_AccionIncidencia implements Serializable {

    private Long numSeguimientoIncidencia;
    private String fecha;
    private String accion;

    public Long getNumSeguimientoIncidencia() {
        return numSeguimientoIncidencia;
    }

    public void setNumSeguimientoIncidencia(Long numSeguimientoIncidencia) {
        this.numSeguimientoIncidencia = numSeguimientoIncidencia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

}
