/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo;

/**
 *
 * @author kelly
 */
@Repository
public class TbAmbitoTarifarioCategoriaVolumenMinimoFacade extends AbstractFacade<TbAmbitoTarifarioCategoriaVolumenMinimo> implements TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal {

    public TbAmbitoTarifarioCategoriaVolumenMinimoFacade() {
        super(TbAmbitoTarifarioCategoriaVolumenMinimo.class);
    }

	@Override
	public List<TbAmbitoTarifarioCategoriaVolumenMinimo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
