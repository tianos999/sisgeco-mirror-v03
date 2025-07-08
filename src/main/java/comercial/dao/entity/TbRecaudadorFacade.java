package comercial.dao.entity;

import comercial.entity.TbRecaudador;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public class TbRecaudadorFacade extends AbstractFacade<TbRecaudador> implements TbRecaudadorFacadeLocal {

    public TbRecaudadorFacade() {
        super(TbRecaudador.class);
    }

    @Override
    public TbRecaudador buscar(Session s, String dniRecaudador) throws RuntimeException {
        TbRecaudador tbRecaudador = null;
        
        String hql = """
			FROM TbRecaudador tbRecaudador 
			WHERE tbRecaudador.tbRecaudadorPK.dniRecaudador = :tbRecaudadorPK.dniRecaudador
    		""";
        
        Object uniqueResult = s.createQuery(hql, TbRecaudador.class)
    		.setParameter("tbRecaudadorPK.dniRecaudador", dniRecaudador)
    		.uniqueResult();
        
        if (uniqueResult != null) {
            tbRecaudador = (TbRecaudador) uniqueResult;
        }
        
        return tbRecaudador;
    }
}
