/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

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

public interface GenerarEstadisticaConsumoBusinessLocal {

    public List<TbDistrito> buscarDistritos(int provcod) throws Exception;

    public List<TbProvincia> buscarProvincias() throws Exception;

    public List<TbZona> buscarZonasAll() throws Exception;

    public List<TbLocalidad> buscarLocalidadesAll() throws Exception;

    public TbLocalidad buscarLocalidad(Long corrLocalidad) throws Exception;

    public List<TbVia> buscarViasAll() throws Exception;

    public List<TbZona> buscarZonas(int provcod, int distcod) throws Exception;

    public List<TbVia> buscarVias(int provcod, int distcod) throws Exception;

    public List<TbCategoria> buscarCategorias() throws Exception;

    public List<TbSectorComercial> buscarSectores(int provcod, int distcod) throws Exception;

    public List<TbGrupo> buscarGrupos(int provcod) throws Exception;

    public List<TbSectorComercial> buscarSectoresAll() throws Exception;

    public List<TbGrupo> buscarGruposAll() throws Exception;

    public List<pojo.LugaresContrastacionBean> buscarLugaresContrastacion() throws Exception;

    public TbProvincia buscarProvincia(int regcod) throws Exception;

    public List<TbDistrito> buscarDistritosAll() throws Exception;
    
    public List<TbDistrito> buscarDistritosAllSC();

    public TbDistrito buscarDistrito(TbDistritoPK tbDistritoPK) throws RuntimeException;
    
    public List<TbZonal> buscarZonalesAll() throws Exception;
    
    public List<TbZonal> buscarZonalesAllSessionConsulta() throws Exception;
    
    public List<TbUnidadVerificacionMetrologica> buscarTiposUVM() throws Exception;
}
