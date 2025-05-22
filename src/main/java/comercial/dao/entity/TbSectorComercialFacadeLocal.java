/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbSectorComercialFacadeLocal {

    void create(Session s,TbSectorComercial tbSectorComercial) throws Exception;

    void edit(Session s,TbSectorComercial tbSectorComercial) throws Exception;

    void remove(Session s,TbSectorComercial tbSectorComercial) throws Exception;    

    TbSectorComercial find(Session s,Object id);

    List<TbSectorComercial> findAll(Session s);

    List<TbSectorComercial> findRange(int[] range);

    int count(Session s);

    List<TbSectorComercial> buscaSectoresComerciales(Session s,int idProvincia, int idDistrito) throws Exception;
    
    public Integer getMaxSector(Session s,int idProvincia, int idDistrito) throws Exception;    

}
