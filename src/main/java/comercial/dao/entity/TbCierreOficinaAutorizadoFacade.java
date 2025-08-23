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
    	
    	return s.createQuery(hql, TbCierreOficinaAutorizado.class)
	        .setParameter("idCorrOficinaRecaudacion", idOficina, Long.class)
	        .setParameter("flagPendiente", true, Boolean.class)
	        .setMaxResults(1)
	        .uniqueResult();
    }
}
