package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbDetalleMantenimiento;

@Repository
public class TbDetalleMantenimientoFacade extends AbstractFacade<TbDetalleMantenimiento> implements TbDetalleMantenimientoFacadeLocal {

    public TbDetalleMantenimientoFacade() {
        super(TbDetalleMantenimiento.class);
    }
}
