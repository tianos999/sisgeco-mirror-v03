/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAmbitoTarifarioCategoria;
import java.util.List;
import org.hibernate.Session;

public interface TbAmbitoTarifarioCategoriaFacadeLocal {

    void create(Session s, TbAmbitoTarifarioCategoria TbAmbitoTarifarioCategoria) throws RuntimeException;

    void edit(Session s, TbAmbitoTarifarioCategoria TbAmbitoTarifarioCategoria) throws RuntimeException;

    void remove(Session s, TbAmbitoTarifarioCategoria TbAmbitoTarifarioCategoria) throws RuntimeException;

    TbAmbitoTarifarioCategoria find(Session s, Object id);

    List<TbAmbitoTarifarioCategoria> findAll(Session s);

    List<TbAmbitoTarifarioCategoria> findRange(int[] range);

    int count(Session s);
}
