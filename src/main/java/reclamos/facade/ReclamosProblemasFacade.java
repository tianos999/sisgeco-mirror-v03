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
import incidencias.business.IncidenciasBusinessLocal;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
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
import reclamos.business.ProblemasBusinessLocal;
import reclamos.business.ReclamosBusinessLocal;
import to.TO_CartaUsuarioParametros;
import to.TO_SeguimientoQueja;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pablojesus
 */
public class ReclamosProblemasFacade implements ReclamosProblemasFacadeLocal {

    @Autowired
    private ReclamosBusinessLocal reclamosBusinessLocal;
    @Autowired
    private ProblemasBusinessLocal problemasBusinessLocal;    
    @Autowired
    private IncidenciasBusinessLocal incidenciasBusinessLocal;        

    @Override
    public void registrarProblema(TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante,TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception {
        this.problemasBusinessLocal.registrarProblema(tbProblema, tbProblemaSolicitante,tbProblemaDocumentosAdjuntos);
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoProblemaOperacionalGeneral();
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoProblemaParticularComercialNRF();
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoProblemaParticularOperacional();
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoProblemaGeneralComercialNRF();
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblemasGenerales() throws Exception {
        return reclamosBusinessLocal.getListaProblemasGenerales();
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblemasParticulares() throws Exception {
        return reclamosBusinessLocal.getListaProblemasParticulares();
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaProblema() throws Exception {
        return reclamosBusinessLocal.getListaProblema();
    }                

    @Override
    public ProblemaDatos buscarDatosProblemaParaConformidad(long numProblema) throws RuntimeException {
        return problemasBusinessLocal.buscarDatosProblemaParaConformidad(numProblema);
    }

    @Override
    public ProblemaDatos buscarDatosProblema(int tipoDocumento, long numDocumento) throws RuntimeException {
        return problemasBusinessLocal.buscarDatosProblema(tipoDocumento, numDocumento);
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoComercialRelativoFacturacion();
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoComercialParticularNoRelativoFacturacion();
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA() throws Exception {
        return reclamosBusinessLocal.getListaTipoReclamoRelativoVMA();
    }

//    @Override
//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional() throws Exception {
//        return reclamosBusinessLocal.getListaTipoReclamoOperacional();
//    }
    @Override
    public ReclamoParaApelacion buscarDatosReclamoParaApelacion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception {
        return reclamosBusinessLocal.buscarDatosReclamoParaApelacion(numReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    @Override
    public ReclamoParaApelacion buscarDatosRecursoApelacion(Long numRecursoApelacion) throws ExceptionComercial, Exception {
        return reclamosBusinessLocal.buscarDatosRecursoApelacion(numRecursoApelacion);
    }    

    @Override
    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception {
        return reclamosBusinessLocal.buscarTipoReclamoProblema(id);
    }

    @Override
    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        reclamosBusinessLocal.guardarTipoReclamoProblema(reclamoProblema);
    }

    @Override
    public void eliminarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        reclamosBusinessLocal.eliminarTipoReclamoProblema(reclamoProblema);
    }

    @Override
    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        reclamosBusinessLocal.actualizarTipoReclamoProblema(reclamoProblema);
    }

    @Override
    public List<TbTipoReclamoProblema> buscarTodos_TipoReclamoProblema() throws Exception {
        return reclamosBusinessLocal.buscarTodos_TipoReclamoProblema();
    }

    @Override
    public void registrarTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws Exception {
        reclamosBusinessLocal.registrarTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
    }

    @Override
    public void registrarTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception {
        reclamosBusinessLocal.registrarTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
    }

    @Override
    public void registrarTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) throws Exception {
        reclamosBusinessLocal.registrarTbReclamoInspeccionPersona(tbReclamoInspeccionPersona);
    }

    @Override
    public List<TbLocalidadParametros> getListaLocalidadParametros() throws Exception {
        return reclamosBusinessLocal.getListaLocalidadParametros();
    }

    @Override
    public List<TbLocalidad> getListaTbLocalidad() throws Exception {
        return reclamosBusinessLocal.getListaTbLocalidad();
    }

    @Override
    public TbTipoReclamoProblema getTbTipoReclamoProblema(Long idCorrTipoReclamoProblema) throws Exception {
        return reclamosBusinessLocal.getTbTipoReclamoProblema(idCorrTipoReclamoProblema);
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoReclamo(long numReclamo) {
        return reclamosBusinessLocal.buscarSeguimientoReclamo(numReclamo);
    }

    @Override
    public Problema buscarProblema(Long numProblema) {
        return reclamosBusinessLocal.buscarProblema(numProblema);
    }

    @Override
    public ReclamoAtencion buscarDatosReclamoParaDerivar(int idArea, long numReclamo) {
        return reclamosBusinessLocal.buscarDatosReclamoParaDerivar(idArea, numReclamo);
    }

    @Override
    public ReclamoAtencion buscarDatosReclamoFinalizacion(long numReclamo) {
        return reclamosBusinessLocal.buscarDatosReclamoFinalizacion(numReclamo);
    }

    @Override
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(long numReclamo) {
        return reclamosBusinessLocal.buscarUltimoSeguimientoReclamo(numReclamo);
    }

    @Override
    public DataSuministroReclamo buscarDataSuministroReclamo(long numInscripcion, Integer idTipoSolicitante, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception {
        return reclamosBusinessLocal.buscarDataSuministroReclamo(numInscripcion, idTipoSolicitante, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    @Override
    public DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(long numProblema) throws ParseException {
        return problemasBusinessLocal.buscarDatosProblemaParaRegistrarReclamo(numProblema);
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoProblema(long numProblema) {
        return problemasBusinessLocal.buscarSeguimientoProblema(numProblema);
    }

    @Override
    public ReclamoAtencion buscarDatosProblemaParaDerivar(int idArea, long numProblema) {
        return problemasBusinessLocal.buscarDatosProblemaParaDerivar(idArea, numProblema);
    }

    @Override
    public ReclamoAtencion buscarDatosProblemaParaDerivarDesdeCualquierArea(int idArea, long numProblema) {
        return problemasBusinessLocal.buscarDatosProblemaParaDerivarDesdeCualquierArea(idArea, numProblema);
    }

    @Override
    public TbSeguimientoProblema derivarProblema(DatosDerivarReclamo ddr) throws Exception {
        return problemasBusinessLocal.derivarProblema(ddr);
    }

    @Override
    public ReclamoParaApelacion buscarDatosRecursoApelacionDesdeResolucionSUNASS(String numResolucionSunass, String anio) throws ExceptionComercial, Exception {
        return reclamosBusinessLocal.buscarDatosRecursoApelacionDesdeResolucionSUNASS(numResolucionSunass, anio);
    }

    @Override
    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(long numApelacion) throws Exception {
        return reclamosBusinessLocal.buscarTableBeanBindingRecursoApelacion(numApelacion);
    }

    @Override
    public Long registrarActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) throws Exception {
        return reclamosBusinessLocal.registrarActaExtrajudicial(tbReclamoActaExtrajudicial);
    }

    @Override
    public Boolean[] existeDiasNegociacionInspeccion(Boolean requiereInspeccion, Long numInscripcion) throws Exception {
        return reclamosBusinessLocal.existeDiasNegociacionInspeccion(requiereInspeccion, numInscripcion);
    }

    @Override
    public void registrarResultadoOrdenTrabajo(long numOrden, String resultado) {
        problemasBusinessLocal.registrarResultadoOrdenTrabajo(numOrden, resultado);
    }

    @Override
    public TO_CartaUsuarioParametros obtenerParametrosCartaUsuario(Long numInscripcion, Long idModeloCartaUsuario) throws Exception {
        return this.reclamosBusinessLocal.obtenerParametrosCartaUsuario(numInscripcion, idModeloCartaUsuario);
    }

    @Override
    public TO_CartaUsuarioParametros registraCartaUsuario(TbZonalCartas tbZonalCartas) throws Exception {
        return this.reclamosBusinessLocal.registraCartaUsuario(tbZonalCartas);
    }

    @Override
    public TbZonalCartas buscarTbZonalCartas(Long numCarta) throws Exception {
        return this.reclamosBusinessLocal.buscarTbZonalCartas(numCarta);
    }

    @Override
    public ReclamoParaActaExtrajudicial buscarDatosReclamoParaRegistrarActaExtrajudicial(long numReclamo) throws ExceptionComercial, Exception {
        return reclamosBusinessLocal.buscarDatosReclamoParaRegistrarActaExtrajudicial(numReclamo);
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception {
        return reclamosBusinessLocal.getListaReclamoProblemaPorTipo(reclamoProblema, idTipoReclamoProblema, idTipoReclamoProblemaAdicional);
    }
    
    @Override
    public RespuestaData respuestaClienteNotificacionAtencionProblema(String token, Boolean conformeInconforme, String observacion) throws Exception {
        return problemasBusinessLocal.respuestaClienteNotificacionAtencionProblema(token, conformeInconforme, observacion);
    }
    
    @Override
    public void confirmaClienteConformidadProblema(String tokenParaConfirmacion) throws Exception{
        this.problemasBusinessLocal.confirmaClienteConformidadProblema(tokenParaConfirmacion);
    }
    
    @Override
    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion, String numOrdenServicio, String causaIncumplimentoPlazo, String justificacionIncumplimentoPlazo,String placaHidrojet,Double metraje,Integer tipoConducto, Integer diametroRed,Integer numBuzon,String materialRed) throws Exception{
        problemasBusinessLocal.darConformidadNotificarProblema(numProblema, dni, nombre, fechaSolucionado, horaSolucionado, observacion, codAccion, numOrdenServicio, causaIncumplimentoPlazo, justificacionIncumplimentoPlazo, placaHidrojet, metraje, tipoConducto,  diametroRed, numBuzon, materialRed);
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF() throws Exception {
        return reclamosBusinessLocal.getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF();
    }
    
    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA() throws Exception {
        return reclamosBusinessLocal.getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA();
    }
    
    @Override
    public ca_TableBeanBinding_BuscarProblemaReclamo buscarProblemaReclamo(String tipoReclamoProblema, Integer idCorrReclamoProblema,Integer opcion) throws Exception {
        return reclamosBusinessLocal.buscarProblemaReclamo(tipoReclamoProblema, idCorrReclamoProblema,opcion);
    }
    
    @Override
    public TO_SeguimientoQueja buscarSeguimientoQueja(long numQueja) {
        return reclamosBusinessLocal.buscarSeguimientoQueja(numQueja);
    }
    
    @Override
    public DatosQuejaSunass buscarDatosRegistroResolucionSunass(String tipoReclamoProblema, Integer idCorrReclamoProblema) throws Exception {
        return reclamosBusinessLocal.buscarDatosRegistroResolucionSunass(tipoReclamoProblema, idCorrReclamoProblema);
    }   
    
    @Override
    public DataSolicitudImpugnacion buscarDataSolicitudImpugnacion(long numReclamo) throws ExceptionComercial, Exception {
        return reclamosBusinessLocal.buscarDataSolicitudImpugnacion(numReclamo);
    }
    
    @Override
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception {
        incidenciasBusinessLocal.registrarIncidencia(tbIncidencia);
    }
    
    @Override
    public ReclamoAtencion buscarDatosIncidenciaParaDerivar(int idArea, long numProblema) {
        return incidenciasBusinessLocal.buscarDatosIncidenciaParaDerivar(idArea, numProblema);
    }
    
    @Override
    public TbSeguimientoIncidencia derivarIncidencia(DatosDerivarReclamo ddr) throws Exception {
        return incidenciasBusinessLocal.derivarIncidencia(ddr);
    }
    
    @Override
    public TO_SeguimientoReclamo buscarSeguimientoIncidencia(long numIncidencia) {
        return incidenciasBusinessLocal.buscarSeguimientoIncidencia(numIncidencia);
    }
    
    @Override
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Integer idProvincia, Integer idDistrito, String idEstadoAtencion){
        return incidenciasBusinessLocal.buscarIncidencia(idProvincia, idDistrito, idEstadoAtencion);
    }
}
