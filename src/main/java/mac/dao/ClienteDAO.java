package mac.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import pojo.entity.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */

@Repository
public class ClienteDAO implements ClienteDAOLocal {

  @Override
  public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(Session s, String tipoDoc,
      String numDoc) {
    return s
        .createNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente",
            mac_TableBeanBinding_Deudas_Cliente.class)
        .setParameter("tipoDoc", tipoDoc)
        .setParameter("numDoc", numDoc)
        .uniqueResultOptional()
        .orElse(null);
  }

  @Override
  public Boolean buscarClienteReportadoInfocorp(Session s, String tipoDoc, String numDoc)
      throws Exception {

    String sql = """
        select *
        from tb_cliente_notificado_infocorp
        where trim(id_tipo_documento_t) = :tipoDoc
        and trim(id_cliente) = :numDoc
        and es_vigente = true""";

    List<Object> result = s.createNativeQuery(sql, Object.class)
        .setParameter("tipoDoc", tipoDoc)
        .setParameter("numDoc", numDoc).list();
    return !result.isEmpty();
  }

  @Override
  public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(Session s, String tipoDoc,
      String numDoc) throws HibernateException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente",
            mac_TableBeanBinding_Deudas_Cliente.class)
        .setParameter("tipoDoc", tipoDoc)
        .setParameter("numDoc", numDoc)
        .list();
  }
}
