package comercial.dao.entity;

import comercial.entity.TbDistritoPK;
import comercial.entity.TbSectorOperacional;
import java.util.List;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author cesar
 * 
 */
public class TbSectorOperacionalFacade extends AbstractFacade<TbSectorOperacional> implements TbSectorOperacionalFacadeLocal {

    public TbSectorOperacionalFacade() {
        super(TbSectorOperacional.class);
    }

    @Override
    public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbSectorOperacional> lista;
        Criteria cq = s.createCriteria(TbSectorOperacional.class);
        Order orderIdSector = Order.asc("tbSectorOperacionalPK.idCorrSectorOperacional");
        Order orderIdProvincia = Order.asc("tbSectorOperacionalPK.idProvincia");
        Order orderIdDistrito = Order.asc("tbSectorOperacionalPK.idDistrito");
        cq = cq.add(Restrictions.eq("tbSectorOperacionalPK.idProvincia", idProvincia));
        cq = cq.add(Restrictions.eq("tbSectorOperacionalPK.idDistrito", idDistrito));
        cq.addOrder(orderIdProvincia).addOrder(orderIdDistrito).addOrder(orderIdSector);
        lista = cq.list();
        return lista;
    }

}
