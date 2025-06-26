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
public interface FacadeSolicitudesLocal {

    public boolean derivarSolicitud(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception;

    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitudes(long numSolicitud) throws Exception;

    public TO_RecorridoSolicitud buscarRecorridoSolicitud(Long numSolicitud) throws Exception;

    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Long numSolicitud, String idAreaSig, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws Exception;

    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(String idAreaSig) throws Exception;

    public TbSolicitudServicio buscarSolicitudServicio(long num_solicitud) throws Exception;

    public TO_SolicitudServicioMin buscarSolicitudServicioAnular(long num_solicitud);

    public TbSolicitudServicio buscarSolicitudServicio_DC(long num_solicitud) throws Exception;
    
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(long num_solicitud) throws Exception;
    
    public void solicitudHabilitadaParaConvertirseReclamo(long num_solicitud_reclamo, String id_estado_atencion_t) throws Exception;
    
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(long num_solicitud_reclamo) throws Exception;
    
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(long num_solicitud_reclamo) throws Exception;        

    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(long num_solicitud) throws Exception;

    public int buscarIdAreaActual_Solicitud(long num_solicitud) throws ExceptionComercial, Exception;

    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(long num_solicitud) throws Exception;

    public TbServicio buscarServicio(int num_servicio) throws Exception;

    public void actualizarServicio(TbServicio servicio) throws Exception;

    public void buscarTodosServicios() throws Exception;

    public void registrarServicio(TbServicio servicio) throws Exception;

    public void eliminarServicio(TbServicio servicio) throws Exception;

    public SolicitudAtencion buscarDatosSolicitudAtencion(int idArea, Long numSolicitud) throws RuntimeException;

    public SolicitudAtencion buscarDatosSolicitudDerivadaAlCliente(Long numSolicitud, Integer areasPermitidas) throws RuntimeException;

    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(long numSolicitud) throws Exception;

    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception;

    public TO_SuministroHeader buscarTitularSuministroReclamo(long num_inscripcion) throws ExceptionComercial, Exception;
    
    public void anularSolicitudServicio(long numSolicitud, String motivo);

    public void actualizarDocumentosAdjuntosSolicitud(TO_DocumentoAdjuntosSolicitud todas);

    public SolicitudAtencion buscarDatosSolicitudAtencion(Long numSolicitud) throws RuntimeException;

    public boolean validarAsientoDeServicio(int numServicio);

    public ObjetoRegistrarSolicitudServicio facturarCargosCtaCte(long suministro, long[] cargos) throws Exception, ExceptionComercial;

    public ObjetoRegistrarSolicitudServicio facturarCorteReaperturaParaConvenio(long suministro, long[] servicios);

    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaProxMes(long suministro, long[] servicios);

    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaSimple(long suministro, long[] servicios);
    
    public TbInformeTecnicoOperacional buscarInformeOperacional(long num_informe) throws Exception;

    public TO_SolicitudServicioComprobante buscarSolicitudServicioComprobante(long num_solicitud);
    
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(long numReclamo) throws Exception;
    
    public void validandoCierreOficinaDeRecaudacion(int idProvincia, int idDistrito) throws Exception;

}
