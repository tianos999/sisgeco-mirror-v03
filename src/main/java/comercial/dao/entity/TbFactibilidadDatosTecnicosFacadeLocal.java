/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.helper.Parametro;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author luico
 */
@Local
public interface TbFactibilidadDatosTecnicosFacadeLocal {

    void create(Session s, TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos) throws Exception;

    void edit(Session s, TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos) throws Exception;

    void remove(Session s, TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos) throws Exception;

    TbFactibilidadDatosTecnicos find(Session s, Object id);

    List<TbFactibilidadDatosTecnicos> findAll(Session s);

    List<TbFactibilidadDatosTecnicos> findRange(int[] range);

    int count(Session s);

    List<Parametro> obtenerTipoPavimentoAgua(Session s, long numFactibilidad);

    List<Parametro> obtenerTipoPavimentoDesague(Session s, long numFactibilidad);
}
