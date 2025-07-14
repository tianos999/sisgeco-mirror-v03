package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Repository;
import sisgeco.seguridad.entity.TbUsuario;

@Repository
public class TbUsuarioFacade extends AbstractFacade<TbUsuario> implements TbUsuarioFacadeLocal {

  public TbUsuarioFacade() {
    super(TbUsuario.class);
  }

}

