/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComprobantePagoDetalle;

/**
 *
 * @author jacostap
 */
public class TbComprobantePagoDetalleFacade extends AbstractFacade<TbComprobantePagoDetalle> implements TbComprobantePagoDetalleFacadeLocal{

    public TbComprobantePagoDetalleFacade() {
        super(TbComprobantePagoDetalle.class);
    }
}
