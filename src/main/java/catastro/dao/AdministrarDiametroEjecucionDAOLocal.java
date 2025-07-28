/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Local
public interface AdministrarDiametroEjecucionDAOLocal {

    public List<TbDiametroEjecutor> buscarListaDiametroEjecutor_ProvDist(Session s, int id_provincia, int id_distrito) throws Exception;

    public List<TbDiametroEjecutor> buscarListaDiametroEjecutor(Session s);

    public void actualizarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor) throws Exception;

    public void insertarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor) throws Exception;

    public TbDiametroEjecutor buscarDiametroEjecutor(Session s, long idDiametroEjecutor);

    public List<ca_TableBeanBinding_DiametroEjecucion> buscarListaTodosDiametroEjecutor(Session s, int id_provincia, int id_distrito, long id_diamEjec) throws Exception;
}
