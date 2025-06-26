/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.recurso;

import java.io.Serializable;
import java.util.List;

import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import reportes.beans.DatosAdjuntosSolicitud;

/**
 *
 * @author pablojesus
 */
public class ObjetoRegistrarSolicitudCT implements Serializable {

    private TbSolicitudServicio tbSolicitudServicio;
    private List<TbSolicitudServiciosSolicitados> listaServicios;
    private TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante;
    private TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante;
    private String establecimiento;
    private Long numInscripcion;
    private List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos;

    public ObjetoRegistrarSolicitudCT() {
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbSolicitudDatosComplementarios getTbSolicitudDatosComplementariosRepresentante() {
        return tbSolicitudDatosComplementariosRepresentante;
    }

    public void setTbSolicitudDatosComplementariosRepresentante(TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante) {
        this.tbSolicitudDatosComplementariosRepresentante = tbSolicitudDatosComplementariosRepresentante;
    }

    public TbSolicitudDatosComplementarios getTbSolicitudDatosComplementariosSolicitante() {
        return tbSolicitudDatosComplementariosSolicitante;
    }

    public void setTbSolicitudDatosComplementariosSolicitante(TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante) {
        this.tbSolicitudDatosComplementariosSolicitante = tbSolicitudDatosComplementariosSolicitante;
    }

    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public List<TbSolicitudServiciosSolicitados> getListaServicios() {
        return listaServicios;
    }

    public void setListaServicios(List<TbSolicitudServiciosSolicitados> listaServicios) {
        this.listaServicios = listaServicios;
    }

    public List<DatosAdjuntosSolicitud> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosAdjuntosSolicitud> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }
}
