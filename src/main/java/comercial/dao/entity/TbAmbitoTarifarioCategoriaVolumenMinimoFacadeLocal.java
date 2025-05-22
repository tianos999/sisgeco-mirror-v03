/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAmbitoTarifarioCategoriaVolumenMinimo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author kelly
 */
public interface TbAmbitoTarifarioCategoriaVolumenMinimoFacadeLocal {

    void create(Session s,TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo) throws Exception;

    void edit(Session s,TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo) throws Exception;

    void remove(Session s,TbAmbitoTarifarioCategoriaVolumenMinimo tbAmbitoTarifarioCategoriaVolumenMinimo) throws Exception;

    TbAmbitoTarifarioCategoriaVolumenMinimo find(Session s,Object id);

    List<TbAmbitoTarifarioCategoriaVolumenMinimo> findAll(Session s);

    List<TbAmbitoTarifarioCategoriaVolumenMinimo> findRange(int[] range);

    int count(Session s);
}
