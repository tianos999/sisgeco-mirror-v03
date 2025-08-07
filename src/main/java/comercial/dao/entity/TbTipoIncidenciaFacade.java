package comercial.dao.entity;

import comercial.entity.TbTipoIncidencia;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author aandres
 */
@Repository
public class TbTipoIncidenciaFacade extends AbstractFacade<TbTipoIncidencia> implements TbTipoIncidenciaFacadeLocal {

    public TbTipoIncidenciaFacade() {
        super(TbTipoIncidencia.class);
    }

    @Override
    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(Session s, String idTipoIncidenciaT) throws Exception {
        List<TbTipoIncidencia> lista = null;
        try {
          
          String hql = """
                  FROM TbTipoIncidencia as ti 
                  where ti.idTipoIncidenciaT= :idTipoIncidencia 
                  order by ti.idCorrTipoIncidencia""";
          
            Query<TbTipoIncidencia> consulta = s.createQuery(hql, TbTipoIncidencia.class)
        		.setParameter("idTipoIncidencia", idTipoIncidenciaT);
            
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("getListaIncidenciasPorTipo-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
 
}
