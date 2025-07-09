/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
        Query q=null;
        
        if (lote!=-1) {
            q=s.createQuery(" from TbPredioDireccion as o where o.idProvincia=? and o.idDistrito=? and o.tbZona.numZona=? and o.tbVia.numVia=? and manzana ilike %?% ")
                    .setParameter(0, idProvincia)
                    .setParameter(1, idDistrito)
                    .setParameter(2, numZona)
                    .setParameter(3, numVia)
                    .setParameter(4, manzana)
                    ;
        } else {
            q=s.createQuery(" from TbPredioDireccion as o where o.idProvincia=? and o.idDistrito=? and o.tbZona.numZona=? and o.tbVia.numVia=? and o.numero=?  ")
                    .setParameter(0, idProvincia)
                    .setParameter(1, idDistrito)
                    .setParameter(2, numZona)
                    .setParameter(3, numVia)
                    .setParameter(4, lote)
                    ;
            
        }
        l1=q.list();
        
        return l1;
    }

	@Override
	public List<TbPredioDireccion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
