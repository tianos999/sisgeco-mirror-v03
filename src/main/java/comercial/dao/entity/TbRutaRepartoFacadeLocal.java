/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaReparto;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author kelly
 */
public interface TbRutaRepartoFacadeLocal {

    void create(Session s,TbRutaReparto tbRutaLectura) throws Exception;

    void edit(Session s,TbRutaReparto tbRutaLectura) throws Exception;

    void remove(Session s,TbRutaReparto tbRutaLectura) throws Exception;

    TbRutaReparto find(Session s,Object id) throws Exception;

    List<TbRutaReparto> findAll(Session s) throws Exception;

    int count(Session s) throws Exception;

    public List<TbRutaReparto> buscaRutasReparto(Session s,Integer prov, Integer dist) throws Exception;

    public List<TbRutaReparto> buscaRutasReparto(Session s,Integer prov, Integer dist, Integer idSectorComercial) throws RuntimeException;

    public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia, int idDistrito) throws RuntimeException;
}
