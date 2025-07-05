/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSolicitudDatosComplementarios;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
@Local
public interface TbSolicitudDatosComplementariosFacadeLocal {
    
    void create(Session s,TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios) throws Exception;

    void edit(Session s,TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios) throws Exception;

    void remove(Session s,TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios) throws Exception;

    TbSolicitudDatosComplementarios find(Session s,Object id);

    List<TbSolicitudDatosComplementarios> findAll(Session s);

    List<TbSolicitudDatosComplementarios> findRange(int[] range);

    int count(Session s);

    public java.util.List<comercial.entity.TbSolicitudDatosComplementarios> findByNumSolicitud(Session s,long numSolicitud);

}
