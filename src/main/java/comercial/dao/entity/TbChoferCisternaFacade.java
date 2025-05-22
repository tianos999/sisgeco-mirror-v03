/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbChoferCisterna;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

public class TbChoferCisternaFacade extends AbstractFacade<TbChoferCisterna> implements TbChoferCisternaFacadeLocal{
    
    public TbChoferCisternaFacade() {
        super(TbChoferCisterna.class);
    }
    
    @Override
    public List<TbChoferCisterna> findAll(Session s){
        return s.createCriteria(TbChoferCisterna.class).addOrder(Order.asc("apellidoPaterno"))
                .addOrder(Order.asc("apellidoMaterno")).addOrder(Order.asc("nombreChofer")).list();
    }
    
}
