/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;


import comercial.entity.TbFactibilidad;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbFactibilidadFacadeLocal {

    void create(Session s,TbFactibilidad tbFactibilidad) throws Exception;

    void edit(Session s,TbFactibilidad tbFactibilidad) throws Exception;

    void remove(Session s,TbFactibilidad tbFactibilidad) throws Exception;

    TbFactibilidad find(Session s,Object id);

    List<TbFactibilidad> findAll(Session s);

    List<TbFactibilidad> findRange(int[] range);

    int count(Session s);
    
    public  TbFactibilidad buscarFactiblidad(Session s,long num_solicitud);
}
