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
		return null;
	}

}
