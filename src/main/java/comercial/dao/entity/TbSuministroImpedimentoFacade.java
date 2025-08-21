package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbSuministroImpedimento;

/**
 *
 * @author jacosta
 */
@Repository
public class TbSuministroImpedimentoFacade extends AbstractFacade<TbSuministroImpedimento> {    

    public TbSuministroImpedimentoFacade() {
        super(TbSuministroImpedimento.class);
    }    
}
