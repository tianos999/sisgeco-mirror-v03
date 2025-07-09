/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOficinaRecaudacion;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbOficinaRecaudacionFacade extends AbstractFacade<TbOficinaRecaudacion> implements TbOficinaRecaudacionFacadeLocal {

    public TbOficinaRecaudacionFacade() {
        super(TbOficinaRecaudacion.class);
    }

    @Override
    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas(Session s) throws RuntimeException {
        List<TbOficinaRecaudacion> lista = null;

        lista = s.createQuery("from TbOficinaRecaudacion as o  where o.flagHabilitado=true").list();

        return lista;


    }
}
