/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pjatoche
 */
public class ValeMACDAO implements ValeMACDAOLocal{
    
    public Session session;
    private static Logger verlog = LoggerFactory.getLogger(ValeMACDAO.class);
    
    @Override
    public String getZonal(Session s,long id_corr_vale) throws RuntimeException{
        String zonal="";
        try {
            Query q = s.createSQLQuery("select * from f_get_zonal(?)").setInteger(0, (int)id_corr_vale);
            //Query q = s.createQuery("ca_TableBeanBinding_getZonal.getZonal").setInteger(0, (int)id_corr_vale);
            if (q.uniqueResult() != null) {
                zonal = q.uniqueResult().toString();
            }
        } catch (RuntimeException e) {
            verlog.warn("AdministrarZonalDAO-------->" + e.getMessage());
            throw e;
        }
        return zonal;
    }
}
