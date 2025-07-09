package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadProgramaPuntos;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class TbControlCalidadProgramaPuntosFacade extends AbstractFacade<TbControlCalidadProgramaPuntos> implements TbControlCalidadProgramaPuntosFacadeLocal {

    public TbControlCalidadProgramaPuntosFacade() {
        super(TbControlCalidadProgramaPuntos.class);
    }

  @Override
  public List<TbControlCalidadProgramaPuntos> findRange(int[] range) {
    return List.of();
  }
}
