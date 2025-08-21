package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudAplicacion;

/**
 *
 * @author cesar
 */
@Repository
public class TbSolicitudAplicacionFacade extends AbstractFacade<TbSolicitudAplicacion> implements TbSolicitudAplicacionFacadeLocal {

    public TbSolicitudAplicacionFacade() {
        super(TbSolicitudAplicacion.class);
    }
}
