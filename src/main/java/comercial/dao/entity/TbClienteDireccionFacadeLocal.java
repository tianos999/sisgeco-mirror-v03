package comercial.dao.entity;

import comercial.entity.TbClienteDireccion;
import java.util.List;
import org.hibernate.Session;

public interface TbClienteDireccionFacadeLocal {
    
    void create(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    void edit(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    void remove(Session s,TbClienteDireccion tbClienteDireccion) throws Exception;

    TbClienteDireccion find(Session s,Object id);

    List<TbClienteDireccion> findAll(Session s);
    
    int count(Session s);
}
