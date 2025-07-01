package analisisconsumos.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionException;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;


@Repository
public class PaginacionDAO implements PaginacionDAOLocal {

	@Override
	public List<?> getConsulta(Session s, String consulta, int pag_actual, int pag_tamanio) {
		List<?> lista;

		NativeQuery<Object[]> q = s.createNativeQuery(consulta, Object[].class);

		lista = q.setFirstResult(pag_actual * pag_tamanio).setMaxResults(pag_tamanio).getResultList();

		try {
			s.close();
		} catch (SessionException ignored) {
		}

		return lista;
	}

	@Override
	public List<?> getConsulta(Session s, String consulta) {
		List<?> dat = null;
		try {
			// Usar createQuery para HQL
			Query<Object> query = s.createQuery(consulta, Object.class);
			dat = query.getResultList();
			try {
				s.close();
			} catch (SessionException ignored) {
			}
		} catch (Exception ignored) {
		}
		return dat;
	}
}
