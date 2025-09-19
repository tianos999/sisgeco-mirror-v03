package cortes.delegate;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.springframework.stereotype.Repository;

import comercial.helper.Sesion;
import pojo.PadronCortesDTO;

@Repository
public class DelegateHistoricoCortes {
	
	public List<PadronCortesDTO> obtenerPadronCortesHistoricoPorPeriodoYGrupo(Integer anio, Integer mes,
			Integer provincia, Integer distrito, Integer ciclo, Integer tipoCliente) throws Exception {
			
		Session s = null;
		List<PadronCortesDTO> lst = null;

		try {
			s = Sesion.getSesionComercial();

			String hql = """
				SELECT * 
				FROM f_obtener_historico_cortes(
				:anio, :mes, :provincia, :distrito, :ciclo)""";
				//, :tipoCliente
			lst = s.createNativeQuery(hql, PadronCortesDTO.class)
				.setParameter("anio", anio, Integer.class)
				.setParameter("mes", mes, Integer.class)
				.setParameter("provincia", provincia, Integer.class)
				.setParameter("distrito", distrito, Integer.class)
				.setParameter("ciclo", ciclo, Integer.class)
				.setParameter("tipoCliente", tipoCliente, Integer.class)
				.list();
		} catch (Exception e) {
			throw e;
		} finally {
			Sesion.cerrarSession(s);
		}

		return lst;
	}
	
	
	
	
	public int registrarCortes(Long id, Date fechaejecucion, Integer tipoobservacion, Integer observacion, Integer usuario) throws Exception {

		Session s = null;
		int updatedCount = 0;

		try {
			s = Sesion.getSesionComercial();

			String sql = """
				UPDATE tb_resultados
				SET fecha_ejecucion = :fechaejecucion,
				cod_tipo_Observacion = :tipoobservacion,
				observacion =:observacion,
				id_usuario =:usuario
				WHERE id_accion = :id""";

			MutationQuery mutationQuery = s.createMutationQuery(sql)
				.setParameter("id", id, Long.class)				
				.setParameter("fechejecucion", fechaejecucion, Date.class)
				.setParameter("tipobservacion", tipoobservacion, Integer.class)
				.setParameter("observacion", observacion, Integer.class)
				.setParameter("usuario", usuario, Integer.class);
			
			updatedCount = mutationQuery.executeUpdate();
		} catch (Exception e) {
			throw e;
		} finally {
			Sesion.cerrarSession(s);
		}

		return updatedCount;
	}
	
	
}
