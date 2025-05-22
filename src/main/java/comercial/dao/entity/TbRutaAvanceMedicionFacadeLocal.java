/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbRutaAvanceMedicionFacadeLocal {
    void create(Session s,TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception;

    void edit(Session s,TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception;

    void remove(Session s,TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception;

    TbRutaAvanceMedicion find(Session s,Object id);

    List<TbRutaAvanceMedicion> findAll(Session s);

    List<TbRutaAvanceMedicion> findRange(int[] range);

    int count(Session s);
    
    public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s,TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException;
    
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(Session s,TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK) throws RuntimeException;
}
