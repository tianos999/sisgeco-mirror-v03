/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author kelly
 */
public interface TbAmbitoTarifarioCategoriaVolumenesAsignadosFacadeLocal {
    
     void create(Session s,TbAmbitoTarifarioCategoriaVolumenesAsignados tbCiclo) throws Exception;

    void edit(Session s,TbAmbitoTarifarioCategoriaVolumenesAsignados tbCiclo) throws Exception;

    void remove(Session s,TbAmbitoTarifarioCategoriaVolumenesAsignados tbCiclo) throws Exception;

    TbAmbitoTarifarioCategoriaVolumenesAsignados find(Session s,Object id);

    List<TbAmbitoTarifarioCategoriaVolumenesAsignados> findAll(Session s);

    List<TbAmbitoTarifarioCategoriaVolumenesAsignados> findRange(int[] range);

    int count(Session s);
}
