/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCategoriaTasasConvenioPK;
import java.util.List;
import org.hibernate.Session;

public interface TbCategoriaTasasConvenioFacadeLocal {

    public void create(Session s, TbCategoriaTasasConvenio tbCategoriaTasasConvenio) throws RuntimeException;

    public void edit(Session s, TbCategoriaTasasConvenio tbCategoriaTasasConvenio) throws RuntimeException;

    public void remove(Session s, TbCategoriaTasasConvenio tbCategoriaTasasConvenio) throws RuntimeException;

    public TbCategoriaTasasConvenio find(Session s, Object id);

    public List<TbCategoriaTasasConvenio> findAll(Session s);

    public List<TbCategoriaTasasConvenio> findRange(int[] range);

    public int count(Session s);
    
    public TbCategoriaTasasConvenio buscar(Session s, TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK);
}
