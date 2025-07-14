package sisgeco.seguridad.dao.entity;

import org.springframework.stereotype.Repository;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;

@Repository
public class TbSolicitudesCambioContrasenaFacade extends
    AbstractFacade<TbSolicitudesCambioContrasena> implements
    TbSolicitudesCambioContrasenaFacadeLocal {

  public TbSolicitudesCambioContrasenaFacade() {
    super(TbSolicitudesCambioContrasena.class);
  }

}
