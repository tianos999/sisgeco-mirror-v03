/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbPredioDireccion;
import java.util.List;
import org.hibernate.Session;

public interface TbDireccionFacadeLocal {

    void create(Session s,TbPredioDireccion tbDireccion) throws Exception;

    void edit(Session s,TbPredioDireccion tbDireccion) throws Exception;

    void remove(Session s,TbPredioDireccion tbDireccion) throws Exception;

    TbPredioDireccion find(Session s,Object id);

    List<TbPredioDireccion> findAll(Session s);

    List<TbPredioDireccion> findRange(int[] range);

    int count(Session s);

     public List<TbPredioDireccion> buscarDireccionbyDireccion(Session s,int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, Integer lote, Integer numero) throws Exception   ;
}
