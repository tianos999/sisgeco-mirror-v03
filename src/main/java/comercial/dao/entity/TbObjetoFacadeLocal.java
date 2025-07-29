/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbObjetoTipo;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_ObjetoTipo;

public interface TbObjetoFacadeLocal {

    public void create(Session s, TbObjetoTipo tbObjeto) throws RuntimeException;

    public void edit(Session s, TbObjetoTipo tbObjeto) throws RuntimeException;

    public void remove(Session s, TbObjetoTipo tbObjeto) throws RuntimeException;

    public TbObjetoTipo find(Session s, Object id) throws RuntimeException;

    public List<TbObjetoTipo> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws RuntimeException;

    public TbObjetoTipo buscarObjeto(Session s, String idTabla, String idObjeto) throws RuntimeException;

    List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s,String nombreColumna) throws Exception;
    
    public List<TbObjetoTipo> buscarObjeto(Session s, String idTabla) throws Exception;
}
