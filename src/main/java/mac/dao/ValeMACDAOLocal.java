/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface ValeMACDAOLocal {
    
    public String getZonal(Session s, long id_corr_vale) ;
    
}


