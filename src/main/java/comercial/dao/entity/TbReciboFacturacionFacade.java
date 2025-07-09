package comercial.dao.entity;

import comercial.entity.TbNota;
import comercial.entity.TbReciboFacturacion;
import comercial.helper.Parametro;
import exceptions.ExceptionRecaudacion;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbReciboFacturacionFacade extends AbstractFacade<TbReciboFacturacion> implements TbReciboFacturacionFacadeLocal {

    public TbReciboFacturacionFacade() {
        super(TbReciboFacturacion.class);
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
        	
        	String hql = """
				from TbReciboFacturacion as o
				where o.reccolSerie = :reccolSerie
				and o.reccolCodigo = :reccolCodigo
				and o.reccolVerificacion = :reccolVerificacion
			""";
        	
            tbReciboFacturacion = (TbReciboFacturacion) s.createQuery(hql, TbReciboFacturacion.class).
                    setParameter("reccolSerie", serie).
                    setParameter("reccolCodigo", codigo).
                    setParameter("reccolVerificacion", verfi)
                    .uniqueResult();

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
        	
        	String hql = """
				from TbReciboFacturacion as o
				where o.reccolSerie = :reccolSerie
				and o.reccolCodigo = :reccolCodigo
				and o.reccolVerificacion = :reccolVerificacion
				and o.""".concat(campo).concat(" = :").concat(campo).concat("""
				""");
        	
            tbReciboFacturacion = (TbReciboFacturacion) s.createQuery(hql, TbReciboFacturacion.class)
				.setParameter("reccolSerie", serie)
				.setParameter("reccolCodigo", codigo)
				.setParameter("reccolVerificacion", verfi)
				.setParameter(campo, true)
				.uniqueResult();

        } catch (HibernateException ex) {
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO DE FACTURACI&Oacute;N :"+ex.getMessage());
        }
        return tbReciboFacturacion;
    }
    
    @Override
    public int numRecibosFacturacionPendientesDeSuministro(Session s, Long numInscripcion) throws RuntimeException {
        int numRecibos = 0;
        List<TbReciboFacturacion> listRecibos;
        try {
        	
        	String hql = """
				from TbReciboFacturacion as tbReciboFacturacion
				inner join fetch tbReciboFacturacion.tbSuministro as tbSuministro
				where tbSuministro.numInscripcion = :tbSuministro.numInscripcion
				and tbReciboFacturacion.idEstadoReciboT = :idEstadoReciboT
			""";
        	
            listRecibos = s.createQuery(hql, TbReciboFacturacion.class)
        		.setParameter("tbSuministro.numInscripcion", numInscripcion)
        		.setParameter("idEstadoReciboT", Short.parseShort(Parametro.IdEstadoPagoRF_PENDIENTE.getVal()))
				.list();
				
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

	@Override
	public List<TbReciboFacturacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
