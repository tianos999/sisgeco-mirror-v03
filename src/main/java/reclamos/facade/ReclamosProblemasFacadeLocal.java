/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.facade;

import comercial.entity.TbIncidencia;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbProblema;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbZonalCartas;
import exceptions.ExceptionComercial;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import pojo.DataQuejaProblemaReclamo;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSuministroProblema;
import pojo.DataSuministroReclamo;
import pojo.DatosDerivarReclamo;
import pojo.DatosQuejaSunass;
import pojo.Problema;
import pojo.ProblemaDatos;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaActaExtrajudicial;
import pojo.ReclamoParaApelacion;
import pojo.RespuestaData;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_BuscarProblemaReclamo;
import pojo.mac_TableBeanBinding_Incidencia;
import to.TO_CartaUsuarioParametros;
import to.TO_SeguimientoQueja;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pablojesus
 */
public interface ReclamosProblemasFacadeLocal {

    public ReclamoParaApelacion buscarDatosReclamoParaApelacion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception;

    public void registrarProblema(TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante,TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF() throws Exception;

    public ProblemaDatos buscarDatosProblemaParaConformidad(long numProblema) throws RuntimeException;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion() throws Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA() throws Exception;

//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional() throws Exception;    

    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception;

    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public void eliminarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception;

    public List<TbTipoReclamoProblema> buscarTodos_TipoReclamoProblema() throws Exception;

    public void registrarTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws Exception;

    public void registrarTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception;

    public void registrarTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) throws Exception;

    public List<TbLocalidadParametros> getListaLocalidadParametros() throws Exception;

    public List<TbLocalidad> getListaTbLocalidad() throws Exception;

    public TbTipoReclamoProblema getTbTipoReclamoProblema(Long idCorrTipoReclamoProblema) throws Exception;

    public TO_SeguimientoReclamo buscarSeguimientoReclamo(long numReclamo);

    public Problema buscarProblema(Long numProblema);

    public ReclamoAtencion buscarDatosReclamoParaDerivar(int idArea, long numReclamo);

    public ReclamoAtencion buscarDatosReclamoFinalizacion(long numReclamo);
    
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(long numReclamo);

    public DataSuministroReclamo buscarDataSuministroReclamo(long numInscripcion, Integer idTipoSolicitante, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception;

    public ReclamoParaApelacion buscarDatosRecursoApelacion(Long numRecursoApelacion) throws ExceptionComercial, Exception;

    public TO_SeguimientoReclamo buscarSeguimientoProblema(long numProblema);

    public ProblemaDatos buscarDatosProblema(int tipoDocumento, long numDocumento);

    public ReclamoAtencion buscarDatosProblemaParaDerivar(int idArea, long numProblema);

    public ReclamoAtencion buscarDatosProblemaParaDerivarDesdeCualquierArea(int idArea, long numProblema);

    public TbSeguimientoProblema derivarProblema(DatosDerivarReclamo ddr) throws Exception;

    public DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(long numProblema) throws ParseException;

    public ReclamoParaApelacion buscarDatosRecursoApelacionDesdeResolucionSUNASS(String numResolucionSunass, String anio) throws ExceptionComercial, Exception;

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF() throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblema() throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblemasGenerales() throws Exception;
    
    public List<TbTipoReclamoProblema> getListaProblemasParticulares() throws Exception;

    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(long numApelacion) throws Exception;

    public Long registrarActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) throws Exception;

    public Boolean[] existeDiasNegociacionInspeccion(Boolean requiereInspeccion, Long numInscripcion) throws Exception;

    public void registrarResultadoOrdenTrabajo(long numOrden, String resultado);

    public TO_CartaUsuarioParametros obtenerParametrosCartaUsuario(Long numInscripcion, Long idModeloCartaUsuario) throws Exception;

    public TO_CartaUsuarioParametros registraCartaUsuario(TbZonalCartas tbZonalCartas) throws Exception;

    public TbZonalCartas buscarTbZonalCartas(Long numCarta) throws Exception;
    
    public ReclamoParaActaExtrajudicial buscarDatosReclamoParaRegistrarActaExtrajudicial(long numReclamo) throws ExceptionComercial,Exception;
    
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception;
    
    public RespuestaData respuestaClienteNotificacionAtencionProblema(String token, Boolean conformeInconforme, String observacion) throws Exception;
   
    public void confirmaClienteConformidadProblema(String tokenParaConfirmacion) throws Exception;
    
    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion, String numOrdenServicio, String causaIncumplimentoPlazo, String justificacionIncumplimentoPlazo,String placaHidrojet,Double metraje,Integer tipoConducto, Integer diametroRed,Integer numBuzon,String materialRed) throws Exception;    
    //PARA SOLICITUD DE RECLAMO
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF() throws Exception;  
    
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA() throws Exception;
    
    //para quejas
    public ca_TableBeanBinding_BuscarProblemaReclamo buscarProblemaReclamo(String tipoReclamoProblema,Integer idCorrReclamoProblema,Integer opcion) throws Exception;

    public TO_SeguimientoQueja buscarSeguimientoQueja(long numQueja);
    
    public DatosQuejaSunass buscarDatosRegistroResolucionSunass(String tipoReclamoProblema,Integer idCorrReclamoProblema) throws Exception;
    
    public DataSolicitudImpugnacion buscarDataSolicitudImpugnacion(long numReclamo) throws ExceptionComercial, Exception;
    
    //INCIDENCIAS
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception;
    
    public ReclamoAtencion buscarDatosIncidenciaParaDerivar(int idArea, long numProblema);
    
    public TbSeguimientoIncidencia derivarIncidencia(DatosDerivarReclamo ddr) throws Exception;    
    
    public TO_SeguimientoReclamo buscarSeguimientoIncidencia(long numIncidencia);
    
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Integer idProvincia, Integer idDistrito, String idEstadoAtencion);
}
