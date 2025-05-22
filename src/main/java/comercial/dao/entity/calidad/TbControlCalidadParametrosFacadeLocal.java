/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadParametros;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadParametrosFacadeLocal {

    void create(Session s, TbControlCalidadParametros tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadParametros tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadParametros tbAccion) throws Exception;

    TbControlCalidadParametros find(Session s, Object id);

    List<TbControlCalidadParametros> findAll(Session s);

    List<TbControlCalidadParametros> findRange(int[] range);

    int count(Session s);
    
    List<TbControlCalidadParametros> listarTodosTbControlCalidadParametrosFacade(Session s);//ordenados ascendentemente por id
    
    List<TbControlCalidadParametros> listarTodosTbControlCalidadParametrosFacadeOrderDescripcion(Session s);//ordenados ascendentemente por nombre
    
    
}
