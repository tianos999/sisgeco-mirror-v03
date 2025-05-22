/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

/**
 *
 * @author jacosta
 */
public class TbConvenioRecibosFacade extends AbstractFacade<TbConvenioRecibos> implements TbConvenioRecibosFacadeLocal{
    public TbConvenioRecibosFacade(){
        super(TbConvenioRecibos.class);
    }

    @Override
    public List<TbConvenioRecibos> buscarTbConvenioRecibosXIdCorrConvenio(Session s, Long idCorrConvenios) throws RuntimeException {
        List<TbConvenioRecibos> tbConvenioRecibos = null;        
        try {
            //tbNota = (TbNota) s.createCriteria(TbNota.class).setFetchMode("", FetchMode.JOIN).add(Expression.eq("notaSerie", serie)).add(Expression.eq("notaCodigo", codigo)).add(Expression.eq("notaVerificacion", verificacion)).setMaxResults(1).uniqueResult();
            Order order = Order.asc("idCorrConvenioDocumentos");
            tbConvenioRecibos =  s.createCriteria(TbConvenioRecibos.class).add(Expression.eq("tbConvenio.idCorrConvenios", idCorrConvenios)).addOrder(order).list();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
        return tbConvenioRecibos;
    }
}
