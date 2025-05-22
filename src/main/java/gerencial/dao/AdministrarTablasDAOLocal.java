/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gerencial.dao;

import comercial.entity.TbMetasZonales;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author test
 */
public interface  AdministrarTablasDAOLocal {
    
    public TbZonalJefe registrarTbZonalJefe(Session s,TbZonalJefe tbZonalJefe) throws Exception;
    
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(Session s,TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception;
    
    public void eliminarTbZonalJefe(Session s,TbZonalJefe tbZonalJefe) throws Exception;
    
    public void eliminarTbZonalCoordinadorComercial(Session s,TbZonalCoordinadorComercial tbZonalCoordinadorComercial) throws Exception;
    
    public TbZonalJefe buscarTbZonalJefe(Session s,Long id) throws Exception;
    
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Session s,Long idCorrTbZonalCoordinadorComercial)throws Exception;
    
    public TbZonal registrarTbZonal(Session s, TbZonal tbZonal) throws Exception;
    
    public void eliminarTbZonal(Session s, TbZonal tbZonal) throws Exception;
    
    public TbZonal buscarTbZonal(Session s,Long id) throws Exception;
    
    public List<TbMetasZonales> buscarMetasZonalesPorPeriodo(Session s, Integer mes, Integer anio) throws Exception;
}
