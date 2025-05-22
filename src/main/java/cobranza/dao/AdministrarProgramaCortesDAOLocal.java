/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.dao;

import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import java.util.List;
import org.hibernate.Session;
import pojo.ProgramaCorteDetalle;
import pojo.TableBeanBinding_PrevioProgramaCortes;

/**
 *
 * @author jacosta
 */
public interface AdministrarProgramaCortesDAOLocal {
    
    public String generarProgramaCortesByStoredProcedure(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector,int num_zona,String dniUsuario, String cadenaIdZonas, String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses) throws Exception;
    
    public String generarProgramaCortesSimpleByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector,String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes, boolean soloSuministrosConConvenio) throws Exception;
    
    public TbProgramaCorte buscarProgramaCortes(Session s,long numPrograma) throws Exception;
    
    public TbProgramaLevantamiento buscarProgramaLevantamientos(Session s,long numPrograma) throws Exception;
    
    public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(Session s,long numSuministro) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception;
    
    public String generarProgramaCortesDrasticoByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;
    
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception;
    
    public String generarProgramaCortesDesagueByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception;
   
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento, int cantidadLevantamientos) throws Exception;
    
    public String generarProgramaLevantamientoAguaByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception;
    //Actualizacion de programa de cortes manual
    public String generarProgramaCortesAguaManualByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar, String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception;
    //para levantamiento manual
    public String generarProgramaLevantamientoManualByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServiceCortar) throws Exception;
    
    public String generarCargaTrabajoOperadorManual(Session s, int anio, int mes, String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador, String idUsuarioGeneracion, String cadenaSuministros) throws Exception;
}
