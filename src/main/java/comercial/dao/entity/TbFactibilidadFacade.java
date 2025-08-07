package comercial.dao.entity;

import comercial.entity.TbFactibilidad;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Repository
public class TbFactibilidadFacade extends AbstractFacade<TbFactibilidad> implements TbFactibilidadFacadeLocal {

    public TbFactibilidadFacade() {
        super(TbFactibilidad.class);
    }

    @Override
    public TbFactibilidad buscarFactiblidad(Session s, long num_solicitud) throws RuntimeException{
        TbFactibilidad factibilidad = null;
        List<TbFactibilidad> lista = null;
        
        String hql = """
                from TbFactibilidad as o 
                where o.tbSolicitudServicio.numSolicitud = :num_solicitud 
                and o.flagAnulada = false""";
        
        Query q = s.createQuery(hql, TbFactibilidad.class)
            .setParameter("num_solicitud", num_solicitud);
        
        lista = q.list();
        
        if (lista.size() > 0) {
            factibilidad = lista.get(0);
        }

        return factibilidad;
    }

	@Override
	public List<TbFactibilidad> findRange(int[] range) {
		return null;
	}
}
