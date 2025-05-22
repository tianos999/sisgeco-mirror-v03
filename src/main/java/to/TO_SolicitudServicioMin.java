/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

/**
 *
 * @author pjatoche
 */
public class TO_SolicitudServicioMin {

    private Long numSolicitud;
    private TO_ObjetoTipo estadoSolicitud;
    private String fechaEmision;
    private String nombreSolicitante;
    private String numDocSolicitante;
    private String direccionSolicitante;
    private String reciboColateral;
    private String fechaVencimientoRecibo;
    private TO_ObjetoTipo estadoRecibo;

    public TO_SolicitudServicioMin() {
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public TO_ObjetoTipo getEstadoRecibo() {
        return estadoRecibo;
    }

    public void setEstadoRecibo(TO_ObjetoTipo estadoRecibo) {
        this.estadoRecibo = estadoRecibo;
    }

    public TO_ObjetoTipo getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(TO_ObjetoTipo estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public String getFechaVencimientoRecibo() {
        return fechaVencimientoRecibo;
    }

    public void setFechaVencimientoRecibo(String fechaVencimientoRecibo) {
        this.fechaVencimientoRecibo = fechaVencimientoRecibo;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getReciboColateral() {
        return reciboColateral;
    }

    public void setReciboColateral(String reciboColateral) {
        this.reciboColateral = reciboColateral;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getNumDocSolicitante() {
        return numDocSolicitante;
    }

    public void setNumDocSolicitante(String numDocSolicitante) {
        this.numDocSolicitante = numDocSolicitante;
    }
}
