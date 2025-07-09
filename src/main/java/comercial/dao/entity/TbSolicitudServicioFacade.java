/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;


import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudServicio;

@Repository
public class TbSolicitudServicioFacade extends AbstractFacade<TbSolicitudServicio> implements TbSolicitudServicioFacadeLocal {
    
    public TbSolicitudServicioFacade() {
        super(TbSolicitudServicio.class);
    }

	@Override
	public List<TbSolicitudServicio> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}

}
