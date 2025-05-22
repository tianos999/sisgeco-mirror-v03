/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbCuentaBancaria;
import java.util.List;
import org.hibernate.Session;

public interface TbCuentaBancariaFacadeLocal {

    void create(Session s,TbCuentaBancaria tbCuentaBancaria) throws Exception;

    void edit(Session s,TbCuentaBancaria tbCuentaBancaria) throws Exception;

    void remove(Session s,TbCuentaBancaria tbCuentaBancaria) throws Exception;

    TbCuentaBancaria find(Session s,Object id);

    List<TbCuentaBancaria> findAll(Session s);

    List<TbCuentaBancaria> findRange(int[] range);

    int count(Session s);

}
