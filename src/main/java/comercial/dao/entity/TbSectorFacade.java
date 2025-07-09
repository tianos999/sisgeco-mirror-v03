/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorFacade extends AbstractFacade<TbSectorComercial> implements TbSectorFacadeLocal {

    public TbSectorFacade() {
        super(TbSectorComercial.class);
    }
    @Override
    public List<TbSectorComercial> findAllByRegCod(Session s, int regcod,int zoncod ) throws Exception{
        List<TbSectorComercial> lista = null;
        try {
            lista=s.createQuery("from TbSectorComercial as o where o.tbSectorComercialPK.idProvincia =? and o.tbSectorComercialPK.idDistrito =?").setParameter(0, regcod).setParameter(1, zoncod).list();            
        } catch (RuntimeException e) {            
            throw e;
        }
        
        return lista;
    }
}
