/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConceptos;
import comercial.entity.TbServicio;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;
import to.TO_Servicio;

/**
 *
 * @author USUARIO
 */
@Local
public interface TbServicioFacadeLocal {

    public void create(Session s, TbServicio tbServicio) throws Exception;

    public void edit(Session s, TbServicio tbServicio) throws Exception;

    public void remove(Session s, TbServicio tbServicio) throws Exception;

    public TbServicio find(Session s, Object id);

    public List<TbServicio> findAll(Session s);

    public List<TbServicio> buscarServiciosSolicitudSimple(Session s);

    public List<TbServicio> buscarServiciosClaseSinCosto(Session s);

    public List<TbServicio> buscarServiciosClaseConCosto(Session s);

    public List<TbServicio> buscarServiciosClaseColateral(Session s);

    public List<TbServicio> buscarServiciosClaseActividad(Session s);

    public List<TbServicio> findRange(int[] range);

    public int count(Session s);

    public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio);
    
    public List<TbServicio> buscarActividadesPorServicioYTipoServicio(Session s, int numServicio, String idTipoServicioT);
    
    public TbServicio buscarServicioComoConcepto(Session s, long idConcepto);
    
    public List<TbServicio> buscarServicios(Session s, Integer... numServicios );
    
    public TbConceptos obtenerConceptoDeServicio(Session s, Integer idServicio);
    
    public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s);
    
    public List<TO_Servicio> obtenerServiciosPorClase(Session s, Integer... idsClaseActividadServ);
}
