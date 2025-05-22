/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbGrupo;
import java.util.List;
import org.hibernate.Session;

public interface TbGrupoFacadeLocal {

    public void create(Session s, TbGrupo tbGrupo) throws Exception;

    public void edit(Session s, TbGrupo tbGrupo) throws Exception;

    public void remove(Session s, TbGrupo tbGrupo) throws Exception;

    public TbGrupo find(Session s, Object id);

    public List<TbGrupo> findAll(Session s);    

    public int count(Session s);

    public java.util.List<comercial.entity.TbGrupo> findAllByRegCod(Session s, int regcod) throws Exception;
}
