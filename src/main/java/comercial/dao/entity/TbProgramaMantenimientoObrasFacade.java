/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbProgramaMantenimientoObras;

/**
 *
 * @author Luis Gabriel
 */
public class TbProgramaMantenimientoObrasFacade extends AbstractFacade<TbProgramaMantenimientoObras> implements TbProgramaMantenimientoObrasFacadeLocal{

    public TbProgramaMantenimientoObrasFacade() {
        super(TbProgramaMantenimientoObras.class);
    }

	@Override
	public List<TbProgramaMantenimientoObras> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
