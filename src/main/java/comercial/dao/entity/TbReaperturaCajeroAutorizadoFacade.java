package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacos
 */
@Repository
public class TbReaperturaCajeroAutorizadoFacade extends AbstractFacade<TbReaperturaCajeroAutorizado> implements TbReaperturaCajeroAutorizadoFacadeLocal {
    public TbReaperturaCajeroAutorizadoFacade() {
        super(TbReaperturaCajeroAutorizado.class);
    }
    
    @Override
    public TbReaperturaCajeroAutorizado buscarTbReaperturaCajeroAutorizadoPendiente(Session s, String dniRecaudador) throws RuntimeException {
    	
    	String hql = """
			FROM TbReaperturaCajeroAutorizado as t
			WHERE t.dniRecaudador = :dniRecaudador
		""";
    	
        TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = (TbReaperturaCajeroAutorizado) s.createQuery(hql, TbReaperturaCajeroAutorizado.class)
			.setParameter("dniRecaudador", dniRecaudador)
			.setParameter("flagPendiente", true)
			.setMaxResults(1)
			.uniqueResult();
        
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
                    s.merge(tbRecaudacionDiaria);
                    s.flush();
                }

            }
            s.remove(tbCierreCajero);
            s.flush();
            if (tbReaperturaCajeroAutorizado != null) {
                tbReaperturaCajeroAutorizado.setFlagPendiente(false);
                tbReaperturaCajeroAutorizado.setFechaUsoReaperturaCaja(tbCierreCajero.getFechaProceso());
                s.merge(tbReaperturaCajeroAutorizado);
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
