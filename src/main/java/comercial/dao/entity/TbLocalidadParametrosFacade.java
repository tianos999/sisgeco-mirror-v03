package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbLocalidadParametros;

/**
 *
 * @author test
 */
@Repository
public class TbLocalidadParametrosFacade extends AbstractFacade<TbLocalidadParametros> implements TbLocalidadParametrosFacadeLocal {
    
    public TbLocalidadParametrosFacade(){
        super(TbLocalidadParametros.class);
    }
}
