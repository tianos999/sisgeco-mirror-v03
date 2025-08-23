package comercial.dao.entity;

import comercial.entity.TbHistoricoRefacturacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbHistoricoRefacturacionFacadeLocal {
    void create(Session s,TbHistoricoRefacturacion tbHistoricoRefacturacion) throws Exception;

    void edit(Session s,TbHistoricoRefacturacion tbHistoricoRefacturacion) throws Exception;

    void remove(Session s,TbHistoricoRefacturacion tbHistoricoRefacturacion) throws Exception;

    TbHistoricoRefacturacion find(Session s,Object id);

    List<TbHistoricoRefacturacion> findAll(Session s);

    List<TbHistoricoRefacturacion> findRange(int[] range);

    int count(Session s);
}
