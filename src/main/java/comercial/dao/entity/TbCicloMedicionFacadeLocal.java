/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCicloMedicion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbCicloMedicionFacadeLocal {
    
    void create(Session s,TbCicloMedicion tbCicloMedicion) throws Exception;

    void edit(Session s,TbCicloMedicion tbCicloMedicion) throws Exception;

    void remove(Session s,TbCicloMedicion tbCicloMedicion) throws Exception;

    TbCicloMedicion find(Session s,Object id);

    List<TbCicloMedicion> findAll(Session s);

    List<TbCicloMedicion> findRange(int[] range);

    int count(Session s);
    
    public TbCicloMedicion buscarTbCicloMedicion(Session s,int periodoAnio,int periodoMes,int idProvincia,int idDistrito,int idCiclo)throws Exception;
    
    public List<TbCicloMedicion> listarCiclosMedicion(Session s);
}
