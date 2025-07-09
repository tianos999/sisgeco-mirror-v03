/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import comercial.entity.TbAmbitoTarifarioCategoria;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbAmbitoTarifarioCategoriaFacade extends AbstractFacade<TbAmbitoTarifarioCategoria> implements TbAmbitoTarifarioCategoriaFacadeLocal {

    public TbAmbitoTarifarioCategoriaFacade() {
        super(TbAmbitoTarifarioCategoria.class);
    }

	@Override
	public List<TbAmbitoTarifarioCategoria> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
