package comercial.dao.entity;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class TbConceptoPrioridadPagoXCuotaConvenioFacade extends
    AbstractFacade<TbConceptoPrioridadPagoXCuotaConvenio> implements
    TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal {

  public TbConceptoPrioridadPagoXCuotaConvenioFacade() {
    super(TbConceptoPrioridadPagoXCuotaConvenio.class);
  }

  @Override
  public List<TbConceptoPrioridadPagoXCuotaConvenio> findRange(int[] range) {
    return List.of();
  }
}
