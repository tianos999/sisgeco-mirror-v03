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
    
    String hql = """
      FROM TbVia t 
      WHERE t.tbDistrito.tbDistritoPK.idProvincia = :provcod 
      and t.tbDistrito.tbDistritoPK.idDistrito = :distcod""";
    
    return s.createQuery(hql, TbVia.class).setParameter("provcod", provcod).setParameter("distcod", distcod).list();
  }
}
