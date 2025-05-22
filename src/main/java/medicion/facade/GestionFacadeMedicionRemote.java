/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.facade;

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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.json.JSONArray;
import org.hibernate.HibernateException;
import pojo.DataInformeConsumoAtipico;
import pojo.DataInspeccionConsumoAtipico;
import pojo.DataSuministrosZonaCmr;
import pojo.DatosSuministroAsignarVolumen;
import pojo.LevantaLecturaRechazo;
import pojo.TableBeanBinding_Excel_Suministros;
import pojo.TableBeanBinding_HistoricoLecturasCriticas;
import pojo.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.TableBeanBinding_SecuenciaLectura;
import pojo.TableBeanBinding_SuministroNoHanSubidoLectura;
import pojo.me_TableBeanBindingFileExcelAvanceLecturas;
import pojo.me_TableBeanBinding_ConsultarConsumos;
import pojo.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.me_TableBeanBinding_DataPadronLecturasWS;
import pojo.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.me_TableBeanBinding_PadronLecturas;
import pojo.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.me_TableBeanBinding_Rutas_Lectura;
import pojo.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import to.TO_CategoriasACriticar;
import to.TO_GestionMedicionConsumosTotales;
import to.TO_HistoricoLecturas;
import to.TO_HistoricoLecturasSuministro;
import to.TO_LecturaSuministro;
import to.TO_ObjetoTipo;

/**
 *
 * @author JACOSTA
 */
public interface GestionFacadeMedicionRemote {

    public boolean registrarLecturaIndividual(TbHistoricoLecturas tbHistoricoLecturasT) throws Exception;

    public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(int id_provincia, int id_distrito, int id_ciclo, int id_ruta) throws HibernateException;

