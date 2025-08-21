package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSolicitudAplicacionMesesRefacturar;

/**
 *
 * @author cesar
 */
@Repository
public class TbSolicitudAplicacionMesesRefacturarFacade extends AbstractFacade<TbSolicitudAplicacionMesesRefacturar> implements TbSolicitudAplicacionMesesRefacturarFacadeLocal {

    public TbSolicitudAplicacionMesesRefacturarFacade() {
        super(TbSolicitudAplicacionMesesRefacturar.class);
    }
}
