/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredio;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

public interface TbPredioFacadeLocal {

    void create(Session s, TbPredio tbPredio) throws Exception;

    void edit(Session s, TbPredio tbPredio) throws RuntimeException;

    void remove(Session s, TbPredio tbPredio) throws Exception;

    TbPredio find(Session s, Object id);

    List<TbPredio> findAll(Session s);

    List<TbPredio> findRange(int[] range);

    int count(Session s);

    public boolean verificarPredio_Disponible(Session s,int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote);

    public TbPredio buscarPredio(Session s,int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws RuntimeException;

    public List<TbPredio> buscarPredioCodiCatastral(Session s,int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote);

    public List<TbPredio> buscarPrediobyDireccion(Session s,String direccion);
    
    public void actualizarPredioConFactilidad(Session s, long numPredio, long numFactibilidad) throws HibernateException;

    public boolean verificarPrediosConNumFactibilidad(Session s,Long numFactibilidad);

    public List<TbPredio> buscarPrediobyDireccion_ProvDist(Session s,String direccion, int idProvincia, int idDistrito) throws Exception;
    
}
