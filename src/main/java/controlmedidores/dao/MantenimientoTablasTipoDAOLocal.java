/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.entity.TbMarca;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbTablaTipo;
import java.util.List;
import org.hibernate.Session;

public interface MantenimientoTablasTipoDAOLocal {

    public List<TbTablaTipo> buscarListaTablaTipo(Session session) throws Exception;

    public void registrarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception;

    public void actualizarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception;

    public void eliminarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception;

    public void registrarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception;

    public void actualizarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception;

    public void eliminarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception;

    public List<TbMarca> buscarListaTbMarca(Session session) throws Exception;

    public void registrarTbMarca(Session session, TbMarca tbMarca) throws Exception;

    public void actualizarTbMarca(Session session, TbMarca tbMarca) throws Exception;

    public void eliminarTbMarca(Session session, TbMarca tbMarca) throws Exception;

    public TbObjetoTipo buscarObjetoTablaTipo(Session session, Object id) throws Exception;

    public TbMarca buscarTbMarca(Session session, Object id) throws Exception;

    public TbObjetoTipo buscarObjeto(Session session, String idTabla, String idObjeto) throws Exception;

    public void registrarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception;

    public void actualizarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception;

    public void eliminarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception;    

    public TbModeloMarca buscarTbModeloMarca(Session session, String idMarca, String idModelo) throws Exception;    

    public List<TbSectorDesague> buscarTodosSectorDesague(Session session) throws Exception;   

    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(Session session, int id_provincia, int id_distrito) throws Exception;
}
