package comercial.dao.entity;

import comercial.entity.TbBancoEmpresa;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Christian Pulache
 */
public interface TbBancoEmpresaFacadeLocal {
    
    public void create(Session s, TbBancoEmpresa tbBancoEmpresa) throws Exception;

    public void edit(Session s, TbBancoEmpresa tbBancoEmpresa) throws Exception;

    public void remove(Session s, TbBancoEmpresa tbBancoEmpresa) throws Exception;

    public TbBancoEmpresa find(Session s, Object id);

    public List<TbBancoEmpresa> findAll(Session s);    

    public int count(Session s);
    
}
