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

    String hql = """
        from TbManzana as o
        where o.tbManzanaPK.idProvincia = :provincia
        and o.tbManzanaPK.idDistrito = :distrito
        and o.tbManzanaPK.idSectorComercial = :sector""";

    return s.createQuery(hql, TbManzana.class).setParameter("provincia", provincia)
        .setParameter("distrito", distrito).setParameter("sector", sector).getResultList();
  }


}
