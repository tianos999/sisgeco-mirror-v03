/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNota;
import comercial.entity.TbReciboColateral;
import comercial.helper.Parametro;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author USUARIO
 */
public class TbNotaFacade extends AbstractFacade<TbNota> implements TbNotaFacadeLocal {

    public TbNotaFacade() {
        super(TbNota.class);
    }
    
    @Override
    public TbNota findXReciboColateral(Session s, TbReciboColateral tbReciboColateral){
        return (TbNota)s.createCriteria(TbNota.class).add(Restrictions.eq("tbReciboColateral.idCorrReccol", tbReciboColateral.getIdCorrReccol()))
                .uniqueResult();
    }
    
    @Override
    public TbNota buscarNotaPagoXNumInscripcionAndEstado(Session s, Long numInscripcion, Short idEstadoNotaT){
        return (TbNota)s.createCriteria(TbNota.class).add(Restrictions.eq("numInscripcion", numInscripcion))
                .add(Restrictions.eq("idEstadoNotaT", idEstadoNotaT))
                .add(Restrictions.eq("idTipoNota", (short)Parametro.IdTipoNotaT_PAGO.getInt()))
                .addOrder(Order.desc("idCorrTbNota"))
                .uniqueResult();
    }
}
