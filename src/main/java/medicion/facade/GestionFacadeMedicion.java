package medicion.facade;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbFileExcelPadronLecturas;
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
import facturacion.bussiness.AdministrarConsumosAguaBusinessLocal;
import medicion.business.AdministrarLecturasBusinessLocal;
import medicion.business.AdministrarPadronLecturasBusinessLocal;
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
import pojo.me_TableBeanBindingFileExcelAvanceLecturas;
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
import to.TO_CategoriasACriticar;
import to.TO_HistoricoLecturas;
import to.TO_HistoricoLecturasSuministro;
import to.TO_LecturaSuministro;
import to.TO_ObjetoTipo;

/**
 *
 * @author JACOSTA
 */
@Service
public class GestionFacadeMedicion implements GestionFacadeMedicionRemote {

  @Autowired
  AdministrarLecturasBusinessLocal administrarLecturasBusinessLocal;
  @Autowired
  private AdministrarPadronLecturasBusinessLocal administrarPadronLecturasBusinessLocal;
  @Autowired
  AdministrarConsumosAguaBusinessLocal administrarConsumosAguaBusinessLocal;

  public AdministrarLecturasBusinessLocal getAdministrarLecturasBusinessLocal() {
    return administrarLecturasBusinessLocal;
  }

  public void setAdministrarLecturasBusinessLocal(
      AdministrarLecturasBusinessLocal administrarLecturasBusinessLocal) {
    this.administrarLecturasBusinessLocal = administrarLecturasBusinessLocal;
  }

  public AdministrarConsumosAguaBusinessLocal getAdministrarConsumosAguaBusinessLocal() {
    return administrarConsumosAguaBusinessLocal;
  }

  public void setAdministrarConsumosAguaBusinessLocal(
      AdministrarConsumosAguaBusinessLocal administrarConsumosAguaBusinessLocal) {
    this.administrarConsumosAguaBusinessLocal = administrarConsumosAguaBusinessLocal;
  }

