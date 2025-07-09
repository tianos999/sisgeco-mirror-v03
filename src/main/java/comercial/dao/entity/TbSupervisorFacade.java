/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
        TbSupervisor supervisor = null;
        supervisor = (TbSupervisor) s.createQuery("from TbSupervisor as o where o.dniSupervisor=?").setParameter(0, dniUsuario).uniqueResult();
        return supervisor;
    }

    @Override
    public List<TbSupervisor> buscarPorOficina(Session s, long idOficina) {
        List<TbSupervisor> lista = null;
        lista = s.createQuery("from TbSupervisor as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion=?").setParameter(0, idOficina).list();
        return lista;
    }
}
