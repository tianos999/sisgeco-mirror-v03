/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSuministroTitular;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_Suministros_x_CodCastastral;
import to.TO_TableBeanBinding_SumiUsuario;

public interface TbSuministroUsuarioFacadeLocal {

    void create(Session s,TbSuministroTitular tbSuministroUsuario) throws Exception;

    void edit(Session s,TbSuministroTitular tbSuministroUsuario) throws Exception;

    void remove(Session s,TbSuministroTitular tbSuministroUsuario) throws Exception;

    TbSuministroTitular find(Session s,Object id);

    List<TbSuministroTitular> findAll(Session s);

    List<TbSuministroTitular> findRange(int[] range);

    int count(Session s);

    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s,Long numInscripcion) throws RuntimeException;

    public void guardarOrUpdate(Session s,TbSuministroTitular tbSuministroUsuario) throws Exception;

    public String findSumiTitularByNumInscripcionIdCliente(Session s,String numInscripcion, String idCliente) throws Exception;
    
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(Session s, String idCliente) throws Exception;

    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s,Long numInscripcion) throws Exception;

    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s,Long numInscripcion) throws Exception;
    
    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s,long numInscripcion) throws RuntimeException;
}
