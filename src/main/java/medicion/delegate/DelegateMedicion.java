package medicion.delegate;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbGrupo;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbNotificacionInspeccion;
import comercial.entity.TbParametrosCriticasDefault;
import comercial.entity.TbParametrosCriticasDefaultPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPresionContinuidad;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaLecturaPK;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarPadronLecturas;
import exceptions.ExceptionComercial;
import medicion.facade.FacadeOrdenServiciosLocal;
import medicion.facade.GestionFacadeMedicionRemote;
import net.sf.json.JSONArray;
import pojo.DataInformeConsumoAtipico;
import pojo.DataInspeccionConsumoAtipico;
import pojo.DataSuministrosZonaCmr;
import pojo.DatosSuministroAsignarVolumen;
import pojo.LevantaLecturaRechazo;
import pojo.entity.SesScheduledTask;
import pojo.entity.TableBeanBinding_HistoricoLecturasCriticas;
import pojo.entity.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_SecuenciaLectura;
import pojo.entity.TableBeanBinding_SuministroNoHanSubidoLectura;
import pojo.entity.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.me_TableBeanBindingFileExcelAvanceLecturas;
import pojo.entity.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.entity.me_TableBeanBinding_ConsultarConsumos;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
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
import pojo.entity.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_CategoriasACriticar;
import to.TO_Grupo;
import to.TO_HistoricoLecturas;
import to.TO_HistoricoLecturasSuministro;
import to.TO_LecturaSuministro;
import to.TO_ObjetoTipo;

/**
 *
 * @author pablojesus
 */
@Service("myDelegateMedicion")
public class DelegateMedicion {

  private static Logger verlog = LoggerFactory.getLogger(DelegateMedicion.class);

  @Autowired
  private FacadeOrdenServiciosLocal facadeOrdenServiciosLocal;
  @Autowired
  private GestionFacadeMedicionRemote gestionFacadeMedicionRemote;

