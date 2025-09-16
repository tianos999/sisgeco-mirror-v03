package medicion.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbNotificacionInspeccion;
import comercial.entity.TbParametrosCriticasDefault;
import comercial.entity.TbParametrosCriticasDefaultPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaLecturaPK;
import net.sf.json.JSONArray;
import pojo.DataInformeConsumoAtipico;
import pojo.entity.SesScheduledTask;
import pojo.entity.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.entity.me_TableBeanBinding_ConsultarConsumos;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.entity.me_TableBeanBinding_DataPadronLecturas;
import pojo.entity.me_TableBeanBinding_DataPadronLecturasWS;
import pojo.entity.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_PadronLecturas;
import pojo.entity.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_Rutas_Lectura;
import pojo.entity.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.entity.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import to.TO_CategoriasACriticar;

public interface AdministrarPadronLecturasDAOLocal {

  public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(Session s,
      int id_provincia, int id_distrito, int id_ciclo, int id_ruta) throws HibernateException;

  public String generarPadronLecturas(Session s, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException;

  public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(
      Session s, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException;

  public boolean registrarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception;

  public boolean registrarLecturasMasivo(Session s,
      List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception;

  public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(
      Session s, int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException;

  public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(
      Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

  public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(Session s,
      int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException;

  public List<me_TableBeanBinding_DataPadronLecturas> obtenerDataPadronLect(Session s,
      int id_provincia, int id_distrito, int id_ciclo) throws Exception;

  public TbPeriodo buscarPeriodoActual(Session s) throws Exception;

  public boolean darByCriticadoIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturas)
      throws Exception;

  public List<TbHistoricoLecturas> generarCritica_Ruta(Session s, int anio, int mes,
      int idProvincia, int idDistrito, int idSector, int idCiclo, int numRuta,
      List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones,
      Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento,
      Integer diferenciaConsumo) throws Exception;

  public List<TbHistoricoLecturas> buscarLecturaSuministroPeriodo(Session s, Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws HibernateException;

  public boolean darByCriticadoMasivo(Session s,
      List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception;

  public boolean guardarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception;

  public boolean levantarLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT,
      TbRutaAvanceMedicion tbRutaAvanceMedicion, List<String> listaUrls) throws HibernateException;

  public boolean corregirLecturaIndividual(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws HibernateException;

  public boolean generacionConsumos(Session s, final int id_provincia, final int id_distrito,
      final int id_ciclo, final int anio, final int mes, int id_ruta, String usuario_responsable)
      throws Exception;

  public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Session s, Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws Exception;

  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Session s, Integer numRuta)
      throws HibernateException;

  public List<TbMedicionCodigos> buscarCodigosLectura(Session s) throws RuntimeException;

  public void updateRutaAvanceMedicion(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion)
      throws Exception;

  public boolean cerrarRutasAvanceMedicion(Session s, int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo) throws Exception;

  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Session s,
      Long numInscripcion) throws HibernateException;

  public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s,
      TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException;

  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s,
      TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException;

  public String generarPadronLecturasByStoredProcedure(Session s, int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo) throws Exception;

  public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(
      Session s, int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio,
      int periodoMes, int num_ruta) throws Exception;

  /*** Secuenciar suministros **/
  public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia,
      String obs) throws Exception;

  public TbSecuenciaLectura buscaSecuenciaLectura(Session s,
      TbSecuenciaLecturaPK tbSecuenciaLecturaPK) throws Exception;

  public TbSecuenciaLectura buscaSecuenciaLectura(Session s, long numInscripcion) throws Exception;

  public boolean editaSecuenciaLectura(Session s, TbSecuenciaLectura tbSecuenciaLectura)
      throws Exception;

  /**** Rutas de Lecturas ***/
  public List<TbRutaLectura> buscaRutaLectura(Session s, Integer idProvincia, Integer dist)
      throws RuntimeException;

  public List<TbRutaLectura> buscaRutaLecturaHabilitadas(Session s, int idProvincia, int idDistrito)
      throws RuntimeException;

  public void registrarRutaLectura(Session s, TbRutaLectura rutaLectura) throws Exception;

  public void actualizarRutaLectura(Session s, TbRutaLectura rutaLectura) throws RuntimeException;

  public boolean actualizaAvanceLecturas(Session s, TbHistoricoLecturas tbHistoricoLecturasT)
      throws RuntimeException;

  public TbHistoricoLecturas buscaAvanceLecturas(Session s, long numHistoricoLecturas,
      String idMedidor) throws RuntimeException;

  public List<TbRutaLectura> obtenerRutasLectura(Session s, Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException;

  public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(Session s,
      int id_provincia, int id_distrito, int anio, int mes, int id_sector, int id_ruta,
      int id_ciclo) throws HibernateException;

  public List<TbRutaReparto> obtenerRutasReparto(Session s, Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException;

  public Long getCantidadSuministrosConMedidor(Session s, int id_provincia, int id_distrito,
      int id_ciclo) throws Exception;

  public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia,
      Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception;

  public void cerrarRuta(Session s, TbRutaAvanceMedicion tbRutaAvanceMedicion)
      throws RuntimeException;

  public void cerrarCicloAvanceMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK);

  public TbCicloMedicion buscarTbCicloMedicion(Session s, int periodoAnio, int periodoMes,
      int idProvincia, int idDistrito, int idCiclo) throws Exception;

  public int buscarCantidadPadronLecturas(Session s, int idProvincia, int idDistrito,
      int periodoAnio, int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception;

  public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(Session s, int anio,
      int mes, int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception;

  public boolean guardarTbFileExcelPadronLecturas(Session s,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

  public boolean registrarTbFileExcelPadronLecturas(Session s,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

  public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Session s, Long idArchivo)
      throws RuntimeException;

  public void guardarTbNotificacionInspeccion(Session s,
      TbNotificacionInspeccion notificacionInspeccion) throws Exception;

  public TbNotificacionInspeccion buscarTbNotificacion(Session s, Long num_notificacion)
      throws Exception;

  public void actualizarTbNotificacionInspeccion(Session s,
      TbNotificacionInspeccion notificacionInspeccion) throws Exception;

  public TbHistoricoLecturas buscarHistoricoLecturas(Session s, Long idHistorico)
      throws RuntimeException;

  public void actualizarAvanceRutasPorPadron(Session s, List<TbHistoricoLecturas> historicos,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws RuntimeException;

  public void actualizarRutaAvanceMedicion(Session s, TbRutaAvanceMedicion rutaAvanceMedicion)
      throws RuntimeException;

  public TbRutaLectura buscarRutaLecturaAsignadaSuministro(Session s, Long num_inscripcion)
      throws RuntimeException;

  public void eliminarTemporalesPadronLecturas(Session s, int id_provincia, int id_distrito,
      int id_ciclo, int id_sector, int anio, int mes) throws RuntimeException;

  public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(
      Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo,
      int id_sector, int idTipoListaCriticas) throws HibernateException;

  public Integer obtenerCantidadSuministros_SinSecuenciaLectura(Session s, int id_provincia,
      int id_distrito, int id_ciclo) throws HibernateException;

  public Integer obtenerCantidadSuministros_SinSecuenciaReparto(Session s, int id_provincia,
      int id_distrito, int id_ciclo) throws HibernateException;

  public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(
      Session s, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

  public TbParametrosCriticasDefault buscarParametrosCriticasDefault(Session s,
      TbParametrosCriticasDefaultPK tpcdpk) throws Exception;

  public boolean eliminarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception;

  public boolean actualizarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception;

  public boolean guardarParametrosCriticasDefault(Session s, TbParametrosCriticasDefault tpcd)
      throws Exception;

  public String generarVolumenPromedioSuministro(Session session, long num_inscripcion, int anio,
      int mes) throws Exception;

  public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(
      Session s, int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo,
      int id_sector) throws HibernateException;

  public boolean generacionPreConsumosUsuariosConMedicion(Session s, final int id_provincia,
      final int id_distrito, final int id_ciclo, final int anio, final int mes, int id_ruta,
      String usuario_responsable) throws Exception;

  public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(Session s,
      int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector,
      boolean rutasCerradas) throws HibernateException;

  public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(Session s,
      int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception;

  public DataInformeConsumoAtipico buscarDataParaInformeConsumoAtipicoOficio(Session s,
      Long numInscripcion, Integer mes, Integer anio) throws RuntimeException;

  public DataInformeConsumoAtipico buscarDataDeInformeConsumoAtipicoOficio(Session s,
      Long numInscripcion, Integer mes, Integer anio) throws RuntimeException;

  public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(
      Session s, int anio, int mes, Long numInscripcion) throws Exception;

  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(
      Session s, int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception;

  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Session s,
      Long numSuministro, int anio, int mes) throws Exception;

  public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(Session s,
      String csvData) throws Exception;

  public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(
      Session s, String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito,
      String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros)
      throws Exception;

  public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(
      Session s, Long idPadron) throws Exception;

  public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(
      Session s, Integer idProvincia, Integer idDistrito) throws Exception;

  public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(
      Session s, Long idPadron) throws Exception;

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(
      Session s, String idPersona) throws Exception;

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(
      Session s, String idPersona) throws Exception;

  public SesScheduledTask searchTaskByName(Session s, String fileName) throws Exception;
  
  public SesScheduledTask searchTaskByStatuses(Session s, String fileName, String... statuses) throws Exception;
  
  public SesScheduledTask getFirstEnqueueTask(Session s);
}
