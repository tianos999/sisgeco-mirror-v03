package comercial.dao.entity;

import comercial.entity.TbRecaudador;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbRecaudadorFacade extends AbstractFacade<TbRecaudador>
    implements TbRecaudadorFacadeLocal {

  public TbRecaudadorFacade() {
    super(TbRecaudador.class);
  }

  @Override
  public TbRecaudador buscar(Session s, String dniRecaudador) throws RuntimeException {
    TbRecaudador tbRecaudador = null;

    String hql = """
        FROM TbRecaudador t1
        WHERE t1.tbRecaudadorPK.dniRecaudador = :dniRecaudador
         		""";

    Object uniqueResult = s.createQuery(hql, TbRecaudador.class)
        .setParameter("dniRecaudador", dniRecaudador).uniqueResult();

    if (uniqueResult != null) {
      tbRecaudador = (TbRecaudador) uniqueResult;
    }

    return tbRecaudador;
  }
}
