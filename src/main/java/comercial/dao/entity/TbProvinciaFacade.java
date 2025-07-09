package comercial.dao.entity;

import comercial.entity.TbProvincia;
import org.springframework.stereotype.Repository;

@Repository
public class TbProvinciaFacade extends AbstractFacade<TbProvincia> implements
    TbProvinciaFacadeLocal {

  public TbProvinciaFacade() {
    super(TbProvincia.class);
  }
}
