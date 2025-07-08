/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbManzana;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */

public class TbManzanaFacade extends AbstractFacade<TbManzana> implements TbManzanaFacadeLocal {
    
    public TbManzanaFacade() {
        super(TbManzana.class);
    }
    
    @Override
    public List<TbManzana> findManzanabyProviDistSector(Session s, int provincia,int distrito,int sector ) throws Exception{
         List<TbManzana> lista = null;         
        lista=s.createQuery("from TbManzana as o where o.tbManzanaPK.idProvincia =? and o.tbManzanaPK.idDistrito= ? and o.tbManzanaPK.idSectorComercial= ?").setParameter(0, provincia).setParameter(1, distrito).setParameter(2, sector).list();
        return lista;
    }
    

}
