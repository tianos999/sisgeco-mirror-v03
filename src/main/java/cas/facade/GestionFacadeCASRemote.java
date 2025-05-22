/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.facade;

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
public interface GestionFacadeCASRemote {

    public List<ObjetoAccionNoRegistrada> registrarAccionByLote(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws NullPointerException, IllegalArgumentException, Exception;

    public boolean registraAccionIndividual(ObjetoRegistrarAccion objetoRegistrarAccion) throws NullPointerException, IllegalArgumentException, Exception;

    public boolean verificarExisteAccion(Long numInscri, int cod_tipo_accion) throws Exception;

    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(int codSistema, int codTipoAccion) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(int codSistema) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(int codSistema) throws Exception;

    public List<ObjetoRegistrarAccion> registrarAccionMasivaOrGrupal(List<ObjetoRegistrarAccion> objetoRegistrarSuministros) throws Exception;

    public List<TbSistema> getListaSistemas() throws Exception;

    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionPaginado(Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro, int pagActual, int pagTamanno) throws Exception;

    public Integer getNumRegistrosAccionesBySistemaFechaRegistro(int codSistema, String fechaRegistro) throws Exception;

    public Boolean updateAccion(TbAccion tbAccion) throws Exception;

    public TbAccion findAccion(Object id) throws Exception;

    public List<String> getTiposClasificacionAccion() throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(int codSistema) throws Exception;

    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion(Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro) throws Exception;

    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesByCodTipoAccionSistemaFechaRegistroNumInscripcionForAnular(Long numInscripcion, int codTipoAccion, int codSistema, String fechaRegistro) throws Exception;

    public List<TableBeanBinding_AccionesByCodTipoAccionSistemaFechaRegistroNumInscripcion> getListaAccionesForAprobar(String fechaInicio, String fechaFin) throws Exception;

    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistro(int sistema, String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;

    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroPaginado(int sistema, String fechaRegistro, int pagActual, int pagTamanno) throws Exception;

    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajo(int sistema, String fechaRegistro) throws Exception;

    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccion(int sistema, String fechaRegistro, int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;

    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroAccionPaginado(int sistema, String fechaRegistro, int codTipoAccion, int pagActual, int pagTamanno) throws Exception;

    public List<CAS_TableBeanBinding_CargaTrabajoGenerada> generarCargaTrabajoByAccion(int sistema, String fechaRegistro, int codTipoAccion) throws Exception;
    
    public Boolean AnularAccion(List<Long> listaIdAcciones,String motivoAnulacion,String dniUsuarioAnulacion) throws Exception;
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraRepartoRecibosMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception;
    
    public Long generarMuestreo(int idPeriodoAnio, int idPeriodoMes,int idProvincia,int idDistrito,int idCiclo, HashMap<Long, String> suministrosParaMuestreo,String tipoMuestreo) throws ExceptionComercial, Exception;
    
    public List<me_TableBeanBinding_EmitirMuestreo> emitirMuestreo(Long idMuestreo) throws ExceptionComercial, Exception;
    
    public boolean guardarTbFileExcelPadronMuestreo(TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo)throws Exception;
    
    public Long buscarIdMuestreoByIdPeriodoAnioMesIdTipoMuestreoT(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String idTipoMuestreoT) throws ExceptionComercial, Exception;
    
    public List<me_TableBeanBinding_Previo_Muestreo> generarPrevioMuestraPadronLecturasMuestreo(int anio, int mes,int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception;
    
    public TbFileExcelPadronMuestreo buscarTbFileExcelPadronMuestreo(Long idArchivo) throws Exception;
    
    public LevantaMuestreoRechazo obtenerAvanceMuestreoRechazados(List<me_TableBeanBindingFileExcelAvanceMuestreos> avanceMuestreos) throws ExceptionAdministrarPadronMuestreo;
    
    public void cargarAvanceMuestreoPorArchivoExcel(List<me_TableBeanBindingFileExcelAvanceMuestreos> muestreos, TbFileExcelPadronMuestreo tbFileExcelPadronMuestreo) throws Exception;
    
    public int actualizandoFechaEnvioAcciones(List<Long> acciones)throws Exception;
    
    public LevantaResultadoAccionesRechazo obtenerAvanceResultadoAccionesRechazadas(List<CAS_TableBeanBindingFileExcelResultadoAcciones> resultadoAcciones) throws ExceptionAdministrarResultadoAcciones;
    
    public void cargarAvanceResultadoAccionesPorArchivoExcel(List<CAS_TableBeanBindingFileExcelResultadoAcciones> acciones) throws Exception;
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByNumSuministro(Long numInscripcion) throws Exception;
    
    public List<TableBeanBinding_SuministroImpedimento> getListaSuministrosConImpedimentosByProvinciaDistritoCiclo(int idProvincia, int idDistrito, int idCiclo, String codImpedimento) throws Exception;
    
    public List<TbTipoObservacion> getListaImpedimentosPermanentes() throws Exception;
    
    public List<TbTipoObservacion> getListaImpedimentosTemporales() throws Exception;
    
    public List<TO_TipoAccion> obtenerListaTOTipoAccion() throws Exception;
    
    public TbResultados getTbResultados(Long idAccion) throws Exception;
    
    public void actualizarTbResultados(TbResultados tbResultados) throws Exception;
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNumSuministro(Long numInscripcion) throws Exception;
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroTipoDocumento(String tipoDocumento, String numeroDocumento) throws Exception;
    
    public List<cas_TableBeanBinding_BuscarAccionesConImpedimento> getAccionesConImpedimentoSuministroNombreTitular(String nombreTitular) throws Exception;
    
    public List<TO_SeguimientoCargaTrabajo> obtenerSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idAreaT, Integer idTipoAccion, Date fecha)throws Exception;
    
    public List<DetalleSeguimientoCargaTrabajo> detallarSeguimientoCargaTrabajo(Integer idProvincia, Integer idDistrito, Integer idCiclo, Integer idAreaT, Integer idTipoAccion, Date fecha, Integer idFiltroSeguimiento)throws Exception;
    
    public List<TableBeanBinding_ImpedimentosPermanentesSuministro> getListaImpedimentosPermanentesSuministro(Long numInscripcion) throws Exception;
    
    public TO_ImpedimentosSuministro obtenerImpedimentosSuministroTO(Long numInscripcion) throws Exception;
    
    public void levantarImpedimentoPermanenteSuministro(Long idCorrClienteImpedimento, Date fechaLevantamiento, String observacionLevantamiento, String dniUsuario)throws Exception;
    
    public TO_CargaTrabajo getCargaTrabajoBySistemaFechaRegistroAccionNoEnviadas(int sistema,String fechaRegistro,int codTipoAccion,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaAccionesBySistemaFechaRegistroNoEnviadas(int sistema,String fechaRegistro,int idProvincia,int idDistrito,int idCiclo,String idTipoService) throws Exception;
    
    public List<CAS_TableBeanBinding_AccionesBySistemaFechaRegistro> getListaDetalleAccionesEnviar(String idAccionesEnviar) throws Exception;
    
    public boolean registraAccionReaperturasSuministros(List<Long> listaSuministros, String idTipoService) throws Exception;
    
    public void guardarIncidenciaOperacional(TbIncidenciaOperacional tbIncidenciaOperacional) throws Exception;

    public Object[] levantarImpedimentosMasivo(int idProvincia, MultipartFile archivo) throws Exception;
}
