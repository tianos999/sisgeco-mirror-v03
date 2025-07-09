/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.dao.entity.TbMarcaFacadeLocal;
import comercial.dao.entity.TbModeloMarcaFacadeLocal;
import comercial.dao.entity.TbObjetoFacadeLocal;
import comercial.dao.entity.TbSectorAguaFacadeLocal;
import comercial.dao.entity.TbSectorDesagueFacadeLocal;
import comercial.dao.entity.TbTablaTipoFacadeLocal;
import comercial.entity.TbMarca;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbTablaTipo;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class MantenimientoTablasTipoDAO implements MantenimientoTablasTipoDAOLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Override
    public TbObjetoTipo buscarObjeto(Session session, String idTabla, String idObjeto) throws Exception {
        return tbObjetoFacadeLocal.buscarObjeto(session, idTabla, idObjeto);
    }    

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(Session session, int id_provincia, int id_distrito) throws Exception {
        return tbSectorDesagueFacadeLocal.buscarSectorDesague(session, id_provincia, id_distrito);
    }

    public List<TbSectorAgua> buscarTodosSectorAgua(Session session, int id_) throws Exception {
        return tbSectorAguaFacadeLocal.findAll(session);
    }
    public void registrarSectorDesague(Session session,TbSectorDesague tbSectorDesague) throws Exception{
        tbSectorDesagueFacadeLocal.create(session, tbSectorDesague);
    }
    public void actualizarSectorDesague(Session session,TbSectorDesague tbSectorDesague) throws Exception{
        tbSectorDesagueFacadeLocal.edit(session, tbSectorDesague);
    }
    public void eliminarSectorDesague(Session session,TbSectorDesague tbSectorDesague) throws Exception{
        tbSectorDesagueFacadeLocal.remove(session, tbSectorDesague);
    }
    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague(Session session) throws Exception {
        return tbSectorDesagueFacadeLocal.findAll(session);
    }

    @Override
    public List<TbMarca> buscarListaTbMarca(Session session) throws Exception {
        return tbMarcaFacadeLocal.findAll(session);
    }

    @Override
    public List<TbTablaTipo> buscarListaTablaTipo(Session session) throws Exception {
        return tbTablaTipoFacadeLocal.findAll(session);
    }

    @Override
    public void registrarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception {
        tbObjetoFacadeLocal.create(session, tbObjeto);
    }

    @Override
    public void actualizarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception {
        tbObjetoFacadeLocal.edit(session, tbObjeto);
    }

    @Override
    public void eliminarObjetoTablaTipo(Session session, TbObjetoTipo tbObjeto) throws Exception {
        tbObjetoFacadeLocal.remove(session, tbObjeto);
    }

    @Override
    public TbObjetoTipo buscarObjetoTablaTipo(Session session, Object id) throws Exception {
        return tbObjetoFacadeLocal.find(session, id);
    }

    @Override
    public void registrarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception {
        tbTablaTipoFacadeLocal.create(session, tbTablaTipo);
    }

    @Override
    public void actualizarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception {
        tbTablaTipoFacadeLocal.edit(session, tbTablaTipo);
    }

    @Override
    public void eliminarTablaTipo(Session session, TbTablaTipo tbTablaTipo) throws Exception {
        tbTablaTipoFacadeLocal.remove(session, tbTablaTipo);
    }

    @Override
    public void registrarTbMarca(Session session, TbMarca tbMarca) throws Exception {
        tbMarcaFacadeLocal.create(session, tbMarca);
    }

    @Override
    public void actualizarTbMarca(Session session, TbMarca tbMarca) throws Exception {
        tbMarcaFacadeLocal.edit(session, tbMarca);
    }

    @Override
    public void eliminarTbMarca(Session session, TbMarca tbMarca) throws Exception {
        tbMarcaFacadeLocal.remove(session, tbMarca);
    }

    @Override
    public TbMarca buscarTbMarca(Session session, Object id) throws Exception {
        return tbMarcaFacadeLocal.find(session, id);
    }

    @Override
    public void registrarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception {
        tbModeloMarcaFacadeLocal.create(session, tbModeloMarca);
    }

    @Override
    public void actualizarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception {
        tbModeloMarcaFacadeLocal.edit(session, tbModeloMarca);
    }

    @Override
    public void eliminarTbModeloMarca(Session session, TbModeloMarca tbModeloMarca) throws Exception {
        tbModeloMarcaFacadeLocal.remove(session, tbModeloMarca);
    }

    @Override
    public TbModeloMarca buscarTbModeloMarca(Session session, String idMarca, String idModelo) throws Exception {
        return tbModeloMarcaFacadeLocal.buscarModeloMarca(session, idMarca, idModelo);
    }
    
    public TbMarcaFacadeLocal buscarTbMarcaFacadeLocal() {
        return tbMarcaFacadeLocal;
    }

    public void setTbMarcaFacadeLocal(TbMarcaFacadeLocal tbMarcaFacadeLocal) {
        this.tbMarcaFacadeLocal = tbMarcaFacadeLocal;
    }

    public TbObjetoFacadeLocal buscarTbObjetoFacadeLocal() {
        return tbObjetoFacadeLocal;
    }

    public void setTbObjetoFacadeLocal(TbObjetoFacadeLocal tbObjetoFacadeLocal) {
        this.tbObjetoFacadeLocal = tbObjetoFacadeLocal;
    }

    public TbTablaTipoFacadeLocal buscarTbTablaTipoFacadeLocal() {
        return tbTablaTipoFacadeLocal;
    }

    public void setTbTablaTipoFacadeLocal(TbTablaTipoFacadeLocal tbTablaTipoFacadeLocal) {
        this.tbTablaTipoFacadeLocal = tbTablaTipoFacadeLocal;
    }

    public TbModeloMarcaFacadeLocal buscarTbModeloMarcaFacadeLocal() {
        return tbModeloMarcaFacadeLocal;
    }

    public void setTbModeloMarcaFacadeLocal(TbModeloMarcaFacadeLocal tbModeloMarcaFacadeLocal) {
        this.tbModeloMarcaFacadeLocal = tbModeloMarcaFacadeLocal;
    }

    public TbSectorAguaFacadeLocal buscarTbSectorAguaFacadeLocal() {
        return tbSectorAguaFacadeLocal;
    }

    public void setTbSectorAguaFacadeLocal(TbSectorAguaFacadeLocal tbSectorAguaFacadeLocal) {
        this.tbSectorAguaFacadeLocal = tbSectorAguaFacadeLocal;
    }

    public TbSectorDesagueFacadeLocal buscarTbSectorDesagueFacadeLocal() {
        return tbSectorDesagueFacadeLocal;
    }

    public void setTbSectorDesagueFacadeLocal(TbSectorDesagueFacadeLocal tbSectorDesagueFacadeLocal) {
        this.tbSectorDesagueFacadeLocal = tbSectorDesagueFacadeLocal;
    }

    public TbMarcaFacadeLocal getTbMarcaFacadeLocal() {
        return tbMarcaFacadeLocal;
    }

    public TbModeloMarcaFacadeLocal getTbModeloMarcaFacadeLocal() {
        return tbModeloMarcaFacadeLocal;
    }

    public TbObjetoFacadeLocal getTbObjetoFacadeLocal() {
        return tbObjetoFacadeLocal;
    }

    public TbSectorAguaFacadeLocal getTbSectorAguaFacadeLocal() {
        return tbSectorAguaFacadeLocal;
    }

    public TbSectorDesagueFacadeLocal getTbSectorDesagueFacadeLocal() {
        return tbSectorDesagueFacadeLocal;
    }

    public TbTablaTipoFacadeLocal getTbTablaTipoFacadeLocal() {
        return tbTablaTipoFacadeLocal;
    }
    
    
    private TbMarcaFacadeLocal tbMarcaFacadeLocal;
    private TbTablaTipoFacadeLocal tbTablaTipoFacadeLocal;
    private TbObjetoFacadeLocal tbObjetoFacadeLocal;
    private TbModeloMarcaFacadeLocal tbModeloMarcaFacadeLocal;
    private TbSectorAguaFacadeLocal tbSectorAguaFacadeLocal;
    private TbSectorDesagueFacadeLocal tbSectorDesagueFacadeLocal;
}
