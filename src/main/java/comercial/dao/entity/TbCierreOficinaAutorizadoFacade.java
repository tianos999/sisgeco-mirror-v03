/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreOficinaAutorizado;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbCierreOficinaAutorizadoFacade extends AbstractFacade<TbCierreOficinaAutorizado> implements TbCierreOficinaAutorizadoFacadeLocal {
    
    public TbCierreOficinaAutorizadoFacade() {
        super(TbCierreOficinaAutorizado.class);
    }

    @Override
    public TbCierreOficinaAutorizado buscarOficinaPendiente(Session s, long idOficina) {
    	
    	String hql = """
			FROM TbCierreOficinaAutorizado t 
			WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion 
			AND t.flagPendiente = :flagPendiente""";
    	
        TbCierreOficinaAutorizado tbCierreCajeroAutorizado = (TbCierreOficinaAutorizado) s.createQuery(hql, TbCierreOficinaAutorizado.class)
	        .setParameter("idCorrOficinaRecaudacion", idOficina)
	        .setParameter("flagPendiente", true)
	        .setMaxResults(1)
	        .uniqueResult();
                
        return tbCierreCajeroAutorizado;
    }
}
