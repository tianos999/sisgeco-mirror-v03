package comercial.dao.entity;

import comercial.entity.TbSupervisor;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbSupervisorFacade extends AbstractFacade<TbSupervisor> implements TbSupervisorFacadeLocal {

    public TbSupervisorFacade() {
        super(TbSupervisor.class);
    }

    @Override
    public TbSupervisor buscar(Session s, String dniUsuario) throws RuntimeException {
        return s.createQuery("from TbSupervisor as o where o.dniSupervisor = :dniUsuario", TbSupervisor.class).setParameter("dniUsuario", dniUsuario).uniqueResult();
    }

    @Override
    public List<TbSupervisor> buscarPorOficina(Session s, long idOficina) {
        return s.createQuery("from TbSupervisor as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion = :idOficina", TbSupervisor.class).setParameter("idOficina", idOficina).list();
    }
}
