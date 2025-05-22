/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbOficioRpta;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbOficioRptaFacadeLocal {
    
    void create(Session s,TbOficioRpta tbOficioRpta)throws Exception;

    void edit(Session s,TbOficioRpta tbOficioRpta)throws Exception;

    void remove(Session s,TbOficioRpta tbOficioRpta)throws Exception;

    TbOficioRpta find(Session s,Object id)throws Exception;

    List<TbOficioRpta> findAll(Session s)throws Exception;
}
