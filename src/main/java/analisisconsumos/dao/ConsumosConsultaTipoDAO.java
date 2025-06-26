/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

import analisisconsumos.dao.modelo.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbGrupoFacadeLocal;
import comercial.dao.entity.TbObjetoFacadeLocal;
import comercial.dao.entity.TbProvinciaFacadeLocal;
import comercial.dao.entity.TbSectorFacadeLocal;
import comercial.dao.entity.TbViaFacadeLocal;
import comercial.dao.entity.TbZonaFacadeLocal;
import comercial.entity.TbDistrito;
import comercial.entity.TbGrupo;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import pojo.CategoriaBean;

public class ConsumosConsultaTipoDAO implements ConsumosConsultaTipoDAOLocal {
    
    @Override
    public List<TbDistrito> getDistritos(Session s,  int regcod )throws Exception{
        List<TbDistrito> lista = tbDistritoFacadeLocal.findAllByRegCod(s, regcod);
        return lista;
    }
    @Override
    public List<TbProvincia> getProvincias(Session s)throws Exception{
        List lista = tbProvinciaFacadeLocal.findAll(s);
        return lista;
    }
    @Override
    public TbPeriodo buscarPeriodo(Session s,String periodo)throws Exception{
        return tbPeriodoFacadeLocal.find(s,periodo);
    }
    @Override
    public List<TbZona> getZonas(Session s, int regcod,int locacod)throws Exception{
        List<TbZona> lista= tbZonaFacadeLocal.findAllByRegCod(s, regcod, locacod);
        return lista;
    }
    @Override
    public List<TbVia> getVias(Session s,int regcod,int zoncod)throws Exception{
        List<TbVia> lista= tbViaFacadeLocal.findAllByRegCod(s, regcod, zoncod);
        return lista;
    }
    @Override
    public List<TbSectorComercial> getSectores(Session s,int regcod,int zoncod)throws Exception{
        List<TbSectorComercial> lista=tbSectorComercialFacadeLocal.findAllByRegCod(s, regcod, zoncod);
        return lista;
    }
    @Override
    public List<TbGrupo> getGrupos(Session s,int regcod)throws Exception{
        List<TbGrupo> lista=tbGrupoFacadeLocal.findAllByRegCod(s, regcod);
        return lista;
    }
    @Override
    public List<TbObjetoTipo> getTipoAnalisis(Session s)throws Exception{
        return tbObjetoTipoFacadeLocal.buscarObjeto(s, helper.AnalisisConsumosTablas.tipo_analisis);
    }
    @Override
    public List<CategoriaBean> getCategorias(){
        List lista = null;
        lista = new ArrayList( 1 );
        lista.add( new CategoriaBean( 1, "DOMESTICA I") );
        lista.add( new CategoriaBean( 2, "DOMESTICA II") );
        lista.add( new CategoriaBean( 3, "SOCIAL") );
        lista.add( new CategoriaBean( 4, "COMERCIAL") );
        lista.add( new CategoriaBean( 5, "INDUSTRIAL") );
        lista.add( new CategoriaBean( 6, "ESTATAL") );        
        lista.add( new CategoriaBean( -1, "TODAS CATEGORIAS") );
        return lista;
    }

    public TbDistritoFacadeLocal getTbDistritoFacadeLocal() {
        return tbDistritoFacadeLocal;
    }

    public void setTbDistritoFacadeLocal(TbDistritoFacadeLocal tbDistritoFacadeLocal) {
        this.tbDistritoFacadeLocal = tbDistritoFacadeLocal;
    }

    public TbGrupoFacadeLocal getTbGrupoFacadeLocal() {
        return tbGrupoFacadeLocal;
    }

    public void setTbGrupoFacadeLocal(TbGrupoFacadeLocal tbGrupoFacadeLocal) {
        this.tbGrupoFacadeLocal = tbGrupoFacadeLocal;
    }

    public TbObjetoFacadeLocal getTbObjetoTipoFacadeLocal() {
        return tbObjetoTipoFacadeLocal;
    }

    public void setTbObjetoTipoFacadeLocal(TbObjetoFacadeLocal tbObjetoTipoFacadeLocal) {
        this.tbObjetoTipoFacadeLocal = tbObjetoTipoFacadeLocal;
    }

    public TbPeriodoFacadeLocal getTbPeriodoFacadeLocal() {
        return tbPeriodoFacadeLocal;
    }

    public void setTbPeriodoFacadeLocal(TbPeriodoFacadeLocal tbPeriodoFacadeLocal) {
        this.tbPeriodoFacadeLocal = tbPeriodoFacadeLocal;
    }

    public TbProvinciaFacadeLocal getTbProvinciaFacadeLocal() {
        return tbProvinciaFacadeLocal;
    }

    public void setTbProvinciaFacadeLocal(TbProvinciaFacadeLocal tbProvinciaFacadeLocal) {
        this.tbProvinciaFacadeLocal = tbProvinciaFacadeLocal;
    }

    public TbSectorFacadeLocal getTbSectorComercialFacadeLocal() {
        return tbSectorComercialFacadeLocal;
    }

    public void setTbSectorComercialFacadeLocal(TbSectorFacadeLocal tbSectorComercialFacadeLocal) {
        this.tbSectorComercialFacadeLocal = tbSectorComercialFacadeLocal;
    }

    public TbViaFacadeLocal getTbViaFacadeLocal() {
        return tbViaFacadeLocal;
    }

    public void setTbViaFacadeLocal(TbViaFacadeLocal tbViaFacadeLocal) {
        this.tbViaFacadeLocal = tbViaFacadeLocal;
    }

    public TbZonaFacadeLocal getTbZonaFacadeLocal() {
        return tbZonaFacadeLocal;
    }

    public void setTbZonaFacadeLocal(TbZonaFacadeLocal tbZonaFacadeLocal) {
        this.tbZonaFacadeLocal = tbZonaFacadeLocal;
    }
    
    TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    TbZonaFacadeLocal tbZonaFacadeLocal;
    TbViaFacadeLocal tbViaFacadeLocal;
    TbSectorFacadeLocal tbSectorComercialFacadeLocal;
    TbGrupoFacadeLocal tbGrupoFacadeLocal;
    TbObjetoFacadeLocal tbObjetoTipoFacadeLocal;
    TbDistritoFacadeLocal tbDistritoFacadeLocal;
    TbProvinciaFacadeLocal tbProvinciaFacadeLocal;
}
