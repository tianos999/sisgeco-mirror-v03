package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbMantenimiento;

@Repository
public class TbMantenimientoFacade extends AbstractFacade<TbMantenimiento> implements TbMantenimientoFacadeLocal {

    public TbMantenimientoFacade() {
        super( TbMantenimiento.class);
    }
}
