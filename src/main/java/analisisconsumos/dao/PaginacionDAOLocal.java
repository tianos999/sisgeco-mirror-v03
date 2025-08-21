package analisisconsumos.dao;

import org.hibernate.Session;
import java.util.List;

/**
 *
 * @author Vanessa Velarde Silva
 */

public interface PaginacionDAOLocal {

	public List getConsulta(Session s, java.lang.String consulta, int pag_actual, int pag_tamanio);

	public List getConsulta(Session s, java.lang.String consulta);

}