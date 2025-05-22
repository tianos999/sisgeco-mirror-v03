/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbAmbitoTarifario;
import java.util.List;
import org.hibernate.Session;

public interface TbAmbitoTarifarioFacadeLocal {

    void create(Session s, TbAmbitoTarifario TbAmbitoTarifario) throws RuntimeException;

    void edit(Session s, TbAmbitoTarifario TbAmbitoTarifario) throws RuntimeException;

    void remove(Session s, TbAmbitoTarifario TbAmbitoTarifario) throws RuntimeException;

    TbAmbitoTarifario find(Session s, Object id);

    List<TbAmbitoTarifario> findAll(Session s);

    List<TbAmbitoTarifario> findRange(int[] range);

    int count(Session s);
}
