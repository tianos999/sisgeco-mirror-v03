/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.facade;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;

/**
 *
 * @author cesar
 */
public interface AdministrarTbConceptoPrioridadPagoXCuotaConvenioFacadeLocal {

    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception;
    
    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception;
}
