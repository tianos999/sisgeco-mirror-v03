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
public class TO_OficioRptaSolicitud implements Serializable {

    private TO_OficioRpta oficioRpta;
    private List<TO_SolicitudServicioDatosComplementarios> listDatosComplementarios;
    private TO_SolicitudServicio solicitudServicio;
    private List<TO_OficioRptaDetalleServicios> listOficioRptaDetalleServicioses;
    private List<TO_SolicitudServicioTipoUso> listaUnidadesUso;

    public TO_OficioRptaSolicitud() {
    }

    public TO_OficioRptaSolicitud(TO_OficioRpta oficioRpta, List<TO_SolicitudServicioDatosComplementarios> listDatosComplementarios, TO_SolicitudServicio solicitudServicio, List<TO_OficioRptaDetalleServicios> listOficioRptaDetalleServicioses) {
        this.oficioRpta = oficioRpta;
        this.listDatosComplementarios = listDatosComplementarios;
        this.solicitudServicio = solicitudServicio;
        this.listOficioRptaDetalleServicioses = listOficioRptaDetalleServicioses;
    }

    public List<TO_SolicitudServicioDatosComplementarios> getListDatosComplementarios() {
        return listDatosComplementarios;
    }

    public void setListDatosComplementarios(List<TO_SolicitudServicioDatosComplementarios> listDatosComplementarios) {
        this.listDatosComplementarios = listDatosComplementarios;
    }

    public List<TO_OficioRptaDetalleServicios> getListOficioRptaDetalleServicioses() {
        return listOficioRptaDetalleServicioses;
    }

    public void setListOficioRptaDetalleServicioses(List<TO_OficioRptaDetalleServicios> listOficioRptaDetalleServicioses) {
        this.listOficioRptaDetalleServicioses = listOficioRptaDetalleServicioses;
    }

    public TO_OficioRpta getOficioRpta() {
        return oficioRpta;
    }

    public void setOficioRpta(TO_OficioRpta oficioRpta) {
        this.oficioRpta = oficioRpta;
    }

    public TO_SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(TO_SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public List<TO_SolicitudServicioTipoUso> getListaUnidadesUso() {
        return listaUnidadesUso;
}

    public void setListaUnidadesUso(List<TO_SolicitudServicioTipoUso> listaUnidadesUso) {
        this.listaUnidadesUso = listaUnidadesUso;
    }

}
