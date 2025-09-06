package comercial.dao.entity;

import comercial.entity.TbPredio;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbPredioFacade extends AbstractFacade<TbPredio> implements TbPredioFacadeLocal {

  public TbPredioFacade() {
    super(TbPredio.class);
  }

  @Override
  public void edit(Session s, TbPredio tbPredio) throws RuntimeException {
    s.merge(tbPredio);
  }

  @Override
  public boolean verificarPredio_Disponible(Session s, int id_provincia, int id_distrito,
      int id_sector, int id_manzana, int id_lote, int id_subLote) {

    String sql = """
        select count(*)
        from tb_predio
        where id_provincia = :id_provincia
        and id_distrito = :id_distrito
        and id_sector_comercial = :id_sector
        and id_manzana = :id_manzana
        and lote = :id_lote
        and subLote = :id_subLote""";

    boolean out = false;

    try {
      Query<Integer> q = s.createNativeQuery(sql, Integer.class)
          .setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito)
          .setParameter("id_sector", id_sector)
          .setParameter("id_manzana", id_manzana)
          .setParameter("id_lote", id_lote)
          .setParameter("id_subLote", id_subLote);

      Integer count = q.uniqueResult();

      // significa ke no se reipte el sublote
      out = (count == 0);

    } catch (Exception e) {
      verlog.warn(e.toString());
      throw e;
    }

    return out;
  }

  @Override
  public TbPredio buscarPredio(Session s, int id_provincia, int id_distrito, int id_sector,
      int id_manzana, int id_lote, int id_subLote) throws RuntimeException {

    List l1 = null;
    TbPredio obj = null;

      String hql = """
        from TbPredio as o
        join fetch o.tbPredioDireccion
        where o.tbManzana.tbManzanaPK.idProvincia = :id_provincia
        and o.tbManzana.tbManzanaPK.idDistrito = :id_distrito
        and o.tbManzana.tbManzanaPK.idSectorComercial = :id_sector
        and o.tbManzana.tbManzanaPK.idManzana = :id_manzana
        and o.lote = :id_lote
        and o.sublote = :id_subLote
    """;

    Query<TbPredio> q = s.createQuery(hql, TbPredio.class)
        .setParameter("id_provincia", id_provincia).setParameter("id_distrito", id_distrito)
        .setParameter("id_sector", id_sector).setParameter("id_manzana", id_manzana)
        .setParameter("id_lote", id_lote).setParameter("id_subLote", id_subLote);

    l1 = q.list();

    if (l1.size() > 0) {
      obj = (TbPredio) l1.get(0);
    }

    return obj;
  }

  @Override
  public List<TbPredio> buscarPredioCodiCatastral(Session s, int id_provincia, int id_distrito,
      int id_sector, int id_manzana, int id_lote, int id_subLote) {
    List<TbPredio> l1 = null;
    TbPredio obj = null;

    String cadenaSql = """
        from TbPredio as o
        where  o.tbManzana.tbManzanaPK.idProvincia = :id_provincia
        and o.tbManzana.tbManzanaPK.idDistrito = :id_distrito
        and o.tbManzana.tbManzanaPK.idSectorComercial = :id_sector
        and o.tbManzana.tbManzanaPK.idManzana = :id_manzana""";

    try {
      if (id_lote > 0) {
        cadenaSql = cadenaSql + " and o.lote=" + id_lote;
      }
      if (id_subLote > 0) {
        cadenaSql = cadenaSql + " and o.sublote=" + id_subLote;
      }

      Query q = s.createQuery(cadenaSql).setParameter("id_provincia", id_provincia)
          .setParameter("id_distrito", id_distrito).setParameter("id_sector", id_sector)
          .setParameter("id_manzana", id_manzana);
      l1 = q.list();

    } catch (Exception e) {
    }
    return l1;
  }

  @Override
  public List<TbPredio> buscarPrediobyDireccion(Session s, String direccion) {
    List<TbPredio> l1 = null;
    try {
      l1 = s.createQuery("from TbPredio as o where o.direccionPredioConjunta ilike :direccion")
          .setParameter("direccion", "%" + direccion + "%").list();
    } catch (Exception e) {
    }
    return l1;
  }

  @Override
  public void actualizarPredioConFactilidad(Session s, long numPredio, long numFactibilidad)
      throws HibernateException {

    String sql = """
        update tb_predio set num_factibilidad = :numFactibilidad
        where num_predio = :numPredio""";

    MutationQuery query = s.createMutationQuery(sql)
		.setParameter("numFactibilidad", numFactibilidad)
        .setParameter("numPredio", numPredio);

    int executeUpdate = query.executeUpdate();
  }

  @Override
  public List<TbPredio> buscarPrediobyDireccion_ProvDist(Session s, String direccion,
      int idProvincia, int idDistrito) throws Exception {

    List<TbPredio> l1 = new ArrayList<TbPredio>();

    try {
      if (idProvincia > 0) {
        if (idDistrito > 0) {

          String hql01 = """
              from TbPredio as o
              where o.tbManzana.tbManzanaPK.idProvincia = :idProvincia
              and o.tbManzana.tbManzanaPK.idDistrito = :idDistrito
              and o.direccionPredioConjunta like upper(:direccion)""";

          l1 = s.createQuery(hql01, TbPredio.class).setParameter("idProvincia", idProvincia)
              .setParameter("idDistrito", idDistrito)
              .setParameter("direccion", "%" + direccion + "%").list();
        } else {

          String hql02 = """
              from TbPredio as o
              where o.tbManzana.tbManzanaPK.idProvincia = :idProvincia
              and o.direccionPredioConjunta like upper(:direccion)""";

          l1 = s.createQuery(hql02, TbPredio.class).setParameter("idProvincia", idProvincia)
              .setParameter("direccion", "%" + direccion + "%").list();
        }
      } else {

        String hql03 = """
            from TbPredio as o
            where o.direccionPredioConjunta like upper(:direccion)""";

        l1 = s.createQuery(hql03, TbPredio.class).setParameter("direccion", "%" + direccion + "%")
            .list();
      }

    } catch (Exception e) {
      verlog.warn(e.toString());
      throw e;
    }
    return l1;
  }

  @Override
  public boolean verificarPrediosConNumFactibilidad(Session s, Long numFactibilidad) {

    String sql = """
        select count(num_factibilidad)
        from tb_predio where num_factibilidad = :numFactibilidad""";

    Query<Long> q =
        s.createNativeQuery(sql, Long.class).setParameter("numFactibilidad", numFactibilidad);

    long num = Long.parseLong(q.uniqueResult().toString());

    return (num == 0);// significa ke no se reipte el sublote
  }

  @Override
  public List<TbPredio> findRange(int[] range) {
    return null;
  }
}
