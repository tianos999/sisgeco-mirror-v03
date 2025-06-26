/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;

import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbModelosCartasUsuario;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import mac.dao.ClienteDAOLocal;
import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public class BusinessCliente implements BusinessClienteLocal {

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
    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc, String numDoc) throws Exception {
        Session s = Sesion.getSesionComercial();
        mac_TableBeanBinding_Deudas_Cliente deudasCliente = null;
        try {
            TbCliente tbCliente = tbClienteFacadeLocal.find(s,new TbClientePK(tipoDoc, numDoc));
            if(tbCliente== null){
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
            lista = s.getNamedQuery("TbModelosCartasUsuario.findAll").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Override
    public List<mac_TableBeanBinding_Deudas_Cliente> getListaMac_TableBeanBinding_Deudas_Cliente(String tipoDoc,String numDoc) throws Exception {
        Session s = null;
        List<mac_TableBeanBinding_Deudas_Cliente> lista = null;
        try {
            s = Sesion.getSesionComercial();
            Query<mac_TableBeanBinding_Deudas_Cliente> sql = s.createNativeQuery(
            		"select * from sp_mac_buscar_deudas_cliente(?,?)", mac_TableBeanBinding_Deudas_Cliente.class);
            sql.setParameter(1, tipoDoc);
            sql.setParameter(2, numDoc);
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
            TbCliente tbCliente = tbClienteFacadeLocal.find(s,new TbClientePK(tipoDoc, numDoc));
            rpta= clienteDAOLocal.buscarClienteReportadoInfocorp(s, tipoDoc, numDoc);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

}