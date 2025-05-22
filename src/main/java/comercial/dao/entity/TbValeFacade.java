/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCompraVales;
import comercial.entity.TbVale;
import comercial.helper.Parametro;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pjatoche
 */
public class TbValeFacade extends AbstractFacade<TbVale> implements TbValeFacadeLocal {
    
    public TbValeFacade() {
        super(TbVale.class);
    }
    
    @Override
    public List<TbVale> obtenerValesADespachar(Session s,Long idCorrPozo,String dniDespachador)throws HibernateException{
        List<TbVale> listVales=null;
        listVales = s.createCriteria(TbVale.class).add(Restrictions.eq("despachadorDni", dniDespachador)).
                add(Restrictions.eq("tbPozo.idCorrPozo", idCorrPozo)).add(Restrictions.or(Restrictions.isNull("flagLiquidado"),Restrictions.eq("flagLiquidado", false)))
                .addOrder(Order.asc("despachoFecha")).addOrder(Order.asc("despachoHoraInicio")).list();
        return listVales;
    }
    
    @Override
    public Boolean todosValesAguaDespachados(Session s, Long idCorrCompraVale)throws HibernateException{
        List<TbVale> listVales = s.createCriteria(TbVale.class).add(Restrictions.ne("idEstadoValeT", Parametro.idEstadoVale_CANJEADO.getVal())).add(Restrictions.eq("tbCompraVales.idCorrCompraVales", idCorrCompraVale)).list();
        System.out.println("VALES_NO_DESPACHADOS: "  + listVales.size());
        return (listVales.isEmpty());
    }
    
    @Override
    public Long obtenerNumeroSolicitudDesdeVale(Session s, Long idCorrCompraVale)throws HibernateException{
        TbVale tbVale = (TbVale) s.get(TbVale.class, idCorrCompraVale);
        TbCompraVales tbCompraVales = tbVale.getTbCompraVales();
        Long numSolicitud = tbCompraVales.getTbSolicitudServicio().getNumSolicitud();
        return numSolicitud;
    }
}
