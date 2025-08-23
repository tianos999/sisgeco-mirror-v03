package comercial.dao.entity;

import comercial.entity.TbIncidencia;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author aandres
 */
public interface TbIncidenciaFacadeLocal {

    void create(Session s, TbIncidencia incidencia) throws RuntimeException;

    void edit(Session s, TbIncidencia incidencia) throws RuntimeException;

    void remove(Session s, TbIncidencia incidencia) throws RuntimeException;

    TbIncidencia find(Session s, Object id);

    List<TbIncidencia> findAll(Session s);

    List<TbIncidencia> findRange(int[] range);

    int count(Session s);
}
