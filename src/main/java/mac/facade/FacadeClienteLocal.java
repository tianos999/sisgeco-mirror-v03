/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.util.List;

import comercial.entity.TbModelosCartasUsuario;
import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public interface FacadeClienteLocal {

    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc, String numDoc) throws Exception;
    
    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(String tipoDoc, String numDoc) throws Exception;
      
    public List<TbModelosCartasUsuario> getListaTbModelosCartasUsuario() throws Exception;

    public Boolean buscarClienteReportadoInfocorp(String tipoDoc, String numDoc)  throws Exception ;
}
