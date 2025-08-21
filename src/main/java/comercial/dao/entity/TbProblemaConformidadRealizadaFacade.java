package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbProblemaConformidadRealizada;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbProblemaConformidadRealizadaFacade extends AbstractFacade<TbProblemaConformidadRealizada> implements TbProblemaConformidadRealizadaFacadeLocal {
    
    public TbProblemaConformidadRealizadaFacade() {
        super(TbProblemaConformidadRealizada.class);
    }
}
