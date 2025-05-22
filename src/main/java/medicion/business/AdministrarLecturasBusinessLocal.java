/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.business;

import comercial.entity.TbPeriodoPK;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pojo.TableBeanBinding_SecuenciaLectura;
import pojo.TableBeanBinding_SuministroNoHanSubidoLectura;
import pojo.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;
import pojo.me_TableBeanBinding_DataPadronLecturasWS;
import to.TO_HistoricoLecturasSuministro;

/**
 *
 * @author kelly
 */
public interface AdministrarLecturasBusinessLocal {

    public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectSuministro(Integer provincia, Integer distrito, Integer ciclo,  Integer anioI, Integer mesI, Integer anioF, Integer mesF, int opcion) throws Exception;

    public Map<Integer, String> cerrarRutasLectura(int idProvincia, int idDistrito,HashMap<Integer, Integer> rutas, TbPeriodoPK tbPeriodoPK)throws ExceptionComercial,Exception ;

    public Map<Integer, String> cerrarCiclosMedicion(int idProvincia, int idDistrito, ArrayList<Integer> ciclos, TbPeriodoPK tbPeriodoPK)throws ExceptionComercial,Exception ;

    public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(int numCorrRuta);
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantar(int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public List<me_TableBeanBinding_DataPadronLecturasWS> obtenerDataPadronLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantarCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public Integer guardarListaConsumosAtipicos(int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar obtenerDataLecturaAnteriorParaCriticar(int anio, int mes, Long numInscripcion) throws Exception;
    
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministrosParaSubirLecturasWS(int anio, int mes, int idProvincia, int idDistrito, int idCiclo, int numRuta) throws Exception;
    
    public me_TableBeanBinding_DataPadronLecturasWS obtenerInfoSuministroParaSubirLecturaWS(Long numSuministro, int anio, int mes) throws Exception;
}
