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
		return null;
	}

}
