package comercial.dao.entity;

import comercial.entity.TbSectorAgua;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorAguaFacade extends AbstractFacade<TbSectorAgua> implements
    TbSectorAguaFacadeLocal {

  public TbSectorAguaFacade() {
    super(TbSectorAgua.class);
  }

  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia, int idDistrito)
      throws RuntimeException {
    String hql = """
        from TbSectorAgua sa
        join fetch sa.tbDistrito d
        where sa.tbSectorAguaPK.idProvincia = :provincia
        and sa.tbSectorAguaPK.idDistrito = :distrito
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito).getResultList();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia) throws RuntimeException {
    String hql = """ 
            from TbSectorAgua sa
            join fetch sa.tbDistrito d
            where sa.tbSectorAguaPK.idProvincia = :provincia
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("provincia", idProvincia)
        .getResultList();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s) throws RuntimeException {
    String hql = "from TbSectorAgua sa join fetch sa.tbDistrito";
    return s.createQuery(hql, TbSectorAgua.class).getResultList();
  }

  @Override
  public List<TbSectorAgua> findRange(int[] range) {
    return List.of();
  }

  @Override
  public TbSectorAgua buscarSectorAgua(Session s, int idProvincia, int idDistrito,
      int numSectorAgua) throws RuntimeException {
    String hql = """ 
        from TbSectorAgua sa
        join fetch sa.tbDistrito
        where sa.tbSectorAguaPK.idProvincia = :idProvincia
        and sa.tbSectorAguaPK.idDistrito = :idDistrito
        and sa.tbSectorAguaPK.numSectorAgua = :numSectorAgua
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito).setParameter("numSectorAgua", numSectorAgua)
        .uniqueResult();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua)
      throws RuntimeException {
    String hql = """
        from TbSectorAgua sa
        where sa.tbSectorCalidadAgua.idCorrSectorCalidadAgua = :idSectorCalidadAgua
        order by sa.tbSectorAguaPK.numSectorAgua asc
        """;
    return s.createQuery(hql, TbSectorAgua.class)
        .setParameter("idSectorCalidadAgua", idSectorCalidadAgua).getResultList();
  }

}
