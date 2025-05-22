/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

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

public interface GenerarEstadisticaConsumoDAOLocal {

    public List<TbDistrito> buscarDistritos(Session session, int provcod) throws RuntimeException;

    public List<TbProvincia> buscarProvincias(Session session) throws RuntimeException;

    public List<TbZona> buscarZonasAll(Session session) throws Exception;

    public List<TbLocalidad> buscarLocalidadesAll(Session session) throws RuntimeException;

    public TbLocalidad buscarLocalidad(Session session, Long corrLocalidad) throws Exception;

    public List<TbVia> buscarViasAll(Session session) throws Exception;

    public List<TbZona> buscarZonas(Session session, int provcod, int distcod) throws Exception;

    public List<TbVia> buscarVias(Session session, int provcod, int distcod) throws Exception;

    public List<TbCategoria> buscarCategorias(Session session) throws RuntimeException;

    public List<TbSectorComercial> buscarSectores(Session session, int provcod, int distcod) throws Exception;

    public List<TbGrupo> buscarGrupos(Session session, int provcod) throws Exception;

    public List<TbSectorComercial> buscarSectoresAll(Session session) throws RuntimeException;

    public List<TbGrupo> buscarGruposAll(Session session) throws RuntimeException;

    public TbProvincia buscarProvincia(Session session, int regcod) throws RuntimeException;

    public List<TbDistrito> buscarDistritosAll(Session session) throws RuntimeException;

    public TbDistrito buscarDistrito(Session session, TbDistritoPK tbDistritoPK) throws RuntimeException;
    
    public List<TbZonal> buscarZonalesAll(Session session) throws Exception;
    
    public List<TbUnidadVerificacionMetrologica> buscarTipoUVM(Session session) throws RuntimeException;
}
