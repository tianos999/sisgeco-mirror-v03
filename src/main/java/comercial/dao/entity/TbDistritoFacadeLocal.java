/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDistrito;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface TbDistritoFacadeLocal {

    public void create(Session s, TbDistrito tbDistrito) throws Exception;

    public void edit(Session s, TbDistrito tbDistrito) throws Exception;

    public void remove(Session s, TbDistrito tbDistrito) throws Exception;

    public TbDistrito find(Session s, Object id);

    public List<TbDistrito> findAll(Session s);

    public int count(Session s);

    public List<comercial.entity.TbDistrito> findAllByRegCod(Session s, int regcod) throws Exception;
    
    public List<Integer> getIdsDistritosDeLocalidad(Session s, int idProvincia, int idDistrito) throws Exception;
}
