package mac.business;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbModelosCartasUsuario;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import mac.dao.ClienteDAOLocal;
import pojo.entity.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
@Service
public class BusinessCliente implements BusinessClienteLocal {

  @Autowired
  private ClienteDAOLocal clienteDAOLocal;
  @Autowired
  private TbClienteFacadeLocal tbClienteFacadeLocal;

  public ClienteDAOLocal getClienteDAOLocal() {
    return clienteDAOLocal;
  }

  public void setClienteDAOLocal(ClienteDAOLocal clienteDAOLocal) {
    this.clienteDAOLocal = clienteDAOLocal;
  }

  @Override
  public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc, String numDoc)
      throws Exception {
    Session s = Sesion.getSesionComercial();
    mac_TableBeanBinding_Deudas_Cliente deudasCliente = null;
    try {
      TbCliente tbCliente = tbClienteFacadeLocal.find(s, new TbClientePK(tipoDoc, numDoc));
      if (tbCliente == null) {
        throw new ExceptionComercial("CLIENTE NO EXISTE");
      }
      deudasCliente = clienteDAOLocal.buscarDeudasCliente(s, tipoDoc, numDoc);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(s);
    }
    return deudasCliente;
  }

  @Override
  public List<TbModelosCartasUsuario> getListaTbModelosCartasUsuario() throws Exception {
    Session s = null;
    List<TbModelosCartasUsuario> lista = null;
    try {
      s = Sesion.getSesionComercial();
      lista = s.createNamedQuery("TbModelosCartasUsuario.findAll", TbModelosCartasUsuario.class)
          .getResultList();
    } finally {
      Sesion.cerrarSession(s);
    }
    return lista;
  }

  @Override
  public List<mac_TableBeanBinding_Deudas_Cliente> getListaMac_TableBeanBinding_Deudas_Cliente(
      String tipoDoc, String numDoc) throws Exception {
    Session s = null;
    List<mac_TableBeanBinding_Deudas_Cliente> lista = null;
    try {
      s = Sesion.getSesionComercial();

      String sql01 = """
          select * from sp_mac_buscar_deudas_cliente(:tipoDoc,:numDoc)""";

      Query<mac_TableBeanBinding_Deudas_Cliente> sql =
          s.createNativeQuery(sql01, mac_TableBeanBinding_Deudas_Cliente.class);
      sql.setParameter("tipoDoc", tipoDoc);
      sql.setParameter("numDoc", numDoc);
      lista = sql.list();
    } finally {
      Sesion.cerrarSession(s);
    }
    return lista;
  }

  @Override
  public Boolean buscarClienteReportadoInfocorp(String tipoDoc, String numDoc) throws Exception {
    Session s = Sesion.getSesionComercial();
    Boolean rpta = false;
    try {
      TbCliente tbCliente = tbClienteFacadeLocal.find(s, new TbClientePK(tipoDoc, numDoc));
      rpta = clienteDAOLocal.buscarClienteReportadoInfocorp(s, tipoDoc, numDoc);
    } catch (Exception e) {
      throw e;
    } finally {
      Sesion.cerrarSession(s);
    }
    return rpta;
  }

}
