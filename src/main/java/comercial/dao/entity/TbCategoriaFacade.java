/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCategoria;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbCategoriaFacade extends AbstractFacade<TbCategoria> implements TbCategoriaFacadeLocal {

    public TbCategoriaFacade() {
        super(TbCategoria.class);
    }

    @Override
    public List<TbCategoria> buscarCategoriaPorAmbito(Session s, int idAmbito) throws RuntimeException {

        List l1 = null;
        Query q = s.createQuery("FROM TbCategoria o WHERE o.tbCategoriaPK.idAmbitoT = ?").setParameter(0, idAmbito);
        l1 = q.list();
        return l1;
    }

    @Override
    public List<TbCategoria> buscarPorCategoriaYAmbito(Session s, int idCategoria, int idAmbito) throws RuntimeException {
        List l1 = null;
        Query q = s.createQuery("FROM TbCategoria o WHERE o.tbCategoriaPK.idCategoriaT= ? and o.tbCategoriaPK.idAmbitoT = ? ").setParameter(0, idCategoria).setParameter(1, idAmbito);
        l1 = q.list();
        return l1;
    }

    @Override
    public boolean buscarCategoriaPorDescripcion(Session s, String descripcion) throws RuntimeException {
        boolean result = false;
        List l1 = null;
        Query q = s.createQuery("FROM TbCategoria o WHERE trim(o.descripcionCategoria) = ?").setParameter(0, descripcion.trim());
        if (q.list().size() > 0) {
            result = true;
        }
        return result;
    }

	@Override
	public List<TbCategoria> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
