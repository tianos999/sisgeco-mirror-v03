/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecaudador;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbRecaudadorFacadeLocal {

    public void create(Session s, TbRecaudador tbRecaudador) throws RuntimeException;

    public void edit(Session s, TbRecaudador tbRecaudador) throws RuntimeException;

    public void remove(Session s, TbRecaudador tbRecaudador) throws RuntimeException;

    public TbRecaudador find(Session s, Object id) throws RuntimeException;
    
    public TbRecaudador buscar(Session s, String dniRecaudador) throws RuntimeException;

    public List<TbRecaudador> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
}
