/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.util.List;

import comercial.entity.TbModelosCartasUsuario;
import mac.business.BusinessClienteLocal;
import pojo.mac_TableBeanBinding_Deudas_Cliente;

/**
 *
 * @author test
 */
public class FacadeCliente implements FacadeClienteLocal {

    BusinessClienteLocal businessClienteLocal;

    public BusinessClienteLocal getBusinessClienteLocal() {
        return businessClienteLocal;
    }

    public void setBusinessClienteLocal(BusinessClienteLocal businessClienteLocal) {
        this.businessClienteLocal = businessClienteLocal;
    }

    @Override
    public mac_TableBeanBinding_Deudas_Cliente buscarDeudasCliente(String tipoDoc, String numDoc) throws Exception {
        return businessClienteLocal.buscarDeudasCliente(tipoDoc, numDoc);
    }

    @Override
    public List<TbModelosCartasUsuario> getListaTbModelosCartasUsuario() throws Exception {
        return businessClienteLocal.getListaTbModelosCartasUsuario();
    }

    @Override
    public Boolean buscarClienteReportadoInfocorp(String tipoDoc, String numDoc) throws Exception {
        return businessClienteLocal.buscarClienteReportadoInfocorp(tipoDoc, numDoc);
    }

    @Override
    public List<mac_TableBeanBinding_Deudas_Cliente> buscarDeudasClientes(String tipoDoc, String numDoc) throws Exception {
        return businessClienteLocal.getListaMac_TableBeanBinding_Deudas_Cliente(tipoDoc, numDoc);
    }
}
