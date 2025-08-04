package cobranza.facade;

import cobranza.bussiness.AdministrarProgramaCortesBusinessLocal;
import comercial.entity.TbCargaTrabajo;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbProcesoJudicial;
import comercial.entity.TbProcesoJudicialSeguimiento;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.entity.TbReciboFacturacion;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.ProgramaCorteDetalle;
import pojo.SuministrosAptosCargaTrabajoOperadorArchivo;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosCargaTrabajoOperadorRechazo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.entity.TableBeanBinding_PrevioProgramaCortes;
import pojo.entity.cob_TableBeanBinding_ConsultarProcesoJudicial;
import pojo.entity.cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial;
import pojo.entity.cob_TableBeanBinding_ConsultarRecibosProcesoJudicial;
import pojo.entity.me_TableBeanBinding_Previo_Reaperturas;
import to.TO_SuministroActivarDesactivarFacturacion;
import to.TO_SuministroCortarActivarTomaLectura;

@Service
public class AdministrarProgramaCortesFacade implements AdministrarProgramaCortesFacadeLocal {

  private final AdministrarProgramaCortesBusinessLocal administrarProgramaCortesBusinessLocal;

  @Autowired
  public AdministrarProgramaCortesFacade(
      AdministrarProgramaCortesBusinessLocal administrarProgramaCortesBusinessLocal) {
    this.administrarProgramaCortesBusinessLocal = administrarProgramaCortesBusinessLocal;
  }

