/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbNota;
import comercial.entity.TbReciboFacturacion;
import comercial.helper.Parametro;
import exceptions.ExceptionRecaudacion;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author jacosta
 */
public class TbReciboFacturacionFacade extends AbstractFacade<TbReciboFacturacion> implements TbReciboFacturacionFacadeLocal {

    public TbReciboFacturacionFacade() {
        super(TbReciboFacturacion.class);
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
            tbReciboFacturacion = (TbReciboFacturacion)s.createCriteria(TbReciboFacturacion.class).
                    add(Expression.eq("reccolSerie", serie)).
                    add(Expression.eq("reccolCodigo", codigo)).
                    add(Expression.eq("reccolVerificacion", verfi)).uniqueResult();

        } catch (HibernateException ex) {
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO DE FACTURACI&Oacute;N :"+ex.getMessage());
        }
        return tbReciboFacturacion;
    }
    
    @Override
    public TbReciboFacturacion buscarReciboXFlag(Session s, String serie, String codigo, String verfi, int flag) throws ExceptionRecaudacion {
        TbReciboFacturacion tbReciboFacturacion = null;
        String campo=(flag==1)?"flagAfectadoNota":(flag==2)?"flagEnConvenio":(flag==3)?"flagJudicial":(flag==4)?"flagSaneado":null;
        try {
            tbReciboFacturacion = (TbReciboFacturacion)s.createCriteria(TbReciboFacturacion.class).
                    add(Expression.eq("reccolSerie", serie)).
                    add(Expression.eq("reccolCodigo", codigo)).
                    add(Expression.eq("reccolVerificacion", verfi)).
                    add(Expression.eq(campo, true)).uniqueResult();

        } catch (HibernateException ex) {
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO DE FACTURACI&Oacute;N :"+ex.getMessage());
        }
        return tbReciboFacturacion;
    }
    
    @Override
    public int numRecibosFacturacionPendientesDeSuministro(Session s, Long numInscripcion) throws RuntimeException {
        int numRecibos = 0;
        List<TbReciboFacturacion> listRecibos;
        try{
            listRecibos = s.createCriteria(TbReciboFacturacion.class).add(Restrictions.eq("tbSuministro.numInscripcion", numInscripcion))
                    .add(Restrictions.eq("idEstadoReciboT", Short.parseShort(Parametro.IdEstadoPagoRF_PENDIENTE.getVal()))).list();
            if(listRecibos!=null && !listRecibos.isEmpty()){
                for(TbReciboFacturacion rf:listRecibos){
                    if(rf.getFlagAfectadoNota()){
                        TbNota tbNota = rf.getTbNota();
                        if(tbNota.getIdEstadoNotaT()==Parametro.IdEstadoPagoN_PENDIENTE.getInt()){
                            numRecibos ++;
                        }
                    }else{
                        numRecibos++;
                    }
                }
            }            
        }catch(Exception e){
            verlog.warn("numRecibosFacturacionPendientesDeSuministro",e);
        }
        return numRecibos;
    }
}
