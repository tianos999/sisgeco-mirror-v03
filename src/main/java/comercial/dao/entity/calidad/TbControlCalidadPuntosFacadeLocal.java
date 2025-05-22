/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadPuntos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadPuntosFacadeLocal {

    void create(Session s, TbControlCalidadPuntos tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadPuntos tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadPuntos tbAccion) throws Exception;

    TbControlCalidadPuntos find(Session s, Object id);

    List<TbControlCalidadPuntos> findAll(Session s);

    List<TbControlCalidadPuntos> findRange(int[] range);

    int count(Session s);
    
    List<TbControlCalidadPuntos> listarTodosTbControlCalidadPuntosFacade(Session s);//ordenados ascendentemente
}