  @Override
  public String generarProgramaCortesByStoredProcedure(int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo, int id_sector, int num_zona, String dniUsuario,
      String cadenaIdZonas, String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda,
      Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses)
      throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaCortesByStoredProcedure(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, num_zona, dniUsuario, cadenaIdZonas,
        cadenaIdCategorias, canCortes, flagPorRangoDeuda, rangoInferior, rangoSuperior,
        opcionNumMeses, numMeses);
  }

  @Override
  public String generarProgramaCortesSimpleByStoredProcedureNeo(int anio, int mes, int id_provincia,
      int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaCortesSimpleByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT);
  }

  @Override
  public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(int anio,
      int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, String cadenaIdZonas,
      String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior,
      Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes,
      boolean soloSuministrosConConvenio) throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerPrevioProgramaCortesSimple(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias,
        flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes,
        soloSuministrosConConvenio);
  }

  @Override
  public TbProgramaCorte buscarProgramaCortes(long numPrograma) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscarProgramaCortes(numPrograma);
  }

  @Override
  public TbProgramaLevantamiento buscarProgramaLevantamientos(long numPrograma) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscarProgramaLevantamientos(numPrograma);
  }

  @Override
  public boolean existeProgramaCortes(long numPrograma, int idProvincia, int idDistrito,
      int idCiclo) throws ExceptionComercial, Exception {
    return administrarProgramaCortesBusinessLocal.existeProgramaCortes(numPrograma, idProvincia,
        idDistrito, idCiclo);
  }

  @Override
  public long hayReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo,
      boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception {
    return administrarProgramaCortesBusinessLocal.hayReaperturasPendientes(idProvincia, idDistrito,
        idCiclo, flag_inserta_accion, dniUsuario);
  }

  @Override
  public List<me_TableBeanBinding_Previo_Reaperturas> ObtenerPrevioReaperturasPendientes(
      int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario)
      throws ExceptionComercial, Exception {
    return administrarProgramaCortesBusinessLocal.ObtenerPrevioReaperturasPendientes(idProvincia,
        idDistrito, idCiclo, flag_inserta_accion, dniUsuario);
  }

  @Override
  public TbCategoriaTasasConvenio buscarCategoriaTasasConvenio(Long id_categoria,
      String id_tipo_convenio) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscarCategoriaTasasConvenio(id_categoria,
        id_tipo_convenio);
  }

  @Override
  public void guardarCategoriaTasasConvenio(TbCategoriaTasasConvenio categoriaTasasConvenio)
      throws Exception {
    administrarProgramaCortesBusinessLocal.guardarCategoriaTasasConvenio(categoriaTasasConvenio);
  }

  @Override
  public List<cob_TableBeanBinding_ConsultarProcesoJudicial> buscar_ProcesosJudiciales(
      Long num_inscripcion) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscar_ProcesosJudiciales(num_inscripcion);

  }

  @Override
  public List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> buscar_recibosProcesosJudiciales(
      Long num_inscripcion) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscar_recibosProcesosJudiciales(num_inscripcion);
  }

  @Override
  public List<TbProcesoJudicialSeguimiento> buscar_seguimientoProcesosJudiciales(Long num_proceso)
      throws Exception {
    return administrarProgramaCortesBusinessLocal.buscar_seguimientoProcesosJudiciales(num_proceso);

  }

  @Override
  public TbProcesoJudicial buscar_ProcesoJudicial(Long idProcesoJudicial) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscar_ProcesoJudicial(idProcesoJudicial);
  }

  @Override
  public void actualizarEstadoProcesoJudicial(TbProcesoJudicial procesoJudicial,
      TbProcesoJudicialSeguimiento seguimiento) throws Exception {
    administrarProgramaCortesBusinessLocal.actualizarEstadoProcesoJudicial(procesoJudicial,
        seguimiento);

  }

  @Override
  public void guardarProcesoJudicial(TbProcesoJudicial procesoJudicial,
      TbProcesoJudicialSeguimiento seguimiento, List<TbReciboFacturacion> lista_recibos)
      throws Exception {
    administrarProgramaCortesBusinessLocal.guardarProcesoJudicial(procesoJudicial, seguimiento,
        lista_recibos);
  }

  @Override
  public List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> consultarRecibosRelacionadosProcesoJudicial(
      Long num_proceso) throws Exception {
    return administrarProgramaCortesBusinessLocal.consultarRecibosRelacionadosProcesoJudicial(
        num_proceso);
  }

  @Override
  public TO_SuministroActivarDesactivarFacturacion buscarSuministroNumInscripcionActivarDesactivarFacturacion(
      Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
    return administrarProgramaCortesBusinessLocal.buscarSuministroNumInscripcionActivarDesactivarFacturacion(
        numInscripcion);
  }

  @Override
  public TO_SuministroCortarActivarTomaLectura buscarSuministroNumInscripcionCortarActivarTomaLectura(
      Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
    return administrarProgramaCortesBusinessLocal.buscarSuministroNumInscripcionCortarActivarTomaLectura(
        numInscripcion);
  }

  @Override
  public boolean modificaSuministroFlagTomaLectura(Long numInscripcion, boolean flagTomaLectura,
      String motivo) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
    return administrarProgramaCortesBusinessLocal.modificaSuministroFlagTomaLectura(numInscripcion,
        flagTomaLectura, motivo);
  }

  @Override
  public boolean modificaSuministroFlagFacturacion(Long numInscripcion,
      boolean flagFacturacionActual, String observaciones)
      throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
    return administrarProgramaCortesBusinessLocal.modificaSuministroFlagFacturacion(numInscripcion,
        flagFacturacionActual, observaciones);
  }

  @Override
  public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(long numSuministro)
      throws Exception {
    return administrarProgramaCortesBusinessLocal.buscarProgramaCorteDetalleVigenteXSuministro(
        numSuministro);
  }

  @Override
  public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(int anio,
      int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, String cadenaIdZonas,
      String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior,
      Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes)
      throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerPrevioProgramaCortesDrastico(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias,
        flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes);
  }

  @Override
  public String generarProgramaCortesDrasticoByStoredProcedureNeo(int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaCortesDrasticoByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT);
  }

  @Override
  public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(int anio,
      int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, String cadenaIdZonas,
      String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior,
      Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes)
      throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerPrevioProgramaCortesDesague(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias,
        flagPorRangoDeuda, rangoInferior, rangoSuperior, opcionNumMeses, numMeses, cantidadCortes);
  }

  @Override
  public String generarProgramaCortesDesagueByStoredProcedureNeo(int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaCortesDesagueByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT);
  }

  @Override
  public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(
      int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector,
      String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento,
      int cantidadLevantamientos) throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerPrevioProgramaLevantamientoAgua(anio, mes,
        id_provincia, id_distrito, id_ciclo, id_sector, cadenaIdZonas, cadenaIdCategorias,
        opcionCasoLevantamiento, cantidadLevantamientos);
  }

  @Override
  public String generarProgramaLevantamientoAguaByStoredProcedureNeo(int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaLevantamientoAguaByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT, idCasoAplicacionLevantamientoT);
  }

  //Programa cortes manual actualziado
  @Override
  public String generarProgramaCortesAguaManualByStoredProcedureNeo(int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar,
      String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaCortesAguaManualByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT, codTipoAccion, idTipoServiceCortar, idCasoAplicacionCorteT,
        otroCasoCierreSimple);
  }

  //Programa levantamiento manual
  @Override
  public String generarProgramaLevantamientoManualByStoredProcedureNeo(int anio, int mes,
      int id_provincia, int id_distrito, int id_ciclo, String dniUsuario, String cadenaSuministros,
      String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarProgramaLevantamientoManualByStoredProcedureNeo(
        anio, mes, id_provincia, id_distrito, id_ciclo, dniUsuario, cadenaSuministros,
        idTipoServiceT, codTipoAccion, idTipoServiceCortar);
  }

  @Override
  public SuministrosProgramaCortesRechazo obtenerAvanceProgramaCortesRechazados(
      List<Long> suministrosCorrectos) throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerAvanceProgramaCortesRechazados(
        suministrosCorrectos);
  }

  @Override
  public SuministrosAptosProgramaCortesArchivo cargarSuministrosAptosProgramaCortesArchivo(
      List<Long> suministrosCorrectos) {
    return administrarProgramaCortesBusinessLocal.cargarSuministrosAptosProgramaCortesArchivo(
        suministrosCorrectos);
  }

  @Override
  public SuministrosCargaTrabajoOperadorRechazo obtenerAvanceCargaTrabajoOperadorRechazados(
      List<Long> suministrosCorrectos) throws Exception {
    return administrarProgramaCortesBusinessLocal.obtenerAvanceCargaTrabajoOperadorRechazados(
        suministrosCorrectos);
  }

  @Override
  public SuministrosAptosCargaTrabajoOperadorArchivo cargarSuministrosAptosCargaTrabajoOperadorArchivo(
      List<Long> suministrosCorrectos) {
    return administrarProgramaCortesBusinessLocal.cargarSuministrosAptosCargaTrabajoOperadorArchivo(
        suministrosCorrectos);
  }

  @Override
  public String generarCargaTrabajoOperadorManual(int anio, int mes,
      String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador,
      String idUsuarioGeneracion, String cadenaSuministros) throws Exception {
    return administrarProgramaCortesBusinessLocal.generarCargaTrabajoOperadorManual(anio, mes,
        idTipoMotivoCargaTrabajo, dniTrabajador, nombreTrabajador, idUsuarioGeneracion,
        cadenaSuministros);
  }

  @Override
  public TbCargaTrabajo buscarTbCargaTrabajo(Long numCargaTrabajo) throws Exception {
    return administrarProgramaCortesBusinessLocal.buscarTbCargaTrabajo(numCargaTrabajo);
  }
}
