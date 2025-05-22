/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.delegate;

import cas.facade.GestionFacadeCASRemote;
import cas.recurso.ObjetoAccionNoRegistrada;
import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbAccion;
import comercial.entity.TbFileExcelPadronMuestreo;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbResultados;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoObservacion;
import exceptions.ExceptionAdministrarPadronMuestreo;
import exceptions.ExceptionAdministrarResultadoAcciones;
import exceptions.ExceptionComercial;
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
public class DelegateCAS {
    
    public List<ObjetoAccionNoRegistrada> registrarAccionByLote(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws NullPointerException, IllegalArgumentException, Exception{
        return this.gestionFacadeCASRemote.registrarAccionByLote(objetoRegistrarSuministros);
    }
    public boolean registraAccionIndividual( ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException,Exception{
        return this.gestionFacadeCASRemote.registraAccionIndividual(objetoRegistrarAccion);
    }
    public boolean  verificarExisteAccion( Long numInscri, int cod_tipo_accion ) throws Exception{
        return this.gestionFacadeCASRemote.verificarExisteAccion(numInscri, cod_tipo_accion);
    }
    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales( int codSistema, int codTipoAccion )throws Exception{
        return this.gestionFacadeCASRemote.getTipoAccionBySistemaIndividuales(codSistema, codTipoAccion);
    }
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales( int codSistema )throws Exception{
        return this.gestionFacadeCASRemote.getTipoAccionBySistemaIndividuales(codSistema);
    }
    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema( int codSistema )throws Exception{
        return this.gestionFacadeCASRemote.getTipoAccionNotificacionesBySistema(codSistema);
    }
    public List<ObjetoRegistrarAccion> registrarAccionMasivaOrGrupal(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws Exception{
        return this.gestionFacadeCASRemote.registrarAccionMasivaOrGrupal(objetoRegistrarSuministros);
    }
    public List<TbSistema> getListaSistemas() throws Exception{
        return this.gestionFacadeCASRemote.getListaSistemas();
    }
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(numInscripcion, codTipoAccion, codSistema, fechaRegistro, pagActual, pagTamanno);
    }
    public Integer  getNumRegistrosAccionesBySistemaFechaRegistro( int codSistema, String fechaRegistro ) throws Exception{
        return this.gestionFacadeCASRemote.getNumRegistrosAccionesBySistemaFechaRegistro(codSistema, fechaRegistro);
    }
    public Boolean updateAccion(TbAccion tbAccion) throws Exception{
        return this.gestionFacadeCASRemote.updateAccion(tbAccion);
    }
    public TbAccion findAccion(Object id) throws Exception{
        return this.gestionFacadeCASRemote.findAccion(id);
    }
    public List<String> getTiposClasificacionAccion( )throws Exception{
        return this.gestionFacadeCASRemote.getTiposClasificacionAccion();
    }
    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema( int codSistema )throws Exception{
        return this.gestionFacadeCASRemote.getTipoAccionBySistema(codSistema);
    }
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(numInscripcion, codTipoAccion, codSistema, fechaRegistro);
    }
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Long numInscripcion,int codTipoAccion,int codSistema,String fechaRegistro) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(numInscripcion, codTipoAccion, codSistema, fechaRegistro);
    }
    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(String fechaInicio,String fechaFin) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesForAprobar(fechaInicio, fechaFin);
    }
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesBySistemaFechaRegistro(sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(int sistema,String fechaRegistro,int pagActual, int pagTamanno) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesBySistemaFechaRegistroPaginado(sistema, fechaRegistro, pagActual, pagTamanno);
    }
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(int sistema,String fechaRegistro) throws Exception{
        return this.gestionFacadeCASRemote.generarCargaTrabajo(sistema, fechaRegistro);
    }
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccion(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.gestionFacadeCASRemote.getCargaTrabajoBySistemaFechaRegistroAccion(sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(int sistema,String fechaRegistro,int codTipoAccion,int pagActual, int pagTamanno) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesBySistemaFechaRegistroAccionPaginado(sistema, fechaRegistro, codTipoAccion, pagActual, pagTamanno);
    }
    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(int sistema,String fechaRegistro,int codTipoAccion) throws Exception{
        return this.gestionFacadeCASRemote.generarCargaTrabajoByAccion(sistema, fechaRegistro, codTipoAccion);
    }
    public Boolean AnularAccion(List<Long> listaIdAcciones,String motivoAnulacion,String dniUsuarioAnulacion) throws Exception{
        return this.gestionFacadeCASRemote.AnularAccion(listaIdAcciones, motivoAnulacion, dniUsuarioAnulacion);
    }
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraRepartoRecibosMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return this.gestionFacadeCASRemote.generarPrevioMuestraRepartoRecibosMuestreo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }
    
    public Long generarMuestreo(int idPeriodoAnio, int idPeriodoMes,int idProvincia,int idDistrito,int idCiclo, HashMap<Long, String> suministrosParaMuestreo,String tipoMuestreo) throws ExceptionComercial, Exception{
        return this.gestionFacadeCASRemote.generarMuestreo(idPeriodoAnio, idPeriodoMes,idProvincia,idDistrito,idCiclo, suministrosParaMuestreo, tipoMuestreo);
    }
    
    public List<me_TableBeanBinding_EmitirMuestreo> emitirMuestreo(Long idMuestreo) throws ExceptionComercial, Exception{
        return this.gestionFacadeCASRemote.emitirMuestreo(idMuestreo);
    }
    
    public boolean guardarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo)throws Exception{
        return this.gestionFacadeCASRemote.guardarTbFileExcelPadronMuestreo(tbFileExcelPadronMuestreo);
    }
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraPadronLecturasMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return this.gestionFacadeCASRemote.generarPrevioMuestraPadronLecturasMuestreo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }
   
    public Long buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String idTipoMuestreoT) throws ExceptionComercial, Exception {
        return this.gestionFacadeCASRemote.buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(anio, mes, id_provincia, id_distrito, id_ciclo, idTipoMuestreoT);
    }
    
    public TbFileExcelPadronMuestreo buscarTbFileExcelPadronMuestreo(Long idArchivo) throws Exception{
        return this.gestionFacadeCASRemote.buscarTbFileExcelPadronMuestreo(idArchivo);
    }
    
    public LevantaMuestreoRechazo obtenerAvanceMuestreoRechazados(List<me_TableBeanBindingFileExcelAvanceMuestreos> avanceMuestreos) throws ExceptionAdministrarPadronMuestreo{
        return this.gestionFacadeCASRemote.obtenerAvanceMuestreoRechazados(avanceMuestreos);
    }
    public LevantaResultadoAccionesRechazo obtenerAvanceResultadoAccionesRechazadas(List<CAS_TableBeanBindingFileExcelResultadoAcciones> resultadoAcciones) throws ExceptionAdministrarResultadoAcciones {
        return this.gestionFacadeCASRemote.obtenerAvanceResultadoAccionesRechazadas(resultadoAcciones);
    }
    public void cargarAvanceMuestreoPorArchivoExcel(List<me_TableBeanBindingFileExcelAvanceMuestreos> muestreos, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception{
        gestionFacadeCASRemote.cargarAvanceMuestreoPorArchivoExcel(muestreos, tbFileExcelPadronMuestreo);
    }
    public int actualizandoFechaEnvioAcciones(List<Long> acciones)throws Exception{
       return gestionFacadeCASRemote.actualizandoFechaEnvioAcciones(acciones);
    }
    
    public void cargarAvanceResultadoAccionesPorArchivoExcel(List<CAS_TableBeanBindingFileExcelResultadoAcciones> acciones) throws Exception{
        this.gestionFacadeCASRemote.cargarAvanceResultadoAccionesPorArchivoExcel(acciones);
    }
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Long numInscripcion) throws Exception{
        return gestionFacadeCASRemote.getListaSuministrosConImpedimentosByNumSuministro(numInscripcion);
    }
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception{
        return gestionFacadeCASRemote.getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(idProvincia, idDistrito, idCiclo, codImpedimento);
    }
    public List<TbTipoObservacion> getListaImpedimentosPermanentes() throws Exception{
        return gestionFacadeCASRemote.getListaImpedimentosPermanentes();
    }
    public List<TbTipoObservacion> getListaImpedimentosTemporales() throws Exception{
        return gestionFacadeCASRemote.getListaImpedimentosTemporales();
    }
    public List<TO_TipoAccion> obtenerListaTOTipoAccion() throws Exception {
        return gestionFacadeCASRemote.obtenerListaTOTipoAccion();
    }
    
    public TbResultados getTbResultados(Long idAccion) throws Exception{
        return gestionFacadeCASRemote.getTbResultados(idAccion);
    }
    
    public void actualizarTbResultados(TbResultados tbResultados) throws Exception{
        gestionFacadeCASRemote.actualizarTbResultados(tbResultados);
    }
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNumSuministro(Long numInscripcion) throws Exception{
        return this.gestionFacadeCASRemote.getAccionesConImpedimentoSuministroNumSuministro(numInscripcion);
    }
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroTipoDocumento(String tipoDocumento, String numeroDocumento) throws Exception{
        return this.gestionFacadeCASRemote.getAccionesConImpedimentoSuministroTipoDocumento(tipoDocumento, numeroDocumento);
    }
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNombreTitular(String nombreTitular) throws Exception{
        return this.gestionFacadeCASRemote.getAccionesConImpedimentoSuministroNombreTitular(nombreTitular);
    }
    
    public List<TO_SeguimientoCargaTrabajo> obtenerSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idAreaT, Integer idTipoAccion, Date fecha)throws Exception{
        return gestionFacadeCASRemote.obtenerSeguimientoCargaTrabajo(idProvincia, idDistrito, idAreaT, idTipoAccion, fecha);
    }
    
    public List<DetalleSeguimientoCargaTrabajo> detallarSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idCiclo, Integer idAreaT, Integer idTipoAccion, Date fecha, Integer idFiltroSeguimiento)throws Exception{
        return gestionFacadeCASRemote.detallarSeguimientoCargaTrabajo(idProvincia, idDistrito, idCiclo, idAreaT, idTipoAccion, fecha, idFiltroSeguimiento);
    }
    
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Long numInscripcion) throws Exception{
        return gestionFacadeCASRemote.getListaImpedimentosPermanentesSuministro(numInscripcion);
    }
    
    public TO_ImpedimentosSuministro obtenerImpedimentosSuministroTO(Long numInscripcion) throws Exception{
        return gestionFacadeCASRemote.obtenerImpedimentosSuministroTO(numInscripcion);
    }
    
    public void levantarImpedimentoPermanenteSuministro(Long idCorrClienteImpedimento, Date fechaLevantamiento, String observacionLevantamiento,String dniUsuario)throws Exception{
        gestionFacadeCASRemote.levantarImpedimentoPermanenteSuministro(idCorrClienteImpedimento, fechaLevantamiento, observacionLevantamiento, dniUsuario);
    }
    
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.gestionFacadeCASRemote.getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(sistema, fechaRegistro, codTipoAccion, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception{
        return this.gestionFacadeCASRemote.getListaAccionesBySistemaFechaRegistroNoEnviadas(sistema, fechaRegistro, idProvincia, idDistrito, idCiclo, idTipoService);
    }
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(String idAccionesEnviar) throws Exception{
        return this.gestionFacadeCASRemote.getListaDetalleAccionesEnviar(idAccionesEnviar);
    }
    
    public boolean registraAccionReaperturasSuministros(List<Long> listaSuministros, String idTipoService) throws Exception{
        return this.gestionFacadeCASRemote.registraAccionReaperturasSuministros(listaSuministros, idTipoService);
    }
    
    public void guardarIncidenciaOperacional(TbIncidenciaOperacional tbIncidenciaOperacional) throws Exception {
         this.gestionFacadeCASRemote.guardarIncidenciaOperacional(tbIncidenciaOperacional);
    } 
    
    public Object[] levantarImpedimentosMasivo(int idProvincia, MultipartFile archivo) throws Exception {
        return this.gestionFacadeCASRemote.levantarImpedimentosMasivo(idProvincia, archivo);
    }

    //**************************************************************************
    public GestionFacadeCASRemote getGestionFacadeCASRemote() {
        return gestionFacadeCASRemote;
    }

    public void setGestionFacadeCASRemote(GestionFacadeCASRemote gestionFacadeCASRemote) {
        this.gestionFacadeCASRemote = gestionFacadeCASRemote;
    }
    
    
    private GestionFacadeCASRemote gestionFacadeCASRemote;
}
