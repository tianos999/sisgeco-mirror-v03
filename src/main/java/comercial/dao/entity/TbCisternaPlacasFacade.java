/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCisternaPlacas;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pjatoche
 */
public class TbCisternaPlacasFacade extends AbstractFacade<TbCisternaPlacas> implements TbCisternaPlacasFacadeLocal {
    
    public TbCisternaPlacasFacade() {
        super(TbCisternaPlacas.class);
    }
    
    @Override
    public TbCisternaPlacas buscarPorPlaca(Session s, String placa){
        return (TbCisternaPlacas)s.createCriteria(TbCisternaPlacas.class).add(Restrictions.eq("numeroPlaca", placa)).uniqueResult();
    }
    
    @Override
    public List<TbCisternaPlacas> findAll(Session s){
        return s.createCriteria(TbCisternaPlacas.class).addOrder(Order.asc("numeroPlaca")).list();
    }
    
    @Override
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(Session s, String idMedioDespachoT){
        return s.createCriteria(TbCisternaPlacas.class).add(Restrictions.eq("idTipoMedioDespachoT", idMedioDespachoT))
                .addOrder(Order.asc("idCorrCisternaPlaca")).list();
    }
}
