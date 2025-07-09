package comercial.dao.entity;

import comercial.entity.TbVia;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbViaFacade extends AbstractFacade<TbVia> implements TbViaFacadeLocal {

  public TbViaFacade() {
    super(TbVia.class);
  }

  @Override
  public List<TbVia> findAllByRegCod(Session s, int provcod, int distcod) throws Exception {
    List<TbVia> lista;
    lista = s.createQuery(
        "FROM TbVia t WHERE t.tbDistrito.tbDistritoPK.idProvincia =? and t.tbDistrito.tbDistritoPK.idDistrito= ?",
        TbVia.class).setParameter(0, provcod).setParameter(1, distcod).list();
    return lista;
  }
}
