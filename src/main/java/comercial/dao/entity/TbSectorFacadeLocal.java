/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;

public interface TbSectorFacadeLocal {

    public void create(Session s, TbSectorComercial tbSector) throws RuntimeException;

    public void edit(Session s, TbSectorComercial tbSector) throws RuntimeException;

    public void remove(Session s, TbSectorComercial tbSector) throws RuntimeException;

    public TbSectorComercial find(Session s, Object id) throws RuntimeException;

    public List<TbSectorComercial> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;

    public java.util.List<comercial.entity.TbSectorComercial> findAllByRegCod(Session s,int regcod, int zoncod)throws Exception;

}
