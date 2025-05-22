/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.facade;

import cas.business.BeanBindingCASBusinessLocal;
import cas.business.ConsultaCASBusinessLocal;
import cas.business.MuestreoCASBusinessLocal;
import cas.business.RegistrarAccionesBusinessLocal;
import cas.business.ResultadoAccionesBusinessLocal;
import cas.recurso.ObjetoAccionNoRegistrada;
import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbAccion;
import comercial.entity.TbFileExcelPadronMuestreo;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbResultados;
import comercial.entity.TbTipoAccion;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoObservacion;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarPadronMuestreo;
import exceptions.ExceptionAdministrarResultadoAcciones;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import pojo.CAS_TableBeanBindingFileExcelResultadoAcciones;
import pojo.CAS_TableBeanBinding_AccionesBySistemaFechaRegistro;
import pojo.CAS_TableBeanBinding_CargaTrabajoGenerada;
import pojo.DetalleSeguimientoCargaTrabajo;
import pojo.LevantaMuestreoRechazo;
import pojo.LevantaResultadoAccionesRechazo;
import pojo.TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import pojo.TableBeanBinding_SuministroImpedimento;
import pojo.cas_TableBeanBinding_BuscarAccionesConImpedimento;
import pojo.me_TableBeanBindingFileExcelAvanceMuestreos;
import pojo.me_TableBeanBinding_EmitirMuestreo;
import pojo.me_TableBeanBinding_Previo_Muestreo;
import sisgeco.seguridad.entity.TbSistema;
import to.TO_CargaTrabajo;
import to.TO_ImpedimentosSuministro;
import to.TO_SeguimientoCargaTrabajo;
import to.TO_TipoAccion;

/**
 *
 * @author JACOSTA
 */
public class GestionFacadeCAS implements GestionFacadeCASRemote{

