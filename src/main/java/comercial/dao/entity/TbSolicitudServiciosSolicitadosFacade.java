/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudServiciosSolicitados;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbSolicitudServiciosSolicitadosFacade extends AbstractFacade<TbSolicitudServiciosSolicitados> implements TbSolicitudServiciosSolicitadosFacadeLocal {

    public TbSolicitudServiciosSolicitadosFacade() {
        super(TbSolicitudServiciosSolicitados.class);
    }

	@Override
	public List<TbSolicitudServiciosSolicitados> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}

}
