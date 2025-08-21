package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbConexionAgua;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbConexionAguaFacade extends AbstractFacade<TbConexionAgua> implements TbConexionAguaFacadeLocal {
    
    public TbConexionAguaFacade() {
        super(TbConexionAgua.class);
    }

	@Override
	public List<TbConexionAgua> findRange(int[] range) {
		return null;
	}

}
