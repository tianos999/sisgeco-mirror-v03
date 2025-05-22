/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.dao.entity.AbstractFacade;
import comercial.entity.TbMotivoNota;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.AliasToBeanResultTransformer;
import to.TO_MotivoNota;

/**
 *
 * @author Angel
 */
public class TbMotivoNotaFacade extends AbstractFacade<TbMotivoNota> implements TbMotivoNotaFacadeLocal {

    public TbMotivoNotaFacade() {
        super(TbMotivoNota.class);
    }

    @Override
    public List<TO_MotivoNota> findAllTOByTipoNota(Session s, String tipoNota) {
        Criteria filtro = s.createCriteria(TbMotivoNota.class);
        filtro.add(Restrictions.eq("flagVigente", Boolean.TRUE));
        filtro.add(Restrictions.eq("idTipoNota", tipoNota));
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idMotivoT"), "id")
                .add(Projections.property("descripcionMotivo"), "descripcion"));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_MotivoNota.class));
        return filtro.list();
    }
}
