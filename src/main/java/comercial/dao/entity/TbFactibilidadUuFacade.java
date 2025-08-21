package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbFactibilidadUu;
import jakarta.ejb.Stateless;

/**
 *
 * @author luico
 */
@Stateless
@Repository
public class TbFactibilidadUuFacade extends AbstractFacade<TbFactibilidadUu> implements TbFactibilidadUuFacadeLocal {
   
    public TbFactibilidadUuFacade() {
        super(TbFactibilidadUu.class);
    }

	@Override
	public List<TbFactibilidadUu> findRange(int[] range) {
		return null;
	}
    
}