    @Override
    public List<ObjetoAccionNoRegistrada> registrarAccionByLote(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws NullPointerException, IllegalArgumentException, Exception{
        return this.registrarAccionesBusinessLocal.registrarAccionByLote(objetoRegistrarSuministros);
    }
    @Override
    public boolean registraAccionIndividual( ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException,Exception{
        return this.registrarAccionesBusinessLocal.registraAccionIndividual(objetoRegistrarAccion);
    }
    @Override
    public boolean  verificarExisteAccion( Long numInscri, int cod_tipo_accion ) throws Exception{
        return this.consultaCASBusinessLocal.verificarExisteAccion(numInscri, cod_tipo_accion);
    }
    @Override
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales( int codSistema, int codTipoAccion )throws Exception{
        return this.consultaCASBusinessLocal.getTipoAccionBySistemaIndividuales(codSistema, codTipoAccion);
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales( int codSistema )throws Exception{
        return this.consultaCASBusinessLocal.getTipoAccionBySistemaIndividuales(codSistema);
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema( int codSistema )throws Exception{
        return this.consultaCASBusinessLocal.getTipoAccionNotificacionesBySistema(codSistema);
    }
    @Override
    public List<ObjetoRegistrarAccion> registrarAccionMasivaOrGrupal(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws Exception{
        return this.registrarAccionesBusinessLocal.registrarAccionMasivaOrGrupal(objetoRegistrarSuministros);
    }
    @Override
    public List<TbSistema> getListaSistemas() throws Exception{
        return this.registrarAccionesBusinessLocal.getListaSistemas();
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(numInscripcion, codTipoAccion, codSistema, fechaRegistro, pagActual, pagTamanno);
    }
    @Override
    public Integer  getNumRegistrosAccionesBySistemaFechaRegistro( int codSistema, String fechaRegistro ) throws Exception{
        return this.consultaCASBusinessLocal.getNumRegistrosAccionesBySistemaFechaRegistro(codSistema, fechaRegistro);
    }
    @Override
    public Boolean updateAccion(TbAccion tbAccion) throws Exception{
        return this.registrarAccionesBusinessLocal.updateAccion(tbAccion);
    }
    @Override
    public TbAccion findAccion(Object id) throws Exception{
        return this.registrarAccionesBusinessLocal.findAccion(id);
    }
    @Override
    public List<String> getTiposClasificacionAccion( )throws Exception{
        return this.consultaCASBusinessLocal.getTiposClasificacionAccion();
    }
    @Override
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema( int codSistema )throws Exception{
        return this.consultaCASBusinessLocal.getTipoAccionBySistema(codSistema);
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(numInscripcion, codTipoAccion, codSistema, fechaRegistro);
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(numInscripcion, codTipoAccion, codSistema, fechaRegistro);
    }
    @Override
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(String fechaInicio,String fechaFin) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesForAprobar(fechaInicio, fechaFin);
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesBySistemaFechaRegistro(sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(int sistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesBySistemaFechaRegistroPaginado(sistema, fechaRegistro, pagActual, pagTamanno);
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(int sistema,String fechaRegistro) throws Exception{
        return this.beanBindingCASBusinessLocal.generarCargaTrabajo(sistema, fechaRegistro);
    }
    @Override
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccion(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.beanBindingCASBusinessLocal.getCargaTrabajoBySistemaFechaRegistroAccion(sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(int sistema,String fechaRegistro,int codTipoAccion,int pagActual, int pagTamanno) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesBySistemaFechaRegistroAccionPaginado(sistema, fechaRegistro, codTipoAccion, pagActual, pagTamanno);
    }
    @Override
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(int sistema,String fechaRegistro,int codTipoAccion) throws Exception{
        return this.beanBindingCASBusinessLocal.generarCargaTrabajoByAccion(sistema, fechaRegistro, codTipoAccion);
    }
    @Override
    public Boolean AnularAccion(List<Long> listaIdAcciones,String motivoAnulacion,String dniUsuarioAnulacion) throws Exception{
        return this.registrarAccionesBusinessLocal.AnularAccion(listaIdAcciones, motivoAnulacion, dniUsuarioAnulacion);
    }
    
    @Override
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraRepartoRecibosMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return this.muestreoCASBusinessLocal.generarPrevioMuestraRepartoRecibosMuestreo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }
    
    @Override
    public Long generarMuestreo(int idPeriodoAnio, int idPeriodoMes,int idProvincia,int idDistrito,int idCiclo, HashMap<Long, String> suministrosParaMuestreo,String tipoMuestreo) throws ExceptionComercial, Exception {
        return this.muestreoCASBusinessLocal.generarMuestreo(idPeriodoAnio, idPeriodoMes,idProvincia,idDistrito,idCiclo, suministrosParaMuestreo, tipoMuestreo);
    }
    
    @Override
    public List<me_TableBeanBinding_EmitirMuestreo> emitirMuestreo(Long idMuestreo) throws ExceptionComercial, Exception{
        return this.muestreoCASBusinessLocal.emitirMuestreo(idMuestreo);
    }
    @Override
    public boolean guardarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo)throws Exception{
        return this.muestreoCASBusinessLocal.guardarTbFileExcelPadronMuestreo(tbFileExcelPadronMuestreo);
    }
    
    @Override
    public Long buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String idTipoMuestreoT) throws ExceptionComercial, Exception {
        return this.muestreoCASBusinessLocal.buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(anio, mes, id_provincia, id_distrito, id_ciclo, idTipoMuestreoT);
    }
   
    @Override
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraPadronLecturasMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return this.muestreoCASBusinessLocal.generarPrevioMuestraPadronLecturasMuestreo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }
    
    @Override
    public TbFileExcelPadronMuestreo buscarTbFileExcelPadronMuestreo(Long idArchivo) throws Exception{
        return this.muestreoCASBusinessLocal.buscarTbFileExcelPadronMuestreo(idArchivo);
    }
    
    @Override
    public LevantaMuestreoRechazo obtenerAvanceMuestreoRechazados(List<me_TableBeanBindingFileExcelAvanceMuestreos> avanceMuestreos) throws ExceptionAdministrarPadronMuestreo{
        return this.muestreoCASBusinessLocal.obtenerAvanceMuestreoRechazados(avanceMuestreos);
    }
    @Override
    public LevantaResultadoAccionesRechazo obtenerAvanceResultadoAccionesRechazadas(List<CAS_TableBeanBindingFileExcelResultadoAcciones> resultadoAcciones) throws ExceptionAdministrarResultadoAcciones {
        return this.resultadoAccionesBusinessLocal.obtenerAvanceResultadoAccionesRechazadas(resultadoAcciones);
    }
    @Override
    public void cargarAvanceMuestreoPorArchivoExcel(List<me_TableBeanBindingFileExcelAvanceMuestreos> muestreos, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception{
        this.muestreoCASBusinessLocal.cargarAvanceMuestreoPorArchivoExcel(muestreos, tbFileExcelPadronMuestreo);
    }
    @Override
    public int actualizandoFechaEnvioAcciones(List<Long> acciones)throws Exception{
        return this.registrarAccionesBusinessLocal.actualizandoFechaEnvioAcciones(acciones);
    }
    @Override
    public void cargarAvanceResultadoAccionesPorArchivoExcel(List<CAS_TableBeanBindingFileExcelResultadoAcciones> acciones) throws Exception{
        this.resultadoAccionesBusinessLocal.cargarAvanceResultadoAccionesPorArchivoExcel(acciones);
    }
    
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Long numInscripcion) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaSuministrosConImpedimentosByNumSuministro(numInscripcion);
    }
    
    @Override
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(idProvincia, idDistrito, idCiclo,codImpedimento);
    }
    @Override
    public List<TbTipoObservacion> getListaImpedimentosPermanentes() throws Exception{
        return this.beanBindingCASBusinessLocal.getListaImpedimentosPermanentes();
    }
    
    @Override
    public List<TbTipoObservacion> getListaImpedimentosTemporales() throws Exception{
        return this.beanBindingCASBusinessLocal.getListaImpedimentosTemporales();
    }
    
    @Override
    public List<TO_TipoAccion> obtenerListaTOTipoAccion() throws Exception {
        List<TO_TipoAccion> lista = null;
        List<TbTipoAccion> listaTipoAcciones = null;
        listaTipoAcciones = this.consultaCASBusinessLocal.getListaTipoAccion();
        lista = convierteListTipoAccionTO(listaTipoAcciones);
        return lista;
    }
    @Override
    public TbResultados getTbResultados(Long idAccion) throws Exception{
        return this.consultaCASBusinessLocal.getTbResultados(idAccion);
    }
    @Override
    public void actualizarTbResultados(TbResultados tbResultados) throws Exception{
        this.resultadoAccionesBusinessLocal.actualizarTbResultados(tbResultados);
    }
    private List<TO_TipoAccion> convierteListTipoAccionTO(List<TbTipoAccion> listaTipoAcciones){
        List<TO_TipoAccion> lista = null;
        if(listaTipoAcciones != null){
            lista = new ArrayList<TO_TipoAccion>(1);
            for(TbTipoAccion temp : listaTipoAcciones){
                TO_TipoAccion tO_TipoAccion = new TO_TipoAccion();
                tO_TipoAccion.setIdTipoAccion(temp.getCodTipoAccion());
                tO_TipoAccion.setDescAccion(temp.getDescripcionAccion());
                tO_TipoAccion.setCostoTipoAccion(temp.getCostoAccion());
                tO_TipoAccion.setReqSuministro(temp.getFlagRequiereSuministro());
                tO_TipoAccion.setFlagVigente(temp.getFlagVigente());
                Parametro parametro = Parametro.getTipoCategoriaAccion(temp.getIdCatAccionT());
                if(parametro != null){
                    tO_TipoAccion.setDescCategoriaAccion(parametro.getVal() + " - " + parametro.getDescripcion());
                }
                lista.add(tO_TipoAccion);
            }
        }
        return lista;
    }
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNumSuministro(Long numInscripcion) throws Exception{
        return this.beanBindingCASBusinessLocal.getAccionesConImpedimentoSuministroNumSuministro(numInscripcion);
    }
    
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroTipoDocumento(String tipoDocumento, String numeroDocumento) throws Exception{
        return this.beanBindingCASBusinessLocal.getAccionesConImpedimentoSuministroTipoDocumento(tipoDocumento, numeroDocumento);
    }
    
    @Override
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNombreTitular(String nombreTitular) throws Exception{
        return this.beanBindingCASBusinessLocal.getAccionesConImpedimentoSuministroNombreTitular(nombreTitular);
    }
    
    @Override
    public List<TO_SeguimientoCargaTrabajo> obtenerSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idAreaT, Integer idTipoAccion, Date fecha)throws Exception{
        return this.beanBindingCASBusinessLocal.obtenerSeguimientoCargaTrabajo(idProvincia, idDistrito, idAreaT, idTipoAccion, fecha);
    }
    
    @Override
    public List<DetalleSeguimientoCargaTrabajo> detallarSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idCiclo, Integer idAreaT, Integer idTipoAccion, Date fecha, Integer idFiltroSeguimiento)throws Exception{
        return this.beanBindingCASBusinessLocal.detallarSeguimientoCargaTrabajo(idProvincia, idDistrito, idCiclo, idAreaT, idTipoAccion, fecha, idFiltroSeguimiento);
    }
    
