/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajeroAutorizado;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbCierreCajeroAutorizadoFacade extends AbstractFacade<TbCierreCajeroAutorizado> implements TbCierreCajeroAutorizadoFacadeLocal {

    public TbCierreCajeroAutorizadoFacade() {
        super(TbCierreCajeroAutorizado.class);
    }

    @Override
    public TbCierreCajeroAutorizado buscarRecaudadorPendiente(Session s, String dniRecaudador) throws RuntimeException {
        
    	String hql = """
			FROM TbCierreCajeroAutorizado tcca
			WHERE tcca.idUsuarioRegistro = :dniRecaudador
			AND tcca.flagPendiente = :flagPendiente
			ORDER BY tcca.fechaRegistro DESC""";
    	
    	//DEBE VERIFICARSE LA AUTORIZACION DE CIERRE PARA QUE OFICINA FUE AUTORIZADA.
        TbCierreCajeroAutorizado tbCierreCajeroAutorizado = (TbCierreCajeroAutorizado) s.createQuery(hql, TbCierreCajeroAutorizado.class)
			.setParameter("dniRecaudador", dniRecaudador)
			.setParameter("flagPendiente", true)
			.setMaxResults(1)
			.uniqueResult();
        
        return tbCierreCajeroAutorizado;
    }
}
