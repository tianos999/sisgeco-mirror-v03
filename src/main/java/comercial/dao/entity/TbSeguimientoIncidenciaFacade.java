/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSeguimientoIncidencia;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author aandres
 */
@Repository
public class TbSeguimientoIncidenciaFacade extends AbstractFacade<TbSeguimientoIncidencia> implements TbSeguimientoIncidenciaFacadeLocal {

    public TbSeguimientoIncidenciaFacade() {
        super(TbSeguimientoIncidencia.class);
    }

    @Override
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Session s, Long numIncidencia) throws Exception {
        List<TbSeguimientoIncidencia> lista = null;
        try {
          
          String hql = """
                  FROM TbSeguimientoIncidencia as si 
                  where si.tbIncidencia.idCorrTbIncidencia = :numIncidencia 
                  order by si.fechaAccionRealizada DESC""";
          
            Query<TbSeguimientoIncidencia> consulta = s.createQuery(hql, TbSeguimientoIncidencia.class)
        		.setParameter("numIncidencia", numIncidencia);
            
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("getAccionesPorIncidencia-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

	@Override
	public List<TbSeguimientoIncidencia> findRange(int[] range) {
		return null;
	}

}
