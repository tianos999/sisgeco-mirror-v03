/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbCompraVales;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.Date;
import java.util.List;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import pojo.Solicitud;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import pojo.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.mac_TableBeanBinding_Solicitudes_Reclamos;

/**
 *
 * @author cesar
 */
public interface AdministrarSolicitudesDAOLocal {

    public void derivarSolicitud(Session s, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws HibernateException;

    public void derivarSolicitudSinTx(Session s, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws HibernateException;

    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitud(Session s, Long numSolicitud) throws HibernateException;

    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Session s, Long numSolicitud, String idAreaSig,int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws RuntimeException;

    public TbSolicitudServicio buscarSolicitudServicio(Session s, long num_solicitud);

    public TbSolicitudServicio buscarSolicitudServicio_DC(Session s, long num_solicitud);

    public TbSolicitudServicio buscarSolicitudServicio_SS(Session s, long num_solicitud);
    
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(Session s, long num_solicitud);
    
    public void solicitudHabilitadaParaConvertirseReclamo(Session s, long num_solicitud_reclamo, String id_estado_atencion_t);
    
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(Session s, long num_solicitud_reclamo);
            
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(Session s, long num_solicitud_reclamo);

    public TbSolicitudServicio buscarSolicitudServicio_OficioRpta(Session s, long num_solicitud);

    public Long buscarNumSolInicial_Sol(Session s, long numSolicitud) throws Exception;

    public Long buscarNumSolInicial_Contrato(Session s, long numContrato) throws Exception;

    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(Session s, long num_solicitud);

    public boolean actualizarSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio) throws Exception;

    public int buscarIdAreaActual_Solicitud(Session s, long num_solicitud) throws RuntimeException;

//    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(Session s, long num_solicitud) throws HibernateException;
    public String buscarServicios_SolicitudSep(Session s, long num_solicitud) throws HibernateException;

    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(Session s, long numSolicitud);

    public TbServicio buscarServicio(Session s, int num_servicio) throws RuntimeException;

    public TbServicio buscarServicioComoConcepto(Session s, long numConcepto);

    public boolean tieneAsientoServicioFactColaCob(Session s, int numServicio) throws RuntimeException;

    public void validacionAsientoServicioFactColaCob(Session s, int numServicio) throws ExceptionComercial;

    public void actualizarServicio(Session s, TbServicio servicio) throws Exception;

    public void buscarTodosServicios(Session s) throws Exception;

    public void registrarServicio(Session s, TbServicio servicio) throws Exception;

    public void eliminarServicio(Session s, TbServicio servicio) throws Exception;

    public boolean existeSolicitud(Session s, Long numSolicitud) throws HibernateException;

    public Boolean registrarSolicitudServicio(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio, TbReciboColateral tbReciboColateral, TbCompraVales tbCompraVales) throws Exception;

    public boolean solicitaConsumoAguaNoFacturado(ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio);

    public void actualizarSolicitud(Session s, TbSolicitudServicio tbSolicitudServicio, TbReciboColateral tbReciboColateral)throws Exception;

    public String getSiguienteCodReciboColateral(Session s, String serieColateral) throws HibernateException;

    public Boolean buscarSolicitudConFactibilidadPredio(Session s, long num_solicitud) throws RuntimeException;

    public Long buscarEstablecimientoByIdContratoSuministro(Session s, Long idCorrNumContratoSuministro) throws RuntimeException;

    public TbSolicitudClienteRucEstablecimiento buscarTbSolicitudClienteRucEstablecimiento(Session s, Long idSolicitudEstablecimiento) throws RuntimeException;

    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Session s, Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception;
    
    public TbInformeTecnicoOperacional buscarInformeOperacional(Session s, long num_informe);
    
    public List<TbSolicitudServicio> buscarSolicitudesPorSuministroYServicio(Session s, long numSuministro, long numServico) throws Exception;
    
    public Boolean suministroTieneSolicitudesPendientesPorServicio(Session s, long numSuministro, long numServico) throws Exception;
    
    public Long buscarPrimeraSolicitudPendientePorSuministroYServicio(Session s, long numSuministro, long numServico) throws Exception;
    
    public Long buscarPrimeraSolicitudPendientePorReclamoYServicio(Session s, long numReclamo, long numServico) throws Exception;
    
    public List<TbSolicitudServicioReclamo> buscarSolicitudesReclamos(Session s, Integer idProvincia, Integer idDistrito) throws Exception;
    
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception;
    
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Session s, Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception;
    
    public void derivarSolicitud(Session s, Long numSolicitud, Date fecha, String tareaAreaActual, String idAreaSiguienteT, String tareaAreaSiguiente, String idUsuario);
    
    public void registrarComportamientoComercial(Session s, TbSuministro tbSuministro, String tareaRealizada, Date fecha,  String idTipoAnexo, Object numAnexo, String idUsuario);
    
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(Session s, long numReclamo);
    
    public TbClienteOficinaVirtual buscarTbClienteOficinaVirtual(Session s, Long idCorrClienteOficinaVirtual);
}
