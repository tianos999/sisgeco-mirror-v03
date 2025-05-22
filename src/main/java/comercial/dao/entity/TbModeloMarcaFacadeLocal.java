/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbModeloMarca;
import java.util.List;
import org.hibernate.Session;

public interface TbModeloMarcaFacadeLocal {

    public void create(Session s, TbModeloMarca tbModeloMarca) throws Exception;

    public void edit(Session s, TbModeloMarca tbModeloMarca) throws Exception;

    public void remove(Session s, TbModeloMarca tbModeloMarca) throws Exception;

    public TbModeloMarca find(Session s, Object id);

    public List<TbModeloMarca> findAll(Session s);

    public int count(Session s);

    public TbModeloMarca buscarModeloMarca(Session s, String idMarca, String idModelo) throws Exception;
}
