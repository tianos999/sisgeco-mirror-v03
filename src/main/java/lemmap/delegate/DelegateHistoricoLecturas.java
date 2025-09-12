package lemmap.delegate;

import java.sql.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.springframework.stereotype.Repository;

import comercial.helper.Sesion;
import pojo.PadronLecturasDTO;

@Repository
public class DelegateHistoricoLecturas {

	// @Override -- CHEQUEAR CON ADRIAN - SI DESEA CREAR INTERFACE
	public List<PadronLecturasDTO> obtenerPadronLecturasHistoricoPorPeriodoYGrupo(Integer anio, Integer mes,
			Integer provincia, Integer distrito, Integer ciclo, Integer tipoCliente) throws Exception {

		Session s = null;
		List<PadronLecturasDTO> lst = null;

		try {
			s = Sesion.getSesionComercial();

			String hql = """
				SELECT * 
				FROM f_obtener_historico_lecturas(
				:anio, :mes, :provincia, :distrito, :ciclo,:tipoCliente)""";

			lst = s.createNativeQuery(hql, PadronLecturasDTO.class)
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
	
	// @Override -- CHEQUEAR CON ADRIAN - SI DESEA CREAR INTERFACE
		public int registrarLecturas(Long id, Integer lectura, Date fechaLectura) throws Exception {

			Session s = null;
			int updatedCount = 0;

			try {
				s = Sesion.getSesionComercial();

				String sql = """
					UPDATE HistoricoLecturas HL
					SET HL.lecturaDiametroMayor = :lectura,
					HL.fechaLectura = :fechaLectura
					WHERE HL.numHistoricoLecturas = :id""";

				MutationQuery mutationQuery = s.createMutationQuery(sql)
						.setParameter("id", id, Long.class)
						.setParameter("lectura", lectura, Integer.class)
						.setParameter("fechaLectura", fechaLectura, Date.class);
				
				updatedCount = mutationQuery.executeUpdate();
			} catch (Exception e) {
				throw e;
			} finally {
				Sesion.cerrarSession(s);
			}

			return updatedCount;
		}
}
