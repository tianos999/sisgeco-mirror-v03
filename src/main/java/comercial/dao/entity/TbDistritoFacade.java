/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbDistrito;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.type.StandardBasicTypes;

/**
 *
 * @author Propietario
 */
public class TbDistritoFacade extends AbstractFacade<TbDistrito> implements TbDistritoFacadeLocal{

    public TbDistritoFacade() {
        super(TbDistrito.class);
    }
    
    @Override
    public List<TbDistrito> findAllByRegCod(Session s, int regcod ) throws Exception{
      List<TbDistrito> lista = null;
        try {
                        
            lista=s.createQuery("from TbDistrito as o where o.tbDistritoPK.idProvincia =?").setParameter(0, regcod).list();
        } catch (Exception e) {            
            throw e; // or display error message
        }
        return lista;
    }
    
    @Override
    public List<Integer> getIdsDistritosDeLocalidad(Session s, int idProvincia, int idDistrito) throws Exception {
        List<Integer> idsDistritos = s.createNativeQuery("SELECT id_distrito FROM tb_distrito WHERE id_corr_localidad = ("
                + "SELECT id_corr_localidad FROM tb_distrito WHERE id_provincia = ? and id_distrito = ? )")
                .addScalar("id_distrito", StandardBasicTypes.INTEGER)
                .setParameter(0, idProvincia).setParameter(1, idDistrito).list();
        return idsDistritos;
    }
}