  public boolean registrarLecturaIndividual(TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception {
    return this.gestionFacadeMedicionRemote.registrarLecturaIndividual(tbHistoricoLecturasT);
  }

  public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(int idProvincia, int idDistrito)
      throws Exception {
    return this.facadeOrdenServiciosLocal.listarTbGrupoByProvinciaDistrito(idProvincia, idDistrito);
  }

  public List<TbGrupo> listarTbGrupos() throws Exception {
    return this.facadeOrdenServiciosLocal.listarTbGrupos();
  }

  public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(
      int idProvincia, int idDistrito, int id_ciclo) throws Exception {
    return facadeOrdenServiciosLocal.getListaSuministroSinMedidorCateNoDomestica(idProvincia,
        idDistrito, id_ciclo);
  }

  public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(int id_provincia,
      int id_distrito, int id_ciclo, int id_ruta) throws HibernateException {
    return gestionFacadeMedicionRemote.generarPrevioPadronLecturas(id_provincia, id_distrito,
        id_ciclo, id_ruta);
  }

  public String generarPadronLecturas(int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {
    return gestionFacadeMedicionRemote.generarPadronLecturas(id_provincia, id_distrito, id_ciclo);
  }

  public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(
      int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
    return gestionFacadeMedicionRemote.generarPrevioRutasPadronLecturas(id_provincia, id_distrito,
        id_ciclo, id_sector);
  }

  public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(
      int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {
    return gestionFacadeMedicionRemote.obtenerRutas_EmisionPadronLecturas(periodoAnio, periodoMes,
        id_provincia, id_distrito, id_ciclo);
  }

  public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(
      int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
    return gestionFacadeMedicionRemote.buscarSuministros_SinSecuenciaLectura(id_provincia,
        id_distrito, id_ciclo);
  }

  public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(int anio_per,
      int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    return gestionFacadeMedicionRemote.buscarRutas_para_Criticar(anio_per, mes_per, id_provincia,
        id_distrito, id_ciclo, id_sector);
  }

  public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(
      int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    return gestionFacadeMedicionRemote.consultarRutasAvanceMedicionCriticas(anio_per, mes_per,
        id_provincia, id_distrito, id_ciclo, id_sector);
  }

  public TbPeriodo obtenerPeriodoActual() throws Exception {
    return gestionFacadeMedicionRemote.obtenerPeriodoActual();
  }

  public String isAbiertoPeriodoActual() throws Exception {
    return gestionFacadeMedicionRemote.isAbiertoPeriodoActual();
  }

  public boolean darByCriticadoIndividual(TbHistoricoLecturas tbHistoricoLecturas)
      throws Exception {
    return gestionFacadeMedicionRemote.darByCriticadoIndividual(tbHistoricoLecturas);
  }

  public List<TbHistoricoLecturas> generarCritica_Ruta(int anio, int mes, int idProvincia,
      int idDistrito, int idSector, int idCiclo, List<Integer> lista_Rutas,
      List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones,
      Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento,
      Integer diferenciaConsumo) throws Exception {
    return gestionFacadeMedicionRemote.generarCritica_Ruta(anio, mes, idProvincia, idDistrito,
        idSector, idCiclo, lista_Rutas, lista_categorias_criticar, lista_Observaciones,
        consumo_cero, consumo_negativo, considerarLecturasConImpedimento, diferenciaConsumo);
  }

  public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaLevantar(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return gestionFacadeMedicionRemote.buscarLecturaSuministroPeriodoParaLevantar(numInscripcion,
        tbPeriodoPK);
  }

  public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaCorregir(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return gestionFacadeMedicionRemote.buscarLecturaSuministroPeriodoParaCorregir(numInscripcion,
        tbPeriodoPK);
  }

  public boolean darByCriticadoMasivo(List<TbHistoricoLecturas> listaTbHistoricoLecturasT)
      throws Exception {
    return gestionFacadeMedicionRemote.darByCriticadoMasivo(listaTbHistoricoLecturasT);
  }

  public void levantarCriticaLecturaIndividual(long numHistoricoLectura, int nuevaLectura,
      Date fechaNuevaLectura, Integer idImpedimento, Integer idObservacion)
      throws ExceptionAdministrarPadronLecturas, Exception {
    this.gestionFacadeMedicionRemote.levantarCriticaLecturaIndividual(numHistoricoLectura,
        nuevaLectura, fechaNuevaLectura, idImpedimento, idObservacion);
  }

  public void corregirLecturaOrigenPadron(long numHistoricoLectura, int nuevaLectura,
      Date fechaNuevaLectura, Integer idImpedimento, Integer idObservacion)
      throws ExceptionAdministrarPadronLecturas, Exception {
    this.gestionFacadeMedicionRemote.corregirLecturaOrigenPadron(numHistoricoLectura, nuevaLectura,
        fechaNuevaLectura, idImpedimento, idObservacion);
  }

  public boolean generacionConsumos(int id_provincia, int id_distrito, int id_ciclo, int anio,
      int mes, String usuario_responsable) throws Exception {
    return gestionFacadeMedicionRemote.generacionConsumos(id_provincia, id_distrito, id_ciclo, anio,
        mes, usuario_responsable);
  }

  public boolean generacionConsumos_x_Ruta(int id_provincia, int id_distrito, int id_ciclo,
      int anio, int mes, int id_ruta, String usuario_responsable) throws Exception {
    return gestionFacadeMedicionRemote.generacionConsumos_x_Ruta(id_provincia, id_distrito,
        id_ciclo, anio, mes, id_ruta, usuario_responsable);
  }

  public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws Exception {
    return gestionFacadeMedicionRemote.aptoForLevantarLecturaByNumInscripcionPeriodo(numInscripcion,
        tbPeriodoPK);
  }

  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Integer numRuta)
      throws Exception {
    return gestionFacadeMedicionRemote.buscarRutaAvanceMedicionByRutaLectura(numRuta);
  }

  public void updateRutaAvanceMedicion(TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception {
    gestionFacadeMedicionRemote.updateRutaAvanceMedicion(tbRutaAvanceMedicion);
  }

  public String generarPadronLecturasByStoredProcedure(int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo) throws Exception {
    return gestionFacadeMedicionRemote.generarPadronLecturasByStoredProcedure(anio, mes,
        id_provincia, id_distrito, id_ciclo);
  }

  public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(
      int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio,
      int periodoMes, int num_ruta) throws Exception {
    return gestionFacadeMedicionRemote.obtenerConsumosSuministros_Ruta(id_provincia, id_distrito,
        id_sector, id_ciclo, periodoAnio, periodoMes, num_ruta);
  }

  public List<TbRutaLectura> listaRutasLecturas(int idProvincia, int idDistrito) throws Exception {
    return facadeOrdenServiciosLocal.listaRutasLecturas(idProvincia, idDistrito);
  }

  public FacadeOrdenServiciosLocal getFacadeOrdenServiciosLocal() {
    return facadeOrdenServiciosLocal;
  }

  public void setFacadeOrdenServiciosLocal(FacadeOrdenServiciosLocal facadeOrdenServiciosLocal) {
    this.facadeOrdenServiciosLocal = facadeOrdenServiciosLocal;
  }

  public GestionFacadeMedicionRemote getGestionFacadeMedicionRemote() {
    return gestionFacadeMedicionRemote;
  }

  public void setGestionFacadeMedicionRemote(
      GestionFacadeMedicionRemote gestionFacadeMedicionRemote) {
    this.gestionFacadeMedicionRemote = gestionFacadeMedicionRemote;
  }

  public TbRutaLectura buscarRutaLectura(int idCorrelRuta) throws Exception {
    return facadeOrdenServiciosLocal.buscarRutaLectura(idCorrelRuta);

  }

  public Integer cantSecuencia_RutaLectura(int numCorre_RutLect) throws Exception {
    return facadeOrdenServiciosLocal.cantSecuencia_RutaLectura(numCorre_RutLect);
  }

  public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(
      int idProvincia, int idDistrito) throws Exception {
    return facadeOrdenServiciosLocal.listaCiclosMedicionAbiertos(idProvincia, idDistrito);
  }

  public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia,
      String obs) throws Exception {
    return gestionFacadeMedicionRemote.guardaSecuenciaLectura(numCorrRuta, inscripcion, secuencia,
        obs);
  }

  public TbSecuenciaLectura buscaSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK)
      throws Exception {
    return gestionFacadeMedicionRemote.buscaSecuenciaLectura(tbSecuenciaLecturaPK);
  }

  public boolean editaSecuenciaLectura(TbSecuenciaLectura tbSecuenciaLectura) throws Exception {
    return gestionFacadeMedicionRemote.editaSecuenciaLectura(tbSecuenciaLectura);
  }

  public List<TbRutaLectura> buscaRutaLectura(Integer prov, Integer dist) throws Exception {
    return this.gestionFacadeMedicionRemote.buscaRutaLectura(prov, dist);
  }

  public void registrarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
    this.gestionFacadeMedicionRemote.registrarRutaLectura(rutaLectura);
  }

