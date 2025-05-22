/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUsuarioPotencialNotificado;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacos
 */
public interface TbUsuarioPotencialNotificadoFacadeLocal {
    void create(Session s, TbUsuarioPotencialNotificado TbUsuarioPotencialNotificado) throws Exception;

    void edit(Session s, TbUsuarioPotencialNotificado TbUsuarioPotencialNotificado) throws Exception;

    void remove(Session s, TbUsuarioPotencialNotificado TbUsuarioPotencialNotificado) throws Exception;

    TbUsuarioPotencialNotificado find(Session s, Object id);

    List<TbUsuarioPotencialNotificado> findAll(Session s);

    List<TbUsuarioPotencialNotificado> findRange(int[] range);

    int count(Session s);
}
