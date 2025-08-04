package comercial.dao.entity;

import comercial.entity.TbObjetoTipo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import pojo.entity.ca_TableBeanBinding_ObjetoTipo;

@Repository
public class TbObjetoFacade extends AbstractFacade<TbObjetoTipo> implements TbObjetoFacadeLocal {

  public TbObjetoFacade() {
    super(TbObjetoTipo.class);
  }

  @Override
  public List<TbObjetoTipo> buscarObjeto(Session s, String idTabla) throws RuntimeException {
    String hql = "from TbObjetoTipo as o where o.tbObjetoTipoPK.idTablaTipo = :idTabla";
    return s.createQuery(hql, TbObjetoTipo.class).setParameter("idTabla", idTabla).list();
  }

  @Override
  public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s,
      String nombreColumna) throws Exception {
    try {
      Query<ca_TableBeanBinding_ObjetoTipo> q = s.createNamedQuery(
          "ca_TableBeanBinding_ObjetoTipo.getSituacionConexion",
          ca_TableBeanBinding_ObjetoTipo.class).setParameter("nombreColumna", nombreColumna);
      return q.list();
    } catch (Exception e) {
      throw new Exception("ERROR****: AL CARGAR EJECUCIONES POR DIAMETRO: " + e.getMessage(), e);
    }
  }

  @Override
  public TbObjetoTipo buscarObjeto(Session s, String idTabla, String idObjeto)
      throws RuntimeException {
    String hql = """
        from TbObjetoTipo as o where o.tbObjetoTipoPK.idObjetoTipo = :idObjeto
        and o.tbObjetoTipoPK.idTablaTipo = :idTabla
        """;

    List<TbObjetoTipo> list = s.createQuery(hql, TbObjetoTipo.class)
        .setParameter("idObjeto", idObjeto).setParameter("idTabla", idTabla).list();

    return list.isEmpty() ? null : list.getFirst();
  }
}
