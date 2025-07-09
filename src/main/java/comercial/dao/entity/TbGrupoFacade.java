package comercial.dao.entity;

import comercial.entity.TbGrupo;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbGrupoFacade extends AbstractFacade<TbGrupo> implements TbGrupoFacadeLocal {

  public TbGrupoFacade() {
    super(TbGrupo.class);
  }

  @Override
  public List<TbGrupo> findAll(Session s) {
    String hql = """
        FROM TbGrupo g
        ORDER BY g.numGrupo
        """;
    return s.createQuery(hql, TbGrupo.class).getResultList();
  }

  @Override
  public List<TbGrupo> findAllByRegCod(Session s, int regcod) throws Exception {
    throw new UnsupportedOperationException("Not supported yet.");
  }
}
