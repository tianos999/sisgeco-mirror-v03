/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCarteraDetalle;
import exceptions.ExceptionComercial;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
@Repository
public class TbCarteraDetalleFacade extends AbstractFacade<TbCarteraDetalle> implements TbCarteraDetalleFacadeLocal {

    public TbCarteraDetalleFacade() {
        super(TbCarteraDetalle.class);
    }

    @Override
    public int buscarCantidadMinimaRecibos(Session s, long idCorrCartera, long idCorrCategoria) {
        int cantidad = 0;
        String sql = """
            FROM TbCarteraDetalle AS cd 
            WHERE cd.tbCartera.idCorrCartera = :idCorrCartera 
            AND cd.tbCategoria.idCorrCategoria = :idCorrCategoria 
            ORDER BY cd.nroRecibosDeuda asc""";
        
        Query<TbCarteraDetalle> cq = s.createQuery(sql, TbCarteraDetalle.class);
        cq.setParameter("idCorrCartera", idCorrCartera);
        cq.setParameter("idCorrCategoria", idCorrCategoria);
        cq.setMaxResults(1);
        
        TbCarteraDetalle tbCarteraDetalle = cq.uniqueResult();
        if (tbCarteraDetalle == null) {
            throw new ExceptionComercial("ERROR EN CARTERA DETALLE (CARTERA " + idCorrCartera + ", CATEGORIA " + idCorrCategoria + "). NO EXISTEN DETALLES");
        }
        cantidad = tbCarteraDetalle.getNroRecibosDeuda();
        return cantidad;
    }

    @Override
    public TbCarteraDetalle buscar(Session s, long idCorrCartera, long idCorrCategoria, int nroRecibos) throws RuntimeException {
        TbCarteraDetalle tbCarteraDetalle = null;
        
        String sql = """
            FROM TbCarteraDetalle AS cd 
            WHERE cd.tbCartera.idCorrCartera = :idCorrCartera 
            AND cd.tbCategoria.idCorrCategoria = :idCorrCategoria 
            AND cd.nroRecibosDeuda <= :nroRecibos 
            order by cd.nroRecibosDeuda desc""";
        
        Query<TbCarteraDetalle> cq = s.createQuery(sql, TbCarteraDetalle.class);
        cq.setParameter("idCorrCartera", idCorrCartera);
        cq.setParameter("idCorrCategoria", idCorrCategoria);
        cq.setParameter("nroRecibos", nroRecibos);
        cq.setMaxResults(1);
        tbCarteraDetalle = cq.uniqueResult();
        return tbCarteraDetalle;
    }

	@Override
	public List<TbCarteraDetalle> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
