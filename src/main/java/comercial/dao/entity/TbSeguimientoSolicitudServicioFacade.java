/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSeguimientoSolicitudServicio;

@Repository
public class TbSeguimientoSolicitudServicioFacade extends AbstractFacade<TbSeguimientoSolicitudServicio> implements TbSeguimientoSolicitudServicioFacadeLocal {
    
    public TbSeguimientoSolicitudServicioFacade() {
        super(TbSeguimientoSolicitudServicio.class);
    }

	@Override
	public List<TbSeguimientoSolicitudServicio> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}   

}
