/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioCuotas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbConvenioCuotasFacadeLocal {

    public void create(Session s, TbConvenioCuotas tbConvenioCuotas) throws Exception;

    public void edit(Session s, TbConvenioCuotas tbConvenioCuotas) throws Exception;

    public void remove(Session s, TbConvenioCuotas tbConvenioCuotas) throws Exception;

    public TbConvenioCuotas find(Session s, Object id) throws RuntimeException;

    public List<TbConvenioCuotas> findAll(Session s);

    public List<TbConvenioCuotas> findRange(int[] range);

    public int count(Session s);
    
    public int countByTbConvenio(Session s, long idCorrConvenio);
    
    public TbConvenioCuotas getCuotaConvenioXNumCuotaAndIdConvenio(Session s, Integer numCuota, Long idCorrConvenio);
}
