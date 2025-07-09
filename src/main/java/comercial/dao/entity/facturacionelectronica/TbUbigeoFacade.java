/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbUbigeo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.transform.AliasToBeanResultTransformer;
import org.springframework.stereotype.Repository;

import to.TO_Ubigeo;

/**
 *
 * @author jacostap
 */
@Repository
public class TbUbigeoFacade extends AbstractFacade<TbUbigeo> implements TbUbigeoFacadeLocal{

    public TbUbigeoFacade() {
        super(TbUbigeo.class);
    }

    @Override
    public List<TO_Ubigeo> findAllTOByTipo(Session s,String tipo) {
		if (tipo == null || tipo.isEmpty()) {
			throw new IllegalArgumentException("El parámetro tipo no puede ser nulo o vacío.");
		}
		
		String hql = """
		FROM TbUbigeo 
		WHERE flagVigente = :flagVigente 
		AND idTipoUbigeoT = :idTipoUbigeoT
		ORDER BY nombre""";
    			
        Query filtro = s.createQuery(hql, TbUbigeo.class);
        filtro.setParameter("flagVigente", Boolean.TRUE);
        filtro.setParameter("idTipoUbigeoT", tipo);
        
        // TO DO JAFETH
        /*
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idUbigeo"), "otroCampo")
                .add(Projections.property("codUbigeo"), "id")
                .add(Projections.property("nombre"), "descripcion"));
        */
        
        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_Ubigeo.class));
        return filtro.list();
        
    }

	@Override
	public List<TbUbigeo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
