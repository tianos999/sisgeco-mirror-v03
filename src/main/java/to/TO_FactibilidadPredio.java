/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author pablojesus
 */
public class TO_FactibilidadPredio {

    private String direccionPredio;
    private String direccionSolicitud;
    private Long numPredio;
    private Long numFactibilidad;
    private String nombreSolicitante;
    private String tipoServicioFactibleT;
    private String idTipoServicioFactibleT;

    public TO_FactibilidadPredio() {
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getDireccionSolicitud() {
        return direccionSolicitud;
    }

    public void setDireccionSolicitud(String direccionSolicitud) {
        this.direccionSolicitud = direccionSolicitud;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public String getIdTipoServicioFactibleT() {
        return idTipoServicioFactibleT;
    }

    public void setIdTipoServicioFactibleT(String idTipoServicioFactibleT) {
        this.idTipoServicioFactibleT = idTipoServicioFactibleT;
    }

    public String getTipoServicioFactibleT() {
        return tipoServicioFactibleT;
    }

    public void setTipoServicioFactibleT(String tipoServicioFactibleT) {
        this.tipoServicioFactibleT = tipoServicioFactibleT;
    }
}
