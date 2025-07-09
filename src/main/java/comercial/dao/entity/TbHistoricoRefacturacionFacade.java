/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbHistoricoRefacturacion;

/**
 *
 * @author jacostap
 */
@Repository
public class TbHistoricoRefacturacionFacade extends AbstractFacade<TbHistoricoRefacturacion> implements TbHistoricoRefacturacionFacadeLocal{
    public TbHistoricoRefacturacionFacade(){
        super(TbHistoricoRefacturacion.class);
    }

	@Override
	public List<TbHistoricoRefacturacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
