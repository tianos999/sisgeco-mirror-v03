/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoIncidencia;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author aandres
 */
public interface TbTipoIncidenciaFacadeLocal {

    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(Session s, String idTipoIncidenciaT) throws Exception;
}
