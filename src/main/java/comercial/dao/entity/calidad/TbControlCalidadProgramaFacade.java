package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadPrograma;
import java.util.List;

import org.springframework.stereotype.Repository;

/**
 *
 * @author cmop
 */
@Repository
public class TbControlCalidadProgramaFacade extends AbstractFacade<TbControlCalidadPrograma> implements TbControlCalidadProgramaFacadeLocal {

    public TbControlCalidadProgramaFacade() {
        super(TbControlCalidadPrograma.class);
    }

  @Override
  public List<TbControlCalidadPrograma> findRange(int[] range) {
    return List.of();
  }
}
