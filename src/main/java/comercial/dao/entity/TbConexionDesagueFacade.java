/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbConexionDesague;

/**
 *
 * @author USUARIO
 */

public class TbConexionDesagueFacade extends AbstractFacade<TbConexionDesague> implements TbConexionDesagueFacadeLocal {
    
    public TbConexionDesagueFacade() {
        super(TbConexionDesague.class);
    }

	@Override
	public List<TbConexionDesague> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
 
}
