package comercial.dao.entity;

import comercial.entity.TbClienteDireccion;
import org.springframework.stereotype.Repository;

@Repository
public class TbClienteDireccionFacade extends AbstractFacade<TbClienteDireccion> implements
    TbClienteDireccionFacadeLocal {

  public TbClienteDireccionFacade() {
    super(TbClienteDireccion.class);
  }
}
