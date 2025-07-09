package comercial.dao.entity;

import comercial.entity.TbSectorOperacional;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorOperacionalFacade extends AbstractFacade<TbSectorOperacional> implements
    TbSectorOperacionalFacadeLocal {

  public TbSectorOperacionalFacade() {
    super(TbSectorOperacional.class);
  }

  @Override
  public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProvincia,
      int idDistrito) throws Exception {
    String hql = """
        FROM TbSectorOperacional so
        WHERE so.tbSectorOperacionalPK.idProvincia = :idProvincia
          AND so.tbSectorOperacionalPK.idDistrito = :idDistrito
        ORDER BY so.tbSectorOperacionalPK.idProvincia,
                 so.tbSectorOperacionalPK.idDistrito,
                 so.tbSectorOperacionalPK.idCorrSectorOperacional
        """;
    return s.createQuery(hql, TbSectorOperacional.class)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .getResultList();
  }

  @Override
  public List<TbSectorOperacional> findRange(int[] range) {
    return List.of();
  }
}
