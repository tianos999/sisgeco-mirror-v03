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
		           String sql = "SELECT * FROM f_obtener_historico_cortes(:anio, :mes, :tipoCliente)";
		           List<Object[]> rows = s.createNativeQuery(sql)
		                   .setParameter("anio", anio)
		                   .setParameter("mes", mes)
		                   .setParameter("tipoCliente", tipoCliente)
		                   .list();
		           lst = rows.stream().map(PadronCortesDTO::fromRow).toList();
		    } catch (Exception e) {
		       throw e;
		    } finally {
		       Sesion.cerrarSession(s);
		    }
		    return lst;
		}
		 	
	
	
	public int registrarCortes(Long id, Integer tipoobservacion, Integer observacion, Integer usuario) throws Exception {
		//Date fechaejecucion,
		Session s = null;
		int updatedCount = 0;

		try {
			s = Sesion.getSesionComercial();
				//hr.fechaejecucion = :fechaejecucion,
				
			String sql = """
				UPDATE HistoricoResultados hr
				SET hr.codtipoObservacion = :tipoobservacion,
				hr.observacion =:observacion,
				hr.idusuario =:usuario				
				WHERE hr.accion = :id""";

			MutationQuery mutationQuery = s.createMutationQuery(sql)
				.setParameter("id", id, Long.class)				
				//.setParameter("fechaejecucion", fechaejecucion, Date.class)
				.setParameter("tipoobservacion", tipoobservacion, Integer.class)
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
