/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbUbigeo;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.AliasToBeanResultTransformer;
import to.TO_Ubigeo;

/**
 *
 * @author jacostap
 */
public class TbUbigeoFacade extends AbstractFacade<TbUbigeo> implements TbUbigeoFacadeLocal{

    public TbUbigeoFacade() {
        super(TbUbigeo.class);
    }

    @Override
    public List<TO_Ubigeo> findAllTOByTipo(Session s,String tipo) {
        Criteria filtro = s.createCriteria(TbUbigeo.class);
        filtro.add(Restrictions.eq("flagVigente", Boolean.TRUE));
        filtro.add(Restrictions.eq("idTipoUbigeoT", tipo));
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idUbigeo"), "otroCampo")
                .add(Projections.property("codUbigeo"), "id")
                .add(Projections.property("nombre"), "descripcion"));
        
        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_Ubigeo.class));
        return filtro.list();
        
    }
}
