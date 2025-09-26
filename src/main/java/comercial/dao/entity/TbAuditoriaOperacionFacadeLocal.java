package comercial.dao.entity;

import java.util.List;
import org.hibernate.Session;
import comercial.entity.TbAuditoriaOperacion;


public interface TbAuditoriaOperacionFacadeLocal {

    public void create(Session s, TbAuditoriaOperacion tbAuditoriaOperacion) throws Exception;

    public void edit(Session s, TbAuditoriaOperacion tbAuditoriaOperacion) throws Exception;

    public void remove(Session s, TbAuditoriaOperacion tbAuditoriaOperacion) throws Exception;

    public TbAuditoriaOperacion find(Session s, Object id) throws Exception;

    public List<TbAuditoriaOperacion> findAll(Session s) throws Exception;

    public int count(Session s) throws Exception;
}