    public String generarPadronLecturas(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException;

    public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(int periodoAnio, int periodoMes, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException;

    public TbPeriodo obtenerPeriodoActual() throws Exception;

    public boolean darByCriticadoIndividual(TbHistoricoLecturas tbHistoricoLecturas) throws Exception;

    public List<TbHistoricoLecturas> generarCritica_Ruta(int anio, int mes, int idProvincia, int idDistrito, int idSector, int idCiclo, List<Integer> lista_Rutas, List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones, Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarLecturasConImpedimento, Integer diferenciaConsumo) throws Exception;

    public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaLevantar(Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception;
    
    public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaCorregir(Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception;

    public boolean darByCriticadoMasivo(List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception;

    public void levantarCriticaLecturaIndividual(long numHistoricoLectura, int nuevaLectura, Date fechaNuevaLectura,Integer idImpedimento,Integer idObservacion) throws ExceptionAdministrarPadronLecturas, Exception;
    
    public void corregirLecturaOrigenPadron(long numHistoricoLectura, int nuevaLectura, Date fechaNuevaLectura,Integer idImpedimento,Integer idObservacion) throws ExceptionAdministrarPadronLecturas, Exception;

    public boolean generacionConsumos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes, String usuario_responsable) throws Exception;

    public boolean generacionConsumos_x_Ruta(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes, int id_ruta, String usuario_responsable) throws Exception;

    public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws Exception;

    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Integer numRuta) throws Exception;

    public void updateRutaAvanceMedicion(TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception;

    public String generarPadronLecturasByStoredProcedure(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(int id_provincia, int id_distrito, int id_sector, int id_ciclo, int periodoAnio, int periodoMes, int num_ruta) throws Exception;

    /***Secuenciar suministros**/
    public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia, String obs) throws Exception;

    public TbSecuenciaLectura buscaSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK) throws Exception;

    public boolean editaSecuenciaLectura(TbSecuenciaLectura tbSecuenciaLectura) throws Exception;

    /****Rutas de Lecturas ***/
    public List<TbRutaLectura> buscaRutaLectura(Integer prov, Integer dist) throws Exception;

    public void registrarRutaLectura(TbRutaLectura rutaLectura) throws Exception;

    public void actualizarRutaLectura(TbRutaLectura rutaLectura) throws Exception;

    public LevantaLecturaRechazo obtenerAvanceLecturaRechazados(List<me_TableBeanBindingFileExcelAvanceLecturas> avanceLecturas) throws ExceptionAdministrarPadronLecturas;

    public List<TbRutaLectura> obtenerRutasLectura(Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws Exception;

    public List<TbRutaReparto> obtenerRutasReparto(Integer idProvincia, Integer idDistrito, Integer idSectorComercial) throws Exception;

    public Long getCantidadSuministrosConMedidor(int id_provincia, int id_distrito, int id_ciclo) throws Exception;

//    public TO_CriticasLecturasMasivo procesarCriticasLecturasMasivo() throws Exception;
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Integer idProvincia, Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception;

    public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectSuministro(Integer provincia, Integer distrito, Integer ciclo, Integer anioI, Integer mesI, Integer anioF, Integer mesF, int op) throws Exception;

    public Map<Integer, String> cerrarRutasLectura(int idProvincia, int idDistrito, HashMap<Integer, Integer> rutas, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception;

    public Map<Integer, String> cerrarCiclosMedicion(int idProvincia, int idDistrito, ArrayList<Integer> ciclos, TbPeriodoPK tbPeriodoPK) throws ExceptionComercial, Exception;

    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(int idProvincia, int idDistrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception;

    public TbCicloMedicion buscarTbCicloMedicion(int periodoAnio, int periodoMes, int idProvincia, int idDistrito, int idCiclo) throws Exception;

    public boolean hayCicloMedicionActual(int periodoAnio, int periodoMes, int idProvincia, int idDistrito, int idCiclo) throws Exception;

    public TbPeriodo buscarPeriodo(TbPeriodoPK periodoPK) throws Exception;

    public int buscarCantidadPadronLecturas(int idProvincia, int idDistrito, int periodoAnio, int periodoMes, int idSector, int numRuta, int id_ciclo) throws Exception;

    public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(int id_provincia, int id_distrito, int anio, int mes, int id_sector, int id_ruta, int id_ciclo) throws Exception;

    public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(int anio, int mes, int idProvincia, int idDistrito, int idSector, int idCiclo) throws Exception;

    public boolean guardarTbFileExcelPadronLecturas(TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    public boolean registrarTbFileExcelPadronLecturas(TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Long idArchivo) throws RuntimeException;

    public TbNotificacionInspeccion buscarTbNotificacion(Long num_notificacion) throws Exception;

    public void actualizarTbNotificacionInspeccion(TbNotificacionInspeccion notificacionInspeccion) throws Exception;

    public void cargarAvanceLecturaPorPadron(List<me_TableBeanBindingFileExcelAvanceLecturas> lecturas, TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    public TbHistoricoLecturas buscarHistoricoLecturas(Long idHistorico) throws Exception;

    public List<TbMedicionCodigos> buscarCodigosLectura() throws RuntimeException;

    public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(int anio, int mes, int id_provincia, int id_distrito, int id_ruta, int id_ciclo, int id_sector, int idTipoListaCriticas) throws HibernateException;

    public void actualizarTbCicloMedicion(TbCicloMedicion cicloMedicion) throws Exception;

    public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(int numCorrRuta);

    public Integer obtenerCantidadSuministros_SinSecuenciaLectura(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public Integer obtenerCantidadSuministros_SinSecuenciaReparto(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public String isAbiertoPeriodoActual() throws Exception;

    public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException;

    public boolean verificarAmbitoDistrito(Integer id_provincia, Integer id_distrito) throws Exception;

    public boolean verficarUnicoPeriodoAbierto(Integer id_provincia, Integer id_distrito) throws Exception;

    public List<TO_ObjetoTipo> obtenerRutasLecturaTO(Integer idProvincia, Integer idDistrito, Integer idSectorComercial);

    public List<TO_ObjetoTipo> obtenerRutasRepartoTO(Integer idProvincia, Integer idDistrito, Integer idSectorComercial);
    
    public TbParametrosCriticasDefault buscarParametrosCriticasDefault(TbParametrosCriticasDefaultPK tpcd) throws Exception ;
    
    public boolean actualizarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception ;
    
    public boolean eliminarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception;
    
    public boolean guardarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception;
    
    public List<TbRutaLectura> obtenerRutasLecturaProvinciaDistrito(Integer idProvincia, Integer idDistrito) throws Exception;
    
    public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumen(Long numInscripcion) throws ExceptionComercial, Exception;
    
    public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(Long numInscripcion) throws ExceptionComercial, Exception;
    
    public boolean asignarVolumenSuministro( Long numInscripcion,Integer volumenAsignar,String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado)throws Exception;
    
    public boolean asignarVolumenSuministroFuentePropia(Long numInscripcion, Integer volumenAsignar, String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado) throws Exception;
    
    public String generarVolumenPromedioSuministro(long num_inscripcion, int anio, int mes) throws Exception;
    
    public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(int anio_per, int mes_per, int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException;
    
    public List<TableBeanBinding_HistoricoLecturasCriticas> getHistoricoLecturasCriticas(Long numInscripcion, int idPeriodoAnio,int idPeriodoMes) throws Exception;
    
    public boolean verificarPreConsumosGenerados(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;
    
    public boolean generacionPreConsumosUsuariosConMedicion(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes, String usuario_responsable) throws Exception;
    
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicionNoCerradas(int idProvincia, int idDistrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception;
    
    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Long numInscripcion) throws Exception;
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantar(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantarCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
        
    public List<String> generarArchivoTextoPadronLecturas(int anio, int mes, int idProvincia, int idDistrito, int idCiclo) throws Exception;
    
    public boolean tieneLecturaPorPadronSuministroPeriodo(Long numInscripcion, TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception;
    
    public TbPeriodoPK obtenerUltimoPeriodoMedicionSuministro(Long numSuministro) throws ExceptionComercial;
    
    public void ingresarLecturaSuministro(Long numInscripcion, String idMedidor, int lectura, Date fechaLectura, Integer idImpedimento, Integer idObservacion, TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception;
    
    public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, boolean rutasCerradas) throws HibernateException;
    
    public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception;
    
    public void ingresarLecturaSuministroWS(TO_LecturaSuministro tO_LecturaSuministro) throws ExceptionComercial, Exception;
    
    public DataInformeConsumoAtipico buscarDataInformeConsumoAtipicoOficioIdentificacion(String idTipoInformeT, String idAreaResponsableT, long numInscripcion, int mes, int anio) throws ExceptionComercial, Exception;
    
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoNotificar(String idTipoInformeT, String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio, Parametro idTipoDocumentoNotificarT) throws ExceptionComercial, Exception;
    
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoInspeccion(String idTipoInformeT, String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio) throws ExceptionComercial, Exception;
    
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoDecision(String idTipoInformeT, String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio) throws ExceptionComercial, Exception;
    
    public void guardarIdentificacionInvestConsumoAtipico(DataInformeConsumoAtipico dataInformeConsumoAtipico) throws ExceptionComercial, Exception;
    
    public void guardarInspeccionesConsumoAtipico(DataInspeccionConsumoAtipico dataInspeccionConsumoAtipico) throws ExceptionComercial, Exception;
    
    public void guardarDecisionConsumoAtipico(Long numInscripcion, String idTipoInformeT, String idAreaResponsableT, Integer mes, Integer anio, String idModalidadFacturacion, Integer volumenFacturado, String observaciones, String idTipoDecisionCalculada, Boolean flagTieneDecisionPromedio, String idModalidadFaturacionCalculada, Integer promedioConsumosMostrado, Integer diferenciaLecturasMostrado, Boolean flagModificarModalidad, Boolean flagProcedimientoValido, Boolean flagVerificacionLectura, Boolean flagNotificacionInspeccionInternaExterna, Boolean flagAvisoNotificacionSegundaVisita, Boolean flagActaInspeccionInternaExterna, Boolean flagNotificacionReparacionFugasNoVisibles, Boolean flagActaInspeccionFugasNoVisibles) throws ExceptionComercial, Exception;

    public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;

    public Integer guardarListaConsumosAtipicos(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(int anio, int mes, Long numInscripcion) throws Exception;

    public void registrarPresionContinuidad(TbPresionContinuidad tbPresionContinuidad) throws ExceptionComercial, Exception;
    
    public List<DataSuministrosZonaCmr> buscarDataSuministrosZonaCmr(Integer idProvincia, Integer idDistrito, Integer idTipoZonaCmr) throws ExceptionComercial, Exception;
    
    public TbReciboFacturacion obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(Long numInscripcion, int consumoPromedio) throws Exception;
    
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception;
    
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Long numSuministro, int anio, int mes) throws Exception;
    
    public void levantarCriticaLecturaIndividual_WS(TO_LecturaSuministro tO_LecturaSuministro) throws ExceptionAdministrarPadronLecturas, Exception;
    
    public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(String csvData) throws Exception;
    
    public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception;
    
    public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(Long idPadron) throws Exception;
    
    public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(Integer idProvincia, Integer idDistrito) throws Exception;
    
    public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(Long idPadron) throws Exception;
    
    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(String idPersona) throws Exception;
    
    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(String idPersona) throws Exception;
}
