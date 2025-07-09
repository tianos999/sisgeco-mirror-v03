package comercial.dao.entity;

import comercial.entity.TbCiclo;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbCicloFacade extends AbstractFacade<TbCiclo> implements TbCicloFacadeLocal {

  public TbCicloFacade() {
    super(TbCiclo.class);
  }

  @Override
  public List<TbCiclo> findAll(Session s, int idProvincia, int idDistrito) throws Exception {
    String hql = """
        FROM TbCiclo c
        JOIN FETCH c.tbDistrito d
        WHERE c.tbCicloPK.idProvinciaCiclo = :provincia
          AND c.tbCicloPK.idDistritoCiclo   = :distrito
        ORDER BY c.tbCicloPK.idCiclo ASC
        """;
    return s.createQuery(hql, TbCiclo.class)
        .setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito)
        .getResultList();
  }

  @Override
  public List<TbCiclo> findRange(int[] range) {
    return List.of();
  }

  @Override
  public int count(Session s, int idProvincia, int idDistrito) throws Exception {
    String hql = """
        select count(c)
          from TbCiclo c
         where c.tbCicloPK.idProvinciaCiclo = :provincia
           and c.tbCicloPK.idDistritoCiclo   = :distrito
        """;

    Long resultado = s.createQuery(hql, Long.class)
        .setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito)
        .getSingleResult();

    return resultado.intValue();
  }

  @Override
  public List<TbCiclo> buscarCiclosVigentes(Session s, int idProvincia, int idDistrito) {
    String hql = """
        FROM TbCiclo c
        JOIN FETCH c.tbDistrito d
        WHERE c.tbCicloPK.idProvinciaCiclo = :provincia
          AND c.tbCicloPK.idDistritoCiclo   = :distrito
          AND c.vigente                     = true
        ORDER BY c.tbCicloPK.idCiclo ASC
        """;

    return s.createQuery(hql, TbCiclo.class)
        .setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito)
        .getResultList();
  }
}
