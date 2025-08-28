package comercial.dao.entity;

import comercial.entity.TbProgramaLevantamiento;
import java.util.List;

import org.springframework.stereotype.Repository;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbProgramaLevantamientoFacade extends AbstractFacade<TbProgramaLevantamiento> implements TbProgramaLevantamientoFacadeLocal{

    public TbProgramaLevantamientoFacade() {
        super(TbProgramaLevantamiento.class);
    }

  @Override
  public List<TbProgramaLevantamiento> findRange(int[] range) {
    return List.of();
  }
}
