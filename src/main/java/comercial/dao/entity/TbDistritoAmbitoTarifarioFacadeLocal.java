/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDistritoAmbitoTarifario;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbDistritoAmbitoTarifarioFacadeLocal {

    public void create(Session s, TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario) throws Exception;

    public void edit(Session s, TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario) throws Exception;

    public void remove(Session s, TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario) throws Exception;

    public TbDistritoAmbitoTarifario find(Session s, Object id);

    public List<TbDistritoAmbitoTarifario> findAll(Session s);

    public List<TbDistritoAmbitoTarifario> findRange(int[] range);

    public int count(Session s);
}
