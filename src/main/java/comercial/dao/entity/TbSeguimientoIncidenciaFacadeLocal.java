/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSeguimientoProblema;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author aandres
 */
public interface TbSeguimientoIncidenciaFacadeLocal {

    public void create(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia) throws Exception;
    
    public void edit(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia) throws Exception;
    
    public void remove(Session s, TbSeguimientoIncidencia tbSeguimientoIncidencia) throws Exception;
    
    public TbSeguimientoIncidencia find(Session s, Object id);
    
    public List<TbSeguimientoIncidencia> findAll(Session s);
    
    public List<TbSeguimientoIncidencia> findRange(int[] range);
    
    public int count(Session s);
    
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Session s, Long numIncidencia) throws Exception;
}
