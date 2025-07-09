package seguridad.servicios;

import java.util.List;
import org.springframework.stereotype.Service;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbMotivoBloqueo;

@Service("servicioListasSeguridad")
public class servicioListas {

  private SeguridadDelegate gestionDelegate;
  private List<TbMotivoBloqueo> listamotivo;

  public SeguridadDelegate getGestionDelegate() {
    return gestionDelegate;
  }

  public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
    this.gestionDelegate = gestionDelegate;
  }

  public servicioListas() {
  }
}
