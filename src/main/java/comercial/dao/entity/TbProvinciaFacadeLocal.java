/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProvincia;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface TbProvinciaFacadeLocal {

    public void create(Session s, TbProvincia tbProvincia) throws RuntimeException;

    public void edit(Session s, TbProvincia tbProvincia) throws RuntimeException;

    public void remove(Session s, TbProvincia tbProvincia) throws RuntimeException;

    public TbProvincia find(Session s, Object id) throws RuntimeException;

    public List<TbProvincia> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;
}
