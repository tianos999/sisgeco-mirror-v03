/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbValorizacion;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbValorizacionFacade extends AbstractFacade<TbValorizacion> implements TbValorizacionFacadeLocal{
    
    public TbValorizacionFacade(){
        super(TbValorizacion.class);
    }

	@Override
	public List<TbValorizacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