  public void actualizarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
    this.gestionFacadeMedicionRemote.actualizarRutaLectura(rutaLectura);
  }

  public List<TbRutaLectura> obtenerRutasLectura(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws Exception {
    return this.gestionFacadeMedicionRemote.obtenerRutasLectura(idProvincia, idDistrito,
        idSectorComercial);
  }

  public List<TbRutaReparto> obtenerRutasReparto(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws Exception {
    return this.gestionFacadeMedicionRemote.obtenerRutasReparto(idProvincia, idDistrito,
        idSectorComercial);
  }

  public List<TO_ObjetoTipo> obtenerRutasLecturaTO(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException {
    return this.gestionFacadeMedicionRemote.obtenerRutasLecturaTO(idProvincia, idDistrito,
        idSectorComercial);
  }

  public List<TO_ObjetoTipo> obtenerRutasRepartoTO(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException {
    return this.gestionFacadeMedicionRemote.obtenerRutasRepartoTO(idProvincia, idDistrito,
        idSectorComercial);
  }

  public LevantaLecturaRechazo obtenerAvanceLecturaRechazados(
      List<me_TableBeanBindingFileExcelAvanceLecturas> avanceLecturas)
      throws ExceptionAdministrarPadronLecturas {
    return this.gestionFacadeMedicionRemote.obtenerAvanceLecturaRechazados(avanceLecturas);
  }

  public Long getCantidadSuministrosConMedidor(int id_provincia, int id_distrito, int id_ciclo)
      throws Exception {
    return gestionFacadeMedicionRemote.getCantidadSuministrosConMedidor(id_provincia, id_distrito,
        id_ciclo);
  }

  public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Integer idProvincia,
      Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
    return gestionFacadeMedicionRemote.buscaRutasLecturaRutaIniRutaFinal(idProvincia, idDistrito,
        idCorrRutaIni, idCorrRutaFin);
  }

  public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectSuministro(Integer provincia,
      Integer distrito, Integer ciclo, Integer anioI, Integer mesI, Integer anioF, Integer mesF,
      int op) throws Exception {
    return gestionFacadeMedicionRemote.buscarHistoricoLectSuministro(provincia, distrito, ciclo,
        anioI, mesI, anioF, mesF, op);
  }

  public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(
      String fecha, int idProvincia, int idDistrito, int idCiclo, int idSector, int idManzana)
      throws Exception {
    return facadeOrdenServiciosLocal.listaNotificaciones_Consumos_Altos(fecha, idProvincia,
        idDistrito, idCiclo, idSector, idManzana);
  }

  public Map<Integer, String> cerrarRutasLectura(int idProvincia, int idDistrito,
      HashMap<Integer, Integer> rutas, TbPeriodoPK tbPeriodoPK)
      throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.cerrarRutasLectura(idProvincia, idDistrito, rutas,
        tbPeriodoPK);
  }

  public Map<Integer, String> cerrarCiclosMedicion(int idProvincia, int idDistrito,
      ArrayList<Integer> ciclos, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.cerrarCiclosMedicion(idProvincia, idDistrito, ciclos,
        tbPeriodoPK);
  }

  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(int idProvincia, int idDistrito,
      int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
    return gestionFacadeMedicionRemote.buscarTbRutasAvanceMedicion(idProvincia, idDistrito, idCiclo,
        tbPeriodoPK);
  }

  public TbCicloMedicion buscarTbCicloMedicion(int periodoAnio, int periodoMes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return gestionFacadeMedicionRemote.buscarTbCicloMedicion(periodoAnio, periodoMes, idProvincia,
        idDistrito, idCiclo);
  }

  public boolean hayCicloMedicionActual(int periodoAnio, int periodoMes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return gestionFacadeMedicionRemote.hayCicloMedicionActual(periodoAnio, periodoMes, idProvincia,
        idDistrito, idCiclo);
  }

  public TbPeriodo buscarPeriodo(TbPeriodoPK periodoPK) throws Exception {
    return gestionFacadeMedicionRemote.buscarPeriodo(periodoPK);
  }

  public int buscarCantidadPadronLecturas(int idProvincia, int idDistrito, int periodoAnio,
      int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception {
    return gestionFacadeMedicionRemote.buscarCantidadPadronLecturas(idProvincia, idDistrito,
        periodoAnio, periodoMes, idSector, numRuta, id_ciclo);
  }

  public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(int id_provincia,
      int id_distrito, int anio, int mes, int id_sector, int id_ruta, int id_ciclo)
      throws Exception {
    return gestionFacadeMedicionRemote.emitirPadronLecturas(id_provincia, id_distrito, anio, mes,
        id_sector, id_ruta, id_ciclo);
  }

  public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(
      int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo,
      int id_sector, int idTipoListaCriticas) throws HibernateException {
    return gestionFacadeMedicionRemote.emitirCriticasPadronLecturas(anio, mes, id_provincia,
        id_distrito, id_ruta, id_ciclo, id_sector, idTipoListaCriticas);
  }

  public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(int anio, int mes,
      int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception {
    return gestionFacadeMedicionRemote.buscarConsumosPeriodo(anio, mes, idProvincia, idDistrito,
        idSector, idCiclo);
  }

  public boolean guardarTbFileExcelPadronLecturas(
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    return gestionFacadeMedicionRemote.guardarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
  }

  public boolean registrarTbFileExcelPadronLecturas(
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    return gestionFacadeMedicionRemote
        .registrarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
  }

  public void cargarAvanceLecturaPorPadron(
      List<me_TableBeanBindingFileExcelAvanceLecturas> lecturas,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    gestionFacadeMedicionRemote.cargarAvanceLecturaPorPadron(lecturas, tbFileExcelPadronLecturas);
  }

  public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Long idArchivo)
      throws RuntimeException {
    return gestionFacadeMedicionRemote.buscarTbFileExcelPadronLecturas(idArchivo);
  }

  public TbNotificacionInspeccion buscarTbNotificacion(Long num_notificacion) throws Exception {
    return gestionFacadeMedicionRemote.buscarTbNotificacion(num_notificacion);

  }

  public void actualizarTbNotificacionInspeccion(TbNotificacionInspeccion notificacionInspeccion)
      throws Exception {
    gestionFacadeMedicionRemote.actualizarTbNotificacionInspeccion(notificacionInspeccion);
  }

  public TbHistoricoLecturas buscarHistoricoLecturas(Long idHistorico) throws Exception {
    return gestionFacadeMedicionRemote.buscarHistoricoLecturas(idHistorico);
  }

  public List<TbMedicionCodigos> buscarCodigosLectura() throws RuntimeException {
    List<TbMedicionCodigos> listaCodigosLectura = null;
    listaCodigosLectura = gestionFacadeMedicionRemote.buscarCodigosLectura();
    return listaCodigosLectura;
  }

  public TbSecuenciaLectura buscar_TbSecuenciaLectura(long num_inscripcion) throws Exception {
    return facadeOrdenServiciosLocal.buscar_TbSecuenciaLectura(num_inscripcion);
  }

  public void actualizarTbCicloMedicion(TbCicloMedicion cicloMedicion) throws Exception {
    gestionFacadeMedicionRemote.actualizarTbCicloMedicion(cicloMedicion);
  }

  public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(int numCorrRuta) {
    return gestionFacadeMedicionRemote.buscarTBBSecuenciasRutaLectura(numCorrRuta);
  }

  public Integer obtenerCantidadSuministros_SinSecuenciaLectura(int id_provincia, int id_distrito,
      int id_ciclo) throws HibernateException {
    return gestionFacadeMedicionRemote.obtenerCantidadSuministros_SinSecuenciaLectura(id_provincia,
        id_distrito, id_ciclo);
  }

  public Integer obtenerCantidadSuministros_SinSecuenciaReparto(int id_provincia, int id_distrito,
      int id_ciclo) throws HibernateException {
    return gestionFacadeMedicionRemote.obtenerCantidadSuministros_SinSecuenciaReparto(id_provincia,
        id_distrito, id_ciclo);
  }

  public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(
      int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
    return gestionFacadeMedicionRemote.buscarSuministros_SinSecuenciaReparto(id_provincia,
        id_distrito, id_ciclo);
  }

  public boolean verificarAmbitoDistrito(Integer id_provincia, Integer id_distrito)
      throws Exception {
    return gestionFacadeMedicionRemote.verificarAmbitoDistrito(id_provincia, id_distrito);
  }

  public boolean verficarUnicoPeriodoAbierto(Integer id_provincia, Integer id_distrito)
      throws Exception {
    return gestionFacadeMedicionRemote.verficarUnicoPeriodoAbierto(id_provincia, id_distrito);
  }

  public TbParametrosCriticasDefault buscarParametrosCriticasDefault(
      TbParametrosCriticasDefaultPK tpcd) throws Exception {
    return gestionFacadeMedicionRemote.buscarParametrosCriticasDefault(tpcd);
  }

  public boolean actualizarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return gestionFacadeMedicionRemote.actualizarParametrosCriticasDefault(tpcd);
  }

  public boolean eliminarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return gestionFacadeMedicionRemote.eliminarParametrosCriticasDefault(tpcd);
  }

  public boolean guardarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return gestionFacadeMedicionRemote.guardarParametrosCriticasDefault(tpcd);
  }

  public List<TbRutaLectura> obtenerRutasLecturaProvinciaDistrito(Integer idProvincia,
      Integer idDistrito) throws Exception {
    return gestionFacadeMedicionRemote.obtenerRutasLecturaProvinciaDistrito(idProvincia,
        idDistrito);
  }

  public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumen(Long numInscripcion)
      throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarSuministroParaAsignarVolumen(numInscripcion);
  }

  public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(
      Long numInscripcion) throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote
        .buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(numInscripcion);
  }

  public boolean asignarVolumenSuministro(Long numInscripcion, Integer volumenAsignar,
      String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado)
      throws Exception {
    return gestionFacadeMedicionRemote.asignarVolumenSuministro(numInscripcion, volumenAsignar,
        idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
  }

  public boolean asignarVolumenSuministroFuentePropia(Long numInscripcion, Integer volumenAsignar,
      String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado)
      throws Exception {
    return gestionFacadeMedicionRemote.asignarVolumenSuministroFuentePropia(numInscripcion,
        volumenAsignar, idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
  }

  public String generarVolumenPromedioSuministro(long num_inscripcion, int anio, int mes)
      throws Exception {
    return gestionFacadeMedicionRemote.generarVolumenPromedioSuministro(num_inscripcion, anio, mes);
  }

  public List<TableBeanBinding_HistoricoLecturasCriticas> getHistoricoLecturasCriticas(
      Long numInscripcion, int idPeriodoAnio, int idPeriodoMes) throws Exception {
    return gestionFacadeMedicionRemote.getHistoricoLecturasCriticas(numInscripcion, idPeriodoAnio,
        idPeriodoMes);
  }

  public List<TbMedicionCodigos> buscarImpedimentosLecturaMedicion() throws RuntimeException {
    return facadeOrdenServiciosLocal.buscarImpedimentosLecturaMedicion();
  }

  public List<TbMedicionCodigos> buscarObservacionesLecturaMedicion() throws RuntimeException {
    return facadeOrdenServiciosLocal.buscarObservacionesLecturaMedicion();
  }

  public boolean verificarPreConsumosGenerados(int anio, int mes, int id_provincia, int id_distrito,
      int id_ciclo) throws Exception {
    return gestionFacadeMedicionRemote.verificarPreConsumosGenerados(anio, mes, id_provincia,
        id_distrito, id_ciclo);
  }

  public boolean generacionPreConsumosUsuariosConMedicion(int id_provincia, int id_distrito,
      int id_ciclo, int anio, int mes, String usuario_responsable) throws Exception {
    return gestionFacadeMedicionRemote.generacionPreConsumosUsuariosConMedicion(id_provincia,
        id_distrito, id_ciclo, anio, mes, usuario_responsable);
  }

  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicionNoCerradas(int idProvincia,
      int idDistrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
    return gestionFacadeMedicionRemote.buscarTbRutasAvanceMedicionNoCerradas(idProvincia,
        idDistrito, idCiclo, tbPeriodoPK);
  }

  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Long numInscripcion)
      throws Exception {
    return gestionFacadeMedicionRemote.buscarRutaAvanceMedicionByNumInscripcion(numInscripcion);
  }

  public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(
      int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo)
      throws Exception {
    return gestionFacadeMedicionRemote.obtenerSuministroQueNoHanSubidoLectura(v_periodo_anio,
        v_periodo_mes, v_provincia, v_distrito, v_ciclo);
  }

  public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(
      int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo,
      int v_idSector) throws Exception {
    return gestionFacadeMedicionRemote.obtenerSuministroQueNoHanSubidoLecturaBySector(
        v_periodo_anio, v_periodo_mes, v_provincia, v_distrito, v_ciclo, v_idSector);
  }

  public Boolean verificarHayCriticasSinLevantar(int v_periodo_anio, int v_periodo_mes,
      int v_provincia, int v_distrito, int v_ciclo) throws Exception {
    return gestionFacadeMedicionRemote.verificarHayCriticasSinLevantar(v_periodo_anio,
        v_periodo_mes, v_provincia, v_distrito, v_ciclo);
  }

  public Boolean verificarHayCriticasSinLevantarCicloSector(int idPeriodoAnio, int idPeriodoMes,
      int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
    return gestionFacadeMedicionRemote.verificarHayCriticasSinLevantarCicloSector(idPeriodoAnio,
        idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
  }

  public List<String> generarArchivoTextoPadronLecturas(int anio, int mes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return gestionFacadeMedicionRemote.generarArchivoTextoPadronLecturas(anio, mes, idProvincia,
        idDistrito, idCiclo);
  }

  public boolean tieneLecturaPorPadronSuministroPeriodo(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return gestionFacadeMedicionRemote.tieneLecturaPorPadronSuministroPeriodo(numInscripcion,
        tbPeriodoPK);
  }

  public TbPeriodoPK obtenerUltimoPeriodoMedicionSuministro(Long numSuministro)
      throws ExceptionComercial {
    return gestionFacadeMedicionRemote.obtenerUltimoPeriodoMedicionSuministro(numSuministro);
  }

  public void ingresarLecturaSuministro(Long numInscripcion, String idMedidor, int lectura,
      Date fechaLectura, Integer idImpedimento, Integer idObservacion, TbPeriodoPK tbPeriodoPK)
      throws ExceptionAdministrarPadronLecturas, Exception {
    gestionFacadeMedicionRemote.ingresarLecturaSuministro(numInscripcion, idMedidor, lectura,
        fechaLectura, idImpedimento, idObservacion, tbPeriodoPK);
  }

  public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(int anio,
      int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector,
      boolean rutasCerradas) throws HibernateException {
    return gestionFacadeMedicionRemote.consultarRutasLecturaAvanceMedicion(anio, mes, id_provincia,
        id_distrito, id_ciclo, id_sector, rutasCerradas);
  }

  public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(int anio,
      int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception {
    return gestionFacadeMedicionRemote.obtenerDataPadronLecturasWS(anio, mes, idProvincia,
        idDistrito, idCiclo, numRuta);
  }

  public List<TbMedicionCodigos> buscarTiposLecturaMedicion() throws RuntimeException {
    return facadeOrdenServiciosLocal.buscarTiposLecturaMedicion();
  }

  public void ingresarLecturaSuministroWS(TO_LecturaSuministro tO_LecturaSuministro)
      throws ExceptionComercial, Exception {
    gestionFacadeMedicionRemote.ingresarLecturaSuministroWS(tO_LecturaSuministro);
  }

  public DataInformeConsumoAtipico buscarDataInformeConsumoAtipicoOficioIdentificacion(
      String idTipoInformeT, String idAreaResponsableT, long numInscripcion, int mes, int anio)
      throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarDataInformeConsumoAtipicoOficioIdentificacion(
        idTipoInformeT, idAreaResponsableT, numInscripcion, mes, anio);
  }

  public DataInformeConsumoAtipico buscarDataConsumoAtipicoNotificar(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio,
      Parametro idTipoDocumentoNotificarT) throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarDataConsumoAtipicoNotificar(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio, idTipoDocumentoNotificarT);
  }

  public DataInformeConsumoAtipico buscarDataConsumoAtipicoInspeccion(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio)
      throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarDataConsumoAtipicoInspeccion(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio);
  }

  public DataInformeConsumoAtipico buscarDataConsumoAtipicoDecision(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio)
      throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarDataConsumoAtipicoDecision(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio);
  }

  public void guardarIdentificacionInvestConsumoAtipico(
      DataInformeConsumoAtipico dataInformeConsumoAtipico) throws ExceptionComercial, Exception {
    gestionFacadeMedicionRemote
        .guardarIdentificacionInvestConsumoAtipico(dataInformeConsumoAtipico);
  }

  public void guardarInspeccionesConsumoAtipico(
      DataInspeccionConsumoAtipico dataInspeccionConsumoAtipico)
      throws ExceptionComercial, Exception {
    gestionFacadeMedicionRemote.guardarInspeccionesConsumoAtipico(dataInspeccionConsumoAtipico);
  }

  public void guardarDecisionConsumoAtipico(Long numInscripcion, String idTipoInformeT,
      String idAreaResponsableT, Integer mes, Integer anio, String idModalidadFacturacion,
      Integer volumenFacturado, String observaciones, String idTipoDecisionCalculada,
      Boolean flagTieneDecisionPromedio, String idModalidadFaturacionCalculada,
      Integer promedioConsumosMostrado, Integer diferenciaLecturasMostrado,
      Boolean flagModificarModalidad, Boolean flagProcedimientoValido,
      Boolean flagVerificacionLectura, Boolean flagNotificacionInspeccionInternaExterna,
      Boolean flagAvisoNotificacionSegundaVisita, Boolean flagActaInspeccionInternaExterna,
      Boolean flagNotificacionReparacionFugasNoVisibles, Boolean flagActaInspeccionFugasNoVisibles)
      throws ExceptionComercial, Exception {
    gestionFacadeMedicionRemote.guardarDecisionConsumoAtipico(numInscripcion, idTipoInformeT,
        idAreaResponsableT, mes, anio, idModalidadFacturacion, volumenFacturado, observaciones,
        idTipoDecisionCalculada, flagTieneDecisionPromedio, idModalidadFaturacionCalculada,
        promedioConsumosMostrado, diferenciaLecturasMostrado, flagModificarModalidad,
        flagProcedimientoValido, flagVerificacionLectura, flagNotificacionInspeccionInternaExterna,
        flagAvisoNotificacionSegundaVisita, flagActaInspeccionInternaExterna,
        flagNotificacionReparacionFugasNoVisibles, flagActaInspeccionFugasNoVisibles);
  }

  public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(int idPeriodoAnio,
      int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector)
      throws Exception {
    return gestionFacadeMedicionRemote.verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(
        idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
  }

  public Integer guardarListaConsumosAtipicos(int idPeriodoAnio, int idPeriodoMes, int idProvincia,
      int idDistrito, int idCiclo, int idSector) throws Exception {
    return gestionFacadeMedicionRemote.guardarListaConsumosAtipicos(idPeriodoAnio, idPeriodoMes,
        idProvincia, idDistrito, idCiclo, idSector);
  }

  public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(
      int anio, int mes, Long numInscripcion) throws Exception {
    return gestionFacadeMedicionRemote.obtenerDataLecturaAnteriorParaCriticar(anio, mes,
        numInscripcion);
  }

  public void registrarPresionContinuidad(TbPresionContinuidad tbPresionContinuidad)
      throws ExceptionComercial, Exception {
    gestionFacadeMedicionRemote.registrarPresionContinuidad(tbPresionContinuidad);
  }

  public List<DataSuministrosZonaCmr> buscarDataSuministrosZonaCmr(Integer idProvincia,
      Integer idDistrito, Integer idTipoZonaCmr) throws ExceptionComercial, Exception {
    return gestionFacadeMedicionRemote.buscarDataSuministrosZonaCmr(idProvincia, idDistrito,
        idTipoZonaCmr);
  }

  public TbReciboFacturacion obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(
      Long numInscripcion, int consumoPromedio) throws Exception {
    return gestionFacadeMedicionRemote
        .obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(numInscripcion,
            consumoPromedio);
  }

  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(
      int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception {
    return gestionFacadeMedicionRemote.obtenerInfoSuministrosParaSubirLecturasWS(anio, mes,
        idProvincia, idDistrito, idCiclo, numRuta);
  }

  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(
      Long numSuministro, int anio, int mes) throws Exception {
    return gestionFacadeMedicionRemote.obtenerInfoSuministroParaSubirLecturaWS(numSuministro, anio,
        mes);
  }

  public void levantarCriticaLecturaIndividual_WS(TO_LecturaSuministro tO_LecturaSuministro)
      throws ExceptionAdministrarPadronLecturas, Exception {
    this.gestionFacadeMedicionRemote.levantarCriticaLecturaIndividual_WS(tO_LecturaSuministro);
  }

  public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(String csvData)
      throws Exception {
    return this.gestionFacadeMedicionRemote
        .cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(csvData);
  }

  public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(
      String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito,
      String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros)
      throws Exception {
    return this.gestionFacadeMedicionRemote.registrarActualizarPadronSuministrosTomaLectura(
        registrarActualizar, idPadron, idProvincia, idDistrito, idPersonaAsignada, nombrePadron,
        jsonArraySuministros);
  }

  public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(
      Long idPadron) throws Exception {
    return this.gestionFacadeMedicionRemote.buscarPadronSuministrosTomaLectura(idPadron);
  }

  public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(
      Integer idProvincia, Integer idDistrito) throws Exception {
    return this.gestionFacadeMedicionRemote.buscarPadronesSuministrosTomaLectura(idProvincia,
        idDistrito);
  }

  public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(
      Long idPadron) throws Exception {
    return this.gestionFacadeMedicionRemote.buscarPadronDetallesSuministrosTomaLectura(idPadron);
  }

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(
      String idPersona) throws Exception {
    return this.gestionFacadeMedicionRemote
        .buscarPadronDetalleAsignadoSuministrosTomaLectura(idPersona);
  }

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(
      String idPersona) throws Exception {
    return this.gestionFacadeMedicionRemote.buscarSuministrosAsignadosTomaLectura(idPersona);
  }

  public SesScheduledTask searchTaskByNameAndStatuses(String fileName, String... statuses) throws Exception {
    return gestionFacadeMedicionRemote.searchTaskByStatuses(fileName, statuses);
  }
  public SesScheduledTask searchTaskByName(String fileName) throws Exception {
    return gestionFacadeMedicionRemote.searchTaskByName(fileName);
  }
  
  public void persistScheduledTask(SesScheduledTask o) throws Exception {
    gestionFacadeMedicionRemote.persistScheduledTask(o);
  }
  
  public Integer mergeScheduledTask(SesScheduledTask o) {
    return gestionFacadeMedicionRemote.mergeScheduledTask(o);
  }
  
  public SesScheduledTask getFirstEnqueueTask() {
    return gestionFacadeMedicionRemote.getFirstEnqueueTask();
  }
}
