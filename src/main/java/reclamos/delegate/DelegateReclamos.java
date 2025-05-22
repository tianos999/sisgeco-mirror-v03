/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.delegate;

import comercial.entity.TbQueja;
import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbIncidencia;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbInformeTecnicoOperacionalEdicionAutorizada;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbNegociacionEdicionAutorizada;
import comercial.entity.TbNegociador;
import comercial.entity.TbNotificacion;
import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbProblema;
import comercial.entity.TbProblemaSolicitante;
import comercial.entity.TbProblemaDocumentosAdjuntos;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbReclamoEliminacionAutorizada;
import comercial.entity.TbReclamoEliminado;
import comercial.entity.TbReclamosResolucionesNotificacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSeguimientoProblema;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbZonalCartas;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DataQuejaProblemaReclamo;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSuministroProblema;
import pojo.DataSuministroReclamo;
import pojo.DatosDerivarReclamo;
import pojo.DatosQuejaSunass;
import pojo.ObjetoNegociacion;
import pojo.ObjetoRegistrarQueja;
import pojo.ObjetoRegistrarReclamo;
import pojo.PojoReclamo;
import pojo.Problema;
import pojo.ProblemaDatos;
import pojo.QuejaResolucionSunass;
import pojo.RecibosRefacturadosPorReclamo;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaActaExtrajudicial;
import pojo.ReclamoParaApelacion;
import pojo.ReclamoParaNegociacion;
import pojo.ReclamoParaReconsideracion;
import pojo.RespuestaData;
import pojo.TableBeanBinding_Reclamo;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_BuscarDatosDerivarQueja;
import pojo.ca_TableBeanBinding_BuscarDatosQuejaSunass;
import pojo.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import pojo.ca_TableBeanBinding_BuscarProblemaReclamo;
import pojo.ca_TableBeanBinding_ReclamosPendientes;
import pojo.mac_TableBeanBinding_Incidencia;
import reclamos.facade.FacadeReclamoRemote;
import reclamos.facade.NegociacionFacadeLocal;
import reclamos.facade.ReclamosProblemasFacadeLocal;
import reclamos.facade.ReconsideracionFacadeLocal;
import to.TO_CartaUsuarioParametros;
import to.TO_InspeccionInternaExterna;
import to.TO_Negociador;
import to.TO_ReciboFacturacion;
import to.TO_SeguimientoQueja;
import to.TO_SeguimientoReclamo;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbSolicitudAplicacion;

/**
 *
 * @author pablojesus
 */
public class DelegateReclamos {

    @Autowired
    private ReclamosProblemasFacadeLocal reclamosProblemasFacadeLocal;
    @Autowired
    private NegociacionFacadeLocal negociacionFacadeLocal;
    @Autowired
    private FacadeReclamoRemote facadeReclamoRemote;
    @Autowired
    private ReconsideracionFacadeLocal reconsideracionFacadeLocal;    
    
    public boolean guardaDiaNegociacion(long corrLocalidad, int todosDiasAnio, int todosDiasMesAnioMes, int todosDiasMesAnioAnio, String todosDiasDiaAnioDias, boolean filtroSabados, boolean filtroDomingos) throws Exception {
        return negociacionFacadeLocal.guardaDiaNegociacion(corrLocalidad, todosDiasAnio, todosDiasMesAnioMes, todosDiasMesAnioAnio, todosDiasDiaAnioDias, filtroSabados, filtroDomingos);
    }

    public boolean deshabilitaDiaNegociacion(long corrLocalidad, String listaFechas, int diasEspecialAnioDia, int diasEspecialAnioAnio) throws Exception {
        return negociacionFacadeLocal.deshabilitaDiaNegociacion(corrLocalidad, listaFechas, diasEspecialAnioDia, diasEspecialAnioAnio);
    }

    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(long corrLocalidad) throws Exception {
        return negociacionFacadeLocal.mostrarTodosDiasNegociacion(corrLocalidad);
    }

    public TbDiasNegociacion buscarDiaNegociacion(long idCorrLocalidad, Date fecha) throws Exception {
        return negociacionFacadeLocal.buscarDiaNegociacion(idCorrLocalidad, fecha);
    }

