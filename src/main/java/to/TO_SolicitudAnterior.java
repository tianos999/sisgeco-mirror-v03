/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.List;
import reportes.beans.DatosAdjuntosSolicitud;

/**
 *
 * @author christian
 */
public class TO_SolicitudAnterior {

    private TO_SolicitudServicio solicitudServicio;
    private List<TO_SolicitudAnteriorDatosComplementarios> listDatosComplementarios;
    private List<TO_SolicitudServiciosSolicitados> listaColateralesSolicitados;
    private List<TO_SolicitudServiciosSolicitados> listaActividadesSolicitados;
    private List<DatosAdjuntosSolicitud> listDocumentosAdjuntos;
    private String oficioNumero;
    private String oficioNumeroLocal;
    private String oficioAnio;

    public TO_SolicitudAnterior() {
    }

    public TO_SolicitudAnterior(TO_SolicitudServicio solicitudServicio, List<TO_SolicitudAnteriorDatosComplementarios> listDatosComplementarios) {
        this.solicitudServicio = solicitudServicio;
        this.listDatosComplementarios = listDatosComplementarios;
    }

    public TO_SolicitudAnterior(TO_SolicitudServicio solicitudServicio, List<TO_SolicitudAnteriorDatosComplementarios> listDatosComplementarios, List<TO_SolicitudServiciosSolicitados> listaColateralesSolicitados, List<TO_SolicitudServiciosSolicitados> listaActividadesSolicitados, List<DatosAdjuntosSolicitud> listDocumentosAdjuntos) {
        this.solicitudServicio = solicitudServicio;
        this.listDatosComplementarios = listDatosComplementarios;
        this.listaColateralesSolicitados = listaColateralesSolicitados;
        this.listaActividadesSolicitados = listaActividadesSolicitados;
        this.listDocumentosAdjuntos = listDocumentosAdjuntos;
    }

    public TO_SolicitudAnterior(TO_SolicitudServicio solicitudServicio, List<TO_SolicitudAnteriorDatosComplementarios> listDatosComplementarios, List<TO_SolicitudServiciosSolicitados> listaColateralesSolicitados, List<TO_SolicitudServiciosSolicitados> listaActividadesSolicitados, List<DatosAdjuntosSolicitud> listDocumentosAdjuntos, String oficioNumero, String oficioAnio) {
        this.solicitudServicio = solicitudServicio;
        this.listDatosComplementarios = listDatosComplementarios;
        this.listaColateralesSolicitados = listaColateralesSolicitados;
        this.listaActividadesSolicitados = listaActividadesSolicitados;
        this.listDocumentosAdjuntos = listDocumentosAdjuntos;
        this.oficioNumero = oficioNumero;
        this.oficioAnio = oficioAnio;
    }

    public List<TO_SolicitudAnteriorDatosComplementarios> getListDatosComplementarios() {
        return listDatosComplementarios;
    }

    public void setListDatosComplementarios(List<TO_SolicitudAnteriorDatosComplementarios> listDatosComplementarios) {
        this.listDatosComplementarios = listDatosComplementarios;
    }

    public TO_SolicitudServicio getSolicitudServicio() {
        return solicitudServicio;
    }

    public void setSolicitudServicio(TO_SolicitudServicio solicitudServicio) {
        this.solicitudServicio = solicitudServicio;
    }

    public List<TO_SolicitudServiciosSolicitados> getListaActividadesSolicitados() {
        return listaActividadesSolicitados;
    }

    public void setListaActividadesSolicitados(List<TO_SolicitudServiciosSolicitados> listaActividadesSolicitados) {
        this.listaActividadesSolicitados = listaActividadesSolicitados;
    }

    public List<TO_SolicitudServiciosSolicitados> getListaColateralesSolicitados() {
        return listaColateralesSolicitados;
    }

    public void setListaColateralesSolicitados(List<TO_SolicitudServiciosSolicitados> listaColateralesSolicitados) {
        this.listaColateralesSolicitados = listaColateralesSolicitados;
    }

    public List<DatosAdjuntosSolicitud> getListDocumentosAdjuntos() {
        return listDocumentosAdjuntos;
    }

    public void setListDocumentosAdjuntos(List<DatosAdjuntosSolicitud> listDocumentosAdjuntos) {
        this.listDocumentosAdjuntos = listDocumentosAdjuntos;
    }

    public String getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(String oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    public String getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(String oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public String getOficioNumeroLocal() {
        return oficioNumeroLocal;
    }

    public void setOficioNumeroLocal(String oficioNumeroLocal) {
        this.oficioNumeroLocal = oficioNumeroLocal;
    }
}
