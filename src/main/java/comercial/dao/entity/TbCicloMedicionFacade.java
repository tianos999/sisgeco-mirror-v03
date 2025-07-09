package comercial.dao.entity;

import comercial.entity.TbCicloMedicion;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbCicloMedicionFacade extends AbstractFacade<TbCicloMedicion> implements
    TbCicloMedicionFacadeLocal {

  public TbCicloMedicionFacade() {
    super(TbCicloMedicion.class);
  }

  @Override
  public List<TbCicloMedicion> findRange(int[] range) {
    return List.of();
  }

  @Override
  public TbCicloMedicion buscarTbCicloMedicion(Session s, int periodoAnio, int periodoMes,
      int idProvincia, int idDistrito, int idCiclo) throws Exception {
    String hql = """
        FROM TbCicloMedicion o
        WHERE o.tbCicloMedicionPK.idPeriodoAnio   = :anio
          AND o.tbCicloMedicionPK.idPeriodoMes    = :mes
          AND o.tbCicloMedicionPK.idProvinciaCiclo= :provincia
          AND o.tbCicloMedicionPK.idDistritoCiclo = :distrito
          AND o.tbCicloMedicionPK.idCiclo         = :ciclo
        """;

    return s.createQuery(hql, TbCicloMedicion.class).setParameter("anio", periodoAnio)
        .setParameter("mes", periodoMes).setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito).setParameter("ciclo", idCiclo).uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public List<TbCicloMedicion> listarCiclosMedicion(Session s) {
    String hql = """
        FROM TbCicloMedicion m
        JOIN FETCH m.tbCiclo c
        ORDER BY
          m.tbCicloMedicionPK.idPeriodoAnio    DESC,
          m.tbCicloMedicionPK.idPeriodoMes     DESC,
          m.tbCicloMedicionPK.idProvinciaCiclo ASC,
          m.tbCicloMedicionPK.idDistritoCiclo  ASC,
          m.tbCicloMedicionPK.idCiclo          ASC
        """;
    return s.createQuery(hql, TbCicloMedicion.class).getResultList();
  }
}
