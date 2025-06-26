/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;

import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public class ClienteDAO implements ClienteDAOLocal {

    @Override
    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(Session s, String tipoDoc, String numDoc) {
        mac_TableBeanBinding_Deudas_Cliente mac = s.createNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente", mac_TableBeanBinding_Deudas_Cliente.class)
        		.setParameter(1, tipoDoc)
        		.setParameter(2, numDoc)
        		.uniqueResultOptional()
        		.orElse(null);
        
        return mac;
    }

    @Override
    public Boolean buscarClienteReportadoInfocorp(Session s, String tipoDoc, String numDoc) throws Exception {
        List<Object> result = s.createNativeQuery("select * from tb_cliente_notificado_infocorp where trim(id_tipo_documento_t)=? and trim(id_cliente)=? and es_vigente=true", Object.class)
        		.setParameter(0, tipoDoc)
        		.setParameter(1, numDoc)
        		.list();
        return !result.isEmpty();
    }

    @Override
    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(Session s, String tipoDoc, String numDoc) throws HibernateException {
        List<mac_TableBeanBinding_Deudas_Cliente> list = null;
        list = s.createNamedQuery("mac_TableBeanBinding_Deudas_Cliente.getDeudasCliente", mac_TableBeanBinding_Deudas_Cliente.class)
        		.setParameter(0, tipoDoc)
        		.setParameter(1, numDoc)
        		.list();
        return list;
    }
}
