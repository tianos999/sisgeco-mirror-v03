package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadPrograma;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadProgramaFacadeLocal {

    void create(Session s, TbControlCalidadPrograma tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadPrograma tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadPrograma tbAccion) throws Exception;

    TbControlCalidadPrograma find(Session s, Object id);

    List<TbControlCalidadPrograma> findAll(Session s);

    List<TbControlCalidadPrograma> findRange(int[] range);

    int count(Session s);
}
