/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConceptoPrioridadPagoXCuotaConvenio;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbConceptoPrioridadPagoXCuotaConvenioFacadeLocal {
    
    void create(Session s, TbConceptoPrioridadPagoXCuotaConvenio conceptoPrioridadPagoXCuotaConvenio) throws RuntimeException;

    void edit(Session s, TbConceptoPrioridadPagoXCuotaConvenio conceptoPrioridadPagoXCuotaConvenio) throws RuntimeException;

    void remove(Session s, TbConceptoPrioridadPagoXCuotaConvenio conceptoPrioridadPagoXCuotaConvenio) throws RuntimeException;

    TbConceptoPrioridadPagoXCuotaConvenio find(Session s, Object id);

    List<TbConceptoPrioridadPagoXCuotaConvenio> findAll(Session s);

    List<TbConceptoPrioridadPagoXCuotaConvenio> findRange(int[] range);

    int count(Session s);
}
