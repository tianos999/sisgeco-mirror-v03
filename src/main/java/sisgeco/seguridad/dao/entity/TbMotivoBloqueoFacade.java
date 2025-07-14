package sisgeco.seguridad.dao.entity;


import org.springframework.stereotype.Repository;
import sisgeco.seguridad.entity.TbMotivoBloqueo;

@Repository
public class TbMotivoBloqueoFacade extends AbstractFacade<TbMotivoBloqueo> implements
    TbMotivoBloqueoFacadeLocal {

  public TbMotivoBloqueoFacade() {
    super(TbMotivoBloqueo.class);
  }


}
