/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPozo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author pjatoche
 */
public class TbPozoFacade extends AbstractFacade<TbPozo> implements TbPozoFacadeLocal {

    public TbPozoFacade() {
        super(TbPozo.class);
    }

    @Override
    public List<TbPozo> buscarPorLocalidadHabilitados(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbPozo> lista = null;
        List list = s.createCriteria(TbPozo.class).add(Expression.eq("idProvincia", idProvincia)).add(Expression.eq("idDistrito", idDistrito)).add(Expression.eq("habilitado", true)).list();
        if (list != null) {
            lista = list;
        }
        return lista;
    }
}
