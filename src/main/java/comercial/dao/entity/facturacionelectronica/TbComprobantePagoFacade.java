/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbComprobantePago;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author jacostap
 */
public class TbComprobantePagoFacade extends AbstractFacade<TbComprobantePago> implements TbComprobantePagoFacadeLocal{

    public TbComprobantePagoFacade() {
        super(TbComprobantePago.class);
    }
    
    @Override
    public TbComprobantePago buscarComprobantePorCodigo(Session s, String serie, String codigo, String verificacion) throws Exception {
        return (TbComprobantePago) s.createCriteria(TbComprobantePago.class)
                .add(Restrictions.eq("reccolSerie", serie)).add(Restrictions.eq("reccolCodigo", codigo)).add(Restrictions.eq("reccolVerificacion", verificacion))
                .uniqueResult();
    }
}
