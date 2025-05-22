/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCisternaPlacas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbCisternaPlacasFacadeLocal {
    
    public void create(Session s, TbCisternaPlacas tbCisternaPlacas) throws RuntimeException ;
    
    public void edit(Session s, TbCisternaPlacas tbCisternaPlacas) throws RuntimeException;
    
    public void remove(Session s, TbCisternaPlacas tbCisternaPlacas) throws RuntimeException;
    
    public TbCisternaPlacas find(Session s, Object id);
    
    public List<TbCisternaPlacas> findAll(Session s);
    
    public List<TbCisternaPlacas> findRange(int[] range);
    
    public int count(Session s);
    
    public TbCisternaPlacas buscarPorPlaca(Session s, String placa);
    
    public List<TbCisternaPlacas> obtenerCisternasPorMedioDespacho(Session s, String idMedioDespachoT)throws Exception;
    
}
