package cobranza.facade;

import cobranza.bussiness.AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacade implements
    AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal {

  private final AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;

  @Autowired
  public AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacade(
      AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal) {
    this.administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal = administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
  }

  @Override
  public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception {
    return administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal.buscarConceptoPrioridad();
  }

  @Override
  public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception {
    return administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal.guardaConceptoPrioridad(
        id_concepto, prioridad);
  }
}
