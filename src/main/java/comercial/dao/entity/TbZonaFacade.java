/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbZona;
import java.util.List;
import org.hibernate.Session;


public class TbZonaFacade extends AbstractFacade<TbZona> implements TbZonaFacadeLocal {

    public TbZonaFacade() {
        super( TbZona.class );
    }
    
    @Override
    public List<TbZona> findAllByRegCod(Session s, int provcod,int distcod )throws Exception {
         List<TbZona> lista = null;
        try {
                        
            lista=s.createQuery("from TbZona as o where o.tbZonaPK.idProvincia = ?"
                 + " and o.tbZonaPK.idDistrito=?").setParameter(0, provcod).setParameter(1,distcod).list();            
        } catch (Exception e) {
            throw e;
        }
        return lista;

    }
}
