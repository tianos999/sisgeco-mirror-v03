/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudDatosComplementarios;
import java.util.List;
import jakarta.ejb.Stateless;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pablojesus
 */
@Stateless
@Repository
public class TbSolicitudDatosComplementariosFacade extends AbstractFacade<TbSolicitudDatosComplementarios> implements TbSolicitudDatosComplementariosFacadeLocal {

    public TbSolicitudDatosComplementariosFacade() {
            super(TbSolicitudDatosComplementarios.class);
    }
    
    @Override
    public List<TbSolicitudDatosComplementarios> findByNumSolicitud(Session s,long numSolicitud){
        List<TbSolicitudDatosComplementarios> lista = null;
        try {
             lista=s.createQuery("from TbSolicitudDatosComplementarios as o  where o.tbSolicitudDatosComplementariosPK.numSolicitud=?").setParameter(0, numSolicitud).list();
        } catch (RuntimeException e) {
            throw e;
        }
        
        return lista;
    }

	@Override
	public List<TbSolicitudDatosComplementarios> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}

