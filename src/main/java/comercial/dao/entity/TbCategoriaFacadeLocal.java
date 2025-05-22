/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCategoria;
import java.util.List;
import org.hibernate.Session;

public interface TbCategoriaFacadeLocal {

    public void create(Session s, TbCategoria tbCategoria) throws RuntimeException;

    public void edit(Session s, TbCategoria tbCategoria) throws RuntimeException;

    public void remove(Session s, TbCategoria tbCategoria) throws RuntimeException;

    public TbCategoria find(Session s, Object id);

    public List<TbCategoria> findAll(Session s);

    public List<TbCategoria> findRange(int[] range);

    public int count(Session s);

    public List<TbCategoria> buscarCategoriaPorAmbito(Session s, int idAmbito) throws RuntimeException;

    public List<TbCategoria> buscarPorCategoriaYAmbito(Session s, int idCategoria, int idAmbito) throws RuntimeException;

    public boolean buscarCategoriaPorDescripcion(Session s, String descripcion) throws RuntimeException;
}
