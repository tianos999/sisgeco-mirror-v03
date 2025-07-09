/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProgramaMantenimientoObrasActividades;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbProgramaMantenimientoObrasActividadesFacade extends AbstractFacade<TbProgramaMantenimientoObrasActividades> implements TbProgramaMantenimientoObrasActividadesFacadeLocal{
    
    public TbProgramaMantenimientoObrasActividadesFacade() {
        super(TbProgramaMantenimientoObrasActividades.class);
    }

	@Override
	public List<TbProgramaMantenimientoObrasActividades> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
