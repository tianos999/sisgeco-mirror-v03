package comercial.dao.entity.calidad;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbControlCalidadPuntos;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class TbControlCalidadPuntosFacade extends AbstractFacade<TbControlCalidadPuntos> implements
    TbControlCalidadPuntosFacadeLocal {

  public TbControlCalidadPuntosFacade() {
    super(TbControlCalidadPuntos.class);
  }

  @Override
  public List<TbControlCalidadPuntos> findRange(int[] range) {
    return List.of();
  }

  @Override
  public List<TbControlCalidadPuntos> listarTodosTbControlCalidadPuntosFacade(Session s) {
    String hql = """
        FROM TbControlCalidadPuntos
        WHERE idCodigoPunto NOT LIKE :codigo
        ORDER BY idCodigoPunto ASC
        """;
    return s.createQuery(hql, TbControlCalidadPuntos.class)
        .setParameter("codigo", "RDN%")
        .getResultList();
  }

}
