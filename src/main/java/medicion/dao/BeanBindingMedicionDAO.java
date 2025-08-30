package medicion.dao;

import java.util.List;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import pojo.entity.TablaBeanBinding_SeisUltimosConsumos;
import pojo.entity.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.entity.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.entity.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author JACOSTA
 */
@Repository
public class BeanBindingMedicionDAO implements BeanBindingMedicionDAOLocal {

  private static Logger verlog = LoggerFactory.getLogger(BeanBindingMedicionDAO.class);
  
  private Session s;
  @Autowired
  private TbGrupoFacadeLocal tbGrupoFacadeLocal;
  
	@Override
	public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(
			Session s, Integer idProvincia, Integer idDistrito, int id_ciclo) throws Exception {
		List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> lista = null;
		
		try {
			lista = s.createNamedQuery(
				"TableBeanBinding_SuministrosSinMedidoresCateNoDomestica.getSuministroSinMedidorCateNoDomestica",
				TableBeanBinding_SuministrosSinMedidoresCateNoDomestica.class)
		        .setParameter("idProvincia", idProvincia)
				.setParameter("idDistrito", idDistrito)
				.setParameter("id_ciclo", id_ciclo)
				.getResultList();
		} catch (Exception e) {
			throw e;
		} finally {
		}
		
		return lista;
	}

	@Override
	public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(Session s, int idProvincia, int idDistrito)
			throws Exception {
		List<TO_Grupo> lista = null;
		
		try {
			if (idProvincia != 0 && idDistrito != 0) {
				lista = s.createNativeQuery(
						"select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
								+ " from tb_grupo  where id_provincia =" + idProvincia + " and id_distrito ="
								+ idDistrito,
						TO_Grupo.class).getResultList();
			} else if (idProvincia != 0 && idDistrito == 0) {
				lista = s.createNativeQuery(
						"select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
								+ " from tb_grupo where id_provincia =" + idProvincia,
						TO_Grupo.class).getResultList();
			} else {
				lista = s.createNativeQuery(
						"select num_grupo as numgrupo,descripcion_grupo as descripciongrupo,num_grupo_antes as numgrupoantes"
								+ " from tb_grupo ",
						TO_Grupo.class).getResultList();
			}
		} catch (Exception e) {
			throw e;
		} finally {
		}
		
		return lista;
	}

	@Override
	public List<TbRutaLectura> listaRutasLecturas(Session s, int idProvincia, int idDistrito) throws Exception {
		List<TbRutaLectura> lista = null;
		
		try {
		  
		  String hql = """
		    from TbRutaLectura as o 
		    where o.tbDistrito.tbDistritoPK.idProvincia = :idProvincia 
		    and o.tbDistrito.tbDistritoPK.idDistrito = :idDistrito""";
		  
			lista = s.createNativeQuery(hql, TbRutaLectura.class)
			    .setParameter("idProvincia", idProvincia)
			    .setParameter("idDistrito", idDistrito)
			    .getResultList();
		} catch (Exception e) {
			verlog.warn("EXCEPTION", e);
			throw e;
		} finally {
		}
		
		return lista;
	}

	@Override
	public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(Session s, int idProvincia,
			int idDistrito) throws Exception {
		List<me_TableBeanBinding_CicloMedicionAbiertos> lista = null;
		
		try {
			lista = s.createNamedQuery("me_TableBeanBinding_CicloMedicionAbiertos.getDataCicloMed",
					me_TableBeanBinding_CicloMedicionAbiertos.class).getResultList();
		} catch (Exception e) {
			verlog.warn("EXCEPTION", e);
			throw e;
		} finally {
			
		}
		
		return lista;
	}

	@Override
	public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(Session s,
			String fecha, int idProvincia, int idDistrito, int idCiclo, int idSector, int idManzana) throws Exception {
		List<me_TableBeanBinding_notificaciones_consumos_altos> lista = null;
		
		try {
			lista = s
				.createNamedQuery("me_TableBeanBinding_notificaciones_consumos_altos.getnotificaciones_consumos",
						me_TableBeanBinding_notificaciones_consumos_altos.class)
				.setParameter("fecha", fecha)
				.setParameter("idProvincia", idProvincia)
				.setParameter("idDistrito", idDistrito)
				.setParameter("idCiclo", idCiclo)
				.setParameter("idSector", idSector)
				.setParameter("idManzana", idManzana)
				.getResultList();
		} catch (Exception e) {
			verlog.warn(e.toString(), e);
			throw e;
		} finally {
			
		}
		
		return lista;
	}

