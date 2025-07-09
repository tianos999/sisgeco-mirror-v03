package comercial.dao.entity;

import comercial.entity.TbCiiu;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class TbCiiuFacade extends AbstractFacade<TbCiiu> implements TbCiiuFacadeLocal{

    public TbCiiuFacade() {
        super(TbCiiu.class);
    }

  @Override
  public List<TbCiiu> findRange(int[] range) {
    return List.of();
  }
}
