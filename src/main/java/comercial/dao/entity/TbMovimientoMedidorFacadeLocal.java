/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMovimientoMedidor;
import java.util.List;
import org.hibernate.Session;

public interface TbMovimientoMedidorFacadeLocal {

    public void create(Session s, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public void edit(Session s, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public void remove(Session s, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public TbMovimientoMedidor find(Session s, Object id) throws RuntimeException;

    public List<TbMovimientoMedidor> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;
}
