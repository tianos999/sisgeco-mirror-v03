/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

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
		// TODO Auto-generated method stub
		return null;
	}

}
