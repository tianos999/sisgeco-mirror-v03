package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author cesar
 * 
 */
public class TbSectorComercialFacade extends AbstractFacade<TbSectorComercial> implements TbSectorComercialFacadeLocal {

    public TbSectorComercialFacade() {
        super(TbSectorComercial.class);
    }

    @Override
    public List<TbSectorComercial> buscaSectoresComerciales(Session s, int idProvincia, int idDistrito) throws Exception {

        List<TbSectorComercial> lista;
        Criteria cq = s.createCriteria(TbSectorComercial.class);
        Order orderIdSector = Order.asc("tbSectorComercialPK.idSectorComercial");
        Order orderIdProvincia = Order.asc("tbSectorComercialPK.idProvincia");
        Order orderIdDistrito = Order.asc("tbSectorComercialPK.idDistrito");
        cq = cq.add(Restrictions.eq("tbSectorComercialPK.idProvincia", idProvincia));
        cq = cq.add(Restrictions.eq("tbSectorComercialPK.idDistrito", idDistrito));
        cq = cq.add(Restrictions.eq("habilitado", Boolean.TRUE));
        cq.addOrder(orderIdProvincia).addOrder(orderIdDistrito).addOrder(orderIdSector);
        lista = cq.list();
        return lista;
    }

    @Override
    public Integer getMaxSector(Session s, int idProvincia, int idDistrito) throws Exception {
        Integer maximo = null;
        Criteria cq = s.createCriteria(TbSectorComercial.class).add(Expression.eq("tbSectorComercialPK.idProvincia", idProvincia)).add(Expression.eq("tbSectorComercialPK.idDistrito", idDistrito)).setProjection(Projections.projectionList().add(Projections.max("tbSectorComercialPK.idSectorComercial")));
        if (cq.uniqueResult() != null) {
            maximo = Integer.parseInt(cq.uniqueResult().toString());
        }        
        return maximo;
    }    
}
