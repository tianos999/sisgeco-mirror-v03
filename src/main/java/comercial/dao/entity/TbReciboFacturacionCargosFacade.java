/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReciboFacturacionCargos;
import exceptions.ExceptionRecaudacion;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author cesar
 */
public class TbReciboFacturacionCargosFacade extends AbstractFacade<TbReciboFacturacionCargos> implements TbReciboFacturacionCargosFacadeLocal {

    public TbReciboFacturacionCargosFacade() {
        super(TbReciboFacturacionCargos.class);
    }
    
    @Override
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(Session s, long idCorrRecfac) throws ExceptionRecaudacion{
        List<TbReciboFacturacionCargos> list= new ArrayList<TbReciboFacturacionCargos>();
        try{
            Order order = Order.asc("tbConceptos.idConcepto");
            list =  s.createCriteria(TbReciboFacturacionCargos.class).setFetchMode("tbConceptos", FetchMode.JOIN).add(Expression.eq("tbReciboFacturacion.idCorrRecfac", idCorrRecfac)).addOrder(order).list();
            
        }catch(HibernateException ex){
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO FACTIRACION CARGOS "+ex.getMessage());
        }
        
        return list;         
    }
    
    
}
