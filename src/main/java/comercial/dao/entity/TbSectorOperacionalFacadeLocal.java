/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorOperacional;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbSectorOperacionalFacadeLocal {

    void create(Session s,TbSectorOperacional tbSectorOperacional) throws Exception;

    void edit(Session s,TbSectorOperacional tbSectorOperacional) throws Exception;

    void remove(Session s,TbSectorOperacional tbSectorOperacional) throws Exception;    

    TbSectorOperacional find(Session s,Object id);

    List<TbSectorOperacional> findAll(Session s);

    List<TbSectorOperacional> findRange(int[] range);

    int count(Session s);

    List<TbSectorOperacional> buscaSectoresOperacionales(Session s,int idProvincia, int idDistrito) throws Exception;

}
