package comercial.dao.entity;

import comercial.entity.TbPredioDireccion;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbDireccionFacade extends AbstractFacade<TbPredioDireccion> implements TbDireccionFacadeLocal {

    public TbDireccionFacade() {
        super(TbPredioDireccion.class);
    }

    @Override
    public List<TbPredioDireccion> buscarDireccionbyDireccion(Session s,int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, Integer lote, Integer numero) throws Exception   {
        List<TbPredioDireccion> l1 = null;
        Query<TbPredioDireccion> q = null;
        
        String hql01 = """
          from TbPredioDireccion as o 
          where o.idProvincia = :idProvincia 
          and o.idDistrito = :idDistrito 
          and o.tbZona.numZona = :numZona 
          and o.tbVia.numVia = :numVia 
          and manzana ilike :manzana""";
        
        String hql02 = """
          from TbPredioDireccion as o 
          where o.idProvincia = :idProvincia 
          and o.idDistrito = :idDistrito 
          and o.tbZona.numZona = :numZona 
          and o.tbVia.numVia = :numVia 
          and o.numero = :lote""";
        
        if (lote!=-1) {
            q = s.createQuery(hql01, TbPredioDireccion.class)
              .setParameter("idProvincia", idProvincia)
              .setParameter("idDistrito", idDistrito)
              .setParameter("numZona", numZona)
              .setParameter("numVia", numVia)
              .setParameter("manzana", "%" + manzana + "%");
        } else {
            q = s.createQuery(hql02, TbPredioDireccion.class)
              .setParameter("idProvincia", idProvincia)
              .setParameter("idDistrito", idDistrito)
              .setParameter("numZona", numZona)
              .setParameter("numVia", numVia)
              .setParameter("lote", lote);  
        }
        
        l1 = q.list();
        
        return l1;
    }

	@Override
	public List<TbPredioDireccion> findRange(int[] range) {
		return null;
	}
}
