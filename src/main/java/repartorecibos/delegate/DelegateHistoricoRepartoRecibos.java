package repartorecibos.delegate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.springframework.stereotype.Repository;

import comercial.helper.Sesion;
import pojo.PadronRepartoRecibosDTO;

@Repository
public class DelegateHistoricoRepartoRecibos {
	
	
	public List<PadronRepartoRecibosDTO> obtenerPadronRepartoRecibosHistoricoPorPeriodoYGrupo(Integer anio, Integer mes,
			Integer provincia, Integer distrito, Integer ciclo, Integer tipoCliente) throws Exception {
			
		Session s = null;
		List<PadronRepartoRecibosDTO> lst = null;

		try {
			s = Sesion.getSesionComercial();

			String hql = """
				SELECT * 
				FROM f_obtener_historico_repartorecibos(
				:anio, :mes, :provincia, :distrito, :ciclo)""";
				//, :tipoCliente
			lst = s.createNativeQuery(hql, PadronRepartoRecibosDTO.class)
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
	
	
	
	

}
