package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadProgramacionAnual;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class TbControlCalidadProgramacionAnualFacade extends
    AbstractFacade<TbControlCalidadProgramacionAnual> implements
    TbControlCalidadProgramacionAnualFacadeLocal {

  public TbControlCalidadProgramacionAnualFacade() {
    super(TbControlCalidadProgramacionAnual.class);
  }

  @Override
  public List<TbControlCalidadProgramacionAnual> findRange(int[] range) {
    return List.of();
  }
}
