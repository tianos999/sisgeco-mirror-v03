/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbValeGuiaRemision;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbValeGuiaRemisionFacadeLocal {
    
    public void create(Session s, TbValeGuiaRemision tbValeGuiaRemision) throws RuntimeException;    
    
}
