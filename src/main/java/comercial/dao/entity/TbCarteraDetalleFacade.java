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
        String sql = "FROM TbCarteraDetalle AS cd WHERE cd.tbCartera.idCorrCartera=? AND cd.tbCategoria.idCorrCategoria=? ORDER BY cd.nroRecibosDeuda asc";
        Query cq = s.createQuery(sql);
        cq.setParameter(0, idCorrCartera);
        cq.setParameter(1, idCorrCategoria);
        cq.setMaxResults(1);
        
        TbCarteraDetalle tbCarteraDetalle = (TbCarteraDetalle) cq.uniqueResult();
        if (tbCarteraDetalle == null) {
            throw new ExceptionComercial("ERROR EN CARTERA DETALLE (CARTERA " + idCorrCartera + ", CATEGORIA " + idCorrCategoria + "). NO EXISTEN DETALLES");
        }
        cantidad = tbCarteraDetalle.getNroRecibosDeuda();
        return cantidad;
    }

    @Override
    public TbCarteraDetalle buscar(Session s, long idCorrCartera, long idCorrCategoria, int nroRecibos) throws RuntimeException {
        TbCarteraDetalle tbCarteraDetalle = null;
        String sql = "FROM TbCarteraDetalle AS cd WHERE cd.tbCartera.idCorrCartera=? AND cd.tbCategoria.idCorrCategoria=? AND cd.nroRecibosDeuda<=? order by cd.nroRecibosDeuda desc";
        Query cq = s.createQuery(sql);
        cq.setParameter(0, idCorrCartera);
        cq.setParameter(1, idCorrCategoria);
        cq.setParameter(2, nroRecibos);
        cq.setMaxResults(1);
        tbCarteraDetalle = (TbCarteraDetalle) cq.uniqueResult();
        return tbCarteraDetalle;
    }

	@Override
	public List<TbCarteraDetalle> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
