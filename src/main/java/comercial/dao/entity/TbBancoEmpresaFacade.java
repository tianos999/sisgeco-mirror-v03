package comercial.dao.entity;

import comercial.entity.TbBancoEmpresa;

import org.springframework.stereotype.Repository;

/**
 *
 * @author Christian Pulache
 */
@Repository
public class TbBancoEmpresaFacade extends AbstractFacade<TbBancoEmpresa> implements TbBancoEmpresaFacadeLocal{

    public TbBancoEmpresaFacade() {
        super(TbBancoEmpresa.class);
    }    
    
}
