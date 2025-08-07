package comercial.dao.entity;

import comercial.entity.TbTipoObservacion;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbTipoObservacionFacade extends AbstractFacade<TbTipoObservacion> implements TbTipoObservacionFacadeLocal {

    public TbTipoObservacionFacade() {
        super(TbTipoObservacion.class);
    }

    @Override
    public List<TbTipoObservacion> buscarObservaciones(Session s, boolean flagImpedimento) throws HibernateException {
        List<TbTipoObservacion> lista = null;
        try {
            Query<TbTipoObservacion> q = s.createQuery("from TbTipoObservacion as o where o.flagImpedimento = :flagImpedimento", TbTipoObservacion.class)
        		.setParameter("flagImpedimento", flagImpedimento);
            lista = q.list();
        } catch (HibernateException he) {
            throw he;
        }
        return lista;
    }

	@Override
	public List<TbTipoObservacion> findRange(int[] range) {
		return null;
	}
}
