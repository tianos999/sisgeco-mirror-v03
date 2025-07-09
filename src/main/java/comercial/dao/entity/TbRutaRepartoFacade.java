package comercial.dao.entity;

import comercial.entity.TbRutaReparto;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbRutaRepartoFacade extends AbstractFacade<TbRutaReparto> implements
    TbRutaRepartoFacadeLocal {

  public TbRutaRepartoFacade() {
    super(TbRutaReparto.class);
  }

  @Override
  public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito)
      throws Exception {
    try {
      String hql = """
              from TbRutaReparto r
              where r.tbDistrito.tbDistritoPK.idProvincia = :idProvincia
                and r.tbDistrito.tbDistritoPK.idDistrito = :idDistrito
              order by r.idCorrRutaReparto
          """;

      return s.createQuery(hql, TbRutaReparto.class).setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito).getResultList();

    } catch (Exception e) {
      verlog.warn(e.toString(), e);
      throw e;
    }
  }

  @Override
  public List<TbRutaReparto> buscaRutasReparto(Session s, Integer idProvincia, Integer idDistrito,
      Integer idSectorComercial) throws RuntimeException {
    try {
      String hql = """
              from TbRutaReparto r
              where r.tbDistrito.tbDistritoPK.idProvincia = :idProvincia
                and r.tbDistrito.tbDistritoPK.idDistrito = :idDistrito
                and r.idSectorComercial = :idSectorComercial
                and r.flagHabilitado = true
              order by r.idCorrRutaReparto
          """;

      return s.createQuery(hql, TbRutaReparto.class).setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito)
          .setParameter("idSectorComercial", idSectorComercial).getResultList();

    } catch (RuntimeException e) {
      verlog.warn(e.toString(), e);
      throw e;
    }
  }

  @Override
  public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia,
      int idDistrito) throws RuntimeException {
    String hql = """
            from TbRutaReparto r
            where r.tbDistrito.tbDistritoPK.idProvincia = :idProvincia
              and r.tbDistrito.tbDistritoPK.idDistrito = :idDistrito
              and r.flagHabilitado = true
        """;
    return s.createQuery(hql, TbRutaReparto.class).setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito).getResultList();
  }
}
