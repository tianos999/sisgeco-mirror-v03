/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNota;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

/**
 *
 * @author pk
 */
public class TbReciboNotaFacade extends AbstractFacade<TbNota> implements TbReciboNotaFacadeLocal{

    public TbReciboNotaFacade() {
        super(TbNota.class);
    }
    @Override
    public TbNota buscarReciboNota(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbNota tbNota = null;        
        try {
            //tbNota = (TbNota) s.createCriteria(TbNota.class).setFetchMode("", FetchMode.JOIN).add(Expression.eq("notaSerie", serie)).add(Expression.eq("notaCodigo", codigo)).add(Expression.eq("notaVerificacion", verificacion)).setMaxResults(1).uniqueResult();
            tbNota = (TbNota) s.createCriteria(TbNota.class).add(Expression.eq("notaSerie", serie)).add(Expression.eq("notaCodigo", codigo)).add(Expression.eq("notaVerificacion", verificacion)).setMaxResults(1).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            tbNota = null;
            throw e;
        }
        return tbNota;
    }
    @Override
    public String getCodigoReciboNotaXIdCorrNota(Session s, long idCorrNota) throws RuntimeException {
        String codigoReciboNota = null;
        TbNota tbNota = null;
        try {
            tbNota = (TbNota) s.createCriteria(TbNota.class).add(Expression.eq("idCorrTbNota", idCorrNota)).setMaxResults(1).uniqueResult();
            codigoReciboNota=tbNota.getNotaSerie()+"-"+tbNota.getNotaCodigo()+"-"+tbNota.getNotaVerificacion();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            codigoReciboNota = null;
            throw e;
        }
        return codigoReciboNota;
    }
}
