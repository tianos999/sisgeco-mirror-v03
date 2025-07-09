/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
		// TODO Auto-generated method stub
		return null;
	}
    
}
