package comercial.dao.entity;

import comercial.entity.TbSecuenciaReparto;
import org.springframework.stereotype.Repository;

@Repository
public class TbSecuenciaRepartoFacade extends AbstractFacade<TbSecuenciaReparto> implements TbSecuenciaRepartoFacadeLocal {

      public TbSecuenciaRepartoFacade() {
        super(TbSecuenciaReparto.class);
    }
}