    @Override
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Long numInscripcion) throws Exception{
        return this.consultaCASBusinessLocal.getListaImpedimentosPermanentesSuministro(numInscripcion);
    }
    
    @Override
    public TO_ImpedimentosSuministro obtenerImpedimentosSuministroTO(Long numInscripcion) throws Exception{
        return this.consultaCASBusinessLocal.obtenerImpedimentosSuministroTO(numInscripcion);
    }
    @Override
    public void levantarImpedimentoPermanenteSuministro(Long idCorrClienteImpedimento, Date fechaLevantamiento, String observacionLevantamiento, String dniUsuario)throws Exception{
        this.consultaCASBusinessLocal.levantarImpedimentoPermanenteSuministro(idCorrClienteImpedimento, fechaLevantamiento, observacionLevantamiento, dniUsuario);
    }
    @Override
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.beanBindingCASBusinessLocal.getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaAccionesBySistemaFechaRegistroNoEnviadas(sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    
    @Override
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(String idAccionesEnviar) throws Exception{
        return this.beanBindingCASBusinessLocal.getListaDetalleAccionesEnviar(idAccionesEnviar);
    }
    
    @Override
    public boolean registraAccionReaperturasSuministros(List<Long> listaSuministros, String idTipoService) throws Exception{
        return this.registrarAccionesBusinessLocal.registraAccionReaperturasSuministros(listaSuministros, idTipoService);
    }
    
    @Override
    public void guardarIncidenciaOperacional(TbIncidenciaOperacional tbIncidenciaOperacional) throws Exception{
         this.registrarAccionesBusinessLocal.guardarIncidenciaOperacional(tbIncidenciaOperacional);
    }
    
    public Object[] levantarImpedimentosMasivo(int idProvincia, MultipartFile archivo) throws Exception {
        return this.consultaCASBusinessLocal.levantarImpedimentosMasivo(idProvincia, archivo);
    }
    
    //**************************************************************************
    public RegistrarAccionesBusinessLocal getRegistrarAccionesBusinessLocal() {
        return registrarAccionesBusinessLocal;
    }
    public void setRegistrarAccionesBusinessLocal(RegistrarAccionesBusinessLocal registrarAccionesBusinessLocal) {
        this.registrarAccionesBusinessLocal = registrarAccionesBusinessLocal;
    }

    public ConsultaCASBusinessLocal getConsultaCASBusinessLocal() {
        return consultaCASBusinessLocal;
    }

    public void setConsultaCASBusinessLocal(ConsultaCASBusinessLocal consultaCASBusinessLocal) {
        this.consultaCASBusinessLocal = consultaCASBusinessLocal;
    }

    public BeanBindingCASBusinessLocal getBeanBindingCASBusinessLocal() {
        return beanBindingCASBusinessLocal;
    }

    public void setBeanBindingCASBusinessLocal(BeanBindingCASBusinessLocal beanBindingCASBusinessLocal) {
        this.beanBindingCASBusinessLocal = beanBindingCASBusinessLocal;
    }

    public void setMuestreoCASBusinessLocal(MuestreoCASBusinessLocal muestreoCASBusinessLocal) {
        this.muestreoCASBusinessLocal = muestreoCASBusinessLocal;
    }

    public ResultadoAccionesBusinessLocal getResultadoAccionesBusinessLocal() {
        return resultadoAccionesBusinessLocal;
    }

    public void setResultadoAccionesBusinessLocal(ResultadoAccionesBusinessLocal resultadoAccionesBusinessLocal) {
        this.resultadoAccionesBusinessLocal = resultadoAccionesBusinessLocal;
    }
    
    private RegistrarAccionesBusinessLocal registrarAccionesBusinessLocal;
    private ConsultaCASBusinessLocal consultaCASBusinessLocal;
    private BeanBindingCASBusinessLocal beanBindingCASBusinessLocal;
    private MuestreoCASBusinessLocal muestreoCASBusinessLocal;
    private ResultadoAccionesBusinessLocal resultadoAccionesBusinessLocal;

   
}
