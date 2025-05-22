/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredioDireccion;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
public class TbDireccionFacade extends AbstractFacade<TbPredioDireccion> implements TbDireccionFacadeLocal {

    public TbDireccionFacade() {
        super(TbPredioDireccion.class);
    }

    @Override
    public List<TbPredioDireccion> buscarDireccionbyDireccion(Session s,int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, Integer lote, Integer numero) throws Exception   {
        List<TbPredioDireccion> l1 = null;
        Query q=null;
        
        if (lote!=-1) {
            q=s.createQuery(" from TbPredioDireccion as o where o.idProvincia=? and o.idDistrito=? and o.tbZona.numZona=? and o.tbVia.numVia=? and manzana ilike %?% ")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, numZona)
                    .setInteger(3, numVia)
                    .setString(4, manzana)
                    ;
        } else {
            q=s.createQuery(" from TbPredioDireccion as o where o.idProvincia=? and o.idDistrito=? and o.tbZona.numZona=? and o.tbVia.numVia=? and o.numero=?  ")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, numZona)
                    .setInteger(3, numVia)
                    .setInteger(4, lote)
                    ;
            
        }
        l1=q.list();
        
        return l1;
    }
}