	@Override
	public TbRutaLectura buscarRutaLectura(Session s, int numCorrelRuta) throws RuntimeException {
		TbRutaLectura rutaLectura = null;
		
		try {
			
			// JAFETH -- SE CAMBIO ESTA CRITERIA, CON UN HQL
			// LO DEJE COMENTADO, HASTA ASEGURARSE QUE FUNCIONE BIEN
			/*
			CriteriaBuilder cb = s.getCriteriaBuilder();
			CriteriaQuery<TbRutaLectura> cq = cb.createQuery(TbRutaLectura.class);
			Root<TbRutaLectura> root = cq.from(TbRutaLectura.class);dddddddddddddd
			// Realizar fetch para las colecciones relacionadas (equivalente a
			// FetchMode.SELECT)
			root.fetch("tbSecuenciaLecturaCollection");
			root.fetch("tbRutaAvanceMedicionCollection");
			cq.select(root).where(cb.equal(root.get("numCorrRutaLectura"), numCorrelRuta));
			rutaLectura = s.createQuery(cq).uniqueResult();
			*/
			
			String hql = """
				from TbRutaLectura 
				where numCorrRutaLectura = :numCorrRutaLectura""";
			
			rutaLectura = s.createQuery(hql, TbRutaLectura.class)
				.setParameter("numCorrRutaLectura", numCorrelRuta, Integer.class)
				.uniqueResult();
		} catch (RuntimeException e) {
			verlog.warn(e.getMessage(), e);
			throw e;
		}
		
		return rutaLectura;
	}

	@Override
	public TbCicloMedicion buscarCicloMedicion(Session s, TbCicloMedicionPK tbCicloMedicionPK) throws RuntimeException {
		TbCicloMedicion tbCicloMedicion = null;
		try {
			CriteriaBuilder cb = s.getCriteriaBuilder();
			CriteriaQuery<TbCicloMedicion> cq = cb.createQuery(TbCicloMedicion.class);
			Root<TbCicloMedicion> root = cq.from(TbCicloMedicion.class);

			// Realiza fetch de las relaciones, equivalente a FetchMode.DEFAULT
			root.fetch("tbCiclo");
			root.fetch("tbPeriodo");

			Predicate predicate = cb.and(
					cb.equal(root.get("tbCicloMedicionPK").get("idProvinciaCiclo"),
							tbCicloMedicionPK.getIdProvinciaCiclo()),
					cb.equal(root.get("tbCicloMedicionPK").get("idDistritoCiclo"),
							tbCicloMedicionPK.getIdDistritoCiclo()),
					cb.equal(root.get("tbCicloMedicionPK").get("idCiclo"), tbCicloMedicionPK.getIdCiclo()),
					cb.equal(root.get("tbCicloMedicionPK").get("idPeriodoAnio"), tbCicloMedicionPK.getIdPeriodoAnio()),
					cb.equal(root.get("tbCicloMedicionPK").get("idPeriodoMes"), tbCicloMedicionPK.getIdPeriodoMes()));

			cq.select(root).where(predicate);

			tbCicloMedicion = s.createQuery(cq).uniqueResult();
		} catch (RuntimeException e) {
			verlog.warn(e.getMessage(), e);
			throw e;
		}
		return tbCicloMedicion;
	}

	@Override
	public Integer cantSecuencia_RutaLectura(Session s, int numCorre_RutLect) throws Exception {
		Integer cant = 0;
		try {
		    
		  String sql = """
		    select count(*) 
		    from tb_secuencia_lectura 
		    where num_corr_ruta_lectura = :numCorre_RutLect""";
		  
			cant = s.createNativeQuery(sql, Integer.class)
			    .setParameter("numCorre_RutLect", numCorre_RutLect)
			    .uniqueResultOptional()
			    .orElse(0);
		} catch (Exception e) {
			verlog.warn("EXCEPTION", e);
			throw e;
		} finally {
		}
		return cant;
	}

	@Override
	public TbSecuenciaLectura buscar_TbSecuenciaLectura(Session s, long num_inscripcion) throws Exception {
		TbSecuenciaLectura secuenciaLectura;
		
		try {
		  String hql = """
		    from TbSecuenciaLectura as o 
		    where o.tbSuministro.numInscripcion = :num_inscripcion
		    and o.habilitada = true""";
		  
			secuenciaLectura = s.createNativeQuery(hql, TbSecuenciaLectura.class)
				.setParameter("num_inscripcion", num_inscripcion)
				.uniqueResultOptional()
				.orElse(null);
		} catch (Exception e) {
			verlog.warn("EXCEPTION", e);
			throw e;
		} finally {
		}
		
		return secuenciaLectura;
	}

	@Override
	public List<TablaBeanBinding_SeisUltimosConsumos> getSeisUltimosConsumos(Session s, long num_inscripcion)
			throws Exception {
		List<TablaBeanBinding_SeisUltimosConsumos> seisUltimosConsumos = null;
		
		try {
			seisUltimosConsumos = s
					.createNamedQuery("TablaBeanBinding_SeisUltimosConsumos.getseisultimosconsumos",
							TablaBeanBinding_SeisUltimosConsumos.class)
					.setParameter("num_inscripcion", num_inscripcion)
					.getResultList();
		} catch (Exception e) {
			verlog.warn("EXCEPTION", e);
			throw e;
		} finally {
		}
		
		return seisUltimosConsumos;
	}

	@Override
	public List<TbGrupo> listarTbGrupos(Session s) throws Exception {
		return this.tbGrupoFacadeLocal.findAll(s);
	}

	public TbGrupoFacadeLocal getTbGrupoFacadeLocal() {
		return tbGrupoFacadeLocal;
	}

	public void setTbGrupoFacadeLocal(TbGrupoFacadeLocal tbGrupoFacadeLocal) {
		this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
	}
}
