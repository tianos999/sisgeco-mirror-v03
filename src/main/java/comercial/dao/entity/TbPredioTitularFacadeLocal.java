/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredioTitular;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbPredioTitularFacadeLocal {

    void create(Session s, TbPredioTitular tbPredioTitular) throws Exception;

    void edit(Session s, TbPredioTitular tbPredioTitular) throws Exception;

    void remove(Session s, TbPredioTitular tbPredioTitular) throws Exception;

    TbPredioTitular find(Session s, Object id);

    List<TbPredioTitular> findAll(Session s);

    List<TbPredioTitular> findRange(int[] range);

    int count(Session s);
}
