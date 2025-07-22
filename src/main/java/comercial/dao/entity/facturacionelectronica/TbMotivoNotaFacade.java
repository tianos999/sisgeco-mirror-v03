/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbMotivoNota;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.transform.AliasToBeanResultTransformer;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import to.TO_MotivoNota;

/**
 *
 * @author Angel
 */
@Repository
public class TbMotivoNotaFacade extends AbstractFacade<TbMotivoNota> implements TbMotivoNotaFacadeLocal {

    public TbMotivoNotaFacade() {
        super(TbMotivoNota.class);
    }

    @Override
    public List<TO_MotivoNota> findAllTOByTipoNota(Session s, String tipoNota) {
        
    	String hql = """
				FROM TbMotivoNota 
				WHERE flagVigente = :flagVigente 
				AND idTipoNota = :idTipoNota
				ORDER BY descripcionMotivo""";
    	
    	Query filtro = s.createQuery(hql, TbMotivoNota.class);
        filtro.setParameter("flagVigente", Boolean.TRUE);
        filtro.setParameter("idTipoNota", tipoNota);
        
        // TO DO
        /*
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idMotivoT"), "id")
                .add(Projections.property("descripcionMotivo"), "descripcion"));
		*/
        
        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_MotivoNota.class));// TODO JAFETH
        return filtro.list();
    }

	@Override
	public List<TbMotivoNota> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
