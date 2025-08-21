package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbUnidadVerificacionMetrologica;

/**
 *
 * @author Propietario
 */
@Repository
public class TbTipoUVMFacade extends AbstractFacade<TbUnidadVerificacionMetrologica> implements TbTipoUVMFacadeLocal {

    public TbTipoUVMFacade() {
        super(TbUnidadVerificacionMetrologica.class);
    }
}