  @Override
  public boolean registrarLecturaIndividual(TbHistoricoLecturas tbHistoricoLecturasT)
      throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .registrarLecturaIndividual(tbHistoricoLecturasT);
  }

  @Override
  public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(int id_provincia,
      int id_distrito, int id_ciclo, int id_ruta) throws HibernateException {
    return administrarPadronLecturasBusinessLocal.generarPrevioPadronLecturas(id_provincia,
        id_distrito, id_ciclo, id_ruta);
  }

  @Override
  public String generarPadronLecturas(int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {
    return administrarPadronLecturasBusinessLocal.generarPadronLecturas(id_provincia, id_distrito,
        id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(
      int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
    return administrarPadronLecturasBusinessLocal.generarPrevioRutasPadronLecturas(id_provincia,
        id_distrito, id_ciclo, id_sector);
  }

  @Override
  public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(
      int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo)
      throws HibernateException {
    return administrarPadronLecturasBusinessLocal.obtenerRutas_EmisionPadronLecturas(periodoAnio,
        periodoMes, id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(
      int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
    return administrarPadronLecturasBusinessLocal
        .buscarSuministros_SinSecuenciaLectura(id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(int anio_per,
      int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    return administrarPadronLecturasBusinessLocal.buscarRutas_para_Criticar(anio_per, mes_per,
        id_provincia, id_distrito, id_ciclo, id_sector);
  }

  @Override
  public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(
      int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector)
      throws HibernateException {
    return administrarPadronLecturasBusinessLocal.consultarRutasAvanceMedicionCriticas(anio_per,
        mes_per, id_provincia, id_distrito, id_ciclo, id_sector);
  }

  @Override
  public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaLevantar(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarLecturaSuministroPeriodoParaLevantarTO(numInscripcion, tbPeriodoPK);
  }

  @Override
  public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaCorregir(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarLecturaSuministroPeriodoParaCorregirTO(numInscripcion, tbPeriodoPK);
  }

  @Override
  public TbPeriodo obtenerPeriodoActual() throws Exception {
    return administrarPadronLecturasBusinessLocal.obtenerPeriodoActual();
  }

  @Override
  public String isAbiertoPeriodoActual() throws Exception {
    if (administrarPadronLecturasBusinessLocal.obtenerPeriodoActual().getTbPeriodoPK()
        .getIdPeriodoAnio() != 1900) {
      return "true";
    }
    return "false";
  }

  @Override
  public boolean darByCriticadoIndividual(TbHistoricoLecturas tbHistoricoLecturas)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.darByCriticadoIndividual(tbHistoricoLecturas);
  }

  @Override
  public List<TbHistoricoLecturas> generarCritica_Ruta(int anio, int mes, int idProvincia,
      int idDistrito, int idSector, int idCiclo, List<Integer> lista_Rutas,
      List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones,
      Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento,
      Integer diferenciaConsumo) throws Exception {
    return administrarPadronLecturasBusinessLocal.generarCritica_Ruta(anio, mes, idProvincia,
        idDistrito, idSector, idCiclo, lista_Rutas, lista_categorias_criticar, lista_Observaciones,
        consumo_cero, consumo_negativo, considerarLecturasConImpedimento, diferenciaConsumo);
  }

  @Override
  public boolean darByCriticadoMasivo(List<TbHistoricoLecturas> listaTbHistoricoLecturasT)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.darByCriticadoMasivo(listaTbHistoricoLecturasT);
  }

  @Override
  public boolean generacionConsumos(int id_provincia, int id_distrito, int id_ciclo, int anio,
      int mes, String usuario_responsable) throws Exception {
    return administrarPadronLecturasBusinessLocal.generacionConsumos(id_provincia, id_distrito,
        id_ciclo, anio, mes, usuario_responsable);
  }

  @Override
  public boolean generacionConsumos_x_Ruta(int id_provincia, int id_distrito, int id_ciclo,
      int anio, int mes, int id_ruta, String usuario_responsable) throws Exception {
    return administrarPadronLecturasBusinessLocal.generacionConsumos_x_Ruta(id_provincia,
        id_distrito, id_ciclo, anio, mes, id_ruta, usuario_responsable);
  }

  @Override
  public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws Exception {
    return administrarPadronLecturasBusinessLocal
        .aptoForLevantarLecturaByNumInscripcionPeriodo(numInscripcion, tbPeriodoPK);
  }

  @Override
  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Integer numRuta)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarRutaAvanceMedicionByRutaLectura(numRuta);
  }

  @Override
  public void updateRutaAvanceMedicion(TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception {
    administrarPadronLecturasBusinessLocal.updateRutaAvanceMedicion(tbRutaAvanceMedicion);
  }

  @Override
  public String generarPadronLecturasByStoredProcedure(int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.generarPadronLecturasByStoredProcedure(anio, mes,
        id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(
      int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio,
      int periodoMes, int num_ruta) throws Exception {
    return administrarPadronLecturasBusinessLocal.obtenerConsumosSuministros_Ruta(id_provincia,
        id_distrito, id_sector, id_ciclo, periodoAnio, periodoMes, num_ruta);
  }

  @Override
  public void levantarCriticaLecturaIndividual(long numHistoricoLectura, int nuevaLectura,
      Date fechaNuevaLectura, Integer idImpedimento, Integer idObservacion)
      throws ExceptionAdministrarPadronLecturas, Exception {
    administrarPadronLecturasBusinessLocal.levantarCriticaLecturaIndividual(numHistoricoLectura,
        nuevaLectura, fechaNuevaLectura, idImpedimento, idObservacion);
  }

  @Override
  public void corregirLecturaOrigenPadron(long numHistoricoLectura, int nuevaLectura,
      Date fechaNuevaLectura, Integer idImpedimento, Integer idObservacion)
      throws ExceptionAdministrarPadronLecturas, Exception {
    administrarPadronLecturasBusinessLocal.corregirLecturaOrigenPadron(numHistoricoLectura,
        nuevaLectura, fechaNuevaLectura, idImpedimento, idObservacion);
  }

  @Override
  public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia,
      String obs) throws Exception {
    return administrarPadronLecturasBusinessLocal.guardaSecuenciaLectura(numCorrRuta, inscripcion,
        secuencia, obs);
  }

  @Override
  public TbSecuenciaLectura buscaSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.buscaSecuenciaLectura(tbSecuenciaLecturaPK);
  }

  @Override
  public boolean editaSecuenciaLectura(TbSecuenciaLectura tbSecuenciaLectura) throws Exception {
    return administrarPadronLecturasBusinessLocal.editaSecuenciaLectura(tbSecuenciaLectura);
  }

  @Override
  public List<TbRutaLectura> buscaRutaLectura(Integer prov, Integer dist) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.buscaRutaLectura(prov, dist);
  }

  @Override
  public void registrarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
    this.administrarPadronLecturasBusinessLocal.registrarRutaLectura(rutaLectura);
  }

  @Override
  public void actualizarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
    this.administrarPadronLecturasBusinessLocal.actualizarRutaLectura(rutaLectura);
  }

  @Override
  public LevantaLecturaRechazo obtenerAvanceLecturaRechazados(
      List<me_TableBeanBindingFileExcelAvanceLecturas> avanceLecturas)
      throws ExceptionAdministrarPadronLecturas {
    return this.administrarPadronLecturasBusinessLocal
        .obtenerAvanceLecturaRechazados(avanceLecturas);
  }

  public AdministrarPadronLecturasBusinessLocal getAdministrarPadronLecturasBusinessLocal() {
    return administrarPadronLecturasBusinessLocal;
  }

  public void setAdministrarPadronLecturasBusinessLocal(
      AdministrarPadronLecturasBusinessLocal administrarPadronLecturasBusinessLocal) {
    this.administrarPadronLecturasBusinessLocal = administrarPadronLecturasBusinessLocal;
  }

  @Override
  public List<TbRutaLectura> obtenerRutasLectura(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.obtenerRutasLectura(idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public List<TbRutaReparto> obtenerRutasReparto(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.obtenerRutasReparto(idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public Long getCantidadSuministrosConMedidor(int id_provincia, int id_distrito, int id_ciclo)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.getCantidadSuministrosConMedidor(id_provincia,
        id_distrito, id_ciclo);
  }

  @Override
  public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Integer idProvincia,
      Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscaRutasLecturaRutaIniRutaFinal(idProvincia,
        idDistrito, idCorrRutaIni, idCorrRutaFin);
  }

  @Override
  public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectSuministro(Integer provincia,
      Integer distrito, Integer ciclo, Integer anioI, Integer mesI, Integer anioF, Integer mesF,
      int op) throws Exception {
    return administrarLecturasBusinessLocal.buscarHistoricoLectSuministro(provincia, distrito,
        ciclo, anioI, mesI, anioF, mesF, op);
  }

  @Override
  public Map<Integer, String> cerrarRutasLectura(int idProvincia, int idDistrito,
      HashMap<Integer, Integer> rutas, TbPeriodoPK tbPeriodoPK)
      throws ExceptionComercial, Exception {
    return administrarLecturasBusinessLocal.cerrarRutasLectura(idProvincia, idDistrito, rutas,
        tbPeriodoPK);
  }

  @Override
  public Map<Integer, String> cerrarCiclosMedicion(int idProvincia, int idDistrito,
      ArrayList<Integer> ciclos, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception {
    return administrarLecturasBusinessLocal.cerrarCiclosMedicion(idProvincia, idDistrito, ciclos,
        tbPeriodoPK);
  }

  @Override
  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(int idProvincia, int idDistrito,
      int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarTbRutasAvanceMedicion(idProvincia,
        idDistrito, idCiclo, tbPeriodoPK);
  }

  @Override
  public TbCicloMedicion buscarTbCicloMedicion(int periodoAnio, int periodoMes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarTbCicloMedicion(periodoAnio, periodoMes,
        idProvincia, idDistrito, idCiclo);
  }

  @Override
  public boolean hayCicloMedicionActual(int periodoAnio, int periodoMes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.hayCicloMedicionActual(periodoAnio, periodoMes,
        idProvincia, idDistrito, idCiclo);
  }

  @Override
  public TbPeriodo buscarPeriodo(TbPeriodoPK periodoPK) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarPeriodo(periodoPK);
  }

  @Override
  public int buscarCantidadPadronLecturas(int idProvincia, int idDistrito, int periodoAnio,
      int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarCantidadPadronLecturas(idProvincia,
        idDistrito, periodoAnio, periodoMes, idSector, numRuta, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(int id_provincia,
      int id_distrito, int anio, int mes, int id_sector, int id_ruta, int id_ciclo)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.emitirPadronLecturas(id_provincia, id_distrito,
        anio, mes, id_sector, id_ruta, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(
      int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo,
      int id_sector, int idTipoListaCriticas) throws HibernateException {
    return administrarPadronLecturasBusinessLocal.emitirCriticasPadronLecturas(anio, mes,
        id_provincia, id_distrito, id_ruta, id_ciclo, id_sector, idTipoListaCriticas);
  }

  @Override
  public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(int anio, int mes,
      int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarConsumosPeriodo(anio, mes, idProvincia,
        idDistrito, idSector, idCiclo);
  }

  @Override
  public boolean guardarTbFileExcelPadronLecturas(
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    return administrarPadronLecturasBusinessLocal
        .guardarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
  }

  @Override
  public boolean registrarTbFileExcelPadronLecturas(
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    return administrarPadronLecturasBusinessLocal
        .registrarTbFileExcelPadronLecturas(tbFileExcelPadronLecturas);
  }

  @Override
  public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Long idArchivo)
      throws RuntimeException {
    return administrarPadronLecturasBusinessLocal.buscarTbFileExcelPadronLecturas(idArchivo);
  }

  @Override
  public TbNotificacionInspeccion buscarTbNotificacion(Long num_notificacion) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarTbNotificacion(num_notificacion);
  }

  @Override
  public void actualizarTbNotificacionInspeccion(TbNotificacionInspeccion notificacionInspeccion)
      throws Exception {
    administrarPadronLecturasBusinessLocal
        .actualizarTbNotificacionInspeccion(notificacionInspeccion);
  }

  @Override
  public TbHistoricoLecturas buscarHistoricoLecturas(Long idHistorico) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarHistoricoLecturas(idHistorico);
  }

  @Override
  public void cargarAvanceLecturaPorPadron(
      List<me_TableBeanBindingFileExcelAvanceLecturas> lecturas,
      TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
    administrarPadronLecturasBusinessLocal.cargarAvanceLecturaPorPadron(lecturas,
        tbFileExcelPadronLecturas);
  }

  @Override
  public List<TbMedicionCodigos> buscarCodigosLectura() throws RuntimeException {
    return administrarPadronLecturasBusinessLocal.buscarCodigosLectura();
  }

  @Override
  public void actualizarTbCicloMedicion(TbCicloMedicion cicloMedicion) throws Exception {
    administrarPadronLecturasBusinessLocal.actualizarTbCicloMedicion(cicloMedicion);
  }

  @Override
  public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(int numCorrRuta) {
    return administrarLecturasBusinessLocal.buscarTBBSecuenciasRutaLectura(numCorrRuta);
  }

  @Override
  public Integer obtenerCantidadSuministros_SinSecuenciaLectura(int id_provincia, int id_distrito,
      int id_ciclo) throws HibernateException {
    return administrarPadronLecturasBusinessLocal
        .obtenerCantidadSuministros_SinSecuenciaLectura(id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public Integer obtenerCantidadSuministros_SinSecuenciaReparto(int id_provincia, int id_distrito,
      int id_ciclo) throws HibernateException {
    return administrarPadronLecturasBusinessLocal
        .obtenerCantidadSuministros_SinSecuenciaReparto(id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(
      int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
    return administrarPadronLecturasBusinessLocal
        .buscarSuministros_SinSecuenciaReparto(id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public boolean verificarAmbitoDistrito(Integer id_provincia, Integer id_distrito)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.verificarAmbitoDistrito(id_provincia,
        id_distrito);
  }

  @Override
  public boolean verficarUnicoPeriodoAbierto(Integer id_provincia, Integer id_distrito)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.verficarUnicoPeriodoAbierto(id_provincia,
        id_distrito);
  }

  @Override
  public List<TO_ObjetoTipo> obtenerRutasLecturaTO(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) {
    return administrarPadronLecturasBusinessLocal.obtenerRutasLecturaTO(idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public List<TO_ObjetoTipo> obtenerRutasRepartoTO(Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) {
    return administrarPadronLecturasBusinessLocal.obtenerRutasRepartoTO(idProvincia, idDistrito,
        idSectorComercial);
  }

  @Override
  public TbParametrosCriticasDefault buscarParametrosCriticasDefault(
      TbParametrosCriticasDefaultPK tpcd) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarParametrosCriticasDefault(tpcd);
  }

  @Override
  public boolean actualizarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.actualizarParametrosCriticasDefault(tpcd);
  }

  @Override
  public boolean eliminarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.eliminarParametrosCriticasDefault(tpcd);
  }

  @Override
  public boolean guardarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.guardarParametrosCriticasDefault(tpcd);
  }

  @Override
  public List<TbRutaLectura> obtenerRutasLecturaProvinciaDistrito(Integer idProvincia,
      Integer idDistrito) throws Exception {
    return administrarPadronLecturasBusinessLocal.obtenerRutasLecturaProvinciaDistrito(idProvincia,
        idDistrito);
  }

  @Override
  public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumen(Long numInscripcion)
      throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarSuministroParaAsignarVolumen(numInscripcion);
  }

  @Override
  public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(
      Long numInscripcion) throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(numInscripcion);
  }

  @Override
  public boolean asignarVolumenSuministro(Long numInscripcion, Integer volumenAsignar,
      String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.asignarVolumenSuministro(numInscripcion,
        volumenAsignar, idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
  }

  @Override
  public boolean asignarVolumenSuministroFuentePropia(Long numInscripcion, Integer volumenAsignar,
      String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.asignarVolumenSuministroFuentePropia(
        numInscripcion, volumenAsignar, idTipoVolumen, duracionAsignacion, motivoPromedioAsignado);
  }

  @Override
  public String generarVolumenPromedioSuministro(long num_inscripcion, int anio, int mes)
      throws Exception {
    return administrarPadronLecturasBusinessLocal.generarVolumenPromedioSuministro(num_inscripcion,
        anio, mes);
  }

  @Override
  public List<TableBeanBinding_HistoricoLecturasCriticas> getHistoricoLecturasCriticas(
      Long numInscripcion, int idPeriodoAnio, int idPeriodoMes) throws Exception {
    return administrarPadronLecturasBusinessLocal.getHistoricoLecturasCriticas(numInscripcion,
        idPeriodoAnio, idPeriodoMes);
  }

  @Override
  public boolean verificarPreConsumosGenerados(int anio, int mes, int id_provincia, int id_distrito,
      int id_ciclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.verificarPreConsumosGenerados(anio, mes,
        id_provincia, id_distrito, id_ciclo);
  }

  @Override
  public boolean generacionPreConsumosUsuariosConMedicion(int id_provincia, int id_distrito,
      int id_ciclo, int anio, int mes, String usuario_responsable) throws Exception {
    return administrarPadronLecturasBusinessLocal.generacionPreConsumosUsuariosConMedicion(
        id_provincia, id_distrito, id_ciclo, anio, mes, usuario_responsable);
  }

  @Override
  public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicionNoCerradas(int idProvincia,
      int idDistrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
    return administrarPadronLecturasBusinessLocal.buscarTbRutasAvanceMedicionNoCerradas(idProvincia,
        idDistrito, idCiclo, tbPeriodoPK);
  }

  @Override
  public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Long numInscripcion)
      throws Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarRutaAvanceMedicionByNumInscripcion(numInscripcion);
  }

  @Override
  public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(
      int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo)
      throws Exception {
    return administrarLecturasBusinessLocal.obtenerSuministroQueNoHanSubidoLectura(v_periodo_anio,
        v_periodo_mes, v_provincia, v_distrito, v_ciclo);
  }

  @Override
  public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(
      int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo,
      int v_idSector) throws Exception {
    return administrarLecturasBusinessLocal.obtenerSuministroQueNoHanSubidoLecturaBySector(
        v_periodo_anio, v_periodo_mes, v_provincia, v_distrito, v_ciclo, v_idSector);
  }

  @Override
  public Boolean verificarHayCriticasSinLevantar(int v_periodo_anio, int v_periodo_mes,
      int v_provincia, int v_distrito, int v_ciclo) throws Exception {
    return administrarLecturasBusinessLocal.verificarHayCriticasSinLevantar(v_periodo_anio,
        v_periodo_mes, v_provincia, v_distrito, v_ciclo);
  }

  @Override
  public Boolean verificarHayCriticasSinLevantarCicloSector(int idPeriodoAnio, int idPeriodoMes,
      int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
    return administrarLecturasBusinessLocal.verificarHayCriticasSinLevantarCicloSector(
        idPeriodoAnio, idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
  }

  @Override
  public List<String> generarArchivoTextoPadronLecturas(int anio, int mes, int idProvincia,
      int idDistrito, int idCiclo) throws Exception {
    return administrarPadronLecturasBusinessLocal.generarArchivoTextoPadronLecturas(anio, mes,
        idProvincia, idDistrito, idCiclo);
  }

  @Override
  public boolean tieneLecturaPorPadronSuministroPeriodo(Long numInscripcion,
      TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
    return administrarPadronLecturasBusinessLocal
        .tieneLecturaPorPadronSuministroPeriodo(numInscripcion, tbPeriodoPK);
  }

  @Override
  public TbPeriodoPK obtenerUltimoPeriodoMedicionSuministro(Long numSuministro)
      throws ExceptionComercial {
    return administrarPadronLecturasBusinessLocal
        .obtenerUltimoPeriodoMedicionSuministro(numSuministro);
  }

  @Override
  public void ingresarLecturaSuministro(Long numInscripcion, String idMedidor, int lectura,
      Date fechaLectura, Integer idImpedimento, Integer idObservacion, TbPeriodoPK tbPeriodoPK)
      throws ExceptionAdministrarPadronLecturas, Exception {
    administrarPadronLecturasBusinessLocal.ingresarLecturaSuministro(numInscripcion, idMedidor,
        lectura, fechaLectura, idImpedimento, idObservacion, tbPeriodoPK);
  }

  @Override
  public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(int anio,
      int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector,
      boolean rutasCerradas) throws HibernateException {
    return administrarPadronLecturasBusinessLocal.consultarRutasLecturaAvanceMedicion(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, rutasCerradas);
  }

  @Override
  public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(int anio,
      int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception {
    return administrarLecturasBusinessLocal.obtenerDataPadronLecturasWS(anio, mes, idProvincia,
        idDistrito, idCiclo, numRuta);
  }

  @Override
  public void ingresarLecturaSuministroWS(TO_LecturaSuministro tO_LecturaSuministro)
      throws ExceptionComercial, Exception {
    administrarPadronLecturasBusinessLocal.ingresarLecturaSuministroWS(tO_LecturaSuministro);
  }

  @Override
  public DataInformeConsumoAtipico buscarDataInformeConsumoAtipicoOficioIdentificacion(
      String idTipoInformeT, String idAreaResponsableT, long numInscripcion, int mes, int anio)
      throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal
        .buscarDataInformeConsumoAtipicoOficioIdentificacion(idTipoInformeT, idAreaResponsableT,
            numInscripcion, mes, anio);
  }

  @Override
  public DataInformeConsumoAtipico buscarDataConsumoAtipicoNotificar(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio,
      Parametro idTipoDocumentoNotificarT) throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal.buscarDataConsumoAtipicoNotificar(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio, idTipoDocumentoNotificarT);
  }

  @Override
  public DataInformeConsumoAtipico buscarDataConsumoAtipicoInspeccion(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio)
      throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal.buscarDataConsumoAtipicoInspeccion(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio);
  }

  @Override
  public void guardarIdentificacionInvestConsumoAtipico(
      DataInformeConsumoAtipico dataInformeConsumoAtipico) throws ExceptionComercial, Exception {
    administrarPadronLecturasBusinessLocal
        .guardarIdentificacionInvestConsumoAtipico(dataInformeConsumoAtipico);
  }

  @Override
  public DataInformeConsumoAtipico buscarDataConsumoAtipicoDecision(String idTipoInformeT,
      String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio)
      throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal.buscarDataConsumoAtipicoDecision(idTipoInformeT,
        idAreaResponsableT, numInscripcion, mes, anio);
  }

  @Override
  public void guardarInspeccionesConsumoAtipico(
      DataInspeccionConsumoAtipico dataInspeccionConsumoAtipico)
      throws ExceptionComercial, Exception {
    administrarPadronLecturasBusinessLocal
        .guardarInspeccionesConsumoAtipico(dataInspeccionConsumoAtipico);
  }

  @Override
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

    administrarPadronLecturasBusinessLocal.guardarDecisionConsumoAtipico(numInscripcion,
        idTipoInformeT, idAreaResponsableT, mes, anio, idModalidadFacturacion, volumenFacturado,
        observaciones, idTipoDecisionCalculada, flagTieneDecisionPromedio,
        idModalidadFaturacionCalculada, promedioConsumosMostrado, diferenciaLecturasMostrado,
        flagModificarModalidad, flagProcedimientoValido, flagVerificacionLectura,
        flagNotificacionInspeccionInternaExterna, flagAvisoNotificacionSegundaVisita,
        flagActaInspeccionInternaExterna, flagNotificacionReparacionFugasNoVisibles,
        flagActaInspeccionFugasNoVisibles);
  }

  @Override
  public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(int idPeriodoAnio,
      int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector)
      throws Exception {
    return administrarLecturasBusinessLocal
        .verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(idPeriodoAnio, idPeriodoMes,
            idProvincia, idDistrito, idCiclo, idSector);
  }

  @Override
  public Integer guardarListaConsumosAtipicos(int idPeriodoAnio, int idPeriodoMes, int idProvincia,
      int idDistrito, int idCiclo, int idSector) throws Exception {
    return administrarLecturasBusinessLocal.guardarListaConsumosAtipicos(idPeriodoAnio,
        idPeriodoMes, idProvincia, idDistrito, idCiclo, idSector);
  }

  @Override
  public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(
      int anio, int mes, Long numInscripcion) throws Exception {
    return administrarLecturasBusinessLocal.obtenerDataLecturaAnteriorParaCriticar(anio, mes,
        numInscripcion);
  }

  @Override
  public void registrarPresionContinuidad(TbPresionContinuidad tbPresionContinuidad)
      throws ExceptionComercial, Exception {
    administrarPadronLecturasBusinessLocal.registrarPresionContinuidad(tbPresionContinuidad);
  }

  @Override
  public List<DataSuministrosZonaCmr> buscarDataSuministrosZonaCmr(Integer idProvincia,
      Integer idDistrito, Integer idTipoZonaCmr) throws ExceptionComercial, Exception {
    return administrarPadronLecturasBusinessLocal.buscarDataSuministrosZonaCmr(idProvincia,
        idDistrito, idTipoZonaCmr);
  }

  @Override
  public TbReciboFacturacion obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(
      Long numInscripcion, int consumoPromedio) throws Exception {
    return administrarPadronLecturasBusinessLocal
        .obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(numInscripcion,
            consumoPromedio);
  }

  @Override
  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(
      int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta)
      throws Exception {
    return administrarLecturasBusinessLocal.obtenerInfoSuministrosParaSubirLecturasWS(anio, mes,
        idProvincia, idDistrito, idCiclo, numRuta);
  }

  @Override
  public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(
      Long numSuministro, int anio, int mes) throws Exception {
    return administrarLecturasBusinessLocal.obtenerInfoSuministroParaSubirLecturaWS(numSuministro,
        anio, mes);
  }

  @Override
  public void levantarCriticaLecturaIndividual_WS(TO_LecturaSuministro tO_LecturaSuministro)
      throws ExceptionAdministrarPadronLecturas, Exception {
    this.administrarPadronLecturasBusinessLocal
        .levantarCriticaLecturaIndividual_WS(tO_LecturaSuministro);
  }

  @Override
  public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(String csvData)
      throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(csvData);
  }

  @Override
  public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(
      String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito,
      String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros)
      throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .registrarActualizarPadronSuministrosTomaLectura(registrarActualizar, idPadron, idProvincia,
            idDistrito, idPersonaAsignada, nombrePadron, jsonArraySuministros);
  }

  @Override
  public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(
      Long idPadron) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.buscarPadronSuministrosTomaLectura(idPadron);
  }

  @Override
  public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(
      Integer idProvincia, Integer idDistrito) throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .buscarPadronesSuministrosTomaLectura(idProvincia, idDistrito);
  }

  @Override
  public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(
      Long idPadron) throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .buscarPadronDetallesSuministrosTomaLectura(idPadron);
  }

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(
      String idPersona) throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .buscarPadronDetalleAsignadoSuministrosTomaLectura(idPersona);
  }

  public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(
      String idPersona) throws Exception {
    return this.administrarPadronLecturasBusinessLocal
        .buscarSuministrosAsignadosTomaLectura(idPersona);
  }

  public SesScheduledTask searchTaskByStatuses(String fileName, String... statuses) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.searchTaskByStatuses(fileName, statuses);
  }
  
  public SesScheduledTask searchTaskByName(String fileName) throws Exception {
    return this.administrarPadronLecturasBusinessLocal.searchTaskByName(fileName);
  }
  
  public void persistScheduledTask(SesScheduledTask o) throws Exception {
    this.administrarPadronLecturasBusinessLocal.persistScheduledTask(o);
  }
  
  public Integer mergeScheduledTask(SesScheduledTask o) {
    return this.administrarPadronLecturasBusinessLocal.mergeScheduledTask(o);
  }
  
  public SesScheduledTask getFirstEnqueueTask() {
    return this.administrarPadronLecturasBusinessLocal.getFirstEnqueueTask();
  }
}
