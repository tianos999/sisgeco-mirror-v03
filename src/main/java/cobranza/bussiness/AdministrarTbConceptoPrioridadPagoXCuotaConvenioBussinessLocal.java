/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.bussiness;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;

/**
 *
 * @author cesar
 */
public interface AdministrarTbConceptoPrioridadPagoXCuotaConvenioBussinessLocal {

    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad() throws Exception;

    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception;
}
