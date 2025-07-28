/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.dao;

import java.util.List;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbPeriodoPK;
import pojo.EstadoLectura;
import pojo.entity.TableBeanBinding_SecuenciaLectura;
import pojo.entity.TableBeanBinding_SuministroNoHanSubidoLectura;
import to.TO_HistoricoLecturasSuministro;

/**
 *
 * @author kelly
 */
@Repository
public class AdministrarLecturasDAO implements AdministrarLecturasDAOLocal {

	private static Logger verlog = LoggerFactory.getLogger(AdministrarLecturasDAO.class);

	@Override
	public List<TbHistoricoLecturas> buscarHistoricoLectPorPeriodo(Session s, int anio, int mes)
			throws RuntimeException {
		List<TbHistoricoLecturas> tbHistoricoLecturas;
		tbHistoricoLecturas = s.createQuery(
				"SELECT t FROM TbHistoricoLecturas t JOIN FETCH t.tbSuministro WHERE t.tbPeriodo.tbPeriodoPK = :pk",
				TbHistoricoLecturas.class).setParameter("pk", new TbPeriodoPK(anio, mes)).list();
		return tbHistoricoLecturas;
	}

	@Override
	public List<TbHistoricoLecturas> buscarHistoricoLectPorRangoPeriodo(Session s, int anioInicial, int mesInicial,
			int anioFinal, int mesFinal) throws RuntimeException {
		int valorInicial = anioInicial * 100 + mesInicial;
		int valorFinal = anioFinal * 100 + mesFinal;

		List<TbHistoricoLecturas> tbHistoricoLecturas = s
				.createQuery("SELECT t FROM TbHistoricoLecturas t JOIN FETCH t.tbSuministro "
						+ "WHERE (t.tbPeriodo.tbPeriodoPK.idPeriodoAnio * 100 + t.tbPeriodo.tbPeriodoPK.idPeriodoMes) BETWEEN :valorInicial AND :valorFinal",
						TbHistoricoLecturas.class)
				.setParameter("valorInicial", valorInicial).setParameter("valorFinal", valorFinal).list();

		return tbHistoricoLecturas;
	}

	@Override
	public List<TO_HistoricoLecturasSuministro> buscarHistoricoLectPorProvDist(Session s, int provincia, int distrito,
			int ciclo, int anioI, int mesI) throws RuntimeException {
		List<TO_HistoricoLecturasSuministro> tbHistoricoLecturas = null;

		tbHistoricoLecturas = s
				.createNativeQuery(
						"select * from sp_me_buscar_historico_lecturas_por_provincia_distrito_ciclo(?,?,?,?,?)",
						TO_HistoricoLecturasSuministro.class)
				.setParameter(1, provincia).setParameter(2, distrito).setParameter(3, ciclo).setParameter(4, anioI)
				.setParameter(5, mesI).getResultList();
//                    s.createCriteria(TbHistoricoLecturas.class).createAlias("tbSuministro", "sumi").setFetchMode("sumi", FetchMode.JOIN).
//                    add(Expression.eq("sumi.idProvincia", provincia)).add(Expression.eq("sumi.idDistrito", distrito)).
//                    add(Expression.eq("sumi.tbCiclo.tbCicloPK.idCiclo", ciclo)).list();

		return tbHistoricoLecturas;
	}

	@Override
	public List<EstadoLectura> buscarHistoricoLectPorPeriodoRuta(Session s, int anio, int mes, int ruta, int provincia,
			int distrito, int ciclo) throws RuntimeException {
		List<EstadoLectura> estadoLecturas = null;
		estadoLecturas = s.createNativeQuery("select * from sp_me_estado_lecturas(?,?,?,?,?,?)", EstadoLectura.class)
				.setParameter(1, anio).setParameter(2, mes).setParameter(3, ruta).setParameter(4, provincia)
				.setParameter(5, distrito).setParameter(6, ciclo).getResultList();
		return estadoLecturas;
	}

	@Override
	public List<TableBeanBinding_SecuenciaLectura> buscarTBBSecuenciasRutaLectura(Session s, int numCorrRuta) {
		List<TableBeanBinding_SecuenciaLectura> lista = null;
		lista = s.createNamedQuery("TableBeanBinding_SecuenciaLectura.getListaSecuenciaLectura",
				TableBeanBinding_SecuenciaLectura.class).setParameter(1, numCorrRuta).getResultList();
		return lista;
	}

