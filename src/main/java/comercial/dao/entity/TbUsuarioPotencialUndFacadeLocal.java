/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUsuarioPotencialUnd;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacos
 */
public interface TbUsuarioPotencialUndFacadeLocal {
    void create(Session s, TbUsuarioPotencialUnd tbUsuarioPotencialUnd) throws Exception;

    void edit(Session s, TbUsuarioPotencialUnd tbUsuarioPotencialUnd) throws Exception;

    void remove(Session s, TbUsuarioPotencialUnd tbUsuarioPotencialUnd) throws Exception;

    TbUsuarioPotencialUnd find(Session s, Object id);

    List<TbUsuarioPotencialUnd> findAll(Session s);

    List<TbUsuarioPotencialUnd> findRange(int[] range);

    int count(Session s);
}
