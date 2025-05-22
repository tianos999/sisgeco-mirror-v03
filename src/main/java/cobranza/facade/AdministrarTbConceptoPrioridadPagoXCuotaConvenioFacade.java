/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.facade;

import cobranza.bussiness.AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;

/**
 *
 * @author cesar
 */
public class AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacade implements AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal {

    @Override
    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal.buscarConceptoPrioridad();
    }

    public AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal getAdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal() {
        return administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
    }

    public void setAdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal(AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal) {
        this.administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal = administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
    }
    @Override
    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception{
        return administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal.guardaConceptoPrioridad(id_concepto, prioridad);
    }

  
    
    private AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal administrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal;
}
