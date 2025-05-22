/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredioDeudasPendientesRecibos;
import exceptions.ExceptionRecaudacion;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author test
 */
public class TbPredioDeudasPendientesRecibosFacade extends AbstractFacade<TbPredioDeudasPendientesRecibos> implements TbPredioDeudasPendientesRecibosFacadeLocal {

    public TbPredioDeudasPendientesRecibosFacade() {
        super(TbPredioDeudasPendientesRecibos.class);
    }

    @Override
    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Session s, Long idCorrRecfac) throws RuntimeException {
        TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos = null;
        try {
            tbPredioDeudasPendientesRecibos = (TbPredioDeudasPendientesRecibos)s.createCriteria(TbPredioDeudasPendientesRecibos.class).                    
            setFetchMode("tbReciboFacturacion", FetchMode.JOIN).add(Expression.eq("tbReciboFacturacion.idCorrRecfac", idCorrRecfac)).uniqueResult();

        } catch (HibernateException ex) {
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO DE FACTURACI&Oacute;N :"+ex.getMessage());
        }
        return tbPredioDeudasPendientesRecibos;
    }
}