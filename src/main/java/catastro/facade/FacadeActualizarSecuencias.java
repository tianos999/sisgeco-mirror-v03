package catastro.facade;

import catastro.business.BusinessActualizarSecuenciasLocal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FacadeActualizarSecuencias implements FacadeActualizarSecuenciasLocal {

  private final BusinessActualizarSecuenciasLocal businessActualizarSecuenciasLocal;

  @Autowired
  public FacadeActualizarSecuencias(
      BusinessActualizarSecuenciasLocal businessActualizarSecuenciasLocal) {
    this.businessActualizarSecuenciasLocal = businessActualizarSecuenciasLocal;
  }

  @Override
  public void servicioActualizarSecuenciasDependientes() throws Exception {
    businessActualizarSecuenciasLocal.servicioActualizarSecuenciasDependientes();
  }
}
