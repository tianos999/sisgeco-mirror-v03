/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadProgramaPuntosPrueba;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadProgramaPuntosPruebaFacadeLocal {

    void create(Session s, TbControlCalidadProgramaPuntosPrueba tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadProgramaPuntosPrueba tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadProgramaPuntosPrueba tbAccion) throws Exception;

    TbControlCalidadProgramaPuntosPrueba find(Session s, Object id);

    List<TbControlCalidadProgramaPuntosPrueba> findAll(Session s);

    List<TbControlCalidadProgramaPuntosPrueba> findRange(int[] range);

    int count(Session s);
}
