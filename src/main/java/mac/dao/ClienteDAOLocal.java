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
public interface ClienteDAOLocal {

    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(Session s, String tipoDoc, String numDoc);
    
    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(Session s, String tipoDoc, String numDoc) throws HibernateException;
    
    public Boolean buscarClienteReportadoInfocorp(Session s,String tipoDoc, String numDoc) throws Exception;
}
