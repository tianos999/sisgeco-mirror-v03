/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProgramaMantenimientoObras;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
public interface TbProgramaMantenimientoObrasFacadeLocal {
    void create(Session s, TbProgramaMantenimientoObras tbAccion) throws Exception;

    void edit(Session s, TbProgramaMantenimientoObras tbAccion) throws Exception;

    void remove(Session s, TbProgramaMantenimientoObras tbAccion) throws Exception;

    TbProgramaMantenimientoObras find(Session s, Object id);

    List<TbProgramaMantenimientoObras> findAll(Session s);

    List<TbProgramaMantenimientoObras> findRange(int[] range);

    int count(Session s);
    
}
