/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

import comercial.entity.TbHistoricoLecturas;
import java.util.List;
import org.hibernate.Session;
import pojo.EstadoLectura;
import pojo.TableBeanBinding_SecuenciaLectura;
import pojo.TableBeanBinding_SuministroNoHanSubidoLectura;
import to.TO_HistoricoLecturasSuministro;

/**
 *
 * @author kelly
 */
public interface AdministrarLecturasDAOLocal {

    public List<TbHistoricoLecturas> buscarHistoricoLectPorPeriodo(Session s,int anio, int mes) throws RuntimeException;

    public List<TbHistoricoLecturas> buscarHistoricoLectPorRangoPeriodo(Session s,int anioInicial, int mesInicial, int anioFinal, int mesFinal) throws RuntimeException;

    public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectPorProvDist(Session s,int provincia, int distrito, int ciclo,int anioI, int mesI) throws RuntimeException;

    public List<EstadoLectura> buscarHistoricoLectPorPeriodoRuta(Session s,int anio, int mes, int ruta, int provincia, int distrito, int ciclo) throws RuntimeException;

    public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(Session s, int numCorrRuta);
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantar(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception;
    
    public Boolean verificarHayCriticasSinLevantarCicloSector(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception;
    
    public Integer guardarListaConsumosAtipicos(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector, String idUsuario) throws Exception;
    
}
