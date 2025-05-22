/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.bussiness;

import comercial.entity.TbCargaTrabajo;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbProcesoJudicial;
import comercial.entity.TbProcesoJudicialSeguimiento;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministro;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import java.util.List;
import org.hibernate.Session;
import pojo.ProgramaCorteDetalle;
import pojo.SuministrosAptosCargaTrabajoOperadorArchivo;
import pojo.SuministrosAptosProgramaCortesArchivo;
import pojo.SuministrosCargaTrabajoOperadorRechazo;
import pojo.SuministrosProgramaCortesRechazo;
import pojo.TableBeanBinding_PrevioProgramaCortes;
import pojo.cob_TableBeanBinding_ConsultarProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial;
import pojo.cob_TableBeanBinding_ConsultarRecibosProcesoJudicial;
import pojo.me_TableBeanBinding_Previo_Reaperturas;
import to.TO_SuministroActivarDesactivarFacturacion;
import to.TO_SuministroCortarActivarTomaLectura;
import to.TO_SuministroHeader;

/**
 *
 * @author jacosta
 */
public interface AdministrarProgramaCortesBusinessLocal {

    public String generarProgramaCortesByStoredProcedure(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int id_sector, int num_zona, String dniUsuario, String cadenaIdZonas, String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses) throws Exception;
    
    public String generarProgramaCortesSimpleByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;

    public TbProgramaCorte buscarProgramaCortes(long numPrograma) throws Exception;
    
    public TbProgramaLevantamiento buscarProgramaLevantamientos(long numPrograma) throws Exception;

    public boolean existeProgramaCortes(long numPrograma, int idProvincia, int idDistrito, int idCiclo) throws ExceptionComercial, Exception;

    public long hayReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception;

    public TbCategoriaTasasConvenio buscarCategoriaTasasConvenio(long idCorrCategoria, String idTipoConvenioT) throws Exception;

    public void guardarCategoriaTasasConvenio(TbCategoriaTasasConvenio categoriaTasasConvenio) throws Exception;

    public List<cob_TableBeanBinding_ConsultarProcesoJudicial> buscar_ProcesosJudiciales(Long num_inscripcion) throws Exception;

    public List<cob_TableBeanBinding_ConsultarRecibosProcesoJudicial> buscar_recibosProcesosJudiciales(Long num_inscripcion) throws Exception;

    public List<TbProcesoJudicialSeguimiento> buscar_seguimientoProcesosJudiciales(Long num_proceso) throws Exception;

    public TbProcesoJudicial buscar_ProcesoJudicial(Long idProcesoJudicial) throws Exception;

    public void actualizarEstadoProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento) throws Exception;

    public void guardarProcesoJudicial(TbProcesoJudicial procesoJudicial, TbProcesoJudicialSeguimiento seguimiento, List<TbReciboFacturacion> lista_recibos) throws Exception;

    public List<cob_TableBeanBinding_ConsultarRecibosDelProcesoJudicial> consultarRecibosRelacionadosProcesoJudicial(Long num_proceso) throws Exception;

    public TO_SuministroActivarDesactivarFacturacion buscarSuministroNumInscripcionActivarDesactivarFacturacion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public TO_SuministroCortarActivarTomaLectura buscarSuministroNumInscripcionCortarActivarTomaLectura(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public boolean modificaSuministroFlagTomaLectura(Long numInscripcion, boolean flagTomaLectura, String motivo) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public boolean modificaSuministroFlagFacturacion(Long numInscripcion, boolean flagFacturacionActual, String observaciones) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;
    
    public List<me_TableBeanBinding_Previo_Reaperturas> ObtenerPrevioReaperturasPendientes(int idProvincia, int idDistrito, int idCiclo, boolean flag_inserta_accion, String dniUsuario) throws ExceptionComercial, Exception;
    
    public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(long numSuministro) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias,  Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes, boolean soloSuministrosConConvenio) throws Exception;
        
    public void registrarComportamientoComercialActivarCortarFacturacion(Session s,TbSuministro tbSuministro,boolean flagFacturacion, String observaciones);
    
    public void activarCortarFacturacionSuministroPadre(Session s, TbSuministro tbSuministro, boolean flagFacturacion)throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception;
    
    public String generarProgramaCortesDrasticoByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception;
    
    public String generarProgramaCortesDesagueByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento, int cantidadLevantamientos) throws Exception;
    
    public String generarProgramaLevantamientoAguaByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception;
    //Programa cortes manual(actualizado)
    public String generarProgramaCortesAguaManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar, String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception;
    //Programa levantamiento manual
    public String generarProgramaLevantamientoManualByStoredProcedureNeo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar) throws Exception;
    
    public SuministrosProgramaCortesRechazo obtenerAvanceProgramaCortesRechazados(List<Long> suministrosCorrectos) throws Exception;
    
    public SuministrosAptosProgramaCortesArchivo cargarSuministrosAptosProgramaCortesArchivo(List<Long> suministrosCorrectos);
    
    public SuministrosCargaTrabajoOperadorRechazo obtenerAvanceCargaTrabajoOperadorRechazados(List<Long> suministrosCorrectos) throws Exception;
    
    public SuministrosAptosCargaTrabajoOperadorArchivo cargarSuministrosAptosCargaTrabajoOperadorArchivo(List<Long> suministrosCorrectos);
    
    public String generarCargaTrabajoOperadorManual(int anio, int mes, String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador, String idUsuarioGeneracion, String cadenaSuministros) throws Exception;
    
    public TbCargaTrabajo buscarTbCargaTrabajo(Long numCargaTrabajo) throws Exception;
}
