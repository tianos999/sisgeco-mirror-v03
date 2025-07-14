package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Repository;
import sisgeco.seguridad.entity.TbRoles;

@Repository
public class TbRolesFacade extends AbstractFacade<TbRoles> implements TbRolesFacadeLocal {

  public TbRolesFacade() {
    super(TbRoles.class);
  }


}
