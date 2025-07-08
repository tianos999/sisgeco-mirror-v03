/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbVia;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public class TbViaFacade extends AbstractFacade<TbVia> implements TbViaFacadeLocal{

    public TbViaFacade() {
        super( TbVia.class );
    }
    
    @Override
    public List<TbVia> findAllByRegCod(Session s,int provcod, int distcod) throws Exception{
        List<TbVia> lista = null;
        try {                        
            lista=s.createQuery("FROM TbVia t WHERE t.tbDistrito.tbDistritoPK.idProvincia =? and t.tbDistrito.tbDistritoPK.idDistrito= ?").setParameter(0, provcod).setParameter(1, distcod).list();            
        } catch (Exception e) {                        
            throw e;
        }
        return lista;

    }
}
