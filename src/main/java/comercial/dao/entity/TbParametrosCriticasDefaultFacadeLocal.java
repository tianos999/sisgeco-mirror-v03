/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbParametrosCriticasDefault;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbParametrosCriticasDefaultFacadeLocal {

    void create(Session s, TbParametrosCriticasDefault tbOficioRpta) throws Exception;

    void edit(Session s, TbParametrosCriticasDefault tbOficioRpta) throws Exception;

    void remove(Session s, TbParametrosCriticasDefault tbOficioRpta) throws Exception;

    TbParametrosCriticasDefault find(Session s, Object id) throws Exception;

    List<TbParametrosCriticasDefault> findAll(Session s) throws Exception;
}
