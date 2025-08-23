package comercial.dao.entity;

import comercial.entity.TbCierreCajeroAutorizado;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbCierreCajeroAutorizadoFacade extends AbstractFacade<TbCierreCajeroAutorizado>
    implements TbCierreCajeroAutorizadoFacadeLocal {

  public TbCierreCajeroAutorizadoFacade() {
    super(TbCierreCajeroAutorizado.class);
  }

  @Override
  public TbCierreCajeroAutorizado buscarRecaudadorPendiente(Session s, String dniRecaudador)
      throws RuntimeException {

    String hql = """
        FROM TbCierreCajeroAutorizado t1
        WHERE t1.dniRecaudador = :dniRecaudador
        AND t1.flagPendiente = :flagPendiente""";

    // DEBE VERIFICARSE LA AUTORIZACION DE CIERRE PARA QUE OFICINA FUE AUTORIZADA.
    return s.createQuery(hql, TbCierreCajeroAutorizado.class)
        .setParameter("dniRecaudador", dniRecaudador, String.class)
        .setParameter("flagPendiente", true, Boolean.class)
        .setMaxResults(1)
        .uniqueResult();
  }
}
