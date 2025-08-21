package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Component;

import sisgeco.seguridad.entity.TbSistema;

/**
 *
 * @author cristina
 */
@Component
public class TbSistemaFacade  extends AbstractFacade<TbSistema> implements TbSistemaFacadeLocal {
 
    public TbSistemaFacade (){
        super(TbSistema.class);
    }
}


