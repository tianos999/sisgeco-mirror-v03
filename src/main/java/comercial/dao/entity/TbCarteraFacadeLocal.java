/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCartera;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author test
 */
public interface TbCarteraFacadeLocal {

    public void create(Session s, TbCartera tbCartera) throws Exception;

    public void edit(Session s, TbCartera tbCartera) throws Exception;
    
    public TbCartera buscar(Session s, int cantidadRecibos, int idClase);

    public void remove(Session s, TbCartera tbCartera) throws Exception;

    public TbCartera find(Session s, Object id);

    public List<TbCartera> findAll(Session s);

    public int count(Session s);
}
