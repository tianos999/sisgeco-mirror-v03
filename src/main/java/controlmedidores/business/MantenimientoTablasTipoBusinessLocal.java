/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbMarca;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbObjetoTipoPK;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbTablaTipo;
import java.util.List;

public interface MantenimientoTablasTipoBusinessLocal {

    public List<TbTablaTipo> buscarListaTablaTipo() throws Exception;

    public void eliminarObjetoTablaTipo(TbObjetoTipoPK tbObjetoTipoPK) throws Exception ;

    public void registrarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception;

    public void actualizarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception;

    public void eliminarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception;

    public List<TbMarca> buscarListaTbMarca() throws Exception;

    public void registrarTbMarca(TbMarca tbMarca) throws Exception;

    public void actualizarTbMarca(TbMarca tbMarca) throws Exception;

    public void eliminarTbMarca(TbMarca tbMarca) throws Exception;

    public TbObjetoTipo buscarObjetoTablaTipo(Object id) throws Exception;

    public TbMarca buscarTbMarca(Object id) throws Exception;

    public TbObjetoTipo buscarObjeto(String idTabla, String idObjeto) throws Exception;

    public void registrarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public void actualizarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public void eliminarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public TbModeloMarca buscarTbModeloMarca(String idMarca, String idModelo) throws Exception;

    public List<TbSectorAgua> buscarTodosSectorAgua() throws Exception;

    public List<TbSectorDesague> buscarTodosSectorDesague() throws Exception;

    public List<TbSectorAgua> buscarTodosSectorAgua_ProvDis(int id_provincia, int id_distrito) throws Exception;
    
    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(int id_provincia, int id_distrito) throws Exception;

    public void registrarActualizarTbObjetoTipo(TbObjetoTipo tbObjetoTipo, boolean esNuevo) throws Exception;    
    
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(int idSectorCalidadAgua) throws RuntimeException;
    
}