    public boolean modificarNumInpectoresNegociadores(long idCorrLocalidad, Date fecha, int numInspectores, int numNegociadores, Boolean flagAsignarInsNegPorDiaMes) throws Exception {
        return negociacionFacadeLocal.modificarNumInpectoresNegociadores(idCorrLocalidad, fecha, numInspectores, numNegociadores, flagAsignarInsNegPorDiaMes);
    }

    public TbNegociador buscarNegociador(String dni_negociador) {
        return negociacionFacadeLocal.buscarNegociador(dni_negociador);
    }

    public List<TbNegociador> buscarTodosNegociadores() {
        return negociacionFacadeLocal.buscarTodosNegociadores();
    }

    public void guardarTbNegociador(TbNegociador negociador) {
        negociacionFacadeLocal.guardarTbNegociador(negociador);

    }

    public void actualizarTbNegociador(TbNegociador negociador) {
        negociacionFacadeLocal.actualizarTbNegociador(negociador);

    }

    public List<TO_Negociador> buscarTodosNegociadores_TO() {
        return negociacionFacadeLocal.buscarTodosNegociadores_TO();
    }

    public TO_Negociador buscarNegociador_TO(String dni_negociador) {
        return negociacionFacadeLocal.buscarNegociadores_TO(dni_negociador);
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoComercialRelativoFacturacion();
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoComercialParticularNoRelativoFacturacion();
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoRelativoVMA();
    }

//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional() throws Exception {
//        return reclamosProblemasFacadeLocal.getListaTipoReclamoOperacional();
//    }
    public ReclamoParaReconsideracion buscarDatosReclamoParaReconsideracion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception {
        return reconsideracionFacadeLocal.buscarDatosReclamoParaReconsideracion(numReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    public ReclamoParaApelacion buscarDatosReclamoParaApelacion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception {
        return reclamosProblemasFacadeLocal.buscarDatosReclamoParaApelacion(numReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    public ReclamoParaApelacion buscarDatosRecursoApelacion(Long numRecursoApelacion) throws ExceptionComercial, Exception {
        return reclamosProblemasFacadeLocal.buscarDatosRecursoApelacion(numRecursoApelacion);
    }

    public List<TO_ReciboFacturacion> buscarListaRecibosRefacturadosPorReclamo(Long numReclamo) throws Exception {
        return negociacionFacadeLocal.buscarListaRecibosRefacturadosPorReclamo(numReclamo);
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoProblemaOperacionalGeneral();
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoProblemaParticularComercialNRF();
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoProblemaParticularOperacional();
    }

    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTipoReclamoProblemaGeneralComercialNRF();
    }
    
    public List<TbTipoReclamoProblema> getListaProblema() throws Exception {
        return reclamosProblemasFacadeLocal.getListaProblema();
    }
    public List<TbTipoReclamoProblema> getListaProblemasGenerales() throws Exception {
        return reclamosProblemasFacadeLocal.getListaProblemasGenerales();
    }
    
    public List<TbTipoReclamoProblema> getListaProblemasParticulares() throws Exception {
        return reclamosProblemasFacadeLocal.getListaProblemasParticulares();
    }

    public ProblemaDatos buscarDatosProblemaParaConformidad(long numProblema) throws RuntimeException {
        return reclamosProblemasFacadeLocal.buscarDatosProblemaParaConformidad(numProblema);
    }

    public DataSuministroProblema buscarDatosProblemaParaRegistrarReclamo(long numProblema) throws ParseException {
        return reclamosProblemasFacadeLocal.buscarDatosProblemaParaRegistrarReclamo(numProblema);
    }

    public void darConformidadNotificarProblema(long numProblema, String dni, String nombre, Date fechaSolucionado, Date horaSolucionado, String observacion, int codAccion, String numOrdenServicio, String causaIncumplimentoPlazo, String justificacionIncumplimentoPlazo,String placaHidrojet,Double metraje,Integer tipoConducto, Integer diametroRed,Integer numBuzon,String materialRed) throws Exception {
        reclamosProblemasFacadeLocal.darConformidadNotificarProblema(numProblema, dni, nombre, fechaSolucionado, horaSolucionado, observacion, codAccion, numOrdenServicio, causaIncumplimentoPlazo, justificacionIncumplimentoPlazo,placaHidrojet, metraje,tipoConducto,diametroRed,numBuzon,materialRed);
    }

    public List<TbTipoReclamoProblema> buscarTodos_TipoReclamoProblema() throws Exception {
        return reclamosProblemasFacadeLocal.buscarTodos_TipoReclamoProblema();
    }

    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception {
        return reclamosProblemasFacadeLocal.buscarTipoReclamoProblema(id);
    }

    public void registrarProblema(TbProblema tbProblema, TbProblemaSolicitante tbProblemaSolicitante, TbProblemaDocumentosAdjuntos tbProblemaDocumentosAdjuntos) throws Exception {
        reclamosProblemasFacadeLocal.registrarProblema(tbProblema, tbProblemaSolicitante,tbProblemaDocumentosAdjuntos);
    }

    public void registrarRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas) {
        reconsideracionFacadeLocal.registrarRecursoReconsideracion(tbRecursoReconsideracion, tbRecursoReconsideracionSolicitante, listaTbRecursoReconsideracionPruebas, tbReclamosResolucionesExtemporaneas);
    }

    public void registrarRecursoApelacion(TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebases, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas, TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass) {
        reconsideracionFacadeLocal.registrarRecursoApelacion(tbRecursoApelacion, tbRecursoApelacionSolicitante, listaTbRecursoApelacionPruebases, tbReclamosResolucionesExtemporaneas, tbOficioRemisionExpedienteASunass);
    }

    public TbReclamo registrarReclamo(ObjetoRegistrarReclamo orr) throws ExceptionComercial, Exception {
        return facadeReclamoRemote.registrarReclamo(orr);
    }

    public ReclamoParaNegociacion buscarDatosReclamoParaNegociacion(long numReclamo, Integer idTipoOperacionNegociacion) throws Exception{
        return this.negociacionFacadeLocal.buscarDatosReclamoParaNegociacion(numReclamo, idTipoOperacionNegociacion);
    }

    public ReclamoParaNegociacion buscarDatosReconsideracionParaNegociacion(long numReconsideracion, Integer idTipoOperacionNegociacion) throws Exception{
        return this.negociacionFacadeLocal.buscarDatosReconsideracionParaNegociacion(numReconsideracion, idTipoOperacionNegociacion);
    }

    public TbReclamo buscarTbReclamo(Long id) throws Exception {
        return facadeReclamoRemote.buscarTbReclamo(id);
    }

    public PojoReclamo buscarPojoReclamo(Long id) throws Exception {
        return facadeReclamoRemote.buscarPojoReclamo(id);
    }

    public void registrarTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws Exception {
        reclamosProblemasFacadeLocal.registrarTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
    }

    public void registrarTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception {
        reclamosProblemasFacadeLocal.registrarTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
    }

    public void registrarTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) throws Exception {
        reclamosProblemasFacadeLocal.registrarTbReclamoInspeccionPersona(tbReclamoInspeccionPersona);
    }

    public void registrarNegociacion(ObjetoNegociacion orn) throws Exception {
        negociacionFacadeLocal.registrarNegociacion(orn);
    }

    public List<TbLocalidadParametros> getListaTbLocalidadParametros() throws Exception {
        return reclamosProblemasFacadeLocal.getListaLocalidadParametros();
    }

    public List<TbLocalidad> getListaTbLocalidad() throws Exception {
        return reclamosProblemasFacadeLocal.getListaTbLocalidad();
    }

    public TbTipoReclamoProblema getTbTipoReclamoProblema(Long idCorrTipoReclamoProblema) throws Exception {
        return reclamosProblemasFacadeLocal.getTbTipoReclamoProblema(idCorrTipoReclamoProblema);
    }

    public ReclamoAtencion buscarDatosReclamoParaDerivar(int idArea, long numReclamo) throws RuntimeException {
        return reclamosProblemasFacadeLocal.buscarDatosReclamoParaDerivar(idArea, numReclamo);
    }

    public ReclamoAtencion buscarDatosReclamoFinalizacion(long numReclamo) throws RuntimeException {
        return reclamosProblemasFacadeLocal.buscarDatosReclamoFinalizacion(numReclamo);
    }

    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(long numReclamo) throws Exception {
        return reclamosProblemasFacadeLocal.buscarUltimoSeguimientoReclamo(numReclamo);
    }

    public DataSuministroReclamo buscarDataSuministroReclamo(long numInscripcion, Integer idTipoSolicitante, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception{
        return reclamosProblemasFacadeLocal.buscarDataSuministroReclamo(numInscripcion, idTipoSolicitante, idTipoPlataformaT, idTipoDocumento, numDocumento);
    }

    public Boolean[] existeDiasNegociacionInspeccion(Boolean requiereInspeccion, Long numInscripcion) throws Exception {
        return reclamosProblemasFacadeLocal.existeDiasNegociacionInspeccion(requiereInspeccion, numInscripcion);
    }

    public TO_SeguimientoReclamo buscarSeguimientoReclamoReconsideracionApelacion(long numDocumento, int tipoDocRec) {
        TO_SeguimientoReclamo seguimientoReclamo = null;
        String idTipoDocumentoReclamo = String.valueOf(tipoDocRec);
        Parametro tipoDocumentoReclamo = Parametro.getTipoDocumentoReclamo(idTipoDocumentoReclamo);
        switch (tipoDocumentoReclamo) {
            case IdTipoDocumentoReclamo_RECLAMO:
                seguimientoReclamo = reclamosProblemasFacadeLocal.buscarSeguimientoReclamo(numDocumento);
                break;
            case IdTipoDocumentoReclamo_RECONSIDERACION:
                seguimientoReclamo = reconsideracionFacadeLocal.buscarSeguimientoRecursoReconsideracion(numDocumento);
                break;
            case IdTipoDocumentoReclamo_APELACION:
                seguimientoReclamo = reconsideracionFacadeLocal.buscarSeguimientoRecursoApelacion(numDocumento);
                break;
            case IdTipoDocumentoReclamo_PROBLEMA:
                seguimientoReclamo = reclamosProblemasFacadeLocal.buscarSeguimientoProblema(numDocumento);
                break;
            default:
                seguimientoReclamo = null;
                break;
        }
        return seguimientoReclamo;
    }

    public TO_SeguimientoReclamo buscarSeguimientoProblema(long numProblema) {
        return reclamosProblemasFacadeLocal.buscarSeguimientoProblema(numProblema);
    }

    public ProblemaDatos buscarDatosProblema(int tipoDocumento, long numDocumento) throws RuntimeException {
        return reclamosProblemasFacadeLocal.buscarDatosProblema(tipoDocumento, numDocumento);
    }

    public TO_SeguimientoReclamo buscarSeguimientoReclamo(long numReclamo) {
        return reclamosProblemasFacadeLocal.buscarSeguimientoReclamo(numReclamo);
    }

    public Problema buscarProblema(Long numProblema) {
        return reclamosProblemasFacadeLocal.buscarProblema(numProblema);
    }

    public TO_SeguimientoReclamo buscarSeguimientoRecursoReconsideracion(long numReconsideracion) {
        return reconsideracionFacadeLocal.buscarSeguimientoRecursoReconsideracion(numReconsideracion);
    }
    
    public TO_SeguimientoReclamo buscarSeguimientoRecursoApelacion(long numApelacion) {
        return reconsideracionFacadeLocal.buscarSeguimientoRecursoApelacion(numApelacion);
    }

    public TbSeguimientoReclamos derivarReclamo(DatosDerivarReclamo ddr) {
        return facadeReclamoRemote.derivarReclamo(ddr);
    }
    
    public ReclamoAtencion buscarDatosReconsideracionAtencion(int idArea, long numReconsideracion) throws Exception, ExceptionReclamos {
        return reconsideracionFacadeLocal.buscarDatosReconsideracionAtencion(idArea, numReconsideracion);
    }

    public TbSeguimientoRecursoReconsideracion derivarRecursoReconsideracion(DatosDerivarReclamo ddr) {
        return reconsideracionFacadeLocal.derivarRecursoReconsideracion(ddr);
    }

    public TO_InspeccionInternaExterna buscarInspeccionInternaExterna(Integer TipoBusqueda, Long numDocumento) throws Exception, ExceptionComercial {
        return facadeReclamoRemote.buscarInspeccionInternaExterna(TipoBusqueda, numDocumento);
    }

    public TbRecursoReconsideracion buscarTbRecursoReconsideracion(long numRecurso) {
        return reconsideracionFacadeLocal.buscarTbRecursoReconsideracion(numRecurso);
    }

    public TbRecursoApelacion buscarTbRecursoApelacion(long numRecurso) {
        return reconsideracionFacadeLocal.buscarTbRecursoApelacion(numRecurso);
    }

    public boolean guardarInspeccionInternaExterna(Integer TipoBusqueda, TO_TbReclamoInspeccionInterna totrii, TO_TbReclamoInspeccionExterna totrie) throws Exception {
        return facadeReclamoRemote.guardarInspeccionInternaExterna(TipoBusqueda, totrii, totrie);
    }

    public ReclamoAtencion buscarDatosApelacionAtencion(int idArea, long numApelacion) {
        return reconsideracionFacadeLocal.buscarDatosApelacionAtencion(idArea, numApelacion);
    }

    public ReclamoAtencion buscarDatosApelacionParaDerivarASunass(Long numApelacion) {
        return reconsideracionFacadeLocal.buscarDatosApelacionParaDerivarASunass(numApelacion);
    }

    public TbSeguimientoRecursoApelacion enviarRecursoApelacionASunass(DatosDerivarReclamo ddr) throws Exception {
        return reconsideracionFacadeLocal.enviarRecursoApelacionASunass(ddr);
    }

    public void notificarEnvioDeApelacionesASunass() throws Exception {
        reconsideracionFacadeLocal.notificarEnvioDeApelacionesASunass();
    }

    public TbSeguimientoRecursoApelacion derivarRecursoApelacion(DatosDerivarReclamo ddr) {
        return reconsideracionFacadeLocal.derivarRecursoApelacion(ddr);
    }

    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(long numDoc, Parametro tipoDocumentoReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws Exception, ExceptionComercial {
        return facadeReclamoRemote.obtenerReclamosPendientes(numDoc, tipoDocumentoReclamo, idArea, idProvincia, idDistrito, fechaInicial, fechaFinal, estadoProblema);
    }

    public ReclamoAtencion buscarDatosProblemaParaDerivar(int idArea, long numProblema) {
        return reclamosProblemasFacadeLocal.buscarDatosProblemaParaDerivar(idArea, numProblema);
    }

    public ReclamoAtencion buscarDatosProblemaParaDerivarDesdeCualquierArea(int areasPermitidas, long numProblema) {
        return reclamosProblemasFacadeLocal.buscarDatosProblemaParaDerivarDesdeCualquierArea(areasPermitidas, numProblema);
    }

    public TbSeguimientoProblema derivarProblema(DatosDerivarReclamo ddr) throws Exception {
        return reclamosProblemasFacadeLocal.derivarProblema(ddr);
    }

    public Long guardarTbSolicitudAplicacion(TO_TbSolicitudAplicacion totsa) throws Exception, ExceptionComercial {
        return facadeReclamoRemote.guardarTbSolicitudAplicacion(totsa);
    }

    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorReclamo(long numReclamo) throws Exception {
        return negociacionFacadeLocal.buscarRecibosParaRefacturarPorReclamo(numReclamo);
    }

    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorRecursoReconsideracion(long idRecursoReconsideracion) throws Exception {
        return negociacionFacadeLocal.buscarRecibosParaRefacturarPorRecursoReconsideracion(idRecursoReconsideracion);
    }

    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorSolicitudAplicacion(long numSolicitudAplicacion) throws Exception {
        return negociacionFacadeLocal.buscarRecibosParaRefacturarPorSolicitudAplicacion(numSolicitudAplicacion);
    }
    
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorQueja(long numQueja) throws Exception {
        return negociacionFacadeLocal.buscarRecibosParaRefacturarPorQueja(numQueja);
    }

    public ReclamoParaApelacion buscarDatosRecursoApelacionDesdeResolucionSUNASS(String numResolucionSunass, String anio) throws ExceptionComercial, Exception {
        return reclamosProblemasFacadeLocal.buscarDatosRecursoApelacionDesdeResolucionSUNASS(numResolucionSunass, anio);
    }

    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(long numApelacion) throws Exception {
        return reclamosProblemasFacadeLocal.buscarTableBeanBindingRecursoApelacion(numApelacion);
    }

    public Long registrarActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) throws Exception, ExceptionComercial {
        return reclamosProblemasFacadeLocal.registrarActaExtrajudicial(tbReclamoActaExtrajudicial);
    }

    public void registrarResultadoOrdenTrabajo(long numOrden, String resultado) {
        this.reclamosProblemasFacadeLocal.registrarResultadoOrdenTrabajo(numOrden, resultado);
    }

    public TO_CartaUsuarioParametros obtenerParametrosCartaUsuario(Long numInscripcion, Long idModeloCartaUsuario) throws Exception {
        return this.reclamosProblemasFacadeLocal.obtenerParametrosCartaUsuario(numInscripcion, idModeloCartaUsuario);
    }

    public TO_CartaUsuarioParametros registraCartaUsuario(TbZonalCartas tbZonalCartas) throws Exception {
        return this.reclamosProblemasFacadeLocal.registraCartaUsuario(tbZonalCartas);
    }

    public TbZonalCartas buscarTbZonalCartas(Long numCarta) throws Exception {
        return this.reclamosProblemasFacadeLocal.buscarTbZonalCartas(numCarta);
    }

    public ReclamoParaActaExtrajudicial buscarDatosReclamoParaRegistrarActaExtrajudicial(long numReclamo) throws ExceptionComercial, Exception {
        return reclamosProblemasFacadeLocal.buscarDatosReclamoParaRegistrarActaExtrajudicial(numReclamo);
    }

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception {
        return reclamosProblemasFacadeLocal.getListaReclamoProblemaPorTipo(reclamoProblema, idTipoReclamoProblema, idTipoReclamoProblemaAdicional);
    }
    
    public ObjetoNegociacion buscarNegociacion(Integer idTipoDocumento, Long numDocumento, Integer caso) throws Exception {
        return negociacionFacadeLocal.buscarNegociacion(idTipoDocumento, numDocumento, caso);
    }
    
    public void autorizarEdicionNegociacion(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) throws Exception {
        negociacionFacadeLocal.autorizarEdicionNegociacion(tbNegociacionEdicionAutorizada);
    }
    
    public String registrarNotificacion(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificarT, Integer idPeriodoMes, Integer idPeriodoAnio, JSONArray arrayNotificacion) throws Exception {
        return negociacionFacadeLocal.registrarNotificacion(idTipoDocumentoNotificarT, idCorrDocumentoNotificarT, idPeriodoMes, idPeriodoAnio, arrayNotificacion);
    }
    
    public String buscarRecibosFacturacionByReclamo(Long numReclamo) throws ExceptionComercial, Exception {
        return facadeReclamoRemote.buscarRecibosFacturacionByReclamo(numReclamo);
    }
    
    public List<TbReclamosResolucionesNotificacion> obtenerNotificacionesResolucion(Long idCorrReclamoResolucion) throws Exception {
        return negociacionFacadeLocal.obtenerNotificacionesResolucion(idCorrReclamoResolucion);
    }
    
    public List<TbNotificacion> obtenerNotificaciones(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificar, Integer mes, Integer anio) throws Exception {
        return negociacionFacadeLocal.obtenerNotificaciones(idTipoDocumentoNotificarT, idCorrDocumentoNotificar, mes, anio);
    }
    
    public TableBeanBinding_Reclamo buscarReclamo(Long numReclamo) throws Exception {
        return facadeReclamoRemote.buscarReclamo(numReclamo);
    }
    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoIto(Long numReclamo) throws Exception {
        return facadeReclamoRemote.buscarReclamoITO(numReclamo);
    }
    
    public void registrarInformeTecnico(TbInformeTecnicoOperacional informe,Boolean edicion) throws Exception {
        facadeReclamoRemote.registrarInformeTecnico(informe,edicion);
    }
     
    public void autorizarEdicionInformeTecnico(TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion,TbInformeTecnicoOperacional tbInformeTecnicoOperacional) throws Exception {
        facadeReclamoRemote.autorizarEdicionInformeTecnico(tbInformeTecnicoOperacionalAutorizacion,tbInformeTecnicoOperacional);
    }
    public void finalizarProcesoReclamo(Long numReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception {
        facadeReclamoRemote.finalizarProcesoReclamo(numReclamo, diasTrancurridosDesdeUltimaNotificacionResolucion);
    }
    
    public RespuestaData respuestaClienteNotificacionAtencionProblema(String token, Boolean conformeInconforme, String observacion) throws Exception {
        return reclamosProblemasFacadeLocal.respuestaClienteNotificacionAtencionProblema(token, conformeInconforme, observacion);
    }
    
    public void confirmaClienteConformidadProblema(String tokenParaConfirmacion) throws Exception{
        this.reclamosProblemasFacadeLocal.confirmaClienteConformidadProblema(tokenParaConfirmacion);
    }
    //PARA SOLICITUD DE RECLAMO
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF() throws Exception {
        return reclamosProblemasFacadeLocal.getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF();
    }
    
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA() throws Exception {
        return reclamosProblemasFacadeLocal.getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA();
    }
    
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionConsumoAtribuible(Long numReclamo, int tipoDocumento) throws Exception {
        return facadeReclamoRemote.buscarRecibosFacturacionConsumoAtribuible(numReclamo, tipoDocumento);
    }
    
    public ca_TableBeanBinding_BuscarProblemaReclamo buscarProblemaReclamo(String tipoReclamoProblema,Integer idCorrReclamoProblema,Integer opcion) throws Exception{
        return reclamosProblemasFacadeLocal.buscarProblemaReclamo(tipoReclamoProblema, idCorrReclamoProblema,opcion);
    }
    
    public TbQueja registrarQueja(ObjetoRegistrarQueja orq) throws ExceptionComercial, Exception {
        return facadeReclamoRemote.registrarQueja(orq);
    }
    
    public TO_SeguimientoQueja buscarSeguimientoQueja(long numQueja) {
        return reclamosProblemasFacadeLocal.buscarSeguimientoQueja(numQueja);
    }
    
    public TbQueja buscarQueja(Long numQueja) throws Exception {
        return facadeReclamoRemote.buscarQueja(numQueja);
    }
    
    public DatosQuejaSunass buscarDatosRegistroResolucionSunass(String tipoReclamoProblema,Integer idCorrReclamoProblema) throws Exception{
        return reclamosProblemasFacadeLocal.buscarDatosRegistroResolucionSunass(tipoReclamoProblema, idCorrReclamoProblema);
    }
    
    public DataSolicitudImpugnacion buscarDataSolicitudImpugnacion(long numReclamo) throws ExceptionComercial, Exception {
        return reclamosProblemasFacadeLocal.buscarDataSolicitudImpugnacion(numReclamo);
    }
    
    public ca_TableBeanBinding_BuscarDatosQuejaSunass buscarDatosQuejaParaDerivarASunass(Long numQueja) throws Exception {
        return facadeReclamoRemote.buscarDatosQuejaParaDerivarASunass(numQueja);
    }
    
    public ca_TableBeanBinding_BuscarDatosDerivarQueja buscarDatosQuejaParaDerivar(Long numQueja) throws Exception {
        return facadeReclamoRemote.buscarDatosQuejaParaDerivar(numQueja);
    }
    
    public TbSeguimientoQuejas enviarQuejaASunass(DatosDerivarReclamo ddr) throws Exception {
        return facadeReclamoRemote.enviarQuejaASunass(ddr);
    }
    
    public TbSeguimientoQuejas derivarQuejaOtraArea(DatosDerivarReclamo ddr) throws Exception {
        return facadeReclamoRemote.derivarQuejaOtraArea(ddr);
    }
    
    public Long registrarQuejaResolucionSunass(QuejaResolucionSunass r) throws ExceptionComercial, Exception {
        return facadeReclamoRemote.registrarQuejaResolucionSunass(r);
    }
    
    public void registrarIncidencia(TbIncidencia tbIncidencia) throws Exception {
        reclamosProblemasFacadeLocal.registrarIncidencia(tbIncidencia);
    }
    
    public ReclamoAtencion buscarDatosIncidenciaParaDerivar(int idArea, long numProblema) {
        return reclamosProblemasFacadeLocal.buscarDatosIncidenciaParaDerivar(idArea, numProblema);
    }
    
    public TbSeguimientoIncidencia derivarIncidencia(DatosDerivarReclamo ddr) throws Exception {
        return reclamosProblemasFacadeLocal.derivarIncidencia(ddr);
    }
    
    public TO_SeguimientoReclamo buscarSeguimientoIncidencia(long numIncidencia) {
        return reclamosProblemasFacadeLocal.buscarSeguimientoIncidencia(numIncidencia);
    }
    
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) {
        return reclamosProblemasFacadeLocal.buscarIncidencia(idProvincia, idDistrito, idEstadoAtencion);
    }
    
    public List<BigInteger> obtenerReclamosParaImprimirFormato2Masivo(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial {
        return facadeReclamoRemote.obtenerReclamosParaImprimirFormato2Masivo(idProvincia, idDistrito, fechaInicio, fechaFin);
    }
        
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionPorReclamo(Long idCorrReclamo, String idTipoSession) throws Exception{
        return negociacionFacadeLocal.buscarRecibosFacturacionPorReclamo(idCorrReclamo, idTipoSession);        
    }
    
    public PojoReclamo buscarReclamoEliminar(Long numReclamo) throws Exception {
        return facadeReclamoRemote.buscarReclamoEliminar(numReclamo);
    }
    
    public void autorizarEliminarReclamo(TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada) throws Exception {
        facadeReclamoRemote.autorizarEliminarReclamo(tbReclamoEliminacionAutorizada);
    }
    
    public PojoReclamo buscarAutorizacionReclamoEliminar(Long numReclamo) throws Exception {
        return facadeReclamoRemote.buscarAutorizacionReclamoEliminar(numReclamo);
    }
    
    public String eliminarReclamo(TbReclamoEliminado tbReclamoEliminado) throws Exception {
        return facadeReclamoRemote.eliminarReclamo(tbReclamoEliminado);
    }
    
    public List<BigInteger> obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial {
        return facadeReclamoRemote.obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(idProvincia, idDistrito, fechaInicio, fechaFin);
    }
    
    public PojoReclamo buscarReclamoParaAutorizarRevertirFinalizacion(Long numReclamo) throws Exception {
        return this.facadeReclamoRemote.buscarReclamoParaAutorizarRevertirFinalizacion(numReclamo);
    }
    
    public void autorizarReversionFinalizacionReclamo(Long numReclamo, String motivo) throws Exception {
        this.facadeReclamoRemote.autorizarReversionFinalizacionReclamo(numReclamo, motivo);
    }
    
    public TableBeanBinding_Reclamo buscarReclamoParaRevertirFinalizacion(Long numReclamo) throws Exception {
        return this.facadeReclamoRemote.buscarReclamoParaRevertirFinalizacion(numReclamo);
    }
    
    public String revertirFinalizacionProcesoReclamo(Long numReclamo) throws Exception {
        return this.facadeReclamoRemote.revertirFinalizacionProcesoReclamo(numReclamo);
    }
}
