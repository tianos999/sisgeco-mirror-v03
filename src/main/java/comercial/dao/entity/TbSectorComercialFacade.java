package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorComercialFacade extends AbstractFacade<TbSectorComercial> implements
    TbSectorComercialFacadeLocal {

  public TbSectorComercialFacade() {
    super(TbSectorComercial.class);
  }

  @Override
  public List<TbSectorComercial> findRange(int[] range) {
    return List.of();
  }

  @Override
  public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProvincia,
      int idDistrito) throws Exception {
    String hql = """
        FROM TbSectorComercial sc
        WHERE sc.tbSectorComercialPK.idProvincia = :provincia
          AND sc.tbSectorComercialPK.idDistrito  = :distrito
          AND sc.habilitado                      = true
        ORDER BY
          sc.tbSectorComercialPK.idProvincia        ASC,
          sc.tbSectorComercialPK.idDistrito         ASC,
          sc.tbSectorComercialPK.idSectorComercial  ASC
        """;
    return s.createQuery(hql, TbSectorComercial.class).setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito).getResultList();
  }

  @Override
  public Integer getMaxSector(Session s, int idProvincia, int idDistrito) {
    String hql = """
        select max(sc.tbSectorComercialPK.idSectorComercial)
          from TbSectorComercial sc
         where sc.tbSectorComercialPK.idProvincia = :provincia
           and sc.tbSectorComercialPK.idDistrito  = :distrito
        """;
    return s.createQuery(hql, Integer.class).setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito).uniqueResult();
  }
}
