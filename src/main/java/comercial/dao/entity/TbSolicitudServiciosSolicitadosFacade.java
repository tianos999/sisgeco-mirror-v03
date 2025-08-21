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
		return null;
	}

}
