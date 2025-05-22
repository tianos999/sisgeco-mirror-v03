/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbConexionAgua;
import java.util.List;
import org.hibernate.Session;

public interface TbConexionAguaFacadeLocal {

    void create(Session s,TbConexionAgua tbConexionAgua) throws Exception;

    void edit(Session s,TbConexionAgua tbConexionAgua) throws Exception;

    void remove(Session s,TbConexionAgua tbConexionAgua) throws Exception;

    TbConexionAgua find(Session s,Object id);

    List<TbConexionAgua> findAll(Session s);

    List<TbConexionAgua> findRange(int[] range);

    int count(Session s);

}
