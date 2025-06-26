/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.util.List;

import comercial.entity.TbModelosCartasUsuario;
import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public interface BusinessClienteLocal {
    
    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc,String numDoc)throws Exception;;
    
    public List<TbModelosCartasUsuario> getListaTbModelosCartasUsuario() throws Exception;
    
   public List<mac_TableBeanBinding_Deudas_Cliente> getListaMac_TableBeanBinding_Deudas_Cliente(String tipoDoc,String numDoc) throws Exception;
    
    public Boolean buscarClienteReportadoInfocorp(String tipoDoc, String numDoc) throws Exception;
}
