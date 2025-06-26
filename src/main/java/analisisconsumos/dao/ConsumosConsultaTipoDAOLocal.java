/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.dao;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbDistrito;
import comercial.entity.TbGrupo;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPeriodo;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import pojo.CategoriaBean;

/**
 *
 * @author programador1
 */
public interface ConsumosConsultaTipoDAOLocal {

     public List<TbDistrito> getDistritos(Session s,  int regcod )throws Exception;

    public List<TbProvincia> getProvincias(Session s)throws Exception;

    public List<CategoriaBean> getCategorias() throws Exception;

    public TbPeriodo buscarPeriodo(Session s,java.lang.String periodo) throws Exception;

    public java.util.List<TbZona> getZonas(Session s,int regcod, int locacod) throws Exception;

    public java.util.List<TbVia> getVias(Session s,int regcod, int zoncod) throws Exception;

    public java.util.List<TbSectorComercial> getSectores(Session s,int regcod, int zoncod) throws Exception;

    public List<TbGrupo> getGrupos(Session s, int regcod) throws Exception;

    public java.util.List<TbObjetoTipo> getTipoAnalisis(Session s) throws Exception;
}
