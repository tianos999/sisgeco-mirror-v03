/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbComportamientoComercial;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbComportamientoComercialFacadeLocal {

    public void create(Session s, TbComportamientoComercial tbComportamientoComercial) throws RuntimeException;

    public void edit(Session s, TbComportamientoComercial tbComportamientoComercial) throws RuntimeException;

    public void remove(Session s, TbComportamientoComercial tbComportamientoComercial) throws RuntimeException;

    public TbComportamientoComercial find(Session s, Object id);

    public List<TbComportamientoComercial> findAll(Session s);

    public int count(Session s);
}
