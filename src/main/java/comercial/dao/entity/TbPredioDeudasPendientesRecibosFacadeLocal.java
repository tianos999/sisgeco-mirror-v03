/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import java.util.List;
import org.hibernate.Session;
/**
 *
 * @author test
 */
public interface TbPredioDeudasPendientesRecibosFacadeLocal {

    void create(Session s, TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos) throws Exception;

    void edit(Session s, TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos) throws Exception;

    void remove(Session s, TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos) throws Exception;

    TbPredioDeudasPendientesRecibos find(Session s, Object id);

    List<TbPredioDeudasPendientesRecibos> findAll(Session s);

    List<TbPredioDeudasPendientesRecibos> findRange(int[] range);

    int count(Session s);

    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Session s, Long idCorrRecfac) throws RuntimeException;
        
}