package comercial.dao.entity;

import comercial.entity.TbSectorDesague;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorDesagueFacade extends AbstractFacade<TbSectorDesague> implements
    TbSectorDesagueFacadeLocal {

  public TbSectorDesagueFacade() {
    super(TbSectorDesague.class);
  }

  @Override
  public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia, int idDistrito)
      throws RuntimeException {
    String hql = """
    from TbSectorDesague sd where sd.tbSectorDesaguePK.idProvincia = :idProvincia
    and sd.tbSectorDesaguePK.idDistrito = :idDistrito
    """;
    return s.createQuery(hql, TbSectorDesague.class).setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito).getResultList();
  }

  @Override
  public List<TbSectorDesague> buscarSectorDesague(Session s, int idProvincia)
      throws RuntimeException {
    String hql = "from TbSectorDesague sd where sd.tbSectorDesaguePK.idProvincia = :idProvincia";
    return s.createQuery(hql, TbSectorDesague.class).setParameter("idProvincia", idProvincia)
        .getResultList();
  }

  @Override
  public List<TbSectorDesague> buscarSectorDesague(Session s) throws RuntimeException {
    String hql = "from TbSectorDesague";
    return s.createQuery(hql, TbSectorDesague.class).getResultList();
  }

  @Override
  public List<TbSectorDesague> findRange(int[] range) {
    return List.of();
  }

  @Override
  public TbSectorDesague buscarSectorDesague(Session s, int idProvincia, int idDistrito,
      int numSectorDesague) throws RuntimeException {
    String hql = """
        from TbSectorDesague sd
        join fetch sd.tbDistrito d
        where sd.tbSectorDesaguePK.idProvincia = :idProvincia
        and sd.tbSectorDesaguePK.idDistrito = :idDistrito
        and sd.tbSectorDesaguePK.numSectorDesague = :numSectorDesague
        """;
    return s.createQuery(hql, TbSectorDesague.class).setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito).setParameter("numSectorDesague", numSectorDesague)
        .uniqueResult();
  }
}
