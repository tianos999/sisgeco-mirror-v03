/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCiclo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbCicloFacadeLocal {

    void create(Session s,TbCiclo tbCiclo) throws Exception;

    void edit(Session s,TbCiclo tbCiclo) throws Exception;

    void remove(Session s,TbCiclo tbCiclo) throws Exception;

    TbCiclo find(Session s,Object id);

    List<TbCiclo> findAll(Session s);

    List<TbCiclo> findAll(Session s,int idProvincia, int idDistrito) throws Exception;

    List<TbCiclo> findRange(int[] range);

    int count(Session s);
    
    int count(Session s, int idProvincia, int idDistrito) throws Exception;
    
    List<TbCiclo> buscarCiclosVigentes(Session s,int idProvincia, int idDistrito) throws Exception;
}
