/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao.modelo;

import comercial.entity.TbPeriodo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author vanessa
 */

public interface TbPeriodoFacadeLocal {

    void create(Session s,TbPeriodo tbPeriodo);

    void edit(Session s,TbPeriodo tbPeriodo);

    void remove(Session s,TbPeriodo tbPeriodo);

    TbPeriodo find(Session s,Object id);

    List<TbPeriodo> findAll(Session s);

    List<TbPeriodo> findRange(int[] range);

    int count(Session s);
}
