/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.dao.entity.TbCategoriaFacadeLocal;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.dao.entity.TbLocalidadFacadeLocal;
import comercial.dao.entity.TbProvinciaFacadeLocal;
import comercial.dao.entity.TbSectorFacadeLocal;
import comercial.dao.entity.TbTipoUVMFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.dao.entity.TbZonalFacadeLocal;
import comercial.entity.TbCategoria;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import java.util.List;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository("generarEstadisticaConsumoDAOControlMedidores")
public class GenerarEstadisticaConsumoDAO implements GenerarEstadisticaConsumoDAOLocal {

    private TbZonaFacadeLocal tbZonaFacadeLocal;
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    private TbProvinciaFacadeLocal tbProvinciaFacadeLocal;
    private TbViaFacadeLocal tbViaFacadeLocal;
    private TbSectorFacadeLocal tbSectorFacadeLocal;
    private TbGrupoFacadeLocal tbGrupoFacadeLocal;
    private TbCategoriaFacadeLocal tbCategoriaFacadeLocal;
    private TbLocalidadFacadeLocal tbLocalidadFacadeLocal;
    private TbZonalFacadeLocal tbZonalFacadeLocal;
    private TbTipoUVMFacadeLocal tbTipoUVMFacadeLocal;
    private static Logger verlog = LoggerFactory.getLogger(GenerarEstadisticaConsumoDAO.class);    
    
    @Override
    public List<TbDistrito> buscarDistritos(Session session, int provcod) throws RuntimeException {
        List<TbDistrito> lista = null;
        try {
            lista = tbDistritoFacadeLocal.findAllByRegCod(session, provcod);
        } finally {
            return lista;
        }
    }

