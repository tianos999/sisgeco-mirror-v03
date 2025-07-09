package comercial.dao.entity;

import comercial.entity.TbNota;
import comercial.entity.TbReciboColateral;
import comercial.helper.Parametro;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbNotaFacade extends AbstractFacade<TbNota> implements TbNotaFacadeLocal {

    public TbNotaFacade() {
        super(TbNota.class);
    }
    
    @Override
    public TbNota findXReciboColateral(Session s, TbReciboColateral tbReciboColateral) {
    	
    	String hql = """
			FROM TbNota n 
			WHERE n.tbReciboColateral.idCorrReccol = :tbReciboColateral.idCorrReccol""";
    	
        return (TbNota) s.createQuery(hql, TbNota.class)
    		.setParameter("tbReciboColateral.idCorrReccol", tbReciboColateral.getIdCorrReccol())
            .uniqueResult();
    }
    
    @Override
    public TbNota buscarNotaPagoXNumInscripcionAndEstado(Session s, Long numInscripcion, Short idEstadoNotaT) {
    	
    	String hql = """
			FROM TbNota n
			WHERE n.numInscripcion = :numInscripcion
			AND n.idEstadoNotaT = :idEstadoNotaT
			AND n.idTipoNota = :idTipoNota
			ORDER BY n.idCorrTbNota DESC
			""";
    	
        return (TbNota )s.createQuery(hql, TbNota.class)
        		.setParameter("numInscripcion", numInscripcion)
                .setParameter("idEstadoNotaT", idEstadoNotaT)
                .setParameter("idTipoNota", (short)Parametro.IdTipoNotaT_PAGO.getInt())
                .uniqueResult();
    }

	@Override
	public List<TbNota> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
