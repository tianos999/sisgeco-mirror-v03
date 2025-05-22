/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDescuentoPlanilla;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbDescuentoPlanillaFacadeLocal {

    void create(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla;

    void edit(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla;

    void remove(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla;

    TbDescuentoPlanilla find(Session s, Object id);

    List<TbDescuentoPlanilla> findAll(Session s);

    List<TbDescuentoPlanilla> findRange(int[] range);

    int count(Session s);
}
