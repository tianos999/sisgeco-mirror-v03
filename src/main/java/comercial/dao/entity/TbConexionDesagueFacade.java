package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbConexionDesague;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbConexionDesagueFacade extends AbstractFacade<TbConexionDesague> implements TbConexionDesagueFacadeLocal {
    
    public TbConexionDesagueFacade() {
        super(TbConexionDesague.class);
    }

	@Override
	public List<TbConexionDesague> findRange(int[] range) {
		return null;
	}
 
}
