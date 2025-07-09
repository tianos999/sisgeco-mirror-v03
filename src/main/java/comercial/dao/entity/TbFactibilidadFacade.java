/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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

        Query q = s.createQuery("from TbFactibilidad as o where o.tbSolicitudServicio.numSolicitud=? and o.flagAnulada = false").setParameter(0, num_solicitud);
        lista = q.list();
        if (lista.size() > 0) {
            factibilidad = lista.get(0);
        }

        return factibilidad;
    }

	@Override
	public List<TbFactibilidad> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
