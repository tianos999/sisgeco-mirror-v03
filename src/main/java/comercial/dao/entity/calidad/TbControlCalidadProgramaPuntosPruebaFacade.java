
package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadProgramaPuntosPrueba;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class TbControlCalidadProgramaPuntosPruebaFacade extends AbstractFacade<TbControlCalidadProgramaPuntosPrueba> implements TbControlCalidadProgramaPuntosPruebaFacadeLocal {

    public TbControlCalidadProgramaPuntosPruebaFacade() {
        super(TbControlCalidadProgramaPuntosPrueba.class);
    }

  @Override
  public List<TbControlCalidadProgramaPuntosPrueba> findRange(int[] range) {
    return List.of();
  }
}
