package seguridad.servicios;

import org.springframework.stereotype.Service;
import sisgeco.seguridad.delegate.SeguridadDelegate;

@Service
public class servicioListas {

  private SeguridadDelegate gestionDelegate;

  public SeguridadDelegate getGestionDelegate() {
    return gestionDelegate;
  }

  public void setGestionDelegate(SeguridadDelegate gestionDelegate) {
    this.gestionDelegate = gestionDelegate;
  }

  public servicioListas() {
  }
}
