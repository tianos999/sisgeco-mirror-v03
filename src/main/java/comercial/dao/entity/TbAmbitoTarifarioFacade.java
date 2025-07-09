/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbAmbitoTarifario;

/**
 *
 * @author USUARIO
 */
public class TbAmbitoTarifarioFacade extends AbstractFacade<TbAmbitoTarifario> implements TbAmbitoTarifarioFacadeLocal {

    public TbAmbitoTarifarioFacade() {
        super(TbAmbitoTarifario.class);
    }

	@Override
	public List<TbAmbitoTarifario> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
