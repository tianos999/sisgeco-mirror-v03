/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import reportes.beans.DatosAdjuntosSolicitud;

/**
 *
 * @author pjatoche
 */
public class TO_DocumentoAdjuntosSolicitud implements Serializable {

    private long numSolicitud;
    private String serviciosSolicitados;
    private TO_ObjetoTipo estadoSolicitud;
    private List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud;

    public List<DatosAdjuntosSolicitud> getListaDatosAdjuntosSolicitud() {
        return listaDatosAdjuntosSolicitud;
    }

    public void setListaDatosAdjuntosSolicitud(List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud) {
        this.listaDatosAdjuntosSolicitud = listaDatosAdjuntosSolicitud;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getServiciosSolicitados() {
        return serviciosSolicitados;
    }

    public void setServiciosSolicitados(String serviciosSolicitados) {
        this.serviciosSolicitados = serviciosSolicitados;
    }

    public TO_ObjetoTipo getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(TO_ObjetoTipo estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }
}
