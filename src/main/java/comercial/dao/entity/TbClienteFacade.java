package comercial.dao.entity;

import comercial.entity.TbCliente;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbClienteFacade extends AbstractFacade<TbCliente> implements TbClienteFacadeLocal {

    public TbClienteFacade() {
        super(TbCliente.class);
    }

    @Override
    public List<TbCliente> findAllByRegCod(Session s,String idCliente) throws Exception {
        return s.createQuery("from TbCliente as o where o.tbClientePK.idCliente = :idCliente", TbCliente.class)
            .setParameter("idCliente", idCliente).getResultList();
    }
}
