package comercial.dao.entity;

import comercial.entity.TbDepositosComerciales;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbDepositosComercialesFacadeLocal {
     
    public void create(Session s, TbDepositosComerciales tbDepositosComerciales) throws RuntimeException;
    
    public void edit(Session s, TbDepositosComerciales tbDepositosComerciales) throws RuntimeException;
    
    public void remove(Session s, TbDepositosComerciales tbDepositosComerciales) throws RuntimeException;
    
    public TbDepositosComerciales find(Session s, Object id) throws RuntimeException;
        
    public List<TbDepositosComerciales> findAll(Session s) throws RuntimeException;
    
    public int count(Session s) throws Exception;
}
