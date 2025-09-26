package rehabilitaciones.delegate;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.springframework.stereotype.Repository;

import comercial.helper.Sesion;
import pojo.PadronCortesDTO;
import pojo.PadronRehabilitacionesDTO;

@Repository
public class DelegateHistoricoRehabilitaciones {	
	
	public List<PadronRehabilitacionesDTO> obtenerPadronRehabilitacionesHistoricoPorPeriodoYGrupo(Integer anio, Integer mes,
			Integer provincia, Integer distrito, Integer ciclo, Integer tipoCliente) throws Exception {
			
	    Session s = null;
	    List<PadronRehabilitacionesDTO> lst = null;
	    try {
	       s = Sesion.getSesionComercial();
	           String sql = "SELECT * FROM f_obtener_historico_rehabilitaciones(:anio, :mes, :tipoCliente)";
	           List<Object[]> rows = s.createNativeQuery(sql)
	                   .setParameter("anio", anio)
	                   .setParameter("mes", mes)
	                   .setParameter("tipoCliente", tipoCliente)
	                   .list();
	           lst = rows.stream().map(PadronRehabilitacionesDTO::fromRow).toList();
		} catch (Exception e) {
			throw e;
		} finally {
			Sesion.cerrarSession(s);
		}

		return lst;
	}
	
	
	
	
	public int registrarRehabilitaciones(Long id, Integer tipoobservacion, String observacion, Integer usuario) throws Exception {
		
		Session s = null;
		int updatedCount = 0;

		try {
			s = Sesion.getSesionComercial();
			
			String sql = """
				UPDATE HistoricoResultados hr
				SET hr.codtipoObservacion = :tipoobservacion,
				hr.observacion =:observacion,
				hr.idusuario =:usuario							
				WHERE hr.accion = :id""";

			MutationQuery mutationQuery = s.createMutationQuery(sql)
					.setParameter("id", id, Long.class)						
					.setParameter("tipobservacion", tipoobservacion, Integer.class)
					.setParameter("observacion", observacion, String.class)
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