    @Override
    public List<TbDistrito> buscarDistritosAll(Session session) throws RuntimeException {
        List<TbDistrito> lista = null;
        lista = tbDistritoFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public List<TbProvincia> buscarProvincias(Session session) throws RuntimeException {
        List<TbProvincia> lista = null;
        lista = tbProvinciaFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public TbProvincia buscarProvincia(Session session, int provcod) throws RuntimeException {
        TbProvincia tbProvincia = null;
        tbProvincia = tbProvinciaFacadeLocal.find(session, provcod);
        return tbProvincia;
    }

    @Override
    public List<TbZona> buscarZonasAll(Session session) throws Exception {
        List<TbZona> lista = null;
        lista = tbZonaFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public List<TbLocalidad> buscarLocalidadesAll(Session session) throws RuntimeException {
        List<TbLocalidad> lista = null;
        lista = tbLocalidadFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public TbLocalidad buscarLocalidad(Session session, Long corrLocalidad) throws Exception {
        TbLocalidad localidad = null;
        localidad = tbLocalidadFacadeLocal.find(session, corrLocalidad);
        return localidad;
    }

    @Override
    public List<TbVia> buscarViasAll(Session session) throws Exception {
        List<TbVia> lista = null;
        lista = tbViaFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public List<TbZona> buscarZonas(Session session, int provcod, int distcod) throws Exception {
        List<TbZona> lista = null;
        lista = tbZonaFacadeLocal.findAllByRegCod(session, provcod, distcod);
        return lista;
    }

    @Override
    public List<TbVia> buscarVias(Session session, int regcod, int zoncod) throws Exception {
        List<TbVia> lista = null;
        lista = tbViaFacadeLocal.findAllByRegCod(session, regcod, zoncod);
        return lista;
    }

    @Override
    public List<TbCategoria> buscarCategorias(Session session) throws RuntimeException {
        List<TbCategoria> lista = null;
        lista = tbCategoriaFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public List<TbSectorComercial> buscarSectores(Session session, int provcod, int distcod) throws Exception {
        List<TbSectorComercial> lista = null;
        lista = tbSectorFacadeLocal.findAllByRegCod(session, provcod, distcod);
        return lista;
    }

    @Override
    public List<TbGrupo> buscarGrupos(Session session, int regcod) throws Exception {
        List<TbGrupo> lista = null;
        lista = tbGrupoFacadeLocal.findAllByRegCod(session, regcod);
        return lista;

    }

    @Override
    public List<TbSectorComercial> buscarSectoresAll(Session session) throws RuntimeException {
        List<TbSectorComercial> lista = null;
        lista = tbSectorFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public List<TbGrupo> buscarGruposAll(Session session) throws RuntimeException {
        List<TbGrupo> lista = null;
        lista = tbGrupoFacadeLocal.findAll(session);
        return lista;
    }

    @Override
    public TbDistrito buscarDistrito(Session session, TbDistritoPK tbDistritoPK) throws RuntimeException {
        TbDistrito tbDistrito = null;
        tbDistrito = tbDistritoFacadeLocal.find(session, tbDistritoPK);
        return tbDistrito;
    }
    @Override
    public List<TbZonal> buscarZonalesAll(Session session) throws Exception {
        List<TbZonal> lista = null;
        lista = tbZonalFacadeLocal.findAll(session);
        return lista;
    }
    
    @Override
    public List<TbUnidadVerificacionMetrologica> buscarTipoUVM(Session session) throws RuntimeException {
        List<TbUnidadVerificacionMetrologica> lista = null;
        lista = tbTipoUVMFacadeLocal.findAll(session);
        return lista;
    }
    
    public TbDistritoFacadeLocal buscarTbDistritoFacadeLocal() {
        return tbDistritoFacadeLocal;
    }

    public void setTbDistritoFacadeLocal(TbDistritoFacadeLocal tbDistritoFacadeLocal) {
        this.tbDistritoFacadeLocal = tbDistritoFacadeLocal;
    }

    public TbGrupoFacadeLocal buscarTbGrupoFacadeLocal() {
        return tbGrupoFacadeLocal;
    }

    public void setTbGrupoFacadeLocal(TbGrupoFacadeLocal tbGrupoFacadeLocal) {
        this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
    }

    public TbProvinciaFacadeLocal buscarTbProvinciaFacadeLocal() {
        return tbProvinciaFacadeLocal;
    }

    public void setTbProvinciaFacadeLocal(TbProvinciaFacadeLocal tbProvinciaFacadeLocal) {
        this.tbProvinciaFacadeLocal = tbProvinciaFacadeLocal;
    }

    public TbSectorFacadeLocal buscarTbSectorFacadeLocal() {
        return tbSectorFacadeLocal;
    }

    public void setTbSectorFacadeLocal(TbSectorFacadeLocal tbSectorFacadeLocal) {
        this.tbSectorFacadeLocal = tbSectorFacadeLocal;
    }

    public TbViaFacadeLocal buscarTbViaFacadeLocal() {
        return tbViaFacadeLocal;
    }

    public void setTbViaFacadeLocal(TbViaFacadeLocal tbViaFacadeLocal) {
        this.tbViaFacadeLocal = tbViaFacadeLocal;
    }

    public TbZonaFacadeLocal buscarTbZonaFacadeLocal() {
        return tbZonaFacadeLocal;
    }

    public void setTbZonaFacadeLocal(TbZonaFacadeLocal tbZonaFacadeLocal) {
        this.tbZonaFacadeLocal = tbZonaFacadeLocal;
    }

    public TbCategoriaFacadeLocal buscarTbCategoriaFacadeLocal() {
        return tbCategoriaFacadeLocal;
    }

    public void setTbCategoriaFacadeLocal(TbCategoriaFacadeLocal tbCategoriaFacadeLocal) {
        this.tbCategoriaFacadeLocal = tbCategoriaFacadeLocal;
    }

    public void setTbLocalidadFacadeLocal(TbLocalidadFacadeLocal tbLocalidadFacadeLocal) {
        this.tbLocalidadFacadeLocal = tbLocalidadFacadeLocal;
    }
    
    public TbLocalidadFacadeLocal getTbLocalidadFacadeLocal() {
        return tbLocalidadFacadeLocal;
    }

    public TbZonalFacadeLocal getTbZonalFacadeLocal() {
        return tbZonalFacadeLocal;
    }

    public void setTbZonalFacadeLocal(TbZonalFacadeLocal tbZonalFacadeLocal) {
        this.tbZonalFacadeLocal = tbZonalFacadeLocal;
    }

    public TbTipoUVMFacadeLocal getTbTipoUVMFacadeLocal() {
        return tbTipoUVMFacadeLocal;
    }

    public void setTbTipoUVMFacadeLocal(TbTipoUVMFacadeLocal tbTipoUVMFacadeLocal) {
        this.tbTipoUVMFacadeLocal = tbTipoUVMFacadeLocal;
    }        
}
