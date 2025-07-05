/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbDiametroEjecutorFacadeLocal {
    
     void create(Session s,TbDiametroEjecutor tbDiametroEjecutor) throws Exception;

    void edit(Session s,TbDiametroEjecutor tbDiametroEjecutor) throws Exception;

    void remove(Session s,TbDiametroEjecutor tbDiametroEjecutor) throws Exception;

    TbDiametroEjecutor find(Session s,Object id);

    List<TbDiametroEjecutor> findAll(Session s);

    List<TbDiametroEjecutor> findRange(int[] range);

    int count(Session s);

    public java.util.List<comercial.entity.TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(Session s,int id_provincia, int id_distrito) throws java.lang.Exception;

    public java.util.List<pojo.ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(Session s,int id_provincia, int id_distrito, long id_diamEjec) throws java.lang.Exception;
}
