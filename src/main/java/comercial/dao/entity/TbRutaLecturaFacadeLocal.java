/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRutaLectura;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbRutaLecturaFacadeLocal {

    void create(Session s, TbRutaLectura tbRutaLectura) throws Exception;

    void edit(Session s, TbRutaLectura tbRutaLectura) throws RuntimeException;

    void remove(Session s, TbRutaLectura tbRutaLectura) throws Exception;

    TbRutaLectura find(Session s, Object id) throws Exception;

    List<TbRutaLectura> findAll(Session s) throws Exception;

    int count(Session s) throws Exception;

    public List<TbRutaLectura> buscaRutasLectura(Session s, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TbRutaLectura> buscaRutasLectura(Session s, Integer prov, Integer dist, Integer idSectorComercial) throws RuntimeException;

    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Session s, Integer idProvincia, Integer idDistrito, Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception;

    public List<TbRutaLectura> buscaRutasLecturaHabilitadas(Session s, int idProvincia, int idDistrito) throws RuntimeException;
}
