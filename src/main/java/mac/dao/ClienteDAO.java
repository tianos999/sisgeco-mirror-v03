/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public class ClienteDAO implements ClienteDAOLocal {

    @Override
    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(Session s, String tipoDoc, String numDoc) {
        //mac_TableBeanBinding_Deudas_Cliente deudasCliente
        Query consulta = s.getNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente").setString(0, tipoDoc).setString(1, numDoc);
        return (mac_TableBeanBinding_Deudas_Cliente) consulta.uniqueResult();
    }

    @Override
    public Boolean buscarClienteReportadoInfocorp(Session s, String tipoDoc, String numDoc) throws Exception {
        Query consulta = s.createSQLQuery("select * from tb_cliente_notificado_infocorp where trim(id_tipo_documento_t)=? and trim(id_cliente)=? and es_vigente=true").setString(0, tipoDoc).setString(1, numDoc);
        List l = consulta.list();
        return !l.isEmpty();
    }

    @Override
    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(Session s, String tipoDoc, String numDoc) throws HibernateException {
        List<mac_TableBeanBinding_Deudas_Cliente> list = null;
        Query q = s.getNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente").setString(0, tipoDoc).setString(1, numDoc);
        list = q.list();
        return list;
    }
}
