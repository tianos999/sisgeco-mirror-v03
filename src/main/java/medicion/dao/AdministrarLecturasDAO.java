/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbPeriodoPK;
import comercial.helper.Sesion;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.EstadoLectura;
import pojo.TableBeanBinding_SecuenciaLectura;
import pojo.TableBeanBinding_SuministroNoHanSubidoLectura;
import to.TO_HistoricoLecturasSuministro;

/**
 *
 * @author kelly
 */
public class AdministrarLecturasDAO implements AdministrarLecturasDAOLocal {

    private static Logger verlog = LoggerFactory.getLogger(AdministrarLecturasDAO.class);

    @Override
    public List<TbHistoricoLecturas> buscarHistoricoLectPorPeriodo(Session s, int anio, int mes) throws RuntimeException {
        List<TbHistoricoLecturas> tbHistoricoLecturas = null;
        tbHistoricoLecturas = s.createCriteria(TbHistoricoLecturas.class).setFetchMode("tbSuministro", FetchMode.JOIN).
                add(Expression.eq("tbPeriodo.tbPeriodoPK", new TbPeriodoPK(anio, mes))).list();
        return tbHistoricoLecturas;
    }

    @Override
    public List<TbHistoricoLecturas> buscarHistoricoLectPorRangoPeriodo(Session s, int anioInicial, int mesInicial, int anioFinal, int mesFinal) throws RuntimeException {
        List<TbHistoricoLecturas> tbHistoricoLecturas = null;

        Criteria criteria = s.createCriteria(TbHistoricoLecturas.class).setFetchMode("tbSuministro", FetchMode.JOIN);
        String sql = criteria.getAlias() + "_.id_periodo_anio*100 +" + criteria.getAlias() + "_.id_periodo_mes between " + (anioInicial * 100 + mesInicial) + " and " + (anioFinal * 100 + mesFinal);
        tbHistoricoLecturas = criteria.add(Expression.sqlRestriction(sql)).list();

        return tbHistoricoLecturas;
    }

    @Override
    public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectPorProvDist(Session s, int provincia, int distrito, int ciclo, int anioI, int mesI) throws RuntimeException {
        List<TO_HistoricoLecturasSuministro> tbHistoricoLecturas = null;

        tbHistoricoLecturas = s.createSQLQuery("select * from sp_me_buscar_historico_lecturas_por_provincia_distrito_ciclo(?,?,?,?,?)").setInteger(0, provincia).setInteger(1, distrito).setInteger(2, ciclo).setInteger(3, anioI).setInteger(4, mesI).setResultTransformer(Transformers.aliasToBean(TO_HistoricoLecturasSuministro.class)).list();
//                    s.createCriteria(TbHistoricoLecturas.class).createAlias("tbSuministro", "sumi").setFetchMode("sumi", FetchMode.JOIN).
//                    add(Expression.eq("sumi.idProvincia", provincia)).add(Expression.eq("sumi.idDistrito", distrito)).
//                    add(Expression.eq("sumi.tbCiclo.tbCicloPK.idCiclo", ciclo)).list();

        return tbHistoricoLecturas;
    }

    @Override
    public List<EstadoLectura> buscarHistoricoLectPorPeriodoRuta(Session s, int anio, int mes, int ruta, int provincia, int distrito, int ciclo) throws RuntimeException {
        List<EstadoLectura> estadoLecturas = null;
        estadoLecturas = s.createSQLQuery("select * from sp_me_estado_lecturas(?,?,?,?,?,?)")
                .setInteger(0, anio)
                .setInteger(1, mes)
                .setInteger(2, ruta)
                .setInteger(3, provincia)
                .setInteger(4, distrito)
                .setInteger(5, ciclo)
                .setResultTransformer(Transformers.aliasToBean(EstadoLectura.class))
                .list();
        return estadoLecturas;
    }

    @Override
    public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(Session s, int numCorrRuta) {
        List<TableBeanBinding_SecuenciaLectura> lista = null;
        Query consulta = s.getNamedQuery("TableBeanBinding_SecuenciaLectura.getListaSecuenciaLectura").setInteger(0, numCorrRuta);
        lista = consulta.list();
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception{
        List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
        lista = s.getNamedQuery("TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLectura")
                    .setInteger(0, v_periodo_anio)
                    .setInteger(1, v_periodo_mes)
                    .setInteger(2, v_provincia)
                    .setInteger(3, v_distrito)
                    .setInteger(4, v_ciclo)
                    .list();
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector) throws Exception{
        List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
        lista = s.getNamedQuery("TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLecturaBySector")
                    .setInteger(0, v_periodo_anio)
                    .setInteger(1, v_periodo_mes)
                    .setInteger(2, v_provincia)
                    .setInteger(3, v_distrito)
                    .setInteger(4, v_ciclo)
                    .setInteger(5, v_idSector)
                    .list();
        return lista;
    }
    
    public Boolean verificarHayCriticasSinLevantar(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception {
       Boolean hayCriticasSinLevantar = Boolean.FALSE;
       hayCriticasSinLevantar = Boolean.parseBoolean(s.createSQLQuery("select * from f_hay_criticas_sin_levantar_provincia_distrito_ciclo_periodo(?,?,?,?,?);")
                            .setInteger(0, v_periodo_anio)
                            .setInteger(1, v_periodo_mes)
                            .setInteger(2, v_provincia)
                            .setInteger(3, v_distrito)
                            .setInteger(4, v_ciclo)
                            .uniqueResult()
                            .toString());
        return hayCriticasSinLevantar;
    }
   
    @Override
    public Boolean verificarHayCriticasSinLevantarCicloSector(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
        Boolean hayCriticasSinLevantar = Boolean.FALSE;
        hayCriticasSinLevantar = Boolean.parseBoolean(s.createSQLQuery("select * from f_hay_criticas_sin_levantar_provincia_distrito_ciclo_sector(?,?,?,?,?,?);")
                .setInteger(0, idPeriodoAnio)
                .setInteger(1, idPeriodoMes)
                .setInteger(2, idProvincia)
                .setInteger(3, idDistrito)
                .setInteger(4, idCiclo)
                .setInteger(5, idSector)
                .uniqueResult()
                .toString());
        return hayCriticasSinLevantar;
    }
    
    @Override
    public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
        Boolean hayAtipicosRegistrados = Boolean.FALSE;
        hayAtipicosRegistrados = Boolean.parseBoolean(s.createSQLQuery("select * from f_hay_atipicos_registrados_provincia_distrito_ciclo_sector(?,?,?,?,?,?);")
                .setInteger(0, idPeriodoAnio)
                .setInteger(1, idPeriodoMes)
                .setInteger(2, idProvincia)
                .setInteger(3, idDistrito)
                .setInteger(4, idCiclo)
                .setInteger(5, idSector)
                .uniqueResult()
                .toString());
        return hayAtipicosRegistrados;
    }
    
    @Override
    public Integer guardarListaConsumosAtipicos(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector, String idUsuario) throws Exception {
        Integer cantidadGuardados = 0;
        cantidadGuardados = Integer.parseInt(s.createSQLQuery("select * from sp_guardar_lista_atipicos_despues_levantamiento_criticas(?,?,?,?,?,?,?);")
                .setInteger(0, idPeriodoAnio)
                .setInteger(1, idPeriodoMes)
                .setInteger(2, idProvincia)
                .setInteger(3, idDistrito)
                .setInteger(4, idCiclo)
                .setInteger(5, idSector)
                .setString(6, idUsuario)
                .uniqueResult()
                .toString());
        return cantidadGuardados;
    }
    
}
