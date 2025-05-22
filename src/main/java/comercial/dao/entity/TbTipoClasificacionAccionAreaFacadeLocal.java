/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbTipoClasificacionAccionArea;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author JACOSTA
 */
public interface TbTipoClasificacionAccionAreaFacadeLocal {

    void create(Session s, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception;

    void edit(Session s, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception;

    void remove(Session s, TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) throws Exception;

    TbTipoClasificacionAccionArea find(Session s, Object id);

    List<TbTipoClasificacionAccionArea> findAll(Session s);

    List<TbTipoClasificacionAccionArea> findRange(int[] range);

    int count(Session s);

    public TbTipoClasificacionAccionArea getTipoAccionBySistemaIndividuales(Session s,int codSistema, int codTipoAccion) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistemaIndividuales(Session s,int codSistema) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionNotificacionesBySistema(Session s,int codSistema) throws Exception;

    public List<String> getTiposClasificacionAccion(Session s) throws Exception;

    public List<TbTipoClasificacionAccionArea> getTipoAccionBySistema(Session s,int codSistema) throws Exception;
}
