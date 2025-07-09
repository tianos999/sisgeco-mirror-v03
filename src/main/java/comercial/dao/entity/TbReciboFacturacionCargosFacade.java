package comercial.dao.entity;

import comercial.entity.TbReciboFacturacionCargos;
import exceptions.ExceptionRecaudacion;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author cesar
 */
@Repository
public class TbReciboFacturacionCargosFacade extends AbstractFacade<TbReciboFacturacionCargos> implements TbReciboFacturacionCargosFacadeLocal {

    public TbReciboFacturacionCargosFacade() {
        super(TbReciboFacturacionCargos.class);
    }
    
    @Override
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(Session s, long idCorrRecfac) throws ExceptionRecaudacion{
        List<TbReciboFacturacionCargos> list= new ArrayList<TbReciboFacturacionCargos>();
        try{
            
        	String hql = """
    			from TbReciboFacturacionCargos as tbReciboFacturacionCargos
				inner join fetch tbReciboFacturacionCargos.tbConceptos as tbConceptos
				where tbReciboFacturacionCargos.tbReciboFacturacion.idCorrRecfac = :tbReciboFacturacion.idCorrRecfac
				order by tbConceptos.idConcepto asc
			""";
        	
            list =  s.createQuery(hql, TbReciboFacturacionCargos.class)
        		.setParameter("tbReciboFacturacion.idCorrRecfac", idCorrRecfac)
        		.list();
            
        }catch(HibernateException ex){
            throw new ExceptionRecaudacion("ERROR AL CONSULTAR RECIBO FACTIRACION CARGOS "+ex.getMessage());
        }
        
        return list;         
    }
    
    
}
