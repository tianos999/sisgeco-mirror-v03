/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadPuntos;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author cmop
 */
public class TbControlCalidadPuntosFacade extends AbstractFacade<TbControlCalidadPuntos> implements TbControlCalidadPuntosFacadeLocal {

    public TbControlCalidadPuntosFacade() {
        super(TbControlCalidadPuntos.class);
    }

    @Override
    public List<TbControlCalidadPuntos> listarTodosTbControlCalidadPuntosFacade(Session s){
       List<TbControlCalidadPuntos> lista;
        lista = s.createCriteria(TbControlCalidadPuntos.class)
                .add(Restrictions.not(Restrictions.ilike("idCodigoPunto", "RDN%")))
                .addOrder(Order.asc("idCodigoPunto")).list();
        return lista;  
    }
    
}
