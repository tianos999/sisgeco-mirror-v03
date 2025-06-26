/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.util.List;

import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import exceptions.ExceptionComercial;
import mac.business.BussinessSolicitudesLocal;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import pojo.SolicitudAtencion;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import to.TO_DocumentoAdjuntosSolicitud;
import to.TO_RecorridoSolicitud;
import to.TO_SolicitudServicioComprobante;
import to.TO_SolicitudServicioMin;
import to.TO_SuministroHeader;

/**
 *
 * @author cesar
 */
public class FacadeSolicitudes implements FacadeSolicitudesLocal {

    private BussinessSolicitudesLocal bussinessSolicitudesLocal;

    public void setBussinessSolicitudesLocal(BussinessSolicitudesLocal bussinessSolicitudesLocal) {
        this.bussinessSolicitudesLocal = bussinessSolicitudesLocal;
    }

    public BussinessSolicitudesLocal getBussinessSolicitudesLocal() {
        return bussinessSolicitudesLocal;
    }

    @Override
    public boolean derivarSolicitud(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception {
        return bussinessSolicitudesLocal.derivarSolicitud(tbSeguimientoSolicitudServicio);
    }

    @Override
    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitudes(long numSolicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarRecorridoSolicitudes(numSolicitud);
    }

    @Override
    public TO_RecorridoSolicitud buscarRecorridoSolicitud(Long numSolicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarRecorridoSolicitud(numSolicitud);
    }

    @Override
    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Long numSolicitud, String idAreaSig, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws Exception {
        return bussinessSolicitudesLocal.alertarSolicitudesPendientes(numSolicitud, idAreaSig, idProvincia, idDistrito, fechaInicial, fechaFinal);
    }

    @Override
    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(String idAreaSig) throws Exception {
        return bussinessSolicitudesLocal.alertarSolicitudesPendientes(idAreaSig);
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio(long num_solicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarSolicitudServicio(num_solicitud);

    }

    @Override
    public TO_SolicitudServicioMin buscarSolicitudServicioAnular(long num_solicitud) {
        return bussinessSolicitudesLocal.buscarSolicitudServicioAnular(num_solicitud);

    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio_DC(long num_solicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarSolicitudServicio_DC(num_solicitud);

    }
    
    @Override
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(long num_solicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarSolicitudServicioReclamo(num_solicitud);
    }
    
    public void solicitudHabilitadaParaConvertirseReclamo(long num_solicitud_reclamo, String id_estado_atencion_t) throws Exception{
        bussinessSolicitudesLocal.solicitudHabilitadaParaConvertirseReclamo(num_solicitud_reclamo, id_estado_atencion_t);
    }
    
    @Override
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(long num_solicitud_reclamo) throws Exception {
        return bussinessSolicitudesLocal.buscarSolicitudServicioReclamoDocumentosAdjuntos(num_solicitud_reclamo);
    }
    
    @Override
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(long num_solicitud_reclamo) throws Exception {
        return bussinessSolicitudesLocal.buscarSolicitudServicioReclamoRecibos(num_solicitud_reclamo);
    }
    
    @Override
    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(long num_solicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarUltimoSeguimientoSolicitudServicio(num_solicitud);
    }

    @Override
    public int buscarIdAreaActual_Solicitud(long num_solicitud) throws ExceptionComercial, Exception {
        return bussinessSolicitudesLocal.buscarIdAreaActual_Solicitud(num_solicitud);
    }

    @Override
    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(long num_solicitud) throws Exception {
        return bussinessSolicitudesLocal.buscarServicios_Solicitud(num_solicitud);
    }

    @Override
    public TbServicio buscarServicio(int num_servicio) throws Exception {
        return bussinessSolicitudesLocal.buscarServicio(num_servicio);
    }

    @Override
    public void actualizarServicio(TbServicio servicio) throws Exception {
        bussinessSolicitudesLocal.actualizarServicio(servicio);
    }

    @Override
    public void buscarTodosServicios() throws Exception {
        bussinessSolicitudesLocal.buscarTodosServicios();
    }

    @Override
    public void registrarServicio(TbServicio servicio) throws Exception {
        bussinessSolicitudesLocal.registrarServicio(servicio);
    }

    @Override
    public void eliminarServicio(TbServicio servicio) throws Exception {
        bussinessSolicitudesLocal.eliminarServicio(servicio);
    }

    @Override
    public SolicitudAtencion buscarDatosSolicitudAtencion(int idArea, Long numSolicitud) throws RuntimeException {
        return this.bussinessSolicitudesLocal.buscarDatosSolicitudAtencion(idArea, numSolicitud);
    }

    @Override
    public SolicitudAtencion buscarDatosSolicitudDerivadaAlCliente(Long numSolicitud, Integer areasPermitidas) throws RuntimeException {
        return this.bussinessSolicitudesLocal.buscarDatosSolicitudDerivadaAlCliente(numSolicitud, areasPermitidas);
    }

    @Override
    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(long numSolicitud) throws Exception {
        return this.bussinessSolicitudesLocal.buscarSolicitudServiciosSolicitados(numSolicitud);
    }

    @Override
    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception {
        return this.bussinessSolicitudesLocal.verificarNumeroSuministroPasarProblemaAReclamo(numSuministro, idProvincia, idDistrito);
    }

    @Override
    public TO_SuministroHeader buscarTitularSuministroReclamo(long num_inscripcion) throws ExceptionComercial, Exception {
        return bussinessSolicitudesLocal.buscarTitularSuministroReclamo(num_inscripcion);
    }

    @Override
    public void anularSolicitudServicio(long numSolicitud, String motivo) {
        bussinessSolicitudesLocal.anularSolicitudServicio(numSolicitud, motivo);
    }

    @Override
    public void actualizarDocumentosAdjuntosSolicitud(TO_DocumentoAdjuntosSolicitud todas) {
        bussinessSolicitudesLocal.actualizarDocumentosAdjuntosSolicitud(todas);
    }

    @Override
    public SolicitudAtencion buscarDatosSolicitudAtencion(Long numSolicitud) throws RuntimeException {
        return bussinessSolicitudesLocal.buscarDatosSolicitudAtencion(numSolicitud);
    }

    @Override
    public boolean validarAsientoDeServicio(int numServicio) {
        return bussinessSolicitudesLocal.validarAsientoDeServicio(numServicio);
    }

    @Override
    public ObjetoRegistrarSolicitudServicio facturarCargosCtaCte(long suministro, long[] cargos) throws Exception, ExceptionComercial {
        return bussinessSolicitudesLocal.facturarCargosCtaCte(suministro, cargos);
    }

    @Override
    public ObjetoRegistrarSolicitudServicio facturarCorteReaperturaParaConvenio(long suministro, long[] servicios) {
        return bussinessSolicitudesLocal.facturarCorteReaperturaParaConvenio(suministro, servicios);
    }

    @Override
    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaProxMes(long suministro, long[] servicios) {
        return bussinessSolicitudesLocal.registrarSolicitudReaperturaProxMes(suministro, servicios);
    }

    @Override
    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaSimple(long suministro, long[] servicios) {
        return bussinessSolicitudesLocal.registrarSolicitudReaperturaSimple(suministro, servicios);
    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacional(long num_informe) throws Exception {
        return bussinessSolicitudesLocal.buscarInformeOperacional(num_informe);
    }
    
    @Override
    public TO_SolicitudServicioComprobante buscarSolicitudServicioComprobante(long num_solicitud) {
        return bussinessSolicitudesLocal.buscarSolicitudServicioComprobante(num_solicitud);
    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(long numReclamo) throws Exception {
        return this.bussinessSolicitudesLocal.buscarInformeOperacionalByNumReclamo(numReclamo);
    }
    
    @Override
    public void validandoCierreOficinaDeRecaudacion(int idProvincia, int idDistrito) throws Exception {
        this.bussinessSolicitudesLocal.validandoCierreOficinaDeRecaudacion(idProvincia, idDistrito);
    }
}
