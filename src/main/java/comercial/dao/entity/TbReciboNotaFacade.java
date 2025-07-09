package comercial.dao.entity;

import comercial.entity.TbNota;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pk
 */
@Repository
public class TbReciboNotaFacade extends AbstractFacade<TbNota> implements TbReciboNotaFacadeLocal{

    public TbReciboNotaFacade() {
        super(TbNota.class);
    }
    @Override
    public TbNota buscarReciboNota(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbNota tbNota = null;
        try {
        	
        	String hql = """
				from TbNota as o
				where o.notaSerie = :notaSerie
				and o.notaCodigo = :notaCodigo
				and o.notaVerificacion = :notaVerificacion
			""";
            
            tbNota = (TbNota) s.createQuery(hql, TbNota.class)
        		.setParameter("notaSerie", serie)
        		.setParameter("notaCodigo", codigo)
        		.setParameter("notaVerificacion", verificacion)
        		.setMaxResults(1)
        		.uniqueResult();
            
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
        	
        	String hql = """
				from TbNota as o
				where o.idCorrTbNota = :idCorrTbNota
			""";
        	
            tbNota = (TbNota) s.createQuery(hql, TbNota.class)
        		.setParameter("idCorrTbNota", idCorrNota)
        		.setMaxResults(1)
        		.uniqueResult();
            
            codigoReciboNota=tbNota.getNotaSerie()+"-"+tbNota.getNotaCodigo()+"-"+tbNota.getNotaVerificacion();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            codigoReciboNota = null;
            throw e;
        }
        return codigoReciboNota;
    }
	@Override
	public List<TbNota> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
