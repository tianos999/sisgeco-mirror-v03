package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadProgramaPuntos;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadProgramaPuntosFacadeLocal {

    void create(Session s, TbControlCalidadProgramaPuntos tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadProgramaPuntos tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadProgramaPuntos tbAccion) throws Exception;

    TbControlCalidadProgramaPuntos find(Session s, Object id);

    List<TbControlCalidadProgramaPuntos> findAll(Session s);

    List<TbControlCalidadProgramaPuntos> findRange(int[] range);

    int count(Session s);
}
