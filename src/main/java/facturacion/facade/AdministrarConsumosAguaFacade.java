/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbAvanceCicloConsumoImporte;
import facturacion.bussiness.AdministrarConsumosAguaBusinessLocal;
import java.util.List;

/**
 *
 * @author kelly
 */
public class AdministrarConsumosAguaFacade implements AdministrarConsumosAguaFacadeLocal{
    AdministrarConsumosAguaBusinessLocal administrarConsumosAguaBusinessLocal;

    public AdministrarConsumosAguaBusinessLocal getAdministrarConsumosAguaBusinessLocal() {
        return administrarConsumosAguaBusinessLocal;
    }

    public void setAdministrarConsumosAguaBusinessLocal(AdministrarConsumosAguaBusinessLocal administrarConsumosAguaBusinessLocal) {
        this.administrarConsumosAguaBusinessLocal = administrarConsumosAguaBusinessLocal;
    }
    
    
    @Override
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception{
        return administrarConsumosAguaBusinessLocal.consultarAvanceConsumoAgua();
    }
}
