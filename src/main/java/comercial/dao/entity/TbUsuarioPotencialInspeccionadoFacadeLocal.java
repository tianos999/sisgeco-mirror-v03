package comercial.dao.entity;

import comercial.entity.TbUsuarioPotencialInspeccionado;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacos
 */
public interface TbUsuarioPotencialInspeccionadoFacadeLocal {
    void create(Session s, TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado) throws Exception;

    void edit(Session s, TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado) throws Exception;

    void remove(Session s, TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado) throws Exception;

    TbUsuarioPotencialInspeccionado find(Session s, Object id);

    List<TbUsuarioPotencialInspeccionado> findAll(Session s);

    List<TbUsuarioPotencialInspeccionado> findRange(int[] range);

    int count(Session s);
}
