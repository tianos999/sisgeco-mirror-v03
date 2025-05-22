/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import static comercial.dao.entity.AbstractFacade.verlog;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbNota;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author Pk
 */
public class TbReciboElectronicoFacade extends AbstractFacade<TbComprobantePago> implements TbReciboElectronicoFacadeLocal{
    
    public TbReciboElectronicoFacade() {
        super(TbComprobantePago.class);
    }
    @Override
    public TbComprobantePago buscarReciboElectronico(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbComprobantePago tbComprobantePago = null;        
        try {
            //tbNota = (TbNota) s.createCriteria(TbNota.class).setFetchMode("", FetchMode.JOIN).add(Expression.eq("notaSerie", serie)).add(Expression.eq("notaCodigo", codigo)).add(Expression.eq("notaVerificacion", verificacion)).setMaxResults(1).uniqueResult();
            tbComprobantePago = (TbComprobantePago) s.createCriteria(TbComprobantePago.class).add(Expression.eq("notaSerie", serie)).add(Expression.eq("notaCodigo", codigo)).add(Expression.eq("notaVerificacion", verificacion)).setMaxResults(1).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            tbComprobantePago = null;
            throw e;
        }
        return tbComprobantePago;
    }
    @Override
    public String getCodigoReciboElectronicoXIdCorrRecEle(Session s, long idCorrRecEle) throws RuntimeException {
        String codigoReciboEle = null;
        TbComprobantePago tbComprobantePago = null;
        try {
            tbComprobantePago = (TbComprobantePago) s.createCriteria(TbNota.class).add(Expression.eq("idCorrTbNota", idCorrRecEle)).setMaxResults(1).uniqueResult();
            codigoReciboEle=tbComprobantePago.getReccolSerie()+"-"+tbComprobantePago.getReccolCodigo()+"-"+tbComprobantePago.getReccolVerificacion();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            codigoReciboEle = null;
            throw e;
        }
        return codigoReciboEle;
    }
    
}
