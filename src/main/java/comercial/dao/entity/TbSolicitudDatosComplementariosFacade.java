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
          
          String hql = """
            from TbSolicitudDatosComplementarios as o 
            where o.tbSolicitudDatosComplementariosPK.numSolicitud = :numSolicitud""";
          
             lista = s.createQuery(hql, TbSolicitudDatosComplementarios.class)
                 .setParameter("numSolicitud", numSolicitud)
                 .list();
        } catch (RuntimeException e) {
            throw e;
        }
        
        return lista;
    }

	@Override
	public List<TbSolicitudDatosComplementarios> findRange(int[] range) {
		return null;
	}
}

