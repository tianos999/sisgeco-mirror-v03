/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao.modelo;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbHisconsfac;

/**
 *
 * @author vanessa
 */

public interface TbHisconsfacFacadeLocal {

    void create(Session s,TbHisconsfac tbHisconsfac);

    void edit(Session s,TbHisconsfac tbHisconsfac);

    void remove(Session s,TbHisconsfac tbHisconsfac);

    TbHisconsfac find(Session s,Object id);

    List<TbHisconsfac> findAll(Session s);

    List<TbHisconsfac> findRange(int[] range);

    int count(Session s);
}
