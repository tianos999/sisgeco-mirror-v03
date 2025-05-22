/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;

/**
 *
 * @author jacos
 */
public class TbReaperturaCajeroAutorizadoFacade extends AbstractFacade<TbReaperturaCajeroAutorizado> implements TbReaperturaCajeroAutorizadoFacadeLocal {
    public TbReaperturaCajeroAutorizadoFacade() {
        super(TbReaperturaCajeroAutorizado.class);
    }
    
    @Override
    public TbReaperturaCajeroAutorizado buscarTbReaperturaCajeroAutorizadoPendiente(Session s, String dniRecaudador) throws RuntimeException {
        TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = (TbReaperturaCajeroAutorizado) s.createCriteria(TbReaperturaCajeroAutorizado.class).
                add(Expression.eq("dniRecaudador", dniRecaudador)).
                add(Expression.eq("flagPendiente", true)).
                setMaxResults(1).uniqueResult();
        return tbReaperturaCajeroAutorizado;
    }
    
    @Override
    public void reaperturarCajaARecaudador(Session s, TbCierreCajero tbCierreCajero, List<TbRecaudacionDiaria> lista, TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado) throws RuntimeException {
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
                if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                    tbRecaudacionDiaria.setTbCierreCajero(null);
                    s.update(tbRecaudacionDiaria);
                    s.flush();
                }

            }
            s.delete(tbCierreCajero);
            s.flush();
            if (tbReaperturaCajeroAutorizado != null) {
                tbReaperturaCajeroAutorizado.setFlagPendiente(false);
                tbReaperturaCajeroAutorizado.setFechaUsoReaperturaCaja(tbCierreCajero.getFechaProceso());
                s.update(tbReaperturaCajeroAutorizado);
                s.flush();
            }
            tx.commit();
        } catch (HibernateException he) {
            verlog.warn("AbstractFacade-------->" + he.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw he;
        }
    }
}
