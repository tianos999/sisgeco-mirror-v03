package repartorecibos.delegate;

import java.sql.Date;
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
		           String sql = "SELECT * FROM f_obtener_historico_repartorecibos(:anio, :mes, :tipoCliente)";
		           List<Object[]> rows = s.createNativeQuery(sql)
		                   .setParameter("anio", anio)
		                   .setParameter("mes", mes)
		                   .setParameter("tipoCliente", tipoCliente)
		                   .list();
		           lst = rows.stream().map(PadronRepartoRecibosDTO::fromRow).toList();
		} catch (Exception e) {
			throw e;
		} finally {
			Sesion.cerrarSession(s);
		}

		return lst;
	}
	
	
	
	

}
