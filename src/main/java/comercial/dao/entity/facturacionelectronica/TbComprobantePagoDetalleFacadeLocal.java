/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.entity.TbComprobantePagoDetalle;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbComprobantePagoDetalleFacadeLocal {
    void create(Session s, TbComprobantePagoDetalle tbComprobantePagoDetalle) throws Exception;

    void edit(Session s, TbComprobantePagoDetalle tbComprobantePagoDetalle) throws Exception;

    void remove(Session s, TbComprobantePagoDetalle tbComprobantePagoDetalle) throws Exception;

    TbComprobantePagoDetalle find(Session s, Object id);

    List<TbComprobantePagoDetalle> findAll(Session s);

    List<TbComprobantePagoDetalle> findRange(int[] range);

    int count(Session s);
}
