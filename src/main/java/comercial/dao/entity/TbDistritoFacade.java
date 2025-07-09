package comercial.dao.entity;

import comercial.entity.TbDistrito;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbDistritoFacade extends AbstractFacade<TbDistrito> implements TbDistritoFacadeLocal {

  public TbDistritoFacade() {
    super(TbDistrito.class);
  }

  @Override
  public List<TbDistrito> findAllByRegCod(Session s, int regcod) throws Exception {
    List<TbDistrito> lista;

    lista = s.createQuery("from TbDistrito as o where o.tbDistritoPK.idProvincia =?",
            TbDistrito.class)
        .setParameter(0, regcod).list();
    return lista;
  }

  @Override
  public List<Integer> getIdsDistritosDeLocalidad(Session s, int idProvincia, int idDistrito) {
    String sql = """
            SELECT id_distrito
            FROM tb_distrito
            WHERE id_corr_localidad = (
                SELECT id_corr_localidad
                FROM tb_distrito
                WHERE id_provincia = :provincia AND id_distrito = :distrito
            )
        """;

    return s
        .createNativeQuery(sql, Integer.class)
        .setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito)
        .getResultList();
  }
}
