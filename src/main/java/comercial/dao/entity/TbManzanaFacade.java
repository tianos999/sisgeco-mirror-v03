package comercial.dao.entity;

import comercial.entity.TbManzana;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbManzanaFacade extends AbstractFacade<TbManzana> implements TbManzanaFacadeLocal {

  public TbManzanaFacade() {
    super(TbManzana.class);
  }

  @Override
  public List<TbManzana> findRange(int[] range) {
    return List.of();
  }

  @Override
  public List<TbManzana> findManzanabyProviDistSector(Session s, int provincia, int distrito,
      int sector) {
    return s.createQuery(
            "from TbManzana as o where o.tbManzanaPK.idProvincia =? and o.tbManzanaPK.idDistrito= ? and o.tbManzanaPK.idSectorComercial= ?", TbManzana.class)
        .setParameter(0, provincia).setParameter(1, distrito).setParameter(2, sector).getResultList();
  }


}
