/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao.modelo;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbPeriodo;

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
