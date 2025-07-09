/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbModeloMarca;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbModeloMarcaFacade extends AbstractFacade<TbModeloMarca> implements TbModeloMarcaFacadeLocal {

    public TbModeloMarcaFacade() {
        super(TbModeloMarca.class);
    }
    
    @Override
    public TbModeloMarca buscarModeloMarca(Session s,String idMarca, String idModelo) throws Exception {
        TbModeloMarca obj = null;
        try {
            
            List l= s.createQuery("from TbModeloMarca as o"
                    + " where o.tbModeloMarcaPK.idMarca =? "
                    + " and   o.tbModeloMarcaPK.idModelo=?").setParameter(0, idMarca).setParameter(1, idModelo).list();
            if(l.size()>0)
            obj = (TbModeloMarca)l.get(0);
        } catch (Exception e) {            
            throw e;
        }
        return obj;
    } 
}
