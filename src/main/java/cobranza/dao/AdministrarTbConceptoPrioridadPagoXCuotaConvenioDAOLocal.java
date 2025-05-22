/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.dao;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface AdministrarTbConceptoPrioridadPagoXCuotaConvenioDAOLocal {

    public List<TbConceptoPrioridadPagoXCuotaConvenio> buscarConceptoPrioridad(Session s) throws Exception;

    public boolean guardaConceptoPrioridad(Long id_concepto, Integer prioridad) throws Exception;
    
    public TbConceptoPrioridadPagoXCuotaConvenio buscarConceptoPorPrioridad(Session s, Integer prioridad) throws Exception ;
}