	@Override
	public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLectura(Session s,
			int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo) throws Exception {
		List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
		lista = s
				.createNamedQuery("TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLectura",
						TableBeanBinding_SuministroNoHanSubidoLectura.class)
				.setParameter(1, v_periodo_anio).setParameter(2, v_periodo_mes).setParameter(3, v_provincia)
				.setParameter(4, v_distrito).setParameter(5, v_ciclo).getResultList();
		return lista;
	}

	@Override
	public List<TableBeanBinding_SuministroNoHanSubidoLectura> obtenerSuministroQueNoHanSubidoLecturaBySector(Session s,
			int v_periodo_anio, int v_periodo_mes, int v_provincia, int v_distrito, int v_ciclo, int v_idSector)
			throws Exception {
		List<TableBeanBinding_SuministroNoHanSubidoLectura> lista = null;
		lista = s
				.createNamedQuery(
						"TableBeanBinding_SuministroNoHanSubidoLectura.getSuministroNoHanSubidoLecturaBySector",
						TableBeanBinding_SuministroNoHanSubidoLectura.class)
				.setParameter(1, v_periodo_anio).setParameter(2, v_periodo_mes).setParameter(3, v_provincia)
				.setParameter(4, v_distrito).setParameter(5, v_ciclo).setParameter(6, v_idSector).getResultList();

		return lista;
	}

	public Boolean verificarHayCriticasSinLevantar(Session s, int v_periodo_anio, int v_periodo_mes, int v_provincia,
			int v_distrito, int v_ciclo) throws Exception {
		Boolean hayCriticasSinLevantar = Boolean.FALSE;
		hayCriticasSinLevantar = s
				.createNativeQuery(
						"select * from f_hay_criticas_sin_levantar_provincia_distrito_ciclo_periodo(?,?,?,?,?);",
						Boolean.class)
				.setParameter(1, v_periodo_anio).setParameter(2, v_periodo_mes).setParameter(3, v_provincia)
				.setParameter(4, v_distrito).setParameter(5, v_ciclo).uniqueResultOptional().orElse(null);

		return hayCriticasSinLevantar;
	}

	@Override
	public Boolean verificarHayCriticasSinLevantarCicloSector(Session s, int idPeriodoAnio, int idPeriodoMes,
			int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
		Boolean hayCriticasSinLevantar = Boolean.FALSE;
		hayCriticasSinLevantar = s
				.createNativeQuery(
						"select * from f_hay_criticas_sin_levantar_provincia_distrito_ciclo_sector(?,?,?,?,?,?);",
						Boolean.class)
				.setParameter(1, idPeriodoAnio).setParameter(2, idPeriodoMes).setParameter(3, idProvincia)
				.setParameter(4, idDistrito).setParameter(5, idCiclo).setParameter(6, idSector).uniqueResultOptional()
				.orElse(null);
		return hayCriticasSinLevantar;
	}

	@Override
	public Boolean verificarHayAtipicosRegistradosPeriodoProvDistCicloSector(Session s, int idPeriodoAnio,
			int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, int idSector) throws Exception {
		Boolean hayAtipicosRegistrados = Boolean.FALSE;
		hayAtipicosRegistrados = s
				.createNativeQuery(
						"select * from f_hay_atipicos_registrados_provincia_distrito_ciclo_sector(?,?,?,?,?,?);",
						Boolean.class)
				.setParameter(1, idPeriodoAnio).setParameter(2, idPeriodoMes).setParameter(3, idProvincia)
				.setParameter(4, idDistrito).setParameter(5, idCiclo).setParameter(6, idSector).uniqueResultOptional()
				.orElse(null);
		return hayAtipicosRegistrados;
	}

	@Override
	public Integer guardarListaConsumosAtipicos(Session s, int idPeriodoAnio, int idPeriodoMes, int idProvincia,
			int idDistrito, int idCiclo, int idSector, String idUsuario) throws Exception {
		Integer cantidadGuardados = 0;
		cantidadGuardados = s
				.createNativeQuery(
						"select * from sp_guardar_lista_atipicos_despues_levantamiento_criticas(?,?,?,?,?,?,?);",
						Integer.class)
				.setParameter(1, idPeriodoAnio).setParameter(2, idPeriodoMes).setParameter(3, idProvincia)
				.setParameter(4, idDistrito).setParameter(5, idCiclo).setParameter(6, idSector)
				.setParameter(7, idUsuario).uniqueResultOptional().orElse(null);
		return cantidadGuardados;
	}

}